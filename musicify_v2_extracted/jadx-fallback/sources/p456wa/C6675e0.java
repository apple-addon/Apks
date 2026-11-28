package p456wa;

/* JADX INFO: renamed from: wa.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppScreenKt$mainContent$3$1$1", f = "ReplayInAppScreen.kt", l = {}, m = "invokeSuspend")
public final class C6675e0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f82062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f82063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N8.d f82064c;

    public C6675e0(java.lang.String r1, java.lang.String r2, N8.d r3, kotlin.coroutines.Continuation<? super p456wa.C6675e0> r4) {
            r0 = this;
            r0.f82062a = r1
            r0.f82063b = r2
            r0.f82064c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            wa.e0 r3 = new wa.e0
            java.lang.String r0 = r2.f82063b
            N8.d r1 = r2.f82064c
            java.lang.String r2 = r2.f82062a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            wa.e0 r0 = (p456wa.C6675e0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            r16 = this;
            r0 = r16
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r17)
            r13 = 0
            r14 = 0
            java.lang.String r2 = r0.f82062a
            r3 = 0
            java.lang.String r4 = "PosterItem"
            r5 = 0
            r6 = 0
            java.lang.String r7 = r0.f82063b
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            N8.d r12 = r0.f82064c
            r15 = 7128(0x1bd8, float:9.988E-42)
            Rb.I.c(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
