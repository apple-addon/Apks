package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/profiles/AppleCuratorViewModel;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;", "requestProfileType", "", "getPageResponse", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/profiles/d0;", "createProfileHeaderData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;", "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "LNj/r0;", "curatorPageRequestJob", "LNj/r0;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppleCuratorViewModel extends com.apple.android.music.profiles.GenericProfileViewModel {
    public static final int $stable = 8;
    private Nj.InterfaceC1721r0 curatorPageRequestJob;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.l<com.apple.android.music.mediaapi.models.internals.Artwork, java.lang.Boolean> {
        @Override // p308oi.l
        public final java.lang.Boolean invoke(com.apple.android.music.mediaapi.models.internals.Artwork r1) {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Artwork r1 = (com.apple.android.music.mediaapi.models.internals.Artwork) r1
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.profiles.AppleCuratorViewModel r0 = (com.apple.android.music.profiles.AppleCuratorViewModel) r0
                boolean r0 = r0.isHeroImageDark(r1)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.AppleCuratorViewModel$getPageResponse$2", f = "AppleCuratorViewModel.kt", l = {55}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f47508c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.AppleCuratorViewModel f47509d;

        public b(java.lang.String r1, com.apple.android.music.profiles.AppleCuratorViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.AppleCuratorViewModel.b> r3) {
                r0 = this;
                r0.f47508c = r1
                r0.f47509d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.profiles.AppleCuratorViewModel$b r0 = new com.apple.android.music.profiles.AppleCuratorViewModel$b
                java.lang.String r1 = r2.f47508c
                com.apple.android.music.profiles.AppleCuratorViewModel r2 = r2.f47509d
                r0.<init>(r1, r2, r4)
                r0.f47507b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles.AppleCuratorViewModel$b r0 = (com.apple.android.music.profiles.AppleCuratorViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f47506a
                java.lang.String r2 = "grouping"
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                java.lang.Object r0 = r9.f47507b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r10)
                goto L54
            L13:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1b:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.f47507b
                Nj.G r10 = (Nj.G) r10
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
                r1.<init>()
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r4 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.APPLE_CURATOR_ID
                java.lang.String r5 = r9.f47508c
                r1.withGroup(r4, r5)
                kotlin.Pair r4 = new kotlin.Pair
                java.lang.String r5 = "include"
                r4.<init>(r5, r2)
                java.util.Map r4 = p042bi.G.o(r4)
                java.util.HashMap r4 = X8.r.a(r4)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r5 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r5 = r5.getInstance()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r1.build()
                r9.f47507b = r10
                r9.f47506a = r3
                java.lang.Object r1 = r5.getGroupResponse(r1, r4, r9)
                if (r1 != r0) goto L52
                return r0
            L52:
                r0 = r10
                r10 = r1
            L54:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
                r1 = 0
                if (r10 == 0) goto L67
                com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getData()
                if (r10 == 0) goto L67
                java.lang.Object r10 = p042bi.n.S(r10)
                com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
                r8 = r10
                goto L68
            L67:
                r8 = r1
            L68:
                if (r8 == 0) goto L85
                java.util.Map r10 = r8.getRelationships()
                if (r10 == 0) goto L85
                java.lang.Object r10 = r10.get(r2)
                com.apple.android.music.mediaapi.models.internals.Relationship r10 = (com.apple.android.music.mediaapi.models.internals.Relationship) r10
                if (r10 == 0) goto L85
                com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getEntities()
                if (r10 == 0) goto L85
                java.lang.Object r10 = p042bi.n.S(r10)
                com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
                goto L86
            L85:
                r10 = r1
            L86:
                com.apple.android.music.profiles.AppleCuratorViewModel r9 = r9.f47509d
                if (r8 == 0) goto Lc7
                if (r10 == 0) goto Lc7
                r9.setData(r8)
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r9.getData()
                if (r2 == 0) goto L99
                java.lang.String r1 = r2.getUrl()
            L99:
                r9.setUrl(r1)
                com.apple.android.music.profiles.a r1 = com.apple.android.music.profiles.C4009a.f47695a
                java.util.ArrayList r10 = r1.f(r10)
                com.apple.android.music.profiles.d0 r6 = r9.createProfileHeaderData(r8)
                java.util.ArrayList r7 = com.apple.android.music.profiles.C4009a.a(r10)
                java.lang.String r10 = "<this>"
                kotlin.jvm.internal.l.g(r0, r10)
                com.apple.android.music.profiles.W$d r3 = new com.apple.android.music.profiles.W$d
                java.lang.String r4 = r8.getId()
                java.lang.String r10 = r8.getShortName()
                if (r10 != 0) goto Lbf
                java.lang.String r10 = r8.getTitle()
            Lbf:
                r5 = r10
                r3.<init>(r4, r5, r6, r7, r8)
                r9.setUiState(r3)
                goto Ld8
            Lc7:
                K.V0 r10 = new K.V0
                r2 = 3
                r10.<init>(r2)
                C3.C0984b.i(r0, r10)
                com.apple.android.music.profiles.W$a r10 = new com.apple.android.music.profiles.W$a
                r10.<init>(r1)
                r9.setUiState(r10)
            Ld8:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    public AppleCuratorViewModel(com.apple.android.music.viewmodel.a r2, com.apple.android.music.viewmodel.a r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.viewmodel.c r5) {
            r1 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ java.lang.String g() {
            java.lang.String r0 = getPageResponse$lambda$0()
            return r0
    }

    private static final java.lang.String getPageResponse$lambda$0() {
            java.lang.String r0 = "AppleCuratorViewModel: Curator ID is null"
            return r0
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public com.apple.android.music.profiles.d0 createProfileHeaderData(com.apple.android.music.mediaapi.models.MediaEntity r9) {
            r8 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.android.music.profiles.AppleCuratorViewModel$a r1 = new com.apple.android.music.profiles.AppleCuratorViewModel$a
            java.lang.String r6 = "isHeroImageDark(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Z"
            r7 = 0
            r2 = 1
            java.lang.Class<com.apple.android.music.profiles.AppleCuratorViewModel> r4 = com.apple.android.music.profiles.AppleCuratorViewModel.class
            java.lang.String r5 = "isHeroImageDark"
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.apple.android.music.profiles.d0 r8 = com.apple.android.music.profiles.C4009a.b(r9, r1)
            return r8
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getPageResponse(com.apple.android.music.profiles.GenericProfileViewModel.a r6) {
            r5 = this;
            r0 = 2
            java.lang.String r1 = "requestProfileType"
            kotlin.jvm.internal.l.g(r6, r1)
            java.lang.String r6 = r5.getId()
            r1 = 0
            if (r6 != 0) goto L1e
            com.apple.android.music.collection.mediaapi.viewmodel.x r6 = new com.apple.android.music.collection.mediaapi.viewmodel.x
            r6.<init>(r0)
            C3.C0984b.i(r5, r6)
            com.apple.android.music.profiles.W$a r6 = new com.apple.android.music.profiles.W$a
            r6.<init>(r1)
            r5.setUiState(r6)
            return
        L1e:
            Nj.r0 r2 = r5.curatorPageRequestJob
            if (r2 == 0) goto L30
            boolean r2 = r2.isActive()
            r3 = 1
            if (r2 != r3) goto L30
            Nj.r0 r2 = r5.curatorPageRequestJob
            if (r2 == 0) goto L30
            r2.a(r1)
        L30:
            u3.a r2 = androidx.lifecycle.c0.a(r5)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            Nj.D r4 = r5.getGenericProfileErrorHandler()
            ei.e r3 = r3.plus(r4)
            com.apple.android.music.profiles.AppleCuratorViewModel$b r4 = new com.apple.android.music.profiles.AppleCuratorViewModel$b
            r4.<init>(r6, r5, r1)
            Nj.J0 r6 = Nj.C1699g.c(r2, r3, r1, r4, r0)
            r5.curatorPageRequestJob = r6
            return
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public java.lang.String getPlayActivityFeatureName() {
            r0 = this;
            java.lang.String r0 = "apple_curator"
            return r0
    }
}
