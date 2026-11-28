package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f38659e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.BaseViewModel f38660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p413u3.a f38661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.C3338z f38662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, p398t8.c> f38663d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.CollectionFragmentHelper$onAddToLibrarySuccessMLEvent$2", f = "CollectionFragmentHelper.kt", l = {70}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.Set f38664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.fragment.B f38665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent f38666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.util.Iterator f38667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f38668e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.B f38669f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent f38670g;

        public b(com.apple.android.music.collection.mediaapi.fragment.B r1, com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.B.b> r3) {
                r0 = this;
                r0.f38669f = r1
                r0.f38670g = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.fragment.B$b r2 = new com.apple.android.music.collection.mediaapi.fragment.B$b
                com.apple.android.music.collection.mediaapi.fragment.B r0 = r1.f38669f
                com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1 = r1.f38670g
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.B$b r0 = (com.apple.android.music.collection.mediaapi.fragment.B.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f38668e
                r2 = 1
                com.apple.android.music.collection.mediaapi.fragment.B r3 = r11.f38669f
                if (r1 == 0) goto L22
                if (r1 != r2) goto L1a
                java.util.Iterator r1 = r11.f38667d
                com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r4 = r11.f38666c
                com.apple.android.music.collection.mediaapi.fragment.B r5 = r11.f38665b
                java.util.Set r6 = r11.f38664a
                java.util.Set r6 = (java.util.Set) r6
                p020ai.r.b(r12)
                goto L95
            L1a:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L22:
                p020ai.r.b(r12)
                com.apple.android.music.common.BaseViewModel r12 = r3.f38660a
                com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1 = r11.f38670g
                java.lang.String r4 = r1.f3287a
                java.util.Set r12 = r12.getItemIndexesById(r4)
                if (r12 == 0) goto Lbb
                r4 = r12
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.Iterator r4 = r4.iterator()
                r5 = r4
                r4 = r1
                r1 = r5
                r6 = r12
                r5 = r3
            L3d:
                boolean r12 = r1.hasNext()
                if (r12 == 0) goto Lba
                java.lang.Object r12 = r1.next()
                java.lang.Number r12 = (java.lang.Number) r12
                int r12 = r12.intValue()
                com.apple.android.music.common.BaseViewModel r7 = r5.f38660a
                com.apple.android.music.mediaapi.models.MediaEntity r7 = r7.getItemAtPos(r12)
                if (r7 == 0) goto L3d
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r7.getLibraryAttributes()
                if (r8 != 0) goto L6d
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r8 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                java.lang.Long r9 = r7.getPersistentId()
                if (r9 == 0) goto L68
                long r9 = r9.longValue()
                goto L6a
            L68:
                long r9 = r4.f3288b
            L6a:
                r8.<init>(r9)
            L6d:
                r8.setInMyLibrary(r2)
                boolean r9 = r8.isDownloaded()
                if (r9 == 0) goto L78
                r9 = 3
                goto L79
            L78:
                r9 = r2
            L79:
                r8.setActionButtonState(r9)
                r7.setLibraryAttributes(r8)
                r8 = r6
                java.util.Set r8 = (java.util.Set) r8
                r11.f38664a = r8
                r11.f38665b = r5
                r11.f38666c = r4
                r11.f38667d = r1
                r11.f38668e = r2
                com.apple.android.music.common.BaseViewModel r8 = r5.f38660a
                java.lang.Object r12 = r8.onTrackAddedToLibrary(r7, r12, r11)
                if (r12 != r0) goto L95
                return r0
            L95:
                com.apple.android.music.common.BaseViewModel r12 = r5.f38660a
                com.apple.android.music.mediaapi.models.MediaEntity r12 = r12.getData()
                r7 = 0
                if (r12 == 0) goto La3
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r12.getLibraryAttributes()
                goto La4
            La3:
                r12 = r7
            La4:
                boolean r8 = r12 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
                if (r8 == 0) goto Lab
                r7 = r12
                com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r7 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r7
            Lab:
                if (r7 == 0) goto L3d
                int r12 = r7.getLibraryItemCount()
                int r8 = r12 + 1
                r7.setLibraryItemCount(r8)
                Nj.K.c(r12)
                goto L3d
            Lba:
                r12 = r6
            Lbb:
                java.util.Collection r12 = (java.util.Collection) r12
                if (r12 == 0) goto Lc5
                boolean r11 = r12.isEmpty()
                if (r11 == 0) goto Lcf
            Lc5:
                com.apple.android.music.common.BaseViewModel r11 = r3.f38660a
                r11.invalidateOptionsMenu()
                com.apple.android.music.common.BaseViewModel r11 = r3.f38660a
                r11.refreshData()
            Lcf:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.CollectionFragmentHelper$onRemoveFromLibrarySuccessMLEvent$1", f = "CollectionFragmentHelper.kt", l = {185}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.B f38672b;

        public c(com.apple.android.music.collection.mediaapi.fragment.B r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.B.c> r2) {
                r0 = this;
                r0.f38672b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.B$c r1 = new com.apple.android.music.collection.mediaapi.fragment.B$c
                com.apple.android.music.collection.mediaapi.fragment.B r0 = r0.f38672b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.B$c r0 = (com.apple.android.music.collection.mediaapi.fragment.B.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f38671a
                com.apple.android.music.collection.mediaapi.fragment.B r2 = r5.f38672b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r6)
                goto L28
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                r2.b()
                r5.f38671a = r3
                r3 = 3000(0xbb8, double:1.482E-320)
                java.lang.Object r5 = Nj.S.b(r3, r5)
                if (r5 != r0) goto L28
                return r0
            L28:
                com.apple.android.music.common.BaseViewModel r5 = r2.f38660a
                r6 = 0
                r5.reloadData(r6)
                com.apple.android.music.common.BaseViewModel r5 = r2.f38660a
                r5.invalidateOptionsMenu()
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public B(com.apple.android.music.collection.mediaapi.viewmodel.g r2, p413u3.a r3) {
            r1 = this;
            java.lang.String r0 = "vm"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            com.apple.android.music.common.BaseViewModel r2 = (com.apple.android.music.common.BaseViewModel) r2
            r1.f38660a = r2
            r1.f38661b = r3
            com.apple.android.music.collection.mediaapi.fragment.z r2 = new com.apple.android.music.collection.mediaapi.fragment.z
            r2.<init>(r1)
            r1.f38662c = r2
            java.util.HashMap r2 = new java.util.HashMap
            r3 = 10
            r2.<init>(r3)
            r1.f38663d = r2
            return
    }

    public static final p398t8.c a(com.apple.android.music.collection.mediaapi.fragment.B r2, java.lang.String r3, long r4) {
            java.util.HashMap<java.lang.String, t8.c> r0 = r2.f38663d
            boolean r1 = r0.containsKey(r3)
            if (r1 == 0) goto L12
            java.lang.Object r2 = r0.get(r3)
            kotlin.jvm.internal.l.d(r2)
            t8.c r2 = (p398t8.c) r2
            return r2
        L12:
            com.apple.android.music.collection.mediaapi.fragment.A r1 = new com.apple.android.music.collection.mediaapi.fragment.A
            r1.<init>(r2, r3, r4)
            r0.put(r3, r1)
            return r1
    }

    public final void b() {
            r2 = this;
            com.apple.android.music.common.BaseViewModel r2 = r2.f38660a
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getData()
            r0 = 0
            if (r2 == 0) goto Lf
            r1 = 1
            com.apple.android.music.model.CollectionItemView r2 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r2, r0, r1, r0)
            goto L10
        Lf:
            r2 = r0
        L10:
            boolean r1 = r2 instanceof com.apple.android.music.model.BaseContentItem
            if (r1 == 0) goto L17
            r0 = r2
            com.apple.android.music.model.BaseContentItem r0 = (com.apple.android.music.model.BaseContentItem) r0
        L17:
            boolean r2 = com.apple.android.music.download.controller.a.l()
            if (r2 == 0) goto L36
            boolean r2 = com.apple.android.music.download.controller.a.n(r0)
            if (r2 == 0) goto L36
            if (r0 == 0) goto L28
            r0.getTitle()
        L28:
            if (r0 == 0) goto L2d
            r0.getPersistentId()
        L2d:
            com.apple.android.music.download.controller.a.p()
            com.apple.android.music.download.controller.a.b(r0)
            com.apple.android.music.download.controller.a.r()
        L36:
            return
    }

    public final void c(com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent r8) {
            r7 = this;
            com.apple.android.music.common.BaseViewModel r7 = r7.f38660a
            java.lang.String r0 = r8.f3287a
            boolean r1 = r7.isCurrentCollection(r0)
            r2 = 0
            if (r1 != 0) goto L6b
            long r3 = r8.f3288b
            boolean r8 = r7.isCurrentCollection(r3)
            if (r8 == 0) goto L14
            goto L6b
        L14:
            java.util.Set r8 = r7.getItemIndexesById(r0)
            if (r8 == 0) goto L5c
            r0 = r8
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L21:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r0.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r7.getItemAtPos(r1)
            if (r3 == 0) goto L21
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r3.getLibraryAttributes()
            if (r4 != 0) goto L4f
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r4 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            java.lang.Long r5 = r3.getPersistentId()
            if (r5 == 0) goto L4a
            long r5 = r5.longValue()
            goto L4c
        L4a:
            r5 = 0
        L4c:
            r4.<init>(r5)
        L4f:
            r4.setInMyLibrary(r2)
            r4.setActionButtonState(r2)
            r3.setLibraryAttributes(r4)
            r7.updateItemWithDownloadStateInViewModel(r3, r1)
            goto L21
        L5c:
            java.util.Collection r8 = (java.util.Collection) r8
            if (r8 == 0) goto L6a
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L67
            goto L6a
        L67:
            r7.refreshData()
        L6a:
            return
        L6b:
            r7.reloadData(r2)
            return
    }

    public final void d(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r5) {
            r4 = this;
            com.apple.android.music.common.BaseViewModel r0 = r4.f38660a
            java.lang.String r1 = r5.f3287a
            boolean r1 = r0.isCurrentCollection(r1)
            if (r1 != 0) goto L30
            long r1 = r5.f3288b
            boolean r1 = r0.isCurrentCollection(r1)
            if (r1 == 0) goto L13
            goto L30
        L13:
            u3.a r0 = androidx.lifecycle.c0.a(r0)
            boolean r1 = Nj.H.g(r0)
            r2 = 1
            if (r1 != r2) goto L2f
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.fragment.B$a r2 = new com.apple.android.music.collection.mediaapi.fragment.B$a
            r2.<init>(r1)
            com.apple.android.music.collection.mediaapi.fragment.B$b r1 = new com.apple.android.music.collection.mediaapi.fragment.B$b
            r3 = 0
            r1.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r2, r3, r1, r4)
        L2f:
            return
        L30:
            r0.onCollectionAddedToMediaLibrary()
            return
    }

    public final void e(com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r6) {
            r5 = this;
            com.apple.android.music.common.BaseViewModel r5 = r5.f38660a
            java.lang.String r0 = r6.f3287a
            boolean r1 = r5.isCurrentCollection(r0)
            if (r1 != 0) goto L5c
            long r1 = r6.f3288b
            boolean r6 = r5.isCurrentCollection(r1)
            if (r6 == 0) goto L13
            goto L5c
        L13:
            java.util.Set r6 = r5.getItemIndexesById(r0)
            if (r6 == 0) goto L4d
            r0 = r6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L20:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4d
            java.lang.Object r1 = r0.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r5.getItemAtPos(r1)
            if (r2 == 0) goto L20
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
            r4 = 1
            if (r3 == 0) goto L40
            r3.setInMyLibrary(r4)
        L40:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
            if (r3 == 0) goto L49
            r3.setActionButtonState(r4)
        L49:
            r5.updateItemWithDownloadStateInViewModel(r2, r1)
            goto L20
        L4d:
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto L5b
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L58
            goto L5b
        L58:
            r5.refreshData()
        L5b:
            return
        L5c:
            r6 = 0
            r5.reloadData(r6)
            return
    }

    public final void f(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r10) {
            r9 = this;
            com.apple.android.music.common.BaseViewModel r0 = r9.f38660a
            java.lang.String r1 = r10.f3287a
            boolean r2 = r0.isCurrentCollection(r1)
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 != 0) goto L116
            long r6 = r10.f3288b
            boolean r2 = r0.isCurrentCollection(r6)
            if (r2 == 0) goto L17
            goto L116
        L17:
            boolean r9 = r0.isUserCreatedPlaylist()
            if (r9 == 0) goto L30
            java.util.Set r9 = r0.getItemIndexesById(r1)
            if (r9 == 0) goto L2c
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            di.c r1 = p086di.c.f56890a
            java.util.List r9 = p042bi.v.E0(r9, r1)
            goto L2d
        L2c:
            r9 = r3
        L2d:
            java.util.Collection r9 = (java.util.Collection) r9
            goto L36
        L30:
            java.util.Set r9 = r0.getItemIndexesById(r1)
            java.util.Collection r9 = (java.util.Collection) r9
        L36:
            if (r9 == 0) goto L151
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L3e:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L151
            java.lang.Object r1 = r9.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.getItemAtPos(r1)
            if (r2 == 0) goto L3e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r2.getLibraryAttributes()
            if (r6 == 0) goto L5d
            r6.setInMyLibrary(r4)
        L5d:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r2.getLibraryAttributes()
            if (r6 == 0) goto L66
            r6.setDownloaded(r4)
        L66:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r2.getLibraryAttributes()
            if (r6 == 0) goto L6f
            r6.setActionButtonState(r4)
        L6f:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r2.getLibraryAttributes()
            if (r6 == 0) goto L7a
            r7 = 0
            r6.setPersistentId(r7)
        L7a:
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r0.getData()
            if (r6 == 0) goto L85
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r6.getLibraryAttributes()
            goto L86
        L85:
            r6 = r3
        L86:
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r7 == 0) goto L8d
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r6 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r6
            goto L8e
        L8d:
            r6 = r3
        L8e:
            if (r6 == 0) goto Lb1
            r6.setInMyLibrary(r4)
            int r7 = r6.getLibraryItemCount()
            int r7 = r7 + (-1)
            r6.setLibraryItemCount(r7)
            int r7 = r6.getDownloadedItemCount()
            int r7 = r7 + (-1)
            r6.setDownloadedItemCount(r7)
            int r7 = r6.getLibraryItemCount()
            if (r7 > 0) goto Lb1
            r6.setInMyLibrary(r4)
            r6.setActionButtonState(r4)
        Lb1:
            int r7 = r0.getLaunchMode()
            if (r7 != r5) goto Le3
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r0.getData()
            boolean r7 = r7 instanceof com.apple.android.music.mediaapi.models.Album
            if (r7 == 0) goto Le3
            if (r6 == 0) goto Lca
            int r1 = r6.getLibraryItemCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto Lcb
        Lca:
            r1 = r3
        Lcb:
            if (r1 != 0) goto Lce
            goto Ldf
        Lce:
            int r1 = r1.intValue()
            if (r1 != 0) goto Ldf
            com.apple.android.music.collection.mediaapi.viewmodel.i r1 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r2 = com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB
            r1.<init>(r2)
            r0.postError(r1)
            goto Lff
        Ldf:
            r0.reloadData(r4)
            goto Lff
        Le3:
            int r6 = r0.getLaunchMode()
            if (r6 != r5) goto Lfc
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r0.getData()
            boolean r6 = r6 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r6 == 0) goto Lfc
            int r6 = r10.f45413d
            if (r6 < 0) goto Lf7
            r6 = r5
            goto Lf8
        Lf7:
            r6 = r4
        Lf8:
            r0.removeItemFromEntities(r2, r1, r6)
            goto Lff
        Lfc:
            r0.updateItemInViewModelWhenRemovedFromLibrary(r2, r1)
        Lff:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.getData()
            if (r1 == 0) goto L3e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            if (r1 == 0) goto L3e
            boolean r1 = r1.getInMyLibrary()
            if (r1 != r5) goto L3e
            r0.invalidateOptionsMenu()
            goto L3e
        L116:
            int r10 = r0.getLaunchMode()
            if (r10 != r5) goto L12a
            r9.b()
            com.apple.android.music.collection.mediaapi.viewmodel.i r9 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r10 = com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB
            r9.<init>(r10)
            r0.postError(r9)
            return
        L12a:
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r0.getData()
            boolean r10 = r10 instanceof com.apple.android.music.mediaapi.models.Album
            if (r10 == 0) goto L139
            r9.b()
            r0.reloadData(r4)
            return
        L139:
            r0.setForceCacheReload(r5)
            u3.a r10 = r9.f38661b
            boolean r0 = Nj.H.g(r10)
            if (r0 == 0) goto L151
            Xj.c r0 = Nj.Y.f13596a
            Oj.e r0 = Uj.q.f22955a
            com.apple.android.music.collection.mediaapi.fragment.B$c r1 = new com.apple.android.music.collection.mediaapi.fragment.B$c
            r1.<init>(r9, r3)
            r9 = 2
            Nj.C1699g.c(r10, r0, r3, r1, r9)
        L151:
            return
    }

    public final void g(com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent r10) {
            r9 = this;
            com.apple.android.music.common.BaseViewModel r9 = r9.f38660a
            java.lang.String r0 = r10.f3287a
            boolean r1 = r9.isCurrentCollection(r0)
            r2 = 0
            r3 = 3
            r4 = 1
            if (r1 != 0) goto L76
            long r5 = r10.f3288b
            boolean r10 = r9.isCurrentCollection(r5)
            if (r10 == 0) goto L16
            goto L76
        L16:
            java.util.Set r10 = r9.getItemIndexesById(r0)
            if (r10 == 0) goto L67
            r0 = r10
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L23:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L67
            java.lang.Object r1 = r0.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r9.getItemAtPos(r1)
            if (r5 == 0) goto L23
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r5.getLibraryAttributes()
            if (r6 != 0) goto L51
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r6 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            java.lang.Long r7 = r5.getPersistentId()
            if (r7 == 0) goto L4c
            long r7 = r7.longValue()
            goto L4e
        L4c:
            r7 = 0
        L4e:
            r6.<init>(r7)
        L51:
            r6.setDownloaded(r4)
            boolean r7 = r6.getInMyLibrary()
            if (r7 == 0) goto L5c
            r7 = r3
            goto L5d
        L5c:
            r7 = r2
        L5d:
            r6.setActionButtonState(r7)
            r5.setLibraryAttributes(r6)
            r9.updateItemWithDownloadStateInViewModel(r5, r1)
            goto L23
        L67:
            java.util.Collection r10 = (java.util.Collection) r10
            if (r10 == 0) goto L75
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L72
            goto L75
        L72:
            r9.refreshData()
        L75:
            return
        L76:
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r9.getData()
            if (r10 == 0) goto L85
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r10.getLibraryAttributes()
            if (r10 == 0) goto L85
            r10.setDownloaded(r4)
        L85:
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r9.getData()
            if (r10 == 0) goto L94
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r10.getLibraryAttributes()
            if (r10 == 0) goto L94
            r10.setActionButtonState(r3)
        L94:
            r9.reloadData(r2)
            return
    }

    public final void h(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r11) {
            r10 = this;
            com.apple.android.music.common.BaseViewModel r0 = r10.f38660a
            java.lang.String r1 = r11.f3287a
            boolean r2 = r0.isCurrentCollection(r1)
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 != 0) goto Lc2
            long r6 = r11.f3288b
            boolean r11 = r0.isCurrentCollection(r6)
            if (r11 == 0) goto L17
            goto Lc2
        L17:
            java.util.Set r11 = r0.getItemIndexesById(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.getData()
            if (r1 == 0) goto L2f
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            if (r1 == 0) goto L2f
            boolean r1 = r1.isDownloaded()
            if (r1 != r5) goto L2f
            r1 = r5
            goto L30
        L2f:
            r1 = r3
        L30:
            if (r11 == 0) goto Lae
            r2 = r11
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L39:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto Lae
            java.lang.Object r6 = r2.next()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r0.getItemAtPos(r6)
            if (r7 == 0) goto L39
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r7.getLibraryAttributes()
            if (r8 == 0) goto L58
            r8.setDownloaded(r3)
        L58:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r7.getLibraryAttributes()
            if (r8 == 0) goto L61
            r8.setActionButtonState(r5)
        L61:
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r0.getData()
            if (r8 == 0) goto L70
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r8.getLibraryAttributes()
            if (r8 == 0) goto L70
            r8.setDownloaded(r3)
        L70:
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r0.getData()
            if (r8 == 0) goto L7f
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r8.getLibraryAttributes()
            if (r8 == 0) goto L7f
            r8.setActionButtonState(r5)
        L7f:
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r0.getData()
            if (r8 == 0) goto L8a
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r8.getLibraryAttributes()
            goto L8b
        L8a:
            r8 = r4
        L8b:
            boolean r9 = r8 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r9 == 0) goto L92
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r8 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r8
            goto L93
        L92:
            r8 = r4
        L93:
            if (r8 == 0) goto L9e
            int r9 = r8.getDownloadedItemCount()
            int r9 = r9 + (-1)
            r8.setDownloadedItemCount(r9)
        L9e:
            boolean r8 = r0.isShowOfflineContentOnly()
            if (r8 == 0) goto Laa
            com.apple.android.music.common.BaseViewModel r8 = r10.f38660a
            r8.removeItemFromEntities(r7, r6, r3)
            goto L39
        Laa:
            r0.updateItemWithDownloadStateInViewModel(r7, r6)
            goto L39
        Lae:
            java.util.Collection r11 = (java.util.Collection) r11
            if (r11 == 0) goto Lc1
            boolean r10 = r11.isEmpty()
            if (r10 == 0) goto Lb9
            goto Lc1
        Lb9:
            if (r1 == 0) goto Lbe
            r0.invalidateOptionsMenu()
        Lbe:
            r0.refreshData()
        Lc1:
            return
        Lc2:
            int r10 = r0.getLaunchMode()
            if (r10 != r5) goto Ld9
            boolean r10 = r0.isShowOfflineContentOnly()
            if (r10 == 0) goto Ld9
            com.apple.android.music.collection.mediaapi.viewmodel.i r10 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r11 = com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB
            r10.<init>(r11)
            r0.postError(r10)
            return
        Ld9:
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r0.getData()
            if (r10 == 0) goto Le8
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r10.getLibraryAttributes()
            if (r10 == 0) goto Le8
            r10.setDownloaded(r3)
        Le8:
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r0.getData()
            if (r10 == 0) goto Lf7
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r10.getLibraryAttributes()
            if (r10 == 0) goto Lf7
            r10.setActionButtonState(r5)
        Lf7:
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r0.getData()
            if (r10 == 0) goto L102
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r10.getLibraryAttributes()
            goto L103
        L102:
            r10 = r4
        L103:
            boolean r11 = r10 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r11 == 0) goto L10a
            r4 = r10
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
        L10a:
            if (r4 == 0) goto L10f
            r4.setDownloadedItemCount(r3)
        L10f:
            r0.reloadData(r3)
            r0.invalidateOptionsMenu()
            return
    }

    public final void i(com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent r3) {
            r2 = this;
            com.apple.android.music.common.BaseViewModel r2 = r2.f38660a
            java.lang.String r0 = r3.f3287a
            boolean r0 = r2.isCurrentCollection(r0)
            if (r0 != 0) goto L14
            long r0 = r3.f3288b
            boolean r3 = r2.isCurrentCollection(r0)
            if (r3 == 0) goto L13
            goto L14
        L13:
            return
        L14:
            r3 = 1
            r2.setForceCacheReload(r3)
            r3 = 0
            r2.reloadData(r3)
            return
    }
}
