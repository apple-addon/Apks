package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.concerts.composables.ConcertDetailsScreenKt$ConcertDetailsScreen$2$1$1$1$5$4$1$1", f = "ConcertDetailsScreen.kt", l = {}, m = "invokeSuspend")
public final class Q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f62131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship f62132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.d f62133d;

    public Q(java.lang.String r1, int r2, com.apple.android.music.mediaapi.models.internals.Relationship r3, N8.d r4, kotlin.coroutines.Continuation<? super p221k8.Q> r5) {
            r0 = this;
            r0.f62130a = r1
            r0.f62131b = r2
            r0.f62132c = r3
            r0.f62133d = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            k8.Q r0 = new k8.Q
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = r6.f62132c
            N8.d r4 = r6.f62133d
            java.lang.String r1 = r6.f62130a
            int r2 = r6.f62131b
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
            k8.Q r0 = (p221k8.Q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r15)
            com.apple.android.music.mediaapi.models.internals.Relationship r15 = r14.f62132c
            java.lang.String r5 = r15.getTitle()
            r11 = 0
            r12 = 0
            java.lang.String r0 = r14.f62130a
            int r1 = r14.f62131b
            java.lang.String r2 = "shelf"
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            N8.d r10 = r14.f62133d
            r13 = 7128(0x1bd8, float:9.988E-42)
            Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
