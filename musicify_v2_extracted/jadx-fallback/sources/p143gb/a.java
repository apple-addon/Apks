package p143gb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.songcredits2.SongCreditsRemoteDataSource$fetchSongCredits$1", f = "SongCreditsRemoteDataSource.kt", l = {32, 41, 41}, m = "invokeSuspend")
public final class a extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f58703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f58704c;

    public a(java.lang.String r1, kotlin.coroutines.Continuation<? super p143gb.a> r2) {
            r0 = this;
            r0.f58704c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            gb.a r0 = new gb.a
            java.lang.String r1 = r1.f58704c
            r0.<init>(r1, r3)
            r0.f58703b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            gb.a r0 = (p143gb.a) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f58702a
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L25
            if (r1 == r5) goto L21
            if (r1 == r4) goto L19
            if (r1 != r3) goto L11
            goto L21
        L11:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L19:
            java.lang.Object r1 = r10.f58703b
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r11)
            goto L74
        L21:
            p020ai.r.b(r11)
            goto L7f
        L25:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.f58703b
            r1 = r11
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            java.lang.String r11 = r10.f58704c
            if (r11 != 0) goto L3a
            r10.f58702a = r5
            java.lang.Object r10 = r1.emit(r2, r10)
            if (r10 != r0) goto L7f
            goto L7e
        L3a:
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "include"
            java.lang.String r7 = "credits"
            r5.<init>(r6, r7)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "extend[songs]"
            java.lang.String r8 = "aiTraits"
            r6.<init>(r7, r8)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "extend[role-categories]"
            java.lang.String r9 = "titleInTitleCase,title"
            r7.<init>(r8, r9)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r5, r6, r7}
            java.util.Map r5 = p042bi.H.s(r5)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r6 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r6 = r6.getMediaApiWithHTTPCache()
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r7 = r7.getType()
            r10.f58703b = r1
            r10.f58702a = r4
            java.lang.Object r11 = r6.b0(r10, r7, r11, r5)
            if (r11 != r0) goto L74
            goto L7e
        L74:
            r10.f58703b = r2
            r10.f58702a = r3
            java.lang.Object r10 = r1.emit(r11, r10)
            if (r10 != r0) goto L7f
        L7e:
            return r0
        L7f:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
