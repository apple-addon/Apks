package p456wa;

/* JADX INFO: renamed from: wa.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppScreenKt$tabBarContent$3$1$1", f = "ReplayInAppScreen.kt", l = {}, m = "invokeSuspend")
public final class C6681h0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p456wa.B0 f82079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N8.d f82080b;

    public C6681h0(p456wa.B0 r1, N8.d r2, kotlin.coroutines.Continuation<? super p456wa.C6681h0> r3) {
            r0 = this;
            r0.f82079a = r1
            r0.f82080b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            wa.h0 r2 = new wa.h0
            wa.B0 r0 = r1.f82079a
            N8.d r1 = r1.f82080b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            wa.h0 r0 = (p456wa.C6681h0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r15)
            wa.B0 r15 = r14.f82079a
            java.lang.String r0 = r15.getId()
            r11 = 0
            r12 = 0
            r1 = 0
            java.lang.String r2 = "text"
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            N8.d r10 = r14.f82080b
            r13 = 7160(0x1bf8, float:1.0033E-41)
            Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
