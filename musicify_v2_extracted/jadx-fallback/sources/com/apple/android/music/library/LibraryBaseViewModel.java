package com.apple.android.music.library;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public abstract class LibraryBaseViewModel extends androidx.lifecycle.b0 {
    private static final java.lang.String TAG = "LibraryBaseViewModel";
    protected com.apple.android.music.viewmodel.b activityLevelAttributesReaderWriterInterface;
    private androidx.lifecycle.MutableLiveData<java.lang.String> buttonTextLiveData;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> buttonVisibleLiveData;
    private Ah.a compositeDisposable;
    private boolean defaultOfflineBannerVisibility;
    private java.lang.String determinateLoaderText;
    private androidx.lifecycle.MutableLiveData<java.lang.String> errorDescriptionTextLiveData;
    private androidx.lifecycle.MutableLiveData<java.lang.String> errorTitleTextLiveData;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> errorTitleVisibleLiveData;
    private java.lang.String finishingUpLoaderText;
    private java.lang.String initialLoaderText;
    protected boolean isRefreshingLibrary;
    private boolean isReinitializeLibraryPending;
    private com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent latestUpdateEvent;
    protected androidx.lifecycle.MutableLiveData<java.lang.Integer> libraryProgressLiveData;
    protected androidx.lifecycle.MutableLiveData<java.lang.Boolean> libraryProgressLoaderVisibileLiveData;
    protected androidx.lifecycle.MutableLiveData<java.lang.Boolean> libraryProgressLoaderisIndeterminateLiveData;
    protected androidx.lifecycle.MutableLiveData<java.lang.String> libraryProgressTextLiveData;
    private androidx.lifecycle.MutableLiveData<java.lang.Integer> mediaLibraryInitializeTypeLiveData;
    protected com.apple.android.music.viewmodel.c notifyActivityOfChanges;
    protected androidx.lifecycle.MutableLiveData<java.lang.Boolean> offlineBannerVisible;
    protected com.apple.android.music.viewmodel.b parentFragmentAttributesReaderWriterInterface;
    private androidx.lifecycle.MutableLiveData<java.lang.Boolean> showErrorLiveData;
    private com.apple.android.music.viewmodel.SingleLiveEventObservable updateToolBarView;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p522zh.k<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryBaseViewModel f43663a;

        public a(com.apple.android.music.library.LibraryBaseViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f43663a = r1
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r1) {
                r0 = this;
                com.apple.android.music.library.LibraryBaseViewModel r0 = r0.f43663a
                Ah.a r0 = com.apple.android.music.library.LibraryBaseViewModel.l(r0)
                r0.c(r1)
                return
        }

        @Override // p522zh.k
        public final void b() {
                r0 = this;
                return
        }

        @Override // p522zh.k
        public final void c(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r1) {
                r0 = this;
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r1
                java.util.Objects.toString(r1)
                com.apple.android.music.library.LibraryBaseViewModel r0 = r0.f43663a
                r0.onMediaLibraryStateUpdate(r1)
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                r1.toString()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends Sh.a<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.LibraryBaseViewModel f43664b;

        public b(com.apple.android.music.library.LibraryBaseViewModel r1) {
                r0 = this;
                r0.f43664b = r1
                r0.<init>()
                return
        }

        @Override // p522zh.k
        public final void b() {
                r0 = this;
                return
        }

        @Override // p522zh.k
        public final void c(java.lang.Object r1) {
                r0 = this;
                com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1 = (com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent) r1
                com.apple.android.music.library.LibraryBaseViewModel r0 = r0.f43664b
                r0.onUpdateLibraryEvent(r1)
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                r1.toString()
                com.apple.android.music.library.LibraryBaseViewModel r0 = r0.f43664b
                com.apple.android.music.library.LibraryBaseViewModel.m(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43665a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f43666b = null;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState[] r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.library.LibraryBaseViewModel.c.f43666b = r0
                r1 = 1
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.VALIDATING     // Catch: java.lang.NoSuchFieldError -> L12
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.library.LibraryBaseViewModel.c.f43666b     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS     // Catch: java.lang.NoSuchFieldError -> L1d
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r3 = 2
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.library.LibraryBaseViewModel.c.f43666b     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS     // Catch: java.lang.NoSuchFieldError -> L28
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r3 = 3
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.library.LibraryBaseViewModel.c.f43666b     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR     // Catch: java.lang.NoSuchFieldError -> L33
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r3 = 4
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                com.apple.android.medialibrary.results.SVMediaError$a[] r0 = com.apple.android.medialibrary.results.SVMediaError.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.library.LibraryBaseViewModel.c.f43665a = r0
                com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceServerError     // Catch: java.lang.NoSuchFieldError -> L44
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                return
        }
    }

    public LibraryBaseViewModel() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.isRefreshingLibrary = r0
            r2.defaultOfflineBannerVisibility = r0
            Ah.a r1 = new Ah.a
            r1.<init>()
            r2.compositeDisposable = r1
            r2.isReinitializeLibraryPending = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.libraryProgressLoaderVisibileLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.libraryProgressLoaderisIndeterminateLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.libraryProgressLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.libraryProgressTextLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.buttonVisibleLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.errorTitleTextLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.errorTitleVisibleLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.errorDescriptionTextLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.mediaLibraryInitializeTypeLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.buttonTextLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.offlineBannerVisible = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.showErrorLiveData = r0
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            r2.updateToolBarView = r0
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.library.LibraryBaseViewModel r0, com.apple.android.medialibrary.results.SVMediaError r1) {
            r0.lambda$updateLibrary$9(r1)
            return
    }

    public static /* synthetic */ p522zh.q b(com.apple.android.music.library.LibraryBaseViewModel r0, com.apple.android.medialibrary.results.SVMediaError r1) {
            zh.q r0 = r0.lambda$getRefreshInstanceSingle$6(r1)
            return r0
    }

    public static /* synthetic */ void c(java.lang.Boolean r0) {
            lambda$observeForLibraryUpdateEvents$1(r0)
            return
    }

    public static /* synthetic */ void d(com.apple.android.music.library.LibraryBaseViewModel r0, com.apple.android.medialibrary.results.SVMediaError r1) {
            r0.lambda$resetAndInitializeLibrary$2(r1)
            return
    }

    private void displayLibraryUpdateErrorInBanner() {
            r2 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            r1 = 50
            r0.<init>(r1)
            r2.refreshLoadingStatusBanner(r0)
            return
    }

    private void displayNoInternetMessageInBanner() {
            r2 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            r1 = -1
            r0.<init>(r1)
            r2.refreshLoadingStatusBanner(r0)
            return
    }

    public static /* synthetic */ java.lang.Boolean e(com.apple.android.music.library.LibraryBaseViewModel r0, java.lang.Boolean r1) {
            java.lang.Boolean r0 = r0.lambda$observeForLibraryUpdateEvents$0(r1)
            return r0
    }

    public static /* synthetic */ java.lang.Boolean f(com.apple.android.music.library.LibraryBaseViewModel r0) {
            java.lang.Boolean r0 = r0.lambda$getRefreshInstanceSingle$4()
            return r0
    }

    public static /* synthetic */ p522zh.q g(java.lang.Boolean r0) {
            zh.q r0 = lambda$getRefreshInstanceSingle$5(r0)
            return r0
    }

    private java.lang.String getErrorMessageDueToUpdateLibrary() {
            r3 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = r3.latestUpdateEvent
            if (r0 == 0) goto L8a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Error: "
            r0.<init>(r1)
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1 = r3.latestUpdateEvent
            int r1 = r1.f37761a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            java.lang.String r2 = "LF_LoadingErr"
            p080dc.c.d(r2, r0, r1)
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = r3.latestUpdateEvent
            int r0 = r0.f37761a
            r1 = 2
            if (r0 == r1) goto L82
            r1 = 3
            if (r0 == r1) goto L7a
            r1 = 50
            if (r0 == r1) goto L75
            r1 = 51
            if (r0 == r1) goto L6d
            switch(r0) {
                case 10: goto L65;
                case 11: goto L5d;
                case 12: goto L55;
                default: goto L31;
            }
        L31:
            switch(r0) {
                case 20: goto L4d;
                case 21: goto L45;
                case 22: goto L3d;
                case 23: goto L35;
                default: goto L34;
            }
        L34:
            goto L8a
        L35:
            r0 = 2132018660(0x7f1405e4, float:1.9675633E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L3d:
            r0 = 2132018661(0x7f1405e5, float:1.9675635E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L45:
            r0 = 2132018659(0x7f1405e3, float:1.967563E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L4d:
            r0 = 2132018662(0x7f1405e6, float:1.9675637E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L55:
            r0 = 2132018656(0x7f1405e0, float:1.9675625E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L5d:
            r0 = 2132018655(0x7f1405df, float:1.9675623E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L65:
            r0 = 2132018657(0x7f1405e1, float:1.9675627E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L6d:
            r0 = 2132018654(0x7f1405de, float:1.967562E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L75:
            java.lang.String r3 = r3.getErrorTitleByCloudErrorCode()
            return r3
        L7a:
            r0 = 2132018649(0x7f1405d9, float:1.967561E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L82:
            r0 = 2132018658(0x7f1405e2, float:1.9675629E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L8a:
            java.lang.String r3 = r3.getErrorTitleByCloudErrorCode()
            return r3
    }

    private java.lang.String getErrorTitleByCloudErrorCode() {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r1 = 2132018654(0x7f1405de, float:1.967562E38)
            if (r0 == 0) goto L4c
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.results.SVMediaError r0 = r0.f37782k
            if (r0 == 0) goto L4c
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.results.SVMediaError r0 = r0.f37782k
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r0.code()
            java.util.Objects.toString(r2)
            int[] r2 = com.apple.android.music.library.LibraryBaseViewModel.c.f43665a
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r0.code()
            int r0 = r0.ordinal()
            r0 = r2[r0]
            r2 = 1
            if (r0 == r2) goto L44
            boolean r0 = r3.isInitialImport()
            if (r0 == 0) goto L3f
            r0 = 2132018652(0x7f1405dc, float:1.9675617E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L3f:
            java.lang.String r3 = r3.getString(r1)
            return r3
        L44:
            r0 = 2132018658(0x7f1405e2, float:1.9675629E38)
            java.lang.String r3 = r3.getString(r0)
            return r3
        L4c:
            java.lang.String r3 = r3.getString(r1)
            return r3
    }

    private java.lang.String getErrorTitleDueToInitialLoad(com.apple.android.medialibrary.results.h r4) {
            r3 = this;
            java.lang.String r0 = ""
            if (r4 != 0) goto L5
            return r0
        L5:
            com.apple.android.medialibrary.results.h$a r4 = r4.f37822a
            java.util.Objects.toString(r4)
            r3.isInitialImport()
            boolean r1 = r3.isInitialImport()
            if (r1 == 0) goto L1b
            r4 = 2132018663(0x7f1405e7, float:1.967564E38)
            java.lang.String r3 = r3.getString(r4)
            return r3
        L1b:
            com.apple.android.medialibrary.results.h$a r1 = com.apple.android.medialibrary.results.h.a.InitialLoadItemsFailed
            r2 = 2132018567(0x7f140587, float:1.9675444E38)
            if (r4 != r1) goto L27
            java.lang.String r0 = r3.getString(r2)
            goto L2f
        L27:
            com.apple.android.medialibrary.results.h$a r1 = com.apple.android.medialibrary.results.h.a.ValidationFailed
            if (r4 != r1) goto L2f
            java.lang.String r0 = r3.getString(r2)
        L2f:
            return r0
    }

    private p522zh.k<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> getLibraryStateObserver() {
            r1 = this;
            com.apple.android.music.library.LibraryBaseViewModel$a r0 = new com.apple.android.music.library.LibraryBaseViewModel$a
            r0.<init>(r1)
            return r0
    }

    private p522zh.m<com.apple.android.medialibrary.results.SVMediaError> getRefreshInstanceSingle() {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L28
            com.apple.android.music.library.a r0 = new com.apple.android.music.library.a
            r1 = 0
            r0.<init>(r3, r1)
            Mh.j r3 = new Mh.j
            r3.<init>(r0)
            Oh.f r0 = Wh.a.f25062c
            Mh.o r3 = r3.l(r0)
            H6.c r0 = new H6.c
            r0.<init>()
            Mh.i r3 = r3.f(r0)
            return r3
        L28:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            zh.m r0 = com.apple.android.medialibrary.library.a.Y(r0)
            Oh.f r1 = Wh.a.f25062c
            Mh.m r0 = r0.i(r1)
            J4.N0 r1 = new J4.N0
            r2 = 8
            r1.<init>(r3, r2)
            Mh.i r3 = r0.f(r1)
            return r3
    }

    private p522zh.m<com.apple.android.medialibrary.results.SVMediaError> getReinitializeInstanceSingle() {
            r2 = this;
            java.lang.String r2 = com.apple.android.music.library.LibraryBaseViewModel.TAG
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L1f
            java.lang.Throwable r0 = new java.lang.Throwable
            java.lang.String r1 = " : getReinitializeInstanceSingle: MediaLibrary is null"
            java.lang.String r2 = A.c.d(r2, r1)
            r0.<init>(r2)
            Mh.h r2 = p522zh.m.e(r0)
            return r2
        L1f:
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r2 = r0.c0(r2)
            return r2
    }

    private Sh.a getUpdateLibraryObserver() {
            r1 = this;
            com.apple.android.music.library.LibraryBaseViewModel$b r0 = new com.apple.android.music.library.LibraryBaseViewModel$b
            r0.<init>(r1)
            Ah.a r1 = r1.compositeDisposable
            r1.c(r0)
            return r0
    }

    public static /* synthetic */ void h(com.apple.android.music.library.LibraryBaseViewModel r0, java.lang.Throwable r1) {
            r0.lambda$resetAndInitializeLibrary$3(r1)
            return
    }

    private void hideLibraryUpdateBanner() {
            r2 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            r1 = 31
            r0.<init>(r1)
            r2.refreshLoadingStatusBanner(r0)
            return
    }

    public static /* synthetic */ void i(com.apple.android.music.library.LibraryBaseViewModel r0, java.lang.Throwable r1) {
            r0.lambda$reinitializeLibrary$8(r1)
            return
    }

    private boolean isInitialImport() {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto Ld
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            long r0 = r4.q0()
            goto Lf
        Ld:
            r0 = -1
        Lf:
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 > 0) goto L17
            r4 = 1
            return r4
        L17:
            r4 = 0
            return r4
    }

    public static /* synthetic */ void j(com.apple.android.music.library.LibraryBaseViewModel r0, java.lang.Throwable r1) {
            r0.lambda$updateLibrary$10(r1)
            return
    }

    public static /* synthetic */ void k(com.apple.android.music.library.LibraryBaseViewModel r0, com.apple.android.medialibrary.results.SVMediaError r1) {
            r0.lambda$reinitializeLibrary$7(r1)
            return
    }

    public static /* bridge */ /* synthetic */ Ah.a l(com.apple.android.music.library.LibraryBaseViewModel r0) {
            Ah.a r0 = r0.compositeDisposable
            return r0
    }

    private /* synthetic */ java.lang.Boolean lambda$getRefreshInstanceSingle$4() throws java.lang.Exception {
            r0 = this;
            r0.createInstance()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
    }

    private static p522zh.q lambda$getRefreshInstanceSingle$5(java.lang.Boolean r1) throws java.lang.Throwable {
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 != 0) goto L12
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Failed to create MediaLibrary instance"
            r1.<init>(r0)
            Mh.h r1 = p522zh.m.e(r1)
            return r1
        L12:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            zh.m r1 = r1.c0(r0)
            return r1
    }

    private p522zh.q lambda$getRefreshInstanceSingle$6(com.apple.android.medialibrary.results.SVMediaError r1) throws java.lang.Throwable {
            r0 = this;
            r0.createInstance()
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r1.code()
            java.util.Objects.toString(r0)
            p202ja.J.h()
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L1f
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Failed to create MediaLibrary instance"
            r0.<init>(r1)
            Mh.h r0 = p522zh.m.e(r0)
            return r0
        L1f:
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r0 = r0.c0(r1)
            return r0
    }

    private java.lang.Boolean lambda$observeForLibraryUpdateEvents$0(java.lang.Boolean r4) throws java.lang.Throwable {
            r3 = this;
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L50
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            r0 = r4
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            Xh.c r0 = r0.f37787q
            zh.l r1 = p502yh.a.a()
            Kh.p r0 = r0.i(r1)
            com.apple.android.music.common.D0 r1 = new com.apple.android.music.common.D0
            r1.<init>()
            com.apple.android.music.common.D0$a r1 = r1.a()
            Kh.e r2 = new Kh.e
            r2.<init>(r0, r1)
            Sh.a r0 = r3.getUpdateLibraryObserver()
            r2.d(r0)
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.l r0 = p502yh.a.a()
            Xh.c r4 = r4.f37786p
            Kh.p r4 = r4.i(r0)
            com.apple.android.music.common.D0 r0 = new com.apple.android.music.common.D0
            r0.<init>()
            com.apple.android.music.common.D0$a r0 = r0.a()
            Kh.e r1 = new Kh.e
            r1.<init>(r4, r0)
            zh.k r3 = r3.getLibraryStateObserver()
            r1.d(r3)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
        L50:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            return r3
    }

    private static /* synthetic */ void lambda$observeForLibraryUpdateEvents$1(java.lang.Boolean r0) throws java.lang.Throwable {
            return
    }

    private /* synthetic */ void lambda$reinitializeLibrary$7(com.apple.android.medialibrary.results.SVMediaError r4) throws java.lang.Throwable {
            r3 = this;
            r3.hideProgressBars()
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r4.code()
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r0 == r1) goto L39
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r4.code()
            java.lang.String r0 = r0.name()
            r1 = 0
            java.lang.String r2 = "LVM_ReInit"
            p080dc.c.d(r2, r0, r1)
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r4.code()
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L39
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.E()
            if (r0 != 0) goto L39
            com.apple.android.medialibrary.results.SVMediaError$a r4 = r4.code()
            r3.showErrorView(r4)
        L39:
            return
    }

    private /* synthetic */ void lambda$reinitializeLibrary$8(java.lang.Throwable r3) throws java.lang.Throwable {
            r2 = this;
            r2.hideProgressBars()
            java.lang.String r3 = "Error: "
            r0 = 0
            java.lang.String r1 = "LVM_ReInit"
            p080dc.c.d(r1, r3, r0)
            boolean r3 = r2.canLoadContent()
            if (r3 != 0) goto L15
            r2.displayNoInternetMessageInBanner()
            return
        L15:
            r2.displayLibraryUpdateErrorInBanner()
            return
    }

    private /* synthetic */ void lambda$resetAndInitializeLibrary$2(com.apple.android.medialibrary.results.SVMediaError r5) throws java.lang.Throwable {
            r4 = this;
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r5.code()
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r0 == r1) goto L57
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r5.code()
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r5.code()
            java.lang.String r2 = r2.name()
            r1.append(r2)
            java.lang.String r2 = "/ "
            r1.append(r2)
            r2 = 1
            if (r0 == 0) goto L36
            r3 = r0
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            boolean r3 = r3.E()
            if (r3 == 0) goto L36
            r3 = r2
            goto L37
        L36:
            r3 = 0
        L37:
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "LVM_Reset"
            p080dc.c.d(r3, r1, r2)
            if (r0 == 0) goto L57
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.E()
            if (r0 != 0) goto L57
            r4.initErrorLayout()
            com.apple.android.medialibrary.results.SVMediaError$a r5 = r5.code()
            r4.showErrorView(r5)
        L57:
            return
    }

    private /* synthetic */ void lambda$resetAndInitializeLibrary$3(java.lang.Throwable r4) throws java.lang.Throwable {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            r0 = 1
            if (r4 == 0) goto L11
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            boolean r4 = r4.E()
            if (r4 == 0) goto L11
            r4 = r0
            goto L12
        L11:
            r4 = 0
        L12:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Error.."
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "LVM_Reset"
            p080dc.c.d(r2, r1, r0)
            if (r4 != 0) goto L2d
            com.apple.android.medialibrary.results.SVMediaError$a r4 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
            r3.showErrorView(r4)
            return
        L2d:
            r3.displayLibraryUpdateErrorInBanner()
            return
    }

    private /* synthetic */ void lambda$updateLibrary$10(java.lang.Throwable r1) throws java.lang.Throwable {
            r0 = this;
            r1 = 0
            r0.isRefreshingLibrary = r1
            r0.hideRefreshAnimation()
            return
    }

    private /* synthetic */ void lambda$updateLibrary$9(com.apple.android.medialibrary.results.SVMediaError r3) throws java.lang.Throwable {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "updateLibrary :"
            r0.<init>(r1)
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r3.code()
            java.lang.String r3 = r3.name()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r0 = 1
            java.lang.String r1 = "BaseVM"
            p080dc.c.d(r1, r3, r0)
            r3 = 0
            r2.isRefreshingLibrary = r3
            r2.hideRefreshAnimation()
            return
    }

    public static /* bridge */ /* synthetic */ void m(com.apple.android.music.library.LibraryBaseViewModel r1) {
            r0 = 0
            r1.latestUpdateEvent = r0
            return
    }

    private void setDisplayOfflineBanner(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.offlineBannerVisible
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.postValue(r1)
            return
    }

    private void showLibraryLoadingError() {
            r3 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L5a
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 != 0) goto L12
            goto L5a
        L12:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L5a
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r0 == r1) goto L25
            goto L5a
        L25:
            java.lang.String r0 = r3.getLoadingErrorTitle()
            if (r0 == 0) goto L5a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L32
            goto L5a
        L32:
            r3.initErrorLayout()
            r1 = 0
            r3.setDisplayOfflineBanner(r1)
            androidx.lifecycle.MutableLiveData<java.lang.String> r2 = r3.errorTitleTextLiveData
            r2.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r3.buttonTextLiveData
            r2 = 2132018681(0x7f1405f9, float:1.9675676E38)
            java.lang.String r2 = r3.getString(r2)
            r0.postValue(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r3.buttonVisibleLiveData
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.postValue(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r3 = r3.mediaLibraryInitializeTypeLiveData
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r3.postValue(r0)
        L5a:
            return
    }

    private void updateToolBarView() {
            r1 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable r1 = r1.updateToolBarView
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
            return
    }

    public boolean canLoadContent() {
            r1 = this;
            mb.a r1 = p262mb.a.f()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            mb.b r1 = (p262mb.b) r1
            boolean r1 = r1.h(r0)
            return r1
    }

    public void createInstance() {
            r13 = this;
            boolean r0 = p202ja.C5107c.g()     // Catch: java.lang.Exception -> L3f
            if (r0 == 0) goto L41
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L3f
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.download.b r2 = new com.apple.android.music.download.b     // Catch: java.lang.Exception -> L3f
            r2.<init>()     // Catch: java.lang.Exception -> L3f
            boolean r3 = p202ja.J.h()     // Catch: java.lang.Exception -> L3f
            com.apple.android.mediaservices.javanative.utils.SVErrorReporter$SVErrorReporterPtr r4 = com.apple.android.music.AppleMusicApplication.a.b()     // Catch: java.lang.Exception -> L3f
            boolean r5 = p202ja.Y.o()     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.AppleMusicApplication$d r6 = r0.f37877L     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.X0 r7 = new com.apple.android.music.X0     // Catch: java.lang.Exception -> L3f
            r7.<init>()     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.V0 r8 = new com.apple.android.music.V0     // Catch: java.lang.Exception -> L3f
            r8.<init>()     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.U0 r9 = new com.apple.android.music.U0     // Catch: java.lang.Exception -> L3f
            r9.<init>()     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.W0 r10 = new com.apple.android.music.W0     // Catch: java.lang.Exception -> L3f
            r10.<init>()     // Catch: java.lang.Exception -> L3f
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin r11 = com.apple.android.music.AppleMusicApplication.a.d()     // Catch: java.lang.Exception -> L3f
            com.apple.android.medialibrary.library.a.Z(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L3f
            goto L84
        L3f:
            r0 = move-exception
            goto L81
        L41:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L3f
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.download.b r2 = new com.apple.android.music.download.b     // Catch: java.lang.Exception -> L3f
            r2.<init>()     // Catch: java.lang.Exception -> L3f
            boolean r3 = p202ja.J.h()     // Catch: java.lang.Exception -> L3f
            boolean r5 = p202ja.Y.o()     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.AppleMusicApplication$d r6 = r0.f37877L     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.X0 r7 = new com.apple.android.music.X0     // Catch: java.lang.Exception -> L3f
            r7.<init>()     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.V0 r8 = new com.apple.android.music.V0     // Catch: java.lang.Exception -> L3f
            r8.<init>()     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.U0 r9 = new com.apple.android.music.U0     // Catch: java.lang.Exception -> L3f
            r9.<init>()     // Catch: java.lang.Exception -> L3f
            com.apple.android.music.W0 r10 = new com.apple.android.music.W0     // Catch: java.lang.Exception -> L3f
            r10.<init>()     // Catch: java.lang.Exception -> L3f
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin r11 = com.apple.android.music.AppleMusicApplication.a.d()     // Catch: java.lang.Exception -> L3f
            com.apple.android.medialibrary.library.a r0 = com.apple.android.medialibrary.library.a.f37766E     // Catch: java.lang.Exception -> L3f
            java.lang.Class<com.apple.android.medialibrary.library.a> r12 = com.apple.android.medialibrary.library.a.class
            monitor-enter(r12)     // Catch: java.lang.Exception -> L3f
            r4 = 0
            com.apple.android.medialibrary.library.a.Z(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L7f
            monitor-exit(r12)     // Catch: java.lang.Exception -> L3f
            goto L84
        L7d:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L7f
            throw r0     // Catch: java.lang.Exception -> L3f
        L7f:
            r0 = move-exception
            goto L7d
        L81:
            r0.getMessage()
        L84:
            r13.removeEmptyState()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r13 = r13.libraryProgressLoaderVisibileLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r13.postValue(r0)
            return
    }

    public androidx.lifecycle.MutableLiveData<java.lang.String> getButtonTextLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.buttonTextLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getButtonVisibleLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.buttonVisibleLiveData
            return r0
    }

    public android.content.Context getContext() {
            r0 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            return r0
    }

    public java.lang.String getDeterminateLoaderText() {
            r0 = this;
            java.lang.String r0 = r0.determinateLoaderText
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.String> getErrorDescriptionTextLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.errorDescriptionTextLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.String> getErrorTitleTextLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.errorTitleTextLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getErrorTitleVisibleLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.errorTitleVisibleLiveData
            return r0
    }

    public java.lang.String getFinishingUpLoaderText() {
            r0 = this;
            java.lang.String r0 = r0.finishingUpLoaderText
            return r0
    }

    public java.lang.String getInitialLoaderText() {
            r0 = this;
            java.lang.String r0 = r0.initialLoaderText
            return r0
    }

    public com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent getLatestUpdateEvent() {
            r0 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = r0.latestUpdateEvent
            return r0
    }

    public int getLayoutId() {
            r0 = this;
            r0 = 2131559417(0x7f0d03f9, float:1.8744177E38)
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Integer> getLibraryProgressLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.libraryProgressLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getLibraryProgressLoaderVisibileLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.libraryProgressLoaderVisibileLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getLibraryProgressLoaderisIndeterminateLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.libraryProgressLoaderisIndeterminateLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.String> getLibraryProgressTextLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.libraryProgressTextLiveData
            return r0
    }

    public java.lang.String getLoadingErrorTitle() {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            java.util.Objects.toString(r0)
            r1.isInitialImport()
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L28
            boolean r0 = r1.isInitialImport()
            if (r0 == 0) goto L23
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.results.h r0 = r0.f37792v
            java.lang.String r1 = r1.getErrorTitleDueToInitialLoad(r0)
            return r1
        L23:
            java.lang.String r1 = r1.getErrorMessageDueToUpdateLibrary()
            return r1
        L28:
            r0 = 2132018649(0x7f1405d9, float:1.967561E38)
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Integer> getMediaLibraryInitializeTypeLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.mediaLibraryInitializeTypeLiveData
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getOfflineBannerVisible() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.offlineBannerVisible
            return r0
    }

    public android.content.res.Resources getResources() {
            r0 = this;
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            return r0
    }

    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> getShowErrorLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.showErrorLiveData
            return r0
    }

    public java.lang.String getStatusTextToDisplay(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r3) {
            r2 = this;
            int[] r0 = com.apple.android.music.library.LibraryBaseViewModel.c.f43666b
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 1
            r1 = 2132018680(0x7f1405f8, float:1.9675673E38)
            if (r3 == r0) goto L28
            r0 = 2
            if (r3 == r0) goto L20
            r0 = 3
            if (r3 == r0) goto L20
            r0 = 4
            if (r3 == r0) goto L18
            goto L1b
        L18:
            r2.showLibraryLoadingError()
        L1b:
            java.lang.String r2 = r2.getString(r1)
            return r2
        L20:
            r3 = 2132018679(0x7f1405f7, float:1.9675671E38)
            java.lang.String r2 = r2.getString(r3)
            return r2
        L28:
            java.lang.String r2 = r2.getString(r1)
            return r2
    }

    public java.lang.String getString(int r1) {
            r0 = this;
            android.content.Context r0 = r0.getContext()
            java.lang.String r0 = r0.getString(r1)
            return r0
    }

    public java.lang.String getString(int r1, java.lang.Object... r2) {
            r0 = this;
            android.content.Context r0 = r0.getContext()
            java.lang.String r0 = r0.getString(r1, r2)
            return r0
    }

    public com.apple.android.music.viewmodel.SingleLiveEventObservable getUpdateToolBarView() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.updateToolBarView
            return r0
    }

    public void hideProgressBars() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.libraryProgressLoaderVisibileLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.postValue(r0)
            return
    }

    public void hideRefreshAnimation() {
            r0 = this;
            return
    }

    public void init(com.apple.android.music.viewmodel.b r1, com.apple.android.music.viewmodel.c r2, com.apple.android.music.viewmodel.b r3) {
            r0 = this;
            r0.activityLevelAttributesReaderWriterInterface = r1
            r0.notifyActivityOfChanges = r2
            r0.parentFragmentAttributesReaderWriterInterface = r3
            return
    }

    public void initErrorLayout() {
            r1 = this;
            r1.hideProgressBars()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.showErrorLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
            return
    }

    public abstract void initializePage();

    public boolean isInitialImport(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r1) {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r1 == r0) goto Le
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS
            if (r1 == r0) goto Le
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED
            if (r1 == r0) goto Le
            r0 = 1
            return r0
        Le:
            r0 = 0
            return r0
    }

    public void observeForLibraryUpdateEvents() {
            r3 = this;
            Xh.c r0 = com.apple.android.medialibrary.library.a.f37767F
            Ea.m r1 = new Ea.m
            r2 = 5
            r1.<init>(r3, r2)
            r0.getClass()
            Kh.o r2 = new Kh.o
            r2.<init>(r0, r1)
            J3.w r0 = new J3.w
            r1 = 4
            r0.<init>(r1)
            com.apple.android.music.common.D0 r1 = new com.apple.android.music.common.D0
            r1.<init>()
            com.apple.android.music.common.D0$a r1 = r1.a()
            Hh.i r0 = r2.j(r0, r1)
            Ah.a r3 = r3.compositeDisposable
            r3.c(r0)
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            r0 = 0
            r1.parentFragmentAttributesReaderWriterInterface = r0
            r1.activityLevelAttributesReaderWriterInterface = r0
            r1.notifyActivityOfChanges = r0
            return
    }

    public void onEventMainThread(com.apple.android.music.events.ConnectedToNetworkEvent r3) {
            r2 = this;
            boolean r3 = r2.isReinitializeLibraryPending
            r0 = 1
            java.lang.String r1 = "LF_NetworkEvent"
            if (r3 == 0) goto L13
            r3 = 0
            r2.isReinitializeLibraryPending = r3
            java.lang.String r3 = "recoverLibraryFromStateError: "
            p080dc.c.d(r1, r3, r0)
            r2.recoverLibraryFromStateError()
            return
        L13:
            boolean r3 = A.b.g()
            if (r3 == 0) goto L26
            Qb.a r3 = Qb.a.f15781a
            r3.getClass()
            boolean r3 = Qb.a.j()
            if (r3 != 0) goto L25
            goto L26
        L25:
            return
        L26:
            java.lang.String r3 = "onStart: "
            p080dc.c.d(r1, r3, r0)
            r2.onStart()
            return
    }

    public void onEventMainThread(com.apple.android.music.library.fragments.LibraryFragment.ReinitializeLibraryUpdateEvent r3) {
            r2 = this;
            java.lang.String r3 = "RecoverFromError: "
            r0 = 0
            java.lang.String r1 = "LF_ReInitEvent"
            p080dc.c.d(r1, r3, r0)
            r2.recoverLibraryFromStateError()
            return
    }

    public void onMediaLibraryStateUpdate(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r3) {
            r2 = this;
            java.util.Objects.toString(r3)
            boolean r0 = r2.isInitialImport(r3)
            if (r0 == 0) goto L18
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r3 != r0) goto Le
            goto L18
        Le:
            java.lang.String r3 = r2.getStatusTextToDisplay(r3)
            r0 = 0
            r1 = 1
            r2.updateMainLoader(r1, r3, r0)
            return
        L18:
            r2.hideProgressBars()
            return
    }

    public void onStart() {
            r0 = this;
            r0.observeForLibraryUpdateEvents()
            return
    }

    public void onStop() {
            r1 = this;
            r0 = 0
            r1.latestUpdateEvent = r0
            r1.determinateLoaderText = r0
            r1.finishingUpLoaderText = r0
            r1.initialLoaderText = r0
            Ah.a r1 = r1.compositeDisposable
            r1.d()
            return
    }

    public void onUpdateLibraryEvent(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r5) {
            r4 = this;
            int r0 = r5.f37761a
            if (r0 != 0) goto L5
            goto L5d
        L5:
            r1 = 50
            if (r0 == r1) goto Lb
            r4.latestUpdateEvent = r5
        Lb:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            java.util.Objects.toString(r0)
            r4.isInitialImport(r0)
            boolean r2 = r4.isInitialImport(r0)
            int r3 = r5.f37761a
            if (r2 == 0) goto L47
            if (r3 == r1) goto L2b
            switch(r3) {
                case 61: goto L27;
                case 62: goto L3b;
                case 63: goto L3b;
                default: goto L26;
            }
        L26:
            goto L3b
        L27:
            r4.showContent()
            goto L3b
        L2b:
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r1 = r1.E()
            if (r1 == 0) goto L3b
            r4.removeEmptyState()
            return
        L3b:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r0 != r1) goto L43
            r4.showLibraryLoadingError()
            return
        L43:
            r4.updateMainLoaderWithEvent(r5)
            return
        L47:
            r5 = 30
            if (r3 == r5) goto L70
            r5 = 31
            if (r3 == r5) goto L69
            if (r3 == r1) goto L6c
            r5 = 51
            if (r3 == r5) goto L6c
            r5 = 60
            if (r3 == r5) goto L62
            r5 = 61
            if (r3 == r5) goto L5e
        L5d:
            return
        L5e:
            r4.updateToolBarView()
            return
        L62:
            r4.showContent()
            r4.updateToolBarView()
            return
        L69:
            r4.showContent()
        L6c:
            r4.hideProgressBars()
            return
        L70:
            r4.showContent()
            r4.updateToolBarView()
            return
    }

    public void populateErrorView(com.apple.android.medialibrary.results.SVMediaError.a r7, boolean r8, boolean r9, boolean r10) {
            r6 = this;
            java.util.Objects.toString(r7)
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r6.setDisplayOfflineBanner(r0)
            r0 = 2132018326(0x7f140496, float:1.9674955E38)
            r2 = 2132018325(0x7f140495, float:1.9674953E38)
            if (r9 == 0) goto L49
            if (r8 == 0) goto L2c
            r7 = 1
            r6.setDisplayOfflineBanner(r7)
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorTitleTextLiveData
            java.lang.String r8 = r6.getString(r0)
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorDescriptionTextLiveData
            java.lang.String r8 = r6.getString(r2)
            r7.postValue(r8)
            goto L41
        L2c:
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorTitleTextLiveData
            r8 = 2132018331(0x7f14049b, float:1.9674966E38)
            java.lang.String r8 = r6.getString(r8)
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorDescriptionTextLiveData
            java.lang.String r8 = r6.getString(r2)
            r7.postValue(r8)
        L41:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r6 = r6.buttonVisibleLiveData
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r6.postValue(r7)
            return
        L49:
            com.apple.android.medialibrary.results.SVMediaError$a r9 = com.apple.android.medialibrary.results.SVMediaError.a.DeviceOutOfMemory
            java.lang.String r3 = " "
            if (r7 == r9) goto L164
            com.apple.android.medialibrary.results.SVMediaError$a r9 = com.apple.android.medialibrary.results.SVMediaError.a.ImportFileError
            if (r7 != r9) goto L55
            goto L164
        L55:
            com.apple.android.medialibrary.library.MediaLibrary r9 = com.apple.android.medialibrary.library.a.d0()
            r4 = 2132018683(0x7f1405fb, float:1.967568E38)
            r5 = 2132018682(0x7f1405fa, float:1.9675678E38)
            if (r9 == 0) goto L69
            com.apple.android.medialibrary.results.SVMediaError$a r9 = com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceSessionNotInitialized
            if (r7 == r9) goto L69
            com.apple.android.medialibrary.results.SVMediaError$a r9 = com.apple.android.medialibrary.results.SVMediaError.a.Unknown
            if (r7 != r9) goto La4
        L69:
            if (r8 != 0) goto La4
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r7 = r6.errorTitleVisibleLiveData
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.postValue(r8)
            boolean r7 = r6.isInitialImport()
            if (r7 == 0) goto L85
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorDescriptionTextLiveData
            r8 = 2132018652(0x7f1405dc, float:1.9675617E38)
            java.lang.String r8 = r6.getString(r8)
            r7.postValue(r8)
            goto L8e
        L85:
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorDescriptionTextLiveData
            java.lang.String r8 = r6.getString(r5)
            r7.postValue(r8)
        L8e:
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.buttonTextLiveData
            java.lang.String r8 = r6.getString(r4)
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r7 = r6.buttonVisibleLiveData
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r6 = r6.mediaLibraryInitializeTypeLiveData
            r6.postValue(r1)
            return
        La4:
            if (r8 == 0) goto Ldf
            boolean r7 = r6.canLoadContent()
            if (r7 == 0) goto Lbf
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorTitleTextLiveData
            java.lang.String r8 = r6.getString(r0)
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorDescriptionTextLiveData
            java.lang.String r8 = r6.getString(r2)
            r7.postValue(r8)
            goto Ld7
        Lbf:
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorTitleTextLiveData
            r8 = 2132018664(0x7f1405e8, float:1.9675641E38)
            java.lang.String r8 = r6.getString(r8)
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorDescriptionTextLiveData
            r8 = 2132018653(0x7f1405dd, float:1.9675619E38)
            java.lang.String r8 = r6.getString(r8)
            r7.postValue(r8)
        Ld7:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r6 = r6.buttonVisibleLiveData
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r6.postValue(r7)
            return
        Ldf:
            com.apple.android.medialibrary.results.SVMediaError$a r8 = com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceSagaAddComputerError
            if (r7 != r8) goto L115
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r7 = r6.errorTitleVisibleLiveData
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r7.postValue(r8)
            com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r7 = r7.f37779h
            java.util.Objects.toString(r7)
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorTitleTextLiveData
            r8 = 2132018243(0x7f140443, float:1.9674787E38)
            java.lang.String r8 = r6.getString(r8)
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorDescriptionTextLiveData
            r8 = 2132018242(0x7f140442, float:1.9674785E38)
            java.lang.String r8 = r6.getString(r8)
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r6 = r6.buttonVisibleLiveData
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r6.postValue(r7)
            return
        L115:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r8 = r6.errorTitleVisibleLiveData
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r8.postValue(r9)
            androidx.lifecycle.MutableLiveData<java.lang.String> r8 = r6.errorDescriptionTextLiveData
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = r6.getString(r5)
            r9.append(r0)
            r9.append(r3)
            int r7 = r7.a()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r0 = 2132019961(0x7f140af9, float:1.9678272E38)
            java.lang.String r7 = r6.getString(r0, r7)
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            r8.postValue(r7)
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.buttonTextLiveData
            java.lang.String r8 = r6.getString(r4)
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r7 = r6.buttonVisibleLiveData
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r6 = r6.mediaLibraryInitializeTypeLiveData
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            r6.postValue(r7)
            return
        L164:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r7 = r6.errorTitleVisibleLiveData
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.errorDescriptionTextLiveData
            r8 = 2132018685(0x7f1405fd, float:1.9675684E38)
            java.lang.String r8 = r6.getString(r8)
            java.lang.String r8 = r8.concat(r3)
            r9 = 2132018308(0x7f140484, float:1.9674919E38)
            java.lang.String r9 = r6.getString(r9)
            java.lang.String r8 = r8.concat(r9)
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.String> r7 = r6.buttonTextLiveData
            r8 = 2132018681(0x7f1405f9, float:1.9675676E38)
            java.lang.String r8 = r6.getString(r8)
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r7 = r6.buttonVisibleLiveData
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r7.postValue(r8)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r6 = r6.mediaLibraryInitializeTypeLiveData
            r6.postValue(r1)
            return
    }

    public void recoverLibraryFromStateError() {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            java.lang.String r1 = "LVM"
            r2 = 1
            if (r0 == 0) goto L25
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "recoverLibraryFromStateError/ "
            r0.<init>(r3)
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            boolean r3 = r3.E()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            p080dc.c.d(r1, r0, r2)
            goto L2a
        L25:
            java.lang.String r0 = "recoverLibraryFromStateError/ MediaLibrary instance is still NULL"
            p080dc.c.d(r1, r0, r2)
        L2a:
            boolean r0 = r4.canLoadContent()
            if (r0 != 0) goto L3f
            r4.isReinitializeLibraryPending = r2
            boolean r0 = F9.o.t()
            if (r0 != 0) goto L3b
            r4.showErrorView(r2)
        L3b:
            r4.displayNoInternetMessageInBanner()
            return
        L3f:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L49
            r4.updateLibrary()
            return
        L49:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L63
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            long r0 = r0.q0()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L63
            r4.updateLibrary()
            return
        L63:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            com.apple.android.medialibrary.results.h r1 = r1.f37792v
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r0 != r2) goto L97
            if (r1 == 0) goto L97
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.E()
            if (r0 == 0) goto L89
            r4.reinitializeLibrary()
            return
        L89:
            com.apple.android.medialibrary.results.h$a r0 = com.apple.android.medialibrary.results.h.a.InitialLoadItemsFailed
            com.apple.android.medialibrary.results.h$a r1 = r1.f37822a
            if (r1 != r0) goto L93
            r4.resetAndInitializeLibrary()
            return
        L93:
            r4.updateLibrary()
            return
        L97:
            r4.updateLibrary()
            return
    }

    public void refreshLoadingStatusBanner(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1) {
            r0 = this;
            return
    }

    public void reinitializeLibrary() {
            r5 = this;
            r5.removeEmptyState()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r5.libraryProgressLoaderVisibileLiveData
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.postValue(r1)
            zh.m r0 = r5.getReinitializeInstanceSingle()
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            J4.Z r1 = new J4.Z
            r2 = 5
            r1.<init>(r5, r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            G8.p r3 = new G8.p
            r4 = 6
            r3.<init>(r5, r4)
            r2.f40435a = r3
            com.apple.android.music.common.D0$a r5 = r2.a()
            r0.j(r1, r5)
            return
    }

    public void removeEmptyState() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.showErrorLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.postValue(r0)
            return
    }

    public void resetAndInitializeLibrary() {
            r5 = this;
            zh.m r0 = r5.getRefreshInstanceSingle()
            zh.l r1 = p502yh.a.a()
            Mh.m r0 = r0.i(r1)
            G8.l r1 = new G8.l
            r2 = 4
            r1.<init>(r5, r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            J4.Y r3 = new J4.Y
            r4 = 8
            r3.<init>(r5, r4)
            r2.f40435a = r3
            com.apple.android.music.common.D0$a r5 = r2.a()
            r0.j(r1, r5)
            return
    }

    public void restoreDisplayOfflineBanner() {
            r1 = this;
            boolean r0 = r1.defaultOfflineBannerVisibility
            r1.setDisplayOfflineBanner(r0)
            return
    }

    public void setDefaultOfflineBannerVisibility(boolean r1) {
            r0 = this;
            r0.defaultOfflineBannerVisibility = r1
            return
    }

    public void showContent() {
            r5 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r1 = 0
            if (r0 == 0) goto L56
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r0.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IDLE
            if (r2 != r3) goto L10
            goto L56
        L10:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            java.lang.String r4 = "InitPage "
            if (r2 != r3) goto L4d
            boolean r2 = r0.E()
            if (r2 != 0) goto L4d
            com.apple.android.medialibrary.results.SVMediaError r2 = r0.f37782k
            if (r2 == 0) goto L44
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r2.code()
            com.apple.android.medialibrary.results.SVMediaError$a r3 = com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceSagaAddComputerError
            if (r0 != r3) goto L2c
            r5.showErrorView(r3)
            goto L3b
        L2c:
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r2.code()
            com.apple.android.medialibrary.results.SVMediaError$a r3 = com.apple.android.medialibrary.results.SVMediaError.a.DeviceOutOfMemory
            if (r0 != r3) goto L38
            r5.showErrorView(r3)
            goto L3b
        L38:
            r5.showErrorView(r1)
        L3b:
            com.apple.android.medialibrary.results.SVMediaError$a r5 = r2.code()
            java.lang.String r4 = r5.toString()
            goto L5d
        L44:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            java.util.Objects.toString(r0)
            r5.initializePage()
            goto L5d
        L4d:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            java.util.Objects.toString(r0)
            r5.initializePage()
            goto L5d
        L56:
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceSessionNotInitialized
            r5.showErrorView(r0)
            java.lang.String r4 = "CloudServiceSessionNotInitialized"
        L5d:
            java.lang.String r5 = "LF_SC"
            p080dc.c.d(r5, r4, r1)
            return
    }

    public void showEmptyState(boolean r4) {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.showErrorView(r4, r2, r0, r1)
            return
    }

    public void showErrorView(com.apple.android.medialibrary.results.SVMediaError.a r2) {
            r1 = this;
            java.util.Objects.toString(r2)
            r0 = 0
            r1.showErrorView(r0, r2, r0, r0)
            return
    }

    public void showErrorView(boolean r3) {
            r2 = this;
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            r1 = 0
            r2.showErrorView(r3, r0, r1, r1)
            return
    }

    public void showErrorView(boolean r1, com.apple.android.medialibrary.results.SVMediaError.a r2, boolean r3, boolean r4) {
            r0 = this;
            r0.initErrorLayout()
            r0.populateErrorView(r2, r1, r3, r4)
            return
    }

    public void showExpiredTokenErrorView() {
            r3 = this;
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            r1 = 1
            r2 = 0
            r3.showErrorView(r2, r0, r2, r1)
            return
    }

    public void showRefreshAnimation() {
            r0 = this;
            return
    }

    public void updateLibrary() {
            r5 = this;
            r5.hideLibraryUpdateBanner()
            r0 = 1
            r5.isRefreshingLibrary = r0
            r5.showRefreshAnimation()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            com.apple.android.medialibrary.library.MediaLibrary$g r1 = com.apple.android.medialibrary.library.MediaLibrary.g.UserInitiatedPoll
            J4.P0 r2 = new J4.P0
            r3 = 2
            r2.<init>(r5, r3)
            G8.r r3 = new G8.r
            r4 = 6
            r3.<init>(r5, r4)
            r0.l(r1, r2, r3)
            return
    }

    public void updateMainLoader(boolean r2, java.lang.String r3, int r4) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r1.libraryProgressLoaderisIndeterminateLiveData
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.postValue(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r1.libraryProgressLoaderVisibileLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.postValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r2 = r1.libraryProgressLiveData
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2.postValue(r4)
            androidx.lifecycle.MutableLiveData<java.lang.String> r1 = r1.libraryProgressTextLiveData
            r1.postValue(r3)
            return
    }

    public void updateMainLoaderWithEvent(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r5) {
            r4 = this;
            if (r5 == 0) goto L77
            r0 = 0
            r1 = 1
            int r2 = r5.f37761a
            if (r2 == r1) goto L65
            r3 = 2
            if (r2 == r3) goto L65
            r3 = 3
            if (r2 == r3) goto L65
            r3 = 12
            if (r2 == r3) goto L54
            r3 = 19
            if (r2 == r3) goto L2b
            r3 = 50
            if (r2 == r3) goto L27
            r3 = 51
            if (r2 == r3) goto L27
            switch(r2) {
                case 22: goto L54;
                case 23: goto L54;
                case 24: goto L54;
                default: goto L21;
            }
        L21:
            com.apple.android.medialibrary.results.SVMediaError r4 = r5.f37762b
            java.util.Objects.toString(r4)
            return
        L27:
            r4.showLibraryLoadingError()
            return
        L2b:
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1 = r4.latestUpdateEvent
            int r1 = r1.f37761a
            r2 = 22
            if (r1 != r2) goto L34
            goto L77
        L34:
            y6.b r5 = (p492y6.b) r5
            double r1 = r5.f84880d
            int r5 = (int) r1
            java.lang.String r1 = r4.determinateLoaderText
            if (r1 != 0) goto L4a
            r1 = 2132018684(0x7f1405fc, float:1.9675682E38)
            java.lang.String r1 = r4.getString(r1)
            r4.determinateLoaderText = r1
            r4.updateMainLoader(r0, r1, r5)
            return
        L4a:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r4 = r4.libraryProgressLiveData
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.postValue(r5)
            return
        L54:
            java.lang.String r5 = r4.finishingUpLoaderText
            if (r5 != 0) goto L77
            r5 = 2132018678(0x7f1405f6, float:1.967567E38)
            java.lang.String r5 = r4.getString(r5)
            r4.finishingUpLoaderText = r5
            r4.updateMainLoader(r1, r5, r0)
            return
        L65:
            java.lang.String r5 = r4.initialLoaderText
            if (r5 != 0) goto L72
            r5 = 2132018680(0x7f1405f8, float:1.9675673E38)
            java.lang.String r5 = r4.getString(r5)
            r4.initialLoaderText = r5
        L72:
            java.lang.String r5 = r4.initialLoaderText
            r4.updateMainLoader(r1, r5, r0)
        L77:
            return
    }
}
