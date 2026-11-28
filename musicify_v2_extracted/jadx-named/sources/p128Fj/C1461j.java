package p128Fj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Fj.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1461j<T> extends AbstractC1462k<T> implements Iterator<T>, Continuation<Unit>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public int f4511a;

    /* JADX INFO: renamed from: b */
    public T f4512b;

    /* JADX INFO: renamed from: c */
    public Iterator<? extends T> f4513c;

    /* JADX INFO: renamed from: d */
    public Continuation<? super Unit> f4514d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p128Fj.AbstractC1462k
    /* JADX INFO: renamed from: a */
    public final EnumC18475a mo2501a(Object obj, Continuation frame) {
        this.f4512b = obj;
        this.f4511a = 3;
        this.f4514d = frame;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C19981l.m26525g(frame, "frame");
        return enumC18475a;
    }

    @Override // p128Fj.AbstractC1462k
    /* JADX INFO: renamed from: b */
    public final Object mo2502b(Iterator it, AbstractC18780h abstractC18780h) {
        if (!it.hasNext()) {
            return Unit.f64582a;
        }
        this.f4513c = it;
        this.f4511a = 2;
        this.f4514d = abstractC18780h;
        return EnumC18475a.COROUTINE_SUSPENDED;
    }

    /* JADX INFO: renamed from: c */
    public final RuntimeException m2503c() {
        int i10 = this.f4511a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f4511a);
    }

    @Override // kotlin.coroutines.Continuation
    public final InterfaceC18310e getContext() {
        return C18311f.f58862a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i10 = this.f4511a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw m2503c();
                }
                Iterator<? extends T> it = this.f4513c;
                C19981l.m26522d(it);
                if (it.hasNext()) {
                    this.f4511a = 2;
                    return true;
                }
                this.f4513c = null;
            }
            this.f4511a = 5;
            Continuation<? super Unit> continuation = this.f4514d;
            C19981l.m26522d(continuation);
            this.f4514d = null;
            continuation.resumeWith(Unit.f64582a);
        }
    }

    @Override // java.util.Iterator
    public final T next() {
        int i10 = this.f4511a;
        if (i10 == 0 || i10 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i10 == 2) {
            this.f4511a = 1;
            Iterator<? extends T> it = this.f4513c;
            C19981l.m26522d(it);
            return it.next();
        }
        if (i10 != 3) {
            throw m2503c();
        }
        this.f4511a = 0;
        T t9 = this.f4512b;
        this.f4512b = null;
        return t9;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        C8541r.m11034b(obj);
        this.f4511a = 4;
    }
}
