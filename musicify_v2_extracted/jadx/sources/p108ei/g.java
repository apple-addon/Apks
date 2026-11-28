package p108ei;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import p020ai.q;
import p129fi.a;
import p150gi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> implements Continuation<T>, d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<g<?>, Object> f57342b = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "result");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Continuation<T> f57343a;
    private volatile Object result;

    public g(Continuation continuation, a aVar) {
        this.f57343a = continuation;
        this.result = aVar;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        a aVar = a.UNDECIDED;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater<g<?>, Object> atomicReferenceFieldUpdater = f57342b;
            a aVar2 = a.COROUTINE_SUSPENDED;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    obj = this.result;
                }
            }
            return a.COROUTINE_SUSPENDED;
        }
        if (obj == a.RESUMED) {
            return a.COROUTINE_SUSPENDED;
        }
        if (obj instanceof q.a) {
            throw ((q.a) obj).f29112a;
        }
        return obj;
    }

    @Override // p150gi.d
    public final d getCallerFrame() {
        Continuation<T> continuation = this.f57343a;
        if (continuation instanceof d) {
            return (d) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final e getContext() {
        return this.f57343a.getContext();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            a aVar = a.UNDECIDED;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater<g<?>, Object> atomicReferenceFieldUpdater = f57342b;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    }
                }
                return;
            }
            a aVar2 = a.COROUTINE_SUSPENDED;
            if (obj2 != aVar2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater<g<?>, Object> atomicReferenceFieldUpdater2 = f57342b;
            a aVar3 = a.RESUMED;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                    this.f57343a.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == aVar2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f57343a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(Continuation<? super T> continuation) {
        a aVar = a.UNDECIDED;
        this.f57343a = continuation;
        this.result = aVar;
    }
}
