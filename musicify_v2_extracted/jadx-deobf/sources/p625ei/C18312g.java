package p625ei;

import ai.C8540q;
import fi.EnumC18475a;
import gi.InterfaceC18776d;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: ei.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18312g<T> implements Continuation<T>, InterfaceC18776d {

    /* JADX INFO: renamed from: b */
    public static final AtomicReferenceFieldUpdater<C18312g<?>, Object> f58863b = AtomicReferenceFieldUpdater.newUpdater(C18312g.class, Object.class, "result");

    /* JADX INFO: renamed from: a */
    public final Continuation<T> f58864a;
    private volatile Object result;

    public C18312g(Continuation continuation, EnumC18475a enumC18475a) {
        this.f58864a = continuation;
        this.result = enumC18475a;
    }

    /* JADX INFO: renamed from: a */
    public final Object m24333a() throws Throwable {
        Object obj = this.result;
        EnumC18475a enumC18475a = EnumC18475a.UNDECIDED;
        if (obj == enumC18475a) {
            AtomicReferenceFieldUpdater<C18312g<?>, Object> atomicReferenceFieldUpdater = f58863b;
            EnumC18475a enumC18475a2 = EnumC18475a.COROUTINE_SUSPENDED;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC18475a, enumC18475a2)) {
                if (atomicReferenceFieldUpdater.get(this) != enumC18475a) {
                    obj = this.result;
                }
            }
            return EnumC18475a.COROUTINE_SUSPENDED;
        }
        if (obj == EnumC18475a.RESUMED) {
            return EnumC18475a.COROUTINE_SUSPENDED;
        }
        if (obj instanceof C8540q.a) {
            throw ((C8540q.a) obj).f29526a;
        }
        return obj;
    }

    @Override // gi.InterfaceC18776d
    public final InterfaceC18776d getCallerFrame() {
        Continuation<T> continuation = this.f58864a;
        if (continuation instanceof InterfaceC18776d) {
            return (InterfaceC18776d) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final InterfaceC18310e getContext() {
        return this.f58864a.getContext();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            EnumC18475a enumC18475a = EnumC18475a.UNDECIDED;
            if (obj2 == enumC18475a) {
                AtomicReferenceFieldUpdater<C18312g<?>, Object> atomicReferenceFieldUpdater = f58863b;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC18475a, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != enumC18475a) {
                    }
                }
                return;
            }
            EnumC18475a enumC18475a2 = EnumC18475a.COROUTINE_SUSPENDED;
            if (obj2 != enumC18475a2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater<C18312g<?>, Object> atomicReferenceFieldUpdater2 = f58863b;
            EnumC18475a enumC18475a3 = EnumC18475a.RESUMED;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, enumC18475a2, enumC18475a3)) {
                    this.f58864a.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == enumC18475a2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f58864a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C18312g(Continuation<? super T> continuation) {
        EnumC18475a enumC18475a = EnumC18475a.UNDECIDED;
        this.f58864a = continuation;
        this.result = enumC18475a;
    }
}
