package O9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.newtab.NewTabScreenKt$shelves$1$3", f = "NewTabScreen.kt", l = {}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.EditorialElement f14870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.lang.String> f14871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f14872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N8.d f14874e;

    public n(com.apple.android.music.mediaapi.models.EditorialElement r1, kotlin.jvm.internal.F<java.lang.String> r2, java.lang.String r3, int r4, N8.d r5, kotlin.coroutines.Continuation<? super O9.n> r6) {
            r0 = this;
            r0.f14870a = r1
            r0.f14871b = r2
            r0.f14872c = r3
            r0.f14873d = r4
            r0.f14874e = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            O9.n r0 = new O9.n
            int r4 = r7.f14873d
            N8.d r5 = r7.f14874e
            com.apple.android.music.mediaapi.models.EditorialElement r1 = r7.f14870a
            kotlin.jvm.internal.F<java.lang.String> r2 = r7.f14871b
            java.lang.String r3 = r7.f14872c
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O9.n r0 = (O9.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r15)
            com.apple.android.music.mediaapi.models.EditorialElement r15 = r14.f14870a
            java.lang.String r5 = r15.getTitle()
            kotlin.jvm.internal.F<java.lang.String> r15 = r14.f14871b
            T r15 = r15.f62969a
            r7 = r15
            java.lang.String r7 = (java.lang.String) r7
            N8.d r10 = r14.f14874e
            r11 = 0
            r12 = 0
            java.lang.String r0 = r14.f14872c
            int r1 = r14.f14873d
            java.lang.String r2 = "shelf"
            r3 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r13 = 7000(0x1b58, float:9.809E-42)
            Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
