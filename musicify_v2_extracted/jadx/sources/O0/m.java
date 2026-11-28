package O0;

import Nj.C1727u0;
import Nj.G;
import Nj.InterfaceC1721r0;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2", f = "SessionMutex.kt", l = {61, 63}, m = "invokeSuspend", v = 1)
public final class m extends p150gi.i implements p<G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.n f14384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReference<l<Object>> f14385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f14386e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m(p308oi.l<? super G, Object> lVar, AtomicReference<l<Object>> atomicReference, p<Object, ? super Continuation<Object>, ? extends Object> pVar, Continuation<? super m> continuation) {
        super(2, continuation);
        this.f14384c = (kotlin.jvm.internal.n) lVar;
        this.f14385d = atomicReference;
        this.f14386e = (p150gi.i) pVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.p] */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.jvm.internal.n, oi.l] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        m mVar = new m(this.f14384c, this.f14385d, this.f14386e, continuation);
        mVar.f14383b = obj;
        return mVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<Object> continuation) {
        return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.jvm.internal.n, oi.l] */
    /* JADX WARN: Type inference failed for: r9v9, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        l<Object> lVar;
        l<Object> lVar2;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f14382a;
        AtomicReference<l<Object>> atomicReference = this.f14385d;
        try {
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.f14383b;
                lVar = new l<>(C1727u0.k(g10.getCoroutineContext()), this.f14384c.invoke(g10));
                l<Object> andSet = atomicReference.getAndSet(lVar);
                if (andSet != null) {
                    InterfaceC1721r0 interfaceC1721r0 = andSet.f14380a;
                    this.f14383b = lVar;
                    this.f14382a = 1;
                    if (C1727u0.g(interfaceC1721r0, this) != aVar) {
                    }
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar2 = (l) this.f14383b;
                try {
                    r.b(obj);
                    while (!atomicReference.compareAndSet(lVar2, null) && atomicReference.get() == lVar2) {
                    }
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    while (!atomicReference.compareAndSet(lVar2, null)) {
                    }
                    throw th;
                }
            }
            lVar = (l) this.f14383b;
            r.b(obj);
            ?? r10 = this.f14386e;
            Object obj2 = lVar.f14381b;
            this.f14383b = lVar;
            this.f14382a = 2;
            obj = r10.invoke(obj2, this);
            if (obj != aVar) {
                lVar2 = lVar;
                while (!atomicReference.compareAndSet(lVar2, null)) {
                }
                return obj;
            }
            return aVar;
        } catch (Throwable th3) {
            th = th3;
            lVar2 = lVar;
            while (!atomicReference.compareAndSet(lVar2, null) && atomicReference.get() == lVar2) {
            }
            throw th;
        }
    }
}
