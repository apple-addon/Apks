package p482xh;

/* JADX INFO: renamed from: xh.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableExtensionsKt$updateAnchorsAnimated$1", f = "AnchoredDraggableExtensions.kt", l = {48}, m = "invokeSuspend")
public final class C6859d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.C6870o<java.lang.Object> f84001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f84002c;

    public C6859d(p482xh.C6870o<java.lang.Object> r1, java.lang.Object r2, kotlin.coroutines.Continuation<? super p482xh.C6859d> r3) {
            r0 = this;
            r0.f84001b = r1
            r0.f84002c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            xh.d r2 = new xh.d
            xh.o<java.lang.Object> r0 = r1.f84001b
            java.lang.Object r1 = r1.f84002c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            xh.d r0 = (p482xh.C6859d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f84000a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L2b
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f84000a = r2
            java.lang.Object r4 = r3.f84002c
            xh.o<java.lang.Object> r1 = r3.f84001b
            z0.z0 r2 = r1.f84076k
            float r2 = r2.a()
            java.lang.Object r3 = com.google.android.gms.internal.measurement.C4609h0.c(r1, r4, r2, r3)
            if (r3 != r0) goto L2b
            return r0
        L2b:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
