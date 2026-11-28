package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$fetchContainerMediaResponse$1", f = "MediaApiPlaylistSessionImpl.kt", l = {1080, 1118}, m = "invokeSuspend")
public final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I9.d f7480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f7481d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I9.d f7482a;

        public a(I9.d r1) {
                r0 = this;
                r0.<init>()
                r0.f7482a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
                I9.d r1 = r1.f7482a
                java.lang.String r3 = r1.f7402g
                if (r2 == 0) goto L14
                com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r2.getData()
                if (r3 == 0) goto L14
                int r3 = r3.length
                java.lang.Integer r0 = new java.lang.Integer
                r0.<init>(r3)
            L14:
                if (r2 != 0) goto L21
                Ee.f r1 = r1.f7401f
                r2 = 0
                r3 = 14
                java.lang.String r0 = "Error while fetching container"
                Ee.f.b(r1, r0, r2, r3)
                goto L2b
            L21:
                boolean r3 = r2.isCommandCompleted()
                if (r3 == 0) goto L2b
                r3 = 1
                r1.W(r2, r3)
            L2b:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public i(I9.d r1, com.apple.android.music.mediaapi.models.MediaEntity r2, kotlin.coroutines.Continuation<? super I9.i> r3) {
            r0 = this;
            r0.f7480c = r1
            r0.f7481d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            I9.i r2 = new I9.i
            I9.d r0 = r1.f7480c
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f7481d
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I9.i r0 = (I9.i) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r13.f7479b
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r13.f7481d
            r9 = 2
            I9.d r3 = r13.f7480c
            r2 = 0
            r10 = 0
            r5 = 1
            if (r1 == 0) goto L26
            if (r1 == r5) goto L1f
            if (r1 != r9) goto L17
            p020ai.r.b(r14)
            goto L199
        L17:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1f:
            int r1 = r13.f7478a
            p020ai.r.b(r14)
            goto La9
        L26:
            p020ai.r.b(r14)
            java.lang.String r14 = r3.f7402g
            int r14 = r4.getContentType()
            if (r14 == r5) goto L186
            if (r14 == r9) goto L186
            r1 = 3
            if (r14 == r1) goto L5e
            r1 = 4
            if (r14 == r1) goto L5e
            r1 = 5
            if (r14 == r1) goto L5e
            int r13 = r4.getContentType()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "Content Type not supported "
            r14.<init>(r0)
            r14.append(r13)
            java.lang.String r13 = " "
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            java.lang.String r14 = r3.f7402g
            int r13 = android.util.Log.e(r14, r13)
            Nj.K.c(r13)
            goto L199
        L5e:
            java.lang.Long r14 = r4.getPersistentId()
            r6 = 0
            if (r14 == 0) goto L6b
            long r11 = r14.longValue()
            goto L6c
        L6b:
            r11 = r6
        L6c:
            java.lang.String r14 = r4.getCloudId()
            java.lang.String r1 = "0"
            boolean r14 = Gj.w.y(r14, r1, r2)
            if (r14 != 0) goto L80
            java.lang.String r14 = r4.getCloudId()
            if (r14 == 0) goto L80
            r14 = r5
            goto L81
        L80:
            r14 = r2
        L81:
            int r1 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r1 <= 0) goto L89
            if (r14 == 0) goto L89
            r1 = r5
            goto L8a
        L89:
            r1 = r2
        L8a:
            boolean r6 = r4 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            if (r6 == 0) goto Lb2
            r6 = r4
            com.apple.android.music.mediaapi.models.LibraryPlaylist r6 = (com.apple.android.music.mediaapi.models.LibraryPlaylist) r6
            r6.getCloudId()
            if (r14 == 0) goto Lb2
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r6.getPlaylistItems()
            int r14 = r14.length
            if (r14 != 0) goto Lb2
            r13.f7478a = r1
            r13.f7479b = r5
            java.lang.Object r14 = I9.d.L(r3, r4, r13)
            if (r14 != r0) goto La9
            goto L185
        La9:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 != 0) goto Lb2
            r1 = r2
        Lb2:
            if (r1 == 0) goto Lc2
            java.lang.Integer r14 = new java.lang.Integer
            r14.<init>(r9)
            java.lang.Integer[] r14 = new java.lang.Integer[]{r14}
            java.util.LinkedHashSet r14 = p042bi.L.q(r14)
            goto Ld4
        Lc2:
            java.lang.Integer r14 = new java.lang.Integer
            r14.<init>(r5)
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r9)
            java.lang.Integer[] r14 = new java.lang.Integer[]{r14, r6}
            java.util.LinkedHashSet r14 = p042bi.L.q(r14)
        Ld4:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r6.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.forEntity(r4)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r14 = r6.withSources(r14)
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r9)
            java.lang.Integer[] r6 = new java.lang.Integer[]{r6, r7}
            java.util.LinkedHashSet r6 = p042bi.L.q(r6)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r14 = r14.withMergeStrategy(r6)
            if (r1 == 0) goto Lfa
            r2 = r5
        Lfa:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r14 = r14.withQueryResults(r2)
            boolean r1 = r4 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r1 == 0) goto L164
            r1 = r4
            com.apple.android.music.mediaapi.models.LibraryAlbum r1 = (com.apple.android.music.mediaapi.models.LibraryAlbum) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r1.getLibraryAttributes()
            boolean r6 = r2 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r6 == 0) goto L110
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r2
            goto L111
        L110:
            r2 = r10
        L111:
            if (r2 == 0) goto L11c
            boolean r6 = r2.isStrictLibraryInstance()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L11d
        L11c:
            r6 = r10
        L11d:
            java.lang.String r7 = r3.f7402g
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 == 0) goto L141
            N6.f$a r1 = new N6.f$a
            r1.<init>()
            N6.g$c r2 = N6.g.c.MediaTypeSong
            r1.b(r2)
            N6.g$c r2 = N6.g.c.MediaTypeMusicVideo
            r1.b(r2)
            r1.f13181f = r5
            N6.f r2 = new N6.f
            r2.<init>(r1)
            r14.withMediaLibraryQueryParams(r2)
            goto L164
        L141:
            java.lang.String r6 = "albums"
            r1.setType(r6)
            if (r2 == 0) goto L14c
            java.lang.String r10 = r2.getStoreId()
        L14c:
            r1.setId(r10)
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r5)
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r9)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r2}
            java.util.LinkedHashSet r1 = p042bi.L.q(r1)
            r14.withSources(r1)
        L164:
            java.lang.String r1 = r4.getId()
            if (r1 == 0) goto L199
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r14 = r14.build()
            Qj.g r14 = r1.queryEntityWithFlow(r14)
            I9.i$a r1 = new I9.i$a
            r1.<init>(r3)
            r13.f7479b = r9
            java.lang.Object r13 = r14.collect(r1, r13)
            if (r13 != r0) goto L199
        L185:
            return r0
        L186:
            I9.d.Q(r3)
            Nj.j0 r13 = r3.f7405j
            I9.v r2 = new I9.v
            r6 = 1
            r7 = -1
            r5 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            Uj.d r14 = r3.f7409o
            Nj.C1699g.c(r14, r13, r10, r2, r9)
        L199:
            java.lang.String r13 = r3.f7402g
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
