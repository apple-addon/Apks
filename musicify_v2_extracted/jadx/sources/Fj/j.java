package Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<T> extends k<T> implements Iterator<T>, Continuation<Unit>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f4492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator<? extends T> f4493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Continuation<? super Unit> f4494d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Fj.k
    public final p129fi.a a(Object obj, Continuation frame) {
        this.f4492b = obj;
        this.f4491a = 3;
        this.f4494d = frame;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        kotlin.jvm.internal.l.g(frame, "frame");
        return aVar;
    }

    @Override // Fj.k
    public final Object b(Iterator it, p150gi.h hVar) {
        if (!it.hasNext()) {
            return Unit.f62964a;
        }
        this.f4493c = it;
        this.f4491a = 2;
        this.f4494d = hVar;
        return p129fi.a.COROUTINE_SUSPENDED;
    }

    public final RuntimeException c() {
        int i10 = this.f4491a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f4491a);
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
        return p108ei.f.f57341a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i10 = this.f4491a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw c();
                }
                Iterator<? extends T> it = this.f4493c;
                kotlin.jvm.internal.l.d(it);
                if (it.hasNext()) {
                    this.f4491a = 2;
                    return true;
                }
                this.f4493c = null;
            }
            this.f4491a = 5;
            Continuation<? super Unit> continuation = this.f4494d;
            kotlin.jvm.internal.l.d(continuation);
            this.f4494d = null;
            continuation.resumeWith(Unit.f62964a);
        }
    }

    @Override // java.util.Iterator
    public final T next() {
        int i10 = this.f4491a;
        if (i10 == 0 || i10 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i10 == 2) {
            this.f4491a = 1;
            Iterator<? extends T> it = this.f4493c;
            kotlin.jvm.internal.l.d(it);
            return it.next();
        }
        if (i10 != 3) {
            throw c();
        }
        this.f4491a = 0;
        T t9 = this.f4492b;
        this.f4492b = null;
        return t9;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        p020ai.r.b(obj);
        this.f4491a = 4;
    }
}
