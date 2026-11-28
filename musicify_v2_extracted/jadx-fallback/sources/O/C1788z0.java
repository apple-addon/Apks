package O;

/* JADX INFO: renamed from: O.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$userScroll$2", f = "MouseWheelScrollable.kt", l = {150}, m = "invokeSuspend", v = 1)
public final class C1788z0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.m1 f14329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.C1776t0 f14330c;

    public C1788z0(O.m1 r1, O.C1776t0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f14329b = r1
            r0.f14330c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            O.z0 r2 = new O.z0
            O.m1 r0 = r1.f14329b
            O.t0 r1 = r1.f14330c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.z0 r0 = (O.C1788z0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f14328a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L27
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            K.O0 r4 = K.O0.UserInput
            r3.f14328a = r2
            O.m1 r1 = r3.f14329b
            O.t0 r2 = r3.f14330c
            java.lang.Object r3 = r1.f(r4, r2, r3)
            if (r3 != r0) goto L27
            return r0
        L27:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
