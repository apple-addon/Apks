package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/profiles/RecordLabelViewModel;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;", "requestProfileType", "", "getPageResponse", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/profiles/d0;", "createProfileHeaderData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;", "", "Lcom/apple/android/music/profiles/o0;", "extractShelves", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "LNj/r0;", "job", "LNj/r0;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecordLabelViewModel extends com.apple.android.music.profiles.GenericProfileViewModel {
    public static final int $stable = 8;
    private Nj.InterfaceC1721r0 job;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.RecordLabelViewModel$getPageResponse$1", f = "RecordLabelViewModel.kt", l = {78}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f47668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.RecordLabelViewModel f47669c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.GenericProfileViewModel.a f47670d;

        /* JADX INFO: renamed from: com.apple.android.music.profiles.RecordLabelViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0556a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles.RecordLabelViewModel f47671a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.profiles.GenericProfileViewModel.a f47672b;

            public C0556a(com.apple.android.music.profiles.RecordLabelViewModel r1, com.apple.android.music.profiles.GenericProfileViewModel.a r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f47671a = r1
                    r0.f47672b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
                    if (r2 == 0) goto L12
                    boolean r3 = r2.isCommandCompleted()
                    r0 = 1
                    if (r3 != r0) goto L12
                    com.apple.android.music.profiles.RecordLabelViewModel r3 = r1.f47671a
                    com.apple.android.music.profiles.GenericProfileViewModel$a r1 = r1.f47672b
                    r3.handleProfileRequestResponse(r2, r1)
                L12:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public a(java.lang.String r1, com.apple.android.music.profiles.RecordLabelViewModel r2, com.apple.android.music.profiles.GenericProfileViewModel.a r3, kotlin.coroutines.Continuation<? super com.apple.android.music.profiles.RecordLabelViewModel.a> r4) {
                r0 = this;
                r0.f47668b = r1
                r0.f47669c = r2
                r0.f47670d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.profiles.RecordLabelViewModel$a r3 = new com.apple.android.music.profiles.RecordLabelViewModel$a
                com.apple.android.music.profiles.RecordLabelViewModel r0 = r2.f47669c
                com.apple.android.music.profiles.GenericProfileViewModel$a r1 = r2.f47670d
                java.lang.String r2 = r2.f47668b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.profiles.RecordLabelViewModel$a r0 = (com.apple.android.music.profiles.RecordLabelViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f47667a
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Le
                p020ai.r.b(r8)
                goto Lae
            Le:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L16:
                p020ai.r.b(r8)
                com.apple.android.music.mediaapi.models.RecordLabel r8 = new com.apple.android.music.mediaapi.models.RecordLabel
                r8.<init>()
                java.lang.String r1 = r7.f47668b
                r8.setId(r1)
                kotlin.Pair r1 = new kotlin.Pair
                java.lang.String r3 = "views"
                java.lang.String r4 = "top-releases,latest-releases"
                r1.<init>(r3, r4)
                kotlin.Pair r3 = new kotlin.Pair
                java.lang.String r4 = "limit[top-releases]"
                java.lang.String r5 = "15"
                r3.<init>(r4, r5)
                kotlin.Pair r4 = new kotlin.Pair
                java.lang.String r6 = "limit[latest-releases]"
                r4.<init>(r6, r5)
                kotlin.Pair[] r1 = new kotlin.Pair[]{r1, r3, r4}
                java.util.Map r1 = p042bi.H.s(r1)
                com.apple.android.music.mediaapi.models.Type r3 = com.apple.android.music.mediaapi.models.Type.RECORD_LABEL
                java.lang.String r3 = r3.getType()
                r8.setType(r3)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r3 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
                r3.<init>()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = r3.forEntity(r8)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = r8.withUrlQueryParams(r1)
                java.lang.Integer r1 = new java.lang.Integer
                r1.<init>(r2)
                java.lang.Integer r3 = new java.lang.Integer
                r4 = 2
                r3.<init>(r4)
                java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r3}
                java.util.Set r1 = p042bi.n.q0(r1)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = r8.withSources(r1)
                java.lang.Integer r1 = new java.lang.Integer
                r1.<init>(r2)
                java.lang.Integer r3 = new java.lang.Integer
                r3.<init>(r4)
                java.lang.Integer r4 = new java.lang.Integer
                r5 = 8
                r4.<init>(r5)
                java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r3, r4}
                java.util.Set r1 = p042bi.n.q0(r1)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = r8.withMergeStrategy(r1)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r8.build()
                Qj.g r8 = r1.queryEntityWithFlow(r8)
                com.apple.android.music.profiles.RecordLabelViewModel$a$a r1 = new com.apple.android.music.profiles.RecordLabelViewModel$a$a
                com.apple.android.music.profiles.RecordLabelViewModel r3 = r7.f47669c
                com.apple.android.music.profiles.GenericProfileViewModel$a r4 = r7.f47670d
                r1.<init>(r3, r4)
                r7.f47667a = r2
                java.lang.Object r7 = r8.collect(r1, r7)
                if (r7 != r0) goto Lae
                return r0
            Lae:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public RecordLabelViewModel(com.apple.android.music.viewmodel.a r2, com.apple.android.music.viewmodel.a r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.viewmodel.c r5) {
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

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public com.apple.android.music.profiles.d0 createProfileHeaderData(com.apple.android.music.mediaapi.models.MediaEntity r14) {
            r13 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r14, r0)
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.BANNER_UBER
            r1 = 0
            r2 = 2
            r3 = 0
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtwork$default(r14, r0, r1, r2, r3)
            if (r0 == 0) goto L16
            java.lang.String r2 = r0.getUrl()
            r8 = r2
            goto L17
        L16:
            r8 = r3
        L17:
            r2 = 1
            if (r8 == 0) goto L20
            int r4 = r8.length()
            if (r4 != 0) goto L21
        L20:
            r1 = r2
        L21:
            r10 = r1 ^ 1
            com.apple.android.music.profiles.d0 r4 = new com.apple.android.music.profiles.d0
            java.lang.String r5 = r14.getId()
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r14.getAttributes()
            if (r1 == 0) goto L35
            java.lang.String r1 = r1.getName()
            r6 = r1
            goto L36
        L35:
            r6 = r3
        L36:
            com.apple.android.music.mediaapi.models.internals.Attributes r14 = r14.getAttributes()
            if (r14 == 0) goto L48
            com.apple.android.music.mediaapi.models.internals.Description r14 = r14.getDescription()
            if (r14 == 0) goto L48
            java.lang.String r14 = r14.getStandard()
            r7 = r14
            goto L49
        L48:
            r7 = r3
        L49:
            if (r0 == 0) goto L4f
            java.lang.String r3 = r0.getBgColor()
        L4f:
            r9 = r3
            boolean r12 = r13.isHeroImageDark(r0)
            r11 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r4
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public java.util.List<com.apple.android.music.profiles.o0> extractShelves(com.apple.android.music.mediaapi.models.MediaEntity r14) {
            r13 = this;
            java.lang.String r13 = "entity"
            kotlin.jvm.internal.l.g(r14, r13)
            com.apple.android.music.mediaapi.models.internals.Meta r13 = r14.getMeta()
            if (r13 == 0) goto L1c
            com.apple.android.music.mediaapi.models.internals.Views r13 = r13.getViews()
            if (r13 == 0) goto L1c
            java.lang.String[] r13 = r13.getOrder()
            if (r13 == 0) goto L1c
            java.util.List r13 = p042bi.n.m0(r13)
            goto L31
        L1c:
            java.util.Map r13 = r14.getViews()
            if (r13 == 0) goto L2f
            java.util.Set r13 = r13.keySet()
            if (r13 == 0) goto L2f
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.List r13 = p042bi.v.M0(r13)
            goto L31
        L2f:
            bi.x r13 = p042bi.x.f36258a
        L31:
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r13 = r13.iterator()
        L3c:
            boolean r1 = r13.hasNext()
            if (r1 == 0) goto Lb5
            java.lang.Object r1 = r13.next()
            r3 = r1
            java.lang.String r3 = (java.lang.String) r3
            java.util.Map r1 = r14.getViews()
            r2 = 0
            if (r1 == 0) goto L57
            java.lang.Object r1 = r1.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            goto L58
        L57:
            r1 = r2
        L58:
            if (r1 == 0) goto L66
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r1.getEntities()
            if (r4 == 0) goto L66
            java.util.List r4 = p042bi.n.m0(r4)
            r5 = r4
            goto L67
        L66:
            r5 = r2
        L67:
            r4 = r5
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto Laf
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L73
            goto Laf
        L73:
            java.lang.String r4 = r1.getTitle()
            java.lang.String r6 = "latest-releases"
            boolean r7 = kotlin.jvm.internal.l.c(r3, r6)
            if (r7 == 0) goto L82
            W8.c r7 = W8.c.f24804a
            goto L84
        L82:
            W8.c r7 = W8.c.f24807b
        L84:
            boolean r6 = kotlin.jvm.internal.l.c(r3, r6)
            if (r6 == 0) goto L8c
            r6 = 3
            goto L8d
        L8c:
            r6 = 2
        L8d:
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r1.getAttributes()
            if (r8 == 0) goto L97
            java.lang.String r2 = r8.getDisplayStyle()
        L97:
            java.lang.String r8 = "expanded"
            boolean r10 = kotlin.jvm.internal.l.c(r2, r8)
            java.lang.String r8 = r1.getNext()
            java.lang.Integer r9 = com.apple.android.music.utils.C4170q0.a(r1)
            com.apple.android.music.profiles.o0 r2 = new com.apple.android.music.profiles.o0
            r11 = 13984(0x36a0, float:1.9596E-41)
            r12 = r7
            r7 = r6
            r6 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
        Laf:
            if (r2 == 0) goto L3c
            r0.add(r2)
            goto L3c
        Lb5:
            return r0
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getPageResponse(com.apple.android.music.profiles.GenericProfileViewModel.a r6) {
            r5 = this;
            java.lang.String r0 = "requestProfileType"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = r5.getId()
            if (r0 != 0) goto Lc
            return
        Lc:
            Nj.r0 r1 = r5.job
            r2 = 0
            if (r1 == 0) goto L1f
            boolean r1 = r1.isActive()
            r3 = 1
            if (r1 != r3) goto L1f
            Nj.r0 r1 = r5.job
            if (r1 == 0) goto L1f
            r1.a(r2)
        L1f:
            u3.a r1 = androidx.lifecycle.c0.a(r5)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            Nj.D r4 = r5.getGenericProfileErrorHandler()
            ei.e r3 = r3.plus(r4)
            com.apple.android.music.profiles.RecordLabelViewModel$a r4 = new com.apple.android.music.profiles.RecordLabelViewModel$a
            r4.<init>(r0, r5, r6, r2)
            r6 = 2
            Nj.J0 r6 = Nj.C1699g.c(r1, r3, r2, r4, r6)
            r5.job = r6
            return
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public java.lang.String getPlayActivityFeatureName() {
            r0 = this;
            java.lang.String r0 = "label_page"
            return r0
    }
}
