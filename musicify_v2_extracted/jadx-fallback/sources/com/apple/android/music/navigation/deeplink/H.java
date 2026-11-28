package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.SongAlbumResolver$resolveParentAlbum$2", f = "SongAlbumResolver.kt", l = {46}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.navigation.deeplink.E.a>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f45584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ActivityC2871t f45585c;

    public H(java.lang.String r1, androidx.fragment.app.ActivityC2871t r2, kotlin.coroutines.Continuation<? super com.apple.android.music.navigation.deeplink.H> r3) {
            r0 = this;
            r0.f45584b = r1
            r0.f45585c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.navigation.deeplink.H r2 = new com.apple.android.music.navigation.deeplink.H
            java.lang.String r0 = r1.f45584b
            androidx.fragment.app.t r1 = r1.f45585c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.navigation.deeplink.E.a> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.navigation.deeplink.H r0 = (com.apple.android.music.navigation.deeplink.H) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f45583a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            return r6
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            com.apple.android.music.navigation.deeplink.E r6 = com.apple.android.music.navigation.deeplink.E.f45573a
            r5.f45583a = r2
            r6.getClass()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r6.<init>()
            com.apple.android.music.mediaapi.models.Song r1 = new com.apple.android.music.mediaapi.models.Song
            java.lang.String r3 = r5.f45584b
            r1.<init>(r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.forEntity(r1)
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r2)
            java.lang.Integer r3 = new java.lang.Integer
            r4 = 2
            r3.<init>(r4)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r3}
            java.util.Set r1 = p042bi.n.q0(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.withSources(r1)
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r2)
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r4)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r3}
            java.util.Set r1 = p042bi.n.q0(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.withMergeStrategy(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r6 = r6.build()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
            androidx.lifecycle.H r6 = r1.queryEntity(r6)
            Nj.l r1 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r5)
            r1.<init>(r2, r3)
            r1.s()
            com.apple.android.music.navigation.deeplink.SongAlbumResolver$queryParentAlbum$2$observer$1 r2 = new com.apple.android.music.navigation.deeplink.SongAlbumResolver$queryParentAlbum$2$observer$1
            r2.<init>(r6, r1)
            com.apple.android.music.navigation.deeplink.F r3 = new com.apple.android.music.navigation.deeplink.F
            r4 = 0
            r3.<init>(r6, r4, r2)
            r1.u(r3)
            androidx.fragment.app.t r5 = r5.f45585c
            r6.observe(r5, r2)
            java.lang.Object r5 = r1.r()
            if (r5 != r0) goto L90
            return r0
        L90:
            return r5
    }
}
