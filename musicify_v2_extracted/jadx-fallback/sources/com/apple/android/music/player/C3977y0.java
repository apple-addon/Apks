package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MetadataEnrichmentApplicator$enrichSong$2$1", f = "MetadataEnrichmentApplicator.kt", l = {128}, m = "invokeSuspend")
public final class C3977y0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f47167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3973w0 f47168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.Song f47170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Sa.C2147v f47171f;

    public C3977y0(com.apple.android.music.player.C3973w0 r1, java.lang.String r2, com.apple.android.music.model.Song r3, Sa.C2147v r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f47168c = r1
            r0.f47169d = r2
            r0.f47170e = r3
            r0.f47171f = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.player.y0 r0 = new com.apple.android.music.player.y0
            com.apple.android.music.model.Song r3 = r6.f47170e
            Sa.v r4 = r6.f47171f
            com.apple.android.music.player.w0 r1 = r6.f47168c
            java.lang.String r2 = r6.f47169d
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f47167b = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.y0 r0 = (com.apple.android.music.player.C3977y0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            r0 = 1
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r13.f47166a
            com.apple.android.music.player.w0 r3 = r13.f47168c
            if (r2 == 0) goto L1c
            if (r2 != r0) goto L14
            java.lang.Object r1 = r13.f47167b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r14)
            goto L92
        L14:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1c:
            p020ai.r.b(r14)
            java.lang.Object r14 = r13.f47167b
            Nj.G r14 = (Nj.G) r14
            java.lang.String r2 = r13.f47169d
            kotlin.jvm.internal.l.d(r2)
            long r4 = java.lang.Long.parseLong(r2)
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r4)
            java.util.List r2 = Bd.c.l(r2)
            r13.f47167b = r14
            r13.f47166a = r0
            com.apple.android.music.player.w0 r4 = com.apple.android.music.player.C3973w0.f47153a
            r3.getClass()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r4 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r4 = r4.getMediaApi()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = p042bi.p.A(r2, r6)
            r5.<init>(r6)
            java.util.Iterator r2 = r2.iterator()
        L55:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L6d
            java.lang.Object r6 = r2.next()
            java.lang.Number r6 = (java.lang.Number) r6
            long r6 = r6.longValue()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r5.add(r6)
            goto L55
        L6d:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r6 = "fields[albums]"
            java.lang.String r7 = "editorialVideo"
            r2.<init>(r6, r7)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "include[songs]"
            java.lang.String r8 = "albums"
            r6.<init>(r7, r8)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r2, r6}
            java.util.Map r2 = p042bi.H.s(r2)
            java.lang.String r6 = "songs"
            java.lang.Object r2 = r4.H(r6, r5, r2, r13)
            if (r2 != r1) goto L90
            return r1
        L90:
            r1 = r14
            r14 = r2
        L92:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
            com.apple.android.music.player.w0 r2 = com.apple.android.music.player.C3973w0.f47153a
            r3.getClass()
            android.util.LruCache<java.lang.String, com.apple.android.music.player.w0$a> r2 = com.apple.android.music.player.C3973w0.f47155c
            com.apple.android.music.model.Song r3 = r13.f47170e
            java.lang.String r4 = r3.getId()
            java.lang.Object r4 = r2.get(r4)
            com.apple.android.music.player.w0$a r4 = (com.apple.android.music.player.C3973w0.a) r4
            bi.y r5 = p042bi.y.f36259a
            r6 = 0
            if (r14 == 0) goto Led
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r14.getData()
            if (r7 == 0) goto Led
            int r8 = r7.length
            r9 = r6
        Lb4:
            if (r9 >= r8) goto Lc9
            r10 = r7[r9]
            java.lang.String r11 = r10.getId()
            java.lang.String r12 = r3.getId()
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            if (r11 == 0) goto Lc7
            goto Lca
        Lc7:
            int r9 = r9 + r0
            goto Lb4
        Lc9:
            r10 = 0
        Lca:
            if (r10 == 0) goto Led
            java.util.Map r14 = r10.getEditorialVideos()
            if (r14 != 0) goto Ld3
            goto Ld4
        Ld3:
            r5 = r14
        Ld4:
            r4.f47156a = r5
            r4.f47157b = r6
            java.util.Map r14 = r10.getEditorialVideos()
            if (r14 == 0) goto Lfb
            com.apple.android.music.playback.model.StoreMediaItemConverter.applyEditorialVideo(r3, r14)
            boolean r14 = Nj.H.g(r1)
            if (r14 == 0) goto Lfb
            Sa.v r13 = r13.f47171f
            r13.invoke(r3)
            goto Lfb
        Led:
            if (r14 == 0) goto Lf4
            r4.f47156a = r5
            r4.f47157b = r6
            goto Lfb
        Lf4:
            java.lang.String r13 = r3.getId()
            r2.remove(r13)
        Lfb:
            com.apple.android.music.player.w0 r13 = com.apple.android.music.player.C3973w0.f47153a
            r3.getTitle()
            android.util.LruCache<java.lang.String, com.apple.android.music.player.w0$a> r13 = com.apple.android.music.player.C3973w0.f47155c
            r13.size()
            java.util.Map r13 = r3.getEditorialVideos()
            java.util.Objects.toString(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
