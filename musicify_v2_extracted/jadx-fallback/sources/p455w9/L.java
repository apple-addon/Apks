package p455w9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getBulkReverseGeocode$2", f = "MediaApiImpl.kt", l = {1550}, m = "invokeSuspend")
public final class L extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super p222k9.b>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f80833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p455w9.Q f80834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f80835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f80836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f80837e;

    public L(java.lang.String r1, java.lang.String r2, java.util.Map r3, kotlin.coroutines.Continuation r4, p455w9.Q r5) {
            r0 = this;
            r0.f80834b = r5
            r0.f80835c = r3
            r0.f80836d = r1
            r0.f80837e = r2
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r7) {
            r6 = this;
            w9.L r0 = new w9.L
            java.lang.Object r3 = r6.f80835c
            w9.Q r5 = r6.f80834b
            java.lang.String r1 = r6.f80836d
            java.lang.String r2 = r6.f80837e
            r4 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super p222k9.b> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w9.L r0 = (p455w9.L) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f80833a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L2d
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            w9.Q r5 = r4.f80834b
            I.k1 r5 = r5.f80951o
            if (r5 == 0) goto L30
            r4.f80833a = r2
            java.lang.Object r1 = r4.f80835c
            java.lang.String r2 = r4.f80836d
            java.lang.String r3 = r4.f80837e
            java.lang.Object r5 = r5.b(r4, r2, r3, r1)
            if (r5 != r0) goto L2d
            return r0
        L2d:
            k9.b r5 = (p222k9.b) r5
            return r5
        L30:
            r4 = 0
            return r4
    }
}
