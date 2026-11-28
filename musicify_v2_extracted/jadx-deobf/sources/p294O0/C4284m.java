package p294O0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O0.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2", m24904f = "SessionMutex.kt", m24905l = {61, 63}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4284m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14565a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14566b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC19983n f14567c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AtomicReference<C4283l<Object>> f14568d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC18781i f14569e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4284m(InterfaceC21233l<? super InterfaceC4052G, Object> interfaceC21233l, AtomicReference<C4283l<Object>> atomicReference, InterfaceC21237p<Object, ? super Continuation<Object>, ? extends Object> interfaceC21237p, Continuation<? super C4284m> continuation) {
        super(2, continuation);
        this.f14567c = (AbstractC19983n) interfaceC21233l;
        this.f14568d = atomicReference;
        this.f14569e = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.p] */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.jvm.internal.n, oi.l] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4284m c4284m = new C4284m(this.f14567c, this.f14568d, this.f14569e, continuation);
        c4284m.f14566b = obj;
        return c4284m;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C4284m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.jvm.internal.n, oi.l] */
    /* JADX WARN: Type inference failed for: r9v9, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C4283l<Object> c4283l;
        C4283l<Object> c4283l2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14565a;
        AtomicReference<C4283l<Object>> atomicReference = this.f14568d;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f14566b;
                c4283l = new C4283l<>(C4130u0.m6267k(interfaceC4052G.getCoroutineContext()), this.f14567c.invoke(interfaceC4052G));
                C4283l<Object> andSet = atomicReference.getAndSet(c4283l);
                if (andSet != null) {
                    InterfaceC4124r0 interfaceC4124r0 = andSet.f14563a;
                    this.f14566b = c4283l;
                    this.f14565a = 1;
                    if (C4130u0.m6263g(interfaceC4124r0, this) != enumC18475a) {
                    }
                }
                return enumC18475a;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4283l2 = (C4283l) this.f14566b;
                try {
                    C8541r.m11034b(obj);
                    while (!atomicReference.compareAndSet(c4283l2, null) && atomicReference.get() == c4283l2) {
                    }
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    while (!atomicReference.compareAndSet(c4283l2, null)) {
                    }
                    throw th;
                }
            }
            c4283l = (C4283l) this.f14566b;
            C8541r.m11034b(obj);
            ?? r10 = this.f14569e;
            Object obj2 = c4283l.f14564b;
            this.f14566b = c4283l;
            this.f14565a = 2;
            obj = r10.invoke(obj2, this);
            if (obj != enumC18475a) {
                c4283l2 = c4283l;
                while (!atomicReference.compareAndSet(c4283l2, null)) {
                }
                return obj;
            }
            return enumC18475a;
        } catch (Throwable th3) {
            th = th3;
            c4283l2 = c4283l;
            while (!atomicReference.compareAndSet(c4283l2, null) && atomicReference.get() == c4283l2) {
            }
            throw th;
        }
    }
}
