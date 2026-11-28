package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectItem$1", f = "MediaApiPlaylistSessionImpl.kt", l = {278}, m = "invokeSuspend")
public final class v extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I9.d f7534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f7535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f7536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f7537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f7538f;

    public v(I9.d r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.MediaEntity r3, boolean r4, int r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f7534b = r1
            r0.f7535c = r2
            r0.f7536d = r3
            r0.f7537e = r4
            r0.f7538f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            I9.v r0 = new I9.v
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r7.f7536d
            boolean r4 = r7.f7537e
            I9.d r1 = r7.f7534b
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r7.f7535c
            int r5 = r7.f7538f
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
            I9.v r0 = (I9.v) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f7533a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r12)
            goto L36
        Ld:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L15:
            p020ai.r.b(r12)
            com.apple.android.music.mediaapi.models.MediaEntity r12 = r11.f7535c
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = new com.apple.android.music.mediaapi.models.MediaEntity[]{r12}
            java.util.ArrayList r4 = p042bi.o.p(r12)
            r11.f7533a = r2
            r8 = -1
            r9 = 1
            I9.d r3 = r11.f7534b
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r11.f7536d
            boolean r6 = r11.f7537e
            int r7 = r11.f7538f
            r10 = r11
            java.lang.Object r11 = r3.m(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L36
            return r0
        L36:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
