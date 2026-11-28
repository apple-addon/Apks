package p456wa;

/* JADX INFO: renamed from: wa.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppScreenKt$mainContent$3$11$1", f = "ReplayInAppScreen.kt", l = {}, m = "invokeSuspend")
public final class C6677f0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f82068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f82069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship f82070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.d f82071d;

    public C6677f0(java.lang.String r1, int r2, com.apple.android.music.mediaapi.models.internals.Relationship r3, N8.d r4, kotlin.coroutines.Continuation<? super p456wa.C6677f0> r5) {
            r0 = this;
            r0.f82068a = r1
            r0.f82069b = r2
            r0.f82070c = r3
            r0.f82071d = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            wa.f0 r0 = new wa.f0
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = r6.f82070c
            N8.d r4 = r6.f82071d
            java.lang.String r1 = r6.f82068a
            int r2 = r6.f82069b
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            wa.f0 r0 = (p456wa.C6677f0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r15)
            com.apple.android.music.mediaapi.models.internals.Relationship r15 = r14.f82070c
            java.lang.String r5 = r15.getTitle()
            r11 = 0
            r12 = 0
            java.lang.String r0 = r14.f82068a
            int r1 = r14.f82069b
            java.lang.String r2 = "shelf"
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            N8.d r10 = r14.f82071d
            r13 = 7128(0x1bd8, float:9.988E-42)
            Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
