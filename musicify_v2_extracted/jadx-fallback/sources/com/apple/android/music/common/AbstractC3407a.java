package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3407a extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f40723k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.model.BaseContentItem f40724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.databinding.ViewDataBinding f40725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.AbstractC3407a.c f40727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p338q8.InterfaceC6171w0 f40728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f40729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.ref.WeakReference<p398t8.e> f40730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ah.a f40731h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Nj.J0 f40732j;

    /* JADX INFO: renamed from: com.apple.android.music.common.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0493a implements p308oi.l<P9.d, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.AbstractC3407a f40733a;

        public C0493a(com.apple.android.music.common.AbstractC3407a r1) {
                r0 = this;
                r0.<init>()
                r0.f40733a = r1
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(P9.d r4) {
                r3 = this;
                r0 = 1
                P9.d r4 = (P9.d) r4
                java.lang.Object r4 = r4.f15331b
                boolean r1 = r4 instanceof com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent
                com.apple.android.music.common.a r3 = r3.f40733a
                r2 = 0
                if (r1 == 0) goto L3a
                com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r4 = (com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent) r4
                int r1 = com.apple.android.music.common.AbstractC3407a.f40723k
                boolean r4 = r3.g(r4)
                if (r4 == 0) goto L11d
                com.apple.android.music.model.BaseContentItem r4 = r3.f40724a
                r4.setLoading(r2)
                com.apple.android.music.model.BaseContentItem r4 = r3.f40724a
                r4.setInLibrary(r0)
                com.apple.android.music.model.BaseContentItem r4 = r3.f40724a
                zh.m r4 = F9.o.x(r4)
                zh.l r1 = p502yh.a.a()
                Mh.m r4 = r4.i(r1)
                J4.k0 r1 = new J4.k0
                r1.<init>(r3, r0)
                Fh.a$j r3 = Fh.a.f4432e
                r4.j(r1, r3)
                goto L11d
            L3a:
                boolean r1 = r4 instanceof com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent
                if (r1 == 0) goto L52
                com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent r4 = (com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent) r4
                int r0 = com.apple.android.music.common.AbstractC3407a.f40723k
                boolean r4 = r3.g(r4)
                if (r4 == 0) goto L11d
                com.apple.android.music.model.BaseContentItem r4 = r3.f40724a
                r4.setLoading(r2)
                r3.setState(r2)
                goto L11d
            L52:
                boolean r1 = r4 instanceof com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent
                if (r1 == 0) goto L7a
                com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r4 = (com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent) r4
                int r1 = com.apple.android.music.common.AbstractC3407a.f40723k
                boolean r1 = r3.g(r4)
                if (r1 != 0) goto L66
                boolean r4 = r3.f(r4)
                if (r4 == 0) goto L11d
            L66:
                com.apple.android.music.model.BaseContentItem r4 = r3.f40724a
                r4.setDownloaded(r2)
                com.apple.android.music.model.BaseContentItem r4 = r3.f40724a
                r4.setDownloading(r2)
                com.apple.android.music.model.BaseContentItem r4 = r3.f40724a
                r4.setLoading(r2)
                r3.setState(r0)
                goto L11d
            L7a:
                boolean r1 = r4 instanceof com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent
                if (r1 == 0) goto L98
                com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r4 = (com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent) r4
                int r1 = com.apple.android.music.common.AbstractC3407a.f40723k
                boolean r1 = r3.g(r4)
                if (r1 != 0) goto L8e
                boolean r4 = r3.f(r4)
                if (r4 == 0) goto L11d
            L8e:
                com.apple.android.music.model.BaseContentItem r4 = r3.f40724a
                r4.setLoading(r2)
                r3.setState(r0)
                goto L11d
            L98:
                boolean r0 = r4 instanceof com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent
                if (r0 == 0) goto Lc1
                com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r4 = (com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent) r4
                int r0 = com.apple.android.music.common.AbstractC3407a.f40723k
                boolean r0 = r3.g(r4)
                if (r0 != 0) goto Lac
                boolean r4 = r3.f(r4)
                if (r4 == 0) goto L11d
            Lac:
                com.apple.android.music.model.BaseContentItem r4 = r3.f40724a
                r4.setInLibrary(r2)
                com.apple.android.music.model.BaseContentItem r4 = r3.f40724a
                r4.setLoading(r2)
                com.apple.android.music.model.BaseContentItem r4 = r3.f40724a
                r0 = 0
                r4.setPersistentId(r0)
                r3.setState(r2)
                goto L11d
            Lc1:
                boolean r0 = r4 instanceof com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent
                r1 = 6
                if (r0 == 0) goto Lda
                com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction$RemoveFromLibraryStartMLEvent r4 = (com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent) r4
                int r0 = com.apple.android.music.common.AbstractC3407a.f40723k
                boolean r0 = r3.g(r4)
                if (r0 != 0) goto Ld6
                boolean r4 = r3.f(r4)
                if (r4 == 0) goto L11d
            Ld6:
                r3.setState(r1)
                goto L11d
            Lda:
                boolean r0 = r4 instanceof com.apple.android.music.medialibrary.actions.AddToLibraryMLAction.AddToLibraryStartMLEvent
                if (r0 == 0) goto Lec
                com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$AddToLibraryStartMLEvent r4 = (com.apple.android.music.medialibrary.actions.AddToLibraryMLAction.AddToLibraryStartMLEvent) r4
                int r0 = com.apple.android.music.common.AbstractC3407a.f40723k
                boolean r4 = r3.g(r4)
                if (r4 == 0) goto L11d
                r3.setState(r1)
                goto L11d
            Lec:
                boolean r0 = r4 instanceof com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.a
                if (r0 == 0) goto L105
                com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$a r4 = (com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.a) r4
                int r0 = com.apple.android.music.common.AbstractC3407a.f40723k
                boolean r0 = r3.g(r4)
                if (r0 != 0) goto L100
                boolean r4 = r3.f(r4)
                if (r4 == 0) goto L11d
            L100:
                r4 = 4
                r3.setState(r4)
                goto L11d
            L105:
                boolean r0 = r4 instanceof com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent
                if (r0 == 0) goto L11d
                com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent r4 = (com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) r4
                int r0 = com.apple.android.music.common.AbstractC3407a.f40723k
                boolean r0 = r3.g(r4)
                if (r0 != 0) goto L119
                boolean r4 = r3.f(r4)
                if (r4 == 0) goto L11d
            L119:
                r4 = 3
                r3.setState(r4)
            L11d:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements p522zh.k<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.AbstractC3407a f40734a;

        public b(com.apple.android.music.common.AbstractC3407a r1) {
                r0 = this;
                r0.<init>()
                r0.f40734a = r1
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r1) {
                r0 = this;
                com.apple.android.music.common.a r0 = r0.f40734a
                Ah.a r0 = r0.f40731h
                r0.c(r1)
                return
        }

        @Override // p522zh.k
        public final void b() {
                r0 = this;
                int r0 = com.apple.android.music.common.AbstractC3407a.f40723k
                return
        }

        @Override // p522zh.k
        public final void c(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r2) {
                r1 = this;
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r2
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
                if (r2 != r0) goto Lc
                r2 = 1
                com.apple.android.music.common.a r1 = r1.f40734a
                r1.setEnableButton(r2)
            Lc:
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                int r0 = com.apple.android.music.common.AbstractC3407a.f40723k
                r1.toString()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.AbstractC3407a f40735a;

        public c(com.apple.android.music.common.AbstractC3407a r1) {
                r0 = this;
                r0.<init>()
                r0.f40735a = r1
                return
        }

        @Override // p398t8.c
        public final java.lang.String getIdForDownloadProgress() {
                r2 = this;
                com.apple.android.music.common.a r2 = r2.f40735a
                com.apple.android.music.model.BaseContentItem r2 = r2.f40724a
                long r0 = r2.getPersistentId()
                java.lang.Long r2 = java.lang.Long.valueOf(r0)
                java.lang.String r2 = r2.toString()
                return r2
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float r3) {
                r2 = this;
                com.apple.android.music.common.a r2 = r2.f40735a
                com.apple.android.music.model.BaseContentItem r0 = r2.f40724a
                if (r0 == 0) goto L19
                r0.setProgress(r3)
                androidx.databinding.ViewDataBinding r0 = r2.f40725b
                java.lang.Float r3 = java.lang.Float.valueOf(r3)
                r1 = 343(0x157, float:4.8E-43)
                r0.j0(r1, r3)
                androidx.databinding.ViewDataBinding r2 = r2.f40725b
                r2.n()
            L19:
                return
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b r6, p398t8.d r7) {
                r5 = this;
                t8.d r0 = p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE
                if (r7 != r0) goto L6
                goto Lc1
            L6:
                com.apple.android.music.common.a r5 = r5.f40735a
                r0 = 0
                if (r6 == 0) goto L87
                int r1 = com.apple.android.music.common.AbstractC3407a.f40723k
                r6.getId()
                com.apple.android.music.model.BaseContentItem r1 = r5.f40724a
                r1.getPersistentId()
                java.util.Objects.toString(r7)
                com.apple.android.music.model.BaseContentItem r1 = r5.f40724a
                long r1 = r1.getPersistentId()
                long r3 = r6.f76163c
                int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r6 != 0) goto Lc1
                t8.d r6 = p398t8.d.CANCEL
                if (r7 != r6) goto L3d
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r6.setLoading(r0)
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r6.setDownloading(r0)
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r5.h(r6)
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r5.b(r6)
                return
            L3d:
                r1 = 1
                if (r7 != r6) goto L44
                r5.setState(r1)
                return
            L44:
                t8.d r6 = p398t8.d.COMPLETE
                if (r7 != r6) goto L5d
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r6.setLoading(r0)
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r6.setDownloaded(r1)
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r6.setDownloading(r0)
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r5.b(r6)
                return
            L5d:
                t8.d r6 = p398t8.d.START
                if (r7 == r6) goto L82
                t8.d r6 = p398t8.d.IDLE
                if (r7 != r6) goto L66
                goto L82
            L66:
                t8.d r6 = p398t8.d.REQUEST_RECEIVED
                if (r7 != r6) goto L6e
                r5.d()
                return
            L6e:
                t8.d r6 = p398t8.d.ERROR
                if (r7 != r6) goto Lc1
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r6.setLoading(r0)
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r6.setDownloading(r0)
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r5.b(r6)
                return
            L82:
                r6 = 2
                r5.setState(r6)
                return
            L87:
                com.apple.android.music.model.BaseContentItem r1 = r5.f40724a
                if (r1 == 0) goto Lac
                if (r6 != 0) goto Lac
                t8.d r6 = p398t8.d.SERVICE_CANCEL_ALL
                if (r7 == r6) goto L99
                t8.d r6 = p398t8.d.SERVICE_COMPLETE_ALL
                if (r7 == r6) goto L99
                t8.d r6 = p398t8.d.SERVICE_OUT_OF_STORAGE
                if (r7 != r6) goto Lac
            L99:
                r1.setLoading(r0)
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r6.setDownloading(r0)
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r5.h(r6)
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r5.b(r6)
                return
            Lac:
                if (r1 == 0) goto Lc1
                t8.d r6 = p398t8.d.SERVICE_PAUSED
                if (r7 != r6) goto Lc1
                int r6 = com.apple.android.music.common.AbstractC3407a.f40723k
                r1.getTitle()
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r6.getPersistentId()
                com.apple.android.music.model.BaseContentItem r6 = r5.f40724a
                r5.b(r6)
            Lc1:
                return
        }

        @Override // p398t8.c
        public final boolean shouldReceiveDownloadProgress() {
                r4 = this;
                com.apple.android.music.common.a r4 = r4.f40735a
                com.apple.android.music.model.BaseContentItem r4 = r4.f40724a
                if (r4 == 0) goto L12
                long r0 = r4.getPersistentId()
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 <= 0) goto L12
                r4 = 1
                return r4
            L12:
                r4 = 0
                return r4
        }
    }

    public AbstractC3407a(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public AbstractC3407a(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public AbstractC3407a(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r2 = 100
            r0.f40726c = r2
            r2 = 1
            r0.f40729f = r2
            boolean r3 = r1 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r3 == 0) goto L19
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            t8.e r1 = r1.f41165q0
            r3.<init>(r1)
            r0.f40730g = r3
        L19:
            r0.setFocusable(r2)
            return
    }

    public static void a(com.apple.android.music.common.AbstractC3407a r0, com.apple.android.music.model.CollectionItemView r1, p338q8.InterfaceC6171w0 r2, com.apple.android.music.common.R0 r3, boolean r4, boolean r5, boolean r6, int r7, boolean r8, boolean r9, boolean r10) {
            r0.setBindingComponent(r2)
            r0.setCollectionItemView(r1)
            r0.setController(r3)
            r0.setIsEditMode(r4)
            r0.setAddMusicToPlaylistMode(r5)
            r0.setIsItemSelected(r6)
            r0.setPosition(r7)
            r0.setIsShowOffYourPlaylistMode(r8)
            r0.setSwipingActionSupported(r9)
            r0.setAvailable(r10)
            return
    }

    private p522zh.k<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> getLibraryStateObserver() {
            r1 = this;
            com.apple.android.music.common.a$b r0 = new com.apple.android.music.common.a$b
            r0.<init>(r1)
            return r0
    }

    private void setActionEnabled(int r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40725b
            r0 = 6
            if (r2 != r0) goto L7
            r2 = 1
            goto L8
        L7:
            r2 = 0
        L8:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 202(0xca, float:2.83E-43)
            r1.j0(r0, r2)
            return
    }

    private void setAddMusicToPlaylistMode(boolean r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40725b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 13
            r1.j0(r0, r2)
            return
    }

    private void setBindingComponent(p338q8.InterfaceC6171w0 r4) {
            r3 = this;
            if (r4 == 0) goto L1b
            q8.w0 r0 = r3.f40728e
            if (r0 != 0) goto L1b
            r3.f40728e = r4
            android.content.Context r0 = r3.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r1 = r3.getBindingLayoutId()
            r2 = 1
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r0, r1, r3, r2, r4)
            r3.f40725b = r4
        L1b:
            return
    }

    private void setCollectionItemView(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            androidx.databinding.ViewDataBinding r0 = r4.f40725b
            if (r0 != 0) goto L19
            android.content.Context r0 = r4.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r1 = r4.getBindingLayoutId()
            q8.W2 r2 = androidx.databinding.g.f30585b
            r3 = 1
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r0, r1, r4, r3, r2)
            r4.f40725b = r0
        L19:
            boolean r0 = r5 instanceof com.apple.android.music.model.ItemWrapper
            if (r0 == 0) goto L7c
            r0 = r5
            com.apple.android.music.model.ItemWrapper r0 = (com.apple.android.music.model.ItemWrapper) r0
            com.apple.android.music.model.CollectionItemView r1 = r0.getSourceItem()
            boolean r1 = r1 instanceof com.apple.android.music.model.BaseContentItem
            if (r1 == 0) goto L31
            com.apple.android.music.model.CollectionItemView r5 = r0.getSourceItem()
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            r4.f40724a = r5
            goto L84
        L31:
            com.apple.android.music.model.CollectionItemView r0 = r0.getSourceItem()
            boolean r1 = r0 instanceof com.apple.android.music.model.PageModule
            if (r1 == 0) goto L84
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "itemWrapper.getSourceItem() instance of PageModule "
            r1.<init>(r2)
            java.lang.String r2 = r5.getUrl()
            r1.append(r2)
            java.lang.String r2 = " / "
            r1.append(r2)
            int r5 = r5.getContentType()
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r1 = "a"
            R6.b.m(r1, r5)
            java.util.List r5 = r0.getContentItems()
            if (r5 == 0) goto L84
            java.util.List r5 = r0.getContentItems()
            int r5 = r5.size()
            if (r5 <= 0) goto L84
            java.util.List r5 = r0.getContentItems()
            r0 = 0
            java.lang.Object r5 = r5.get(r0)
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            r4.f40724a = r5
            goto L84
        L7c:
            boolean r0 = r5 instanceof com.apple.android.music.model.BaseContentItem
            if (r0 == 0) goto L84
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            r4.f40724a = r5
        L84:
            com.apple.android.music.model.BaseContentItem r5 = r4.f40724a
            if (r5 == 0) goto Lb2
            int r5 = r5.getContentType()
            r0 = 6
            r1 = 262(0x106, float:3.67E-43)
            if (r5 != r0) goto L99
            androidx.databinding.ViewDataBinding r5 = r4.f40725b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.j0(r1, r0)
            goto La8
        L99:
            com.apple.android.music.model.BaseContentItem r5 = r4.f40724a
            boolean r5 = r5.isDownloaded()
            if (r5 == 0) goto La8
            androidx.databinding.ViewDataBinding r5 = r4.f40725b
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.j0(r1, r0)
        La8:
            com.apple.android.music.model.BaseContentItem r5 = r4.f40724a
            r4.h(r5)
            com.apple.android.music.model.BaseContentItem r5 = r4.f40724a
            r4.b(r5)
        Lb2:
            return
    }

    private void setController(com.apple.android.music.common.R0 r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40725b
            r0 = 95
            r1.j0(r0, r2)
            return
    }

    private void setIsEditMode(boolean r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40725b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 219(0xdb, float:3.07E-43)
            r1.j0(r0, r2)
            return
    }

    private void setPosition(int r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40725b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0 = 336(0x150, float:4.71E-43)
            r1.j0(r0, r2)
            return
    }

    private void setProgress(float r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40725b
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r0 = 343(0x157, float:4.8E-43)
            r1.j0(r0, r2)
            return
    }

    public final void b(com.apple.android.music.model.BaseContentItem r7) {
            r6 = this;
            t8.d r0 = com.apple.android.music.download.controller.a.f()
            r1 = 0
            if (r0 != 0) goto La
            r7.setDownloading(r1)
        La:
            java.lang.ref.WeakReference<t8.e> r0 = r6.f40730g
            java.lang.Object r2 = r0.get()
            r3 = 1
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r0.get()
            t8.e r2 = (p398t8.e) r2
            long r4 = r7.getPersistentId()
            java.lang.String r4 = java.lang.Long.toString(r4)
            boolean r2 = r2.c(r4)
            if (r2 == 0) goto L2d
            r7.setDownloaded(r3)
            r7.setDownloading(r1)
        L2d:
            java.lang.Object r2 = r0.get()
            if (r2 == 0) goto L61
            java.lang.Object r2 = r0.get()
            t8.e r2 = (p398t8.e) r2
            long r4 = r7.getPersistentId()
            java.lang.String r4 = java.lang.Long.toString(r4)
            r2.getClass()
            java.lang.String r5 = "id"
            kotlin.jvm.internal.l.g(r4, r5)
            java.util.HashMap<java.lang.String, t8.d> r2 = r2.f76166a
            java.lang.Object r2 = r2.get(r4)
            t8.d r2 = (p398t8.d) r2
            if (r2 == 0) goto L61
            t8.d r4 = p398t8.d.ERROR
            if (r2 == r4) goto L5b
            t8.d r4 = p398t8.d.CANCEL
            if (r2 != r4) goto L61
        L5b:
            r7.setDownloaded(r1)
            r7.setDownloading(r1)
        L61:
            java.lang.Object r2 = r0.get()
            if (r2 == 0) goto L7e
            java.lang.Object r0 = r0.get()
            t8.e r0 = (p398t8.e) r0
            long r4 = r7.getPersistentId()
            java.lang.String r2 = java.lang.Long.toString(r4)
            boolean r0 = r0.b(r2)
            if (r0 == 0) goto L7e
            r7.setDownloading(r3)
        L7e:
            boolean r0 = r7.isDownloaded()
            if (r0 == 0) goto L93
            boolean r0 = r7.isInLibrary()
            if (r0 == 0) goto L8f
            r0 = 3
            r6.setState(r0)
            goto Lc5
        L8f:
            r6.setState(r1)
            goto Lc5
        L93:
            boolean r0 = r7.isDownloading()
            if (r0 == 0) goto Lb8
            r0 = 2
            r6.setState(r0)
            long r2 = r7.getPersistentId()
            java.lang.String r0 = java.lang.Long.toString(r2)
            float r0 = com.apple.android.music.download.controller.a.g(r0)
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto Lb1
            r7.setLoading(r1)
        Lb1:
            r7.setProgress(r0)
            r6.setProgress(r0)
            goto Lc5
        Lb8:
            boolean r0 = r7.isInLibrary()
            if (r0 == 0) goto Lc2
            r6.setState(r3)
            goto Lc5
        Lc2:
            r6.setState(r1)
        Lc5:
            boolean r7 = r7.isLoading()
            if (r7 == 0) goto Lcf
            r7 = 4
            r6.setState(r7)
        Lcf:
            return
    }

    public void c() {
            r0 = this;
            return
    }

    public void d() {
            r1 = this;
            r0 = 2
            r1.setState(r0)
            return
    }

    public void e() {
            r0 = this;
            return
    }

    public final boolean f(E9.b r5) {
            r4 = this;
            com.apple.android.music.model.BaseContentItem r0 = r4.f40724a
            if (r0 == 0) goto L1c
            long r0 = r0.getCollectionPersistentId()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1c
            long r0 = r5.f3288b
            com.apple.android.music.model.BaseContentItem r4 = r4.f40724a
            long r4 = r4.getCollectionPersistentId()
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L1c
            r4 = 1
            return r4
        L1c:
            r4 = 0
            return r4
    }

    public final boolean g(E9.b r6) {
            r5 = this;
            com.apple.android.music.model.BaseContentItem r0 = r5.f40724a
            if (r0 == 0) goto L26
            long r1 = r6.f3288b
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L14
            long r3 = r0.getPersistentId()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L24
        L14:
            java.lang.String r6 = r6.f3287a
            if (r6 == 0) goto L26
            com.apple.android.music.model.BaseContentItem r5 = r5.f40724a
            java.lang.String r5 = r5.getId()
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L26
        L24:
            r5 = 1
            return r5
        L26:
            r5 = 0
            return r5
    }

    public androidx.databinding.ViewDataBinding getBinding() {
            r0 = this;
            androidx.databinding.ViewDataBinding r0 = r0.f40725b
            return r0
    }

    public abstract int getBindingLayoutId();

    public p398t8.c getProgressListener() {
            r1 = this;
            com.apple.android.music.common.a$c r0 = r1.f40727d
            if (r0 != 0) goto Lb
            com.apple.android.music.common.a$c r0 = new com.apple.android.music.common.a$c
            r0.<init>(r1)
            r1.f40727d = r0
        Lb:
            com.apple.android.music.common.a$c r1 = r1.f40727d
            return r1
    }

    public final void h(com.apple.android.music.model.BaseContentItem r2) {
            r1 = this;
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.setProgress(r0)
            r1.setProgress(r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r4 = this;
            super.onAttachedToWindow()
            Xj.c r0 = Nj.Y.f13596a
            Oj.e r0 = Uj.q.f22955a
            java.lang.String r1 = "dispatcher"
            kotlin.jvm.internal.l.g(r0, r1)
            Uj.d r0 = Nj.H.a(r0)
            com.apple.android.music.common.a$a r1 = new com.apple.android.music.common.a$a
            r1.<init>(r4)
            P9.f r2 = P9.f.f15333a
            P9.h r2 = new P9.h
            r3 = 0
            r2.<init>(r1, r3)
            r1 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r3, r3, r2, r1)
            r4.f40732j = r0
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            Nj.J0 r0 = r1.f40732j
            if (r0 == 0) goto L13
            boolean r0 = r0.isActive()
            if (r0 == 0) goto L13
            Nj.J0 r1 = r1.f40732j
            r0 = 0
            r1.a(r0)
        L13:
            return
    }

    public void onEventMainThread(com.apple.android.music.common.event.AddDownloadStateButtonDownloadEvent r1) {
            r0 = this;
            boolean r1 = r0.g(r1)
            if (r1 == 0) goto La
            r1 = 1
            r0.setState(r1)
        La:
            return
    }

    public void onEventMainThread(com.apple.android.music.common.event.AddDownloadStateButtonDownloadedEvent r2) {
            r1 = this;
            boolean r2 = r1.g(r2)
            if (r2 == 0) goto L11
            com.apple.android.music.model.BaseContentItem r2 = r1.f40724a
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.setProgress(r0)
            r2 = 3
            r1.setState(r2)
        L11:
            return
    }

    public void onEventMainThread(com.apple.android.music.common.event.AddDownloadStateButtonDownloadingEvent r1) {
            r0 = this;
            boolean r1 = r0.g(r1)
            if (r1 == 0) goto La
            r1 = 2
            r0.setState(r1)
        La:
            return
    }

    public void onEventMainThread(com.apple.android.music.common.event.AddDownloadStateButtonLoadingEvent r1) {
            r0 = this;
            boolean r1 = r0.g(r1)
            if (r1 == 0) goto La
            r1 = 4
            r0.setState(r1)
        La:
            return
    }

    public void onEventMainThread(com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent r6) {
            r5 = this;
            Dh.b r6 = r6.a()
            com.apple.android.music.model.BaseContentItem r0 = r5.f40724a
            if (r0 == 0) goto L30
            if (r6 == 0) goto L30
            t8.c r0 = r5.getProgressListener()     // Catch: java.lang.Throwable -> L2c
            com.apple.android.music.model.BaseContentItem r5 = r5.f40724a     // Catch: java.lang.Throwable -> L2c
            com.apple.android.music.download.controller.a r1 = com.apple.android.music.download.controller.a.f43025a     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = "item"
            kotlin.jvm.internal.l.g(r5, r1)     // Catch: java.lang.Throwable -> L2c
            long r1 = r5.getPersistentId()     // Catch: java.lang.Throwable -> L2c
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L23
            r5 = 1
            goto L24
        L23:
            r5 = 0
        L24:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L2c
            r6.a(r5, r0)     // Catch: java.lang.Throwable -> L2c
            return
        L2c:
            r5 = move-exception
            r5.getMessage()
        L30:
            return
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int r4) {
            r3 = this;
            super.onWindowVisibilityChanged(r4)
            if (r4 != 0) goto L62
            lh.b r4 = p248lh.b.b()
            boolean r4 = r4.e(r3)
            if (r4 != 0) goto L17
            lh.b r4 = p248lh.b.b()
            r0 = 0
            r4.j(r0, r3, r0)
        L17:
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto L2e
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            boolean r4 = r4.isReady()
            if (r4 == 0) goto L2e
            r4 = 1
            r3.setEnableButton(r4)
            goto L5a
        L2e:
            Ah.a r4 = r3.f40731h
            if (r4 != 0) goto L39
            Ah.a r4 = new Ah.a
            r4.<init>()
            r3.f40731h = r4
        L39:
            Ah.a r4 = r3.f40731h
            r0 = 0
            zh.k r1 = r3.getLibraryStateObserver()
            Kh.o r0 = F9.o.l(r0, r1)
            J3.A r1 = new J3.A
            r2 = 3
            r1.<init>(r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.i r0 = r0.j(r1, r2)
            r4.c(r0)
        L5a:
            t8.c r3 = r3.getProgressListener()
            com.apple.android.music.download.controller.a.q(r3)
            return
        L62:
            com.apple.android.music.common.a$c r4 = r3.f40727d
            if (r4 == 0) goto L69
            com.apple.android.music.download.controller.a.u(r4)
        L69:
            lh.b r4 = p248lh.b.b()
            boolean r4 = r4.e(r3)
            if (r4 == 0) goto L7a
            lh.b r4 = p248lh.b.b()
            r4.l(r3)
        L7a:
            Ah.a r3 = r3.f40731h
            if (r3 == 0) goto L81
            r3.d()
        L81:
            return
    }

    public void setAvailable(boolean r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40725b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 206(0xce, float:2.89E-43)
            r1.j0(r0, r2)
            return
    }

    public void setDownloading(boolean r1) {
            r0 = this;
            com.apple.android.music.model.BaseContentItem r0 = r0.f40724a
            r0.setDownloading(r1)
            return
    }

    public void setEnableButton(boolean r2) {
            r1 = this;
            boolean r0 = r1.f40729f
            if (r2 != r0) goto L5
            return
        L5:
            if (r2 == 0) goto Lb
            r1.e()
            goto Le
        Lb:
            r1.c()
        Le:
            r1.f40729f = r2
            return
    }

    public void setIsItemSelected(boolean r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40725b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 233(0xe9, float:3.27E-43)
            r1.j0(r0, r2)
            return
    }

    public void setIsShowOffYourPlaylistMode(boolean r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40725b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 254(0xfe, float:3.56E-43)
            r1.j0(r0, r2)
            return
    }

    public void setLoading(boolean r4) {
            r3 = this;
            androidx.databinding.ViewDataBinding r0 = r3.f40725b
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r2 = 343(0x157, float:4.8E-43)
            r0.j0(r2, r1)
            com.apple.android.music.model.BaseContentItem r3 = r3.f40724a
            r3.setLoading(r4)
            return
    }

    public void setState(int r5) {
            r4 = this;
            int r0 = r4.f40726c
            r1 = 92
            if (r0 != r5) goto L11
            r4.setActionEnabled(r0)
            androidx.databinding.ViewDataBinding r5 = r4.f40725b
            com.apple.android.music.model.BaseContentItem r4 = r4.f40724a
            r5.j0(r1, r4)
            return
        L11:
            r4.f40726c = r5
            r0 = 1
            r2 = 0
            if (r5 == r0) goto L44
            r3 = 2
            if (r5 == r3) goto L36
            r3 = 3
            if (r5 == r3) goto L2c
            r3 = 4
            if (r5 == r3) goto L24
            r4.setClickable(r2)
            goto L4a
        L24:
            r4.setLoading(r0)
            r4.setClickable(r0)
        L2a:
            r2 = r0
            goto L4a
        L2c:
            r4.setLoading(r2)
            r4.setDownloading(r2)
            r4.setClickable(r2)
            goto L2a
        L36:
            r4.setDownloading(r0)
            t8.c r5 = r4.getProgressListener()
            com.apple.android.music.download.controller.a.q(r5)
            r4.setClickable(r2)
            goto L2a
        L44:
            r4.setLoading(r2)
            r4.setDownloading(r2)
        L4a:
            int r5 = r4.f40726c
            r4.setActionEnabled(r5)
            androidx.databinding.ViewDataBinding r5 = r4.f40725b
            com.apple.android.music.model.BaseContentItem r3 = r4.f40724a
            r5.j0(r1, r3)
            boolean r5 = r4 instanceof com.apple.android.music.common.PageHeaderActionButton
            r1 = 262(0x106, float:3.67E-43)
            if (r5 == 0) goto L67
            androidx.databinding.ViewDataBinding r5 = r4.f40725b
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r5.j0(r1, r2)
            r4.setClickable(r0)
            return
        L67:
            androidx.databinding.ViewDataBinding r4 = r4.f40725b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)
            r4.j0(r1, r5)
            return
    }

    public void setSwipingActionSupported(boolean r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40725b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 257(0x101, float:3.6E-43)
            r1.j0(r0, r2)
            return
    }
}
