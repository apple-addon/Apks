package com.apple.android.music.download;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadingViewModel extends androidx.lifecycle.AndroidViewModel implements p398t8.c {
    private static final java.lang.String TAG = "DownloadingViewModel";
    private com.apple.android.music.common.w0 dataSource;
    public androidx.lifecycle.MutableLiveData<com.apple.android.music.common.w0> dataSourceMutableLiveData;
    public com.apple.android.music.viewmodel.DisposableEventObservable<java.lang.Boolean> goBack;
    boolean isBackActionPending;
    private Ah.b queryDownloadingItems;
    public androidx.lifecycle.MutableLiveData<java.lang.Boolean> showLoader;
    private com.apple.android.medialibrary.results.l svQueryResults;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43001a = null;

        static {
                t8.d[] r0 = p398t8.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.download.DownloadingViewModel.a.f43001a = r0
                t8.d r1 = p398t8.d.COMPLETE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.download.DownloadingViewModel.a.f43001a     // Catch: java.lang.NoSuchFieldError -> L1d
                t8.d r1 = p398t8.d.ERROR     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.download.DownloadingViewModel.a.f43001a     // Catch: java.lang.NoSuchFieldError -> L28
                t8.d r1 = p398t8.d.CANCEL     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.download.DownloadingViewModel.a.f43001a     // Catch: java.lang.NoSuchFieldError -> L33
                t8.d r1 = p398t8.d.SERVICE_COMPLETE_ALL_UI     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = com.apple.android.music.download.DownloadingViewModel.a.f43001a     // Catch: java.lang.NoSuchFieldError -> L3e
                t8.d r1 = p398t8.d.SERVICE_COMPLETE_ALL     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = com.apple.android.music.download.DownloadingViewModel.a.f43001a     // Catch: java.lang.NoSuchFieldError -> L49
                t8.d r1 = p398t8.d.SERVICE_CANCEL_ALL     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = com.apple.android.music.download.DownloadingViewModel.a.f43001a     // Catch: java.lang.NoSuchFieldError -> L54
                t8.d r1 = p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                return
        }
    }

    public DownloadingViewModel(android.app.Application r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.isBackActionPending = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.showLoader = r1
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.dataSourceMutableLiveData = r1
            com.apple.android.music.viewmodel.DisposableEventObservable r1 = new com.apple.android.music.viewmodel.DisposableEventObservable
            r1.<init>()
            r0.goBack = r1
            return
    }

    private com.apple.android.music.common.w0 cloneDataSource() {
            r1 = this;
            com.apple.android.music.common.w0 r0 = r1.dataSource
            com.apple.android.music.model.CollectionItemView r0 = r0.clone()
            com.apple.android.music.common.w0 r0 = (com.apple.android.music.common.w0) r0
            r1.dataSource = r0
            return r0
    }

    private android.content.Context getContext() {
            r0 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            return r0
    }

    public synchronized void finish() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.isBackActionPending     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L7
            monitor-exit(r2)
            return
        L7:
            r0 = 1
            r2.isBackActionPending = r0     // Catch: java.lang.Throwable -> L13
            com.apple.android.music.viewmodel.DisposableEventObservable<java.lang.Boolean> r0 = r2.goBack     // Catch: java.lang.Throwable -> L13
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L13
            r0.postValue(r1)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r2)
            return
        L13:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r0
    }

    @Override // p398t8.c
    public java.lang.String getIdForDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void loadDownloadingData() {
            r4 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r4.showLoader
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.postValue(r1)
            boolean r0 = F9.o.t()
            if (r0 != 0) goto L11
            r4.finish()
            return
        L11:
            com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c
            r1 = 0
            if (r0 == 0) goto L28
            java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
            java.lang.Object r0 = r0.get()
            com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
            if (r0 == 0) goto L28
            E8.e r0 = r0.f43008c
            G8.x r0 = r0.f3273f
            java.util.ArrayList r1 = r0.b()
        L28:
            java.util.Objects.toString(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r4.showLoader
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.postValue(r2)
            if (r1 != 0) goto L38
            r4.finish()
            return
        L38:
            com.apple.android.music.download.e r0 = new com.apple.android.music.download.e
            android.content.Context r2 = r4.getContext()
            r0.<init>()
            com.apple.android.music.download.d r3 = new com.apple.android.music.download.d
            r3.<init>()
            r3.f43041c = r2
            com.apple.android.music.download.c r2 = new com.apple.android.music.download.c
            r2.<init>(r3)
            r3.f43042d = r2
            r0.f43043c = r3
            com.apple.android.music.download.e$a r2 = new com.apple.android.music.download.e$a
            r2.<init>(r0, r1)
            r0.f43044d = r2
            r4.dataSource = r0
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.w0> r1 = r4.dataSourceMutableLiveData
            r1.postValue(r0)
            r4.tryRegisterDownloadListener()
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            super.onCleared()
            com.apple.android.music.download.controller.a.u(r1)
            com.apple.android.medialibrary.results.l r0 = r1.svQueryResults
            if (r0 == 0) goto Ld
            r0.release()
        Ld:
            Ah.b r1 = r1.queryDownloadingItems
            if (r1 == 0) goto L14
            r1.dispose()
        L14:
            return
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
            r0 = this;
            return
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onDownloadEventData(p398t8.b r1, java.lang.Object r2) {
            r0 = this;
            return
    }

    @Override // p398t8.c
    public void onDownloadProgressChanged(float r1) {
            r0 = this;
            return
    }

    @Override // p398t8.c
    public void onDownloadStateChanged(p398t8.b r5, p398t8.d r6) {
            r4 = this;
            com.apple.android.music.common.w0 r0 = r4.dataSource
            if (r0 != 0) goto L5
            goto L5e
        L5:
            if (r5 == 0) goto L4a
            r5.getId()
            java.util.Objects.toString(r6)
            int[] r0 = com.apple.android.music.download.DownloadingViewModel.a.f43001a
            int r1 = r6.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L1f
            r1 = 2
            if (r0 == r1) goto L1f
            r1 = 3
            if (r0 == r1) goto L1f
            goto L5e
        L1f:
            monitor-enter(r4)
            r4.cloneDataSource()     // Catch: java.lang.Throwable -> L41
            com.apple.android.music.common.w0 r0 = r4.dataSource     // Catch: java.lang.Throwable -> L41
            com.apple.android.music.download.e r0 = (com.apple.android.music.download.e) r0     // Catch: java.lang.Throwable -> L41
            long r1 = r5.f76163c     // Catch: java.lang.Throwable -> L41
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L41
            com.apple.android.music.download.e$a r3 = r0.f43044d     // Catch: java.lang.Throwable -> L45
            int r1 = r3.n(r1)     // Catch: java.lang.Throwable -> L45
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L41
            r5.getId()     // Catch: java.lang.Throwable -> L41
            r6.toString()     // Catch: java.lang.Throwable -> L41
            if (r1 <= 0) goto L43
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.w0> r5 = r4.dataSourceMutableLiveData     // Catch: java.lang.Throwable -> L41
            com.apple.android.music.common.w0 r6 = r4.dataSource     // Catch: java.lang.Throwable -> L41
            r5.postValue(r6)     // Catch: java.lang.Throwable -> L41
            goto L43
        L41:
            r5 = move-exception
            goto L48
        L43:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L41
            return
        L45:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L45
            throw r5     // Catch: java.lang.Throwable -> L41
        L48:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L41
            throw r5
        L4a:
            int[] r5 = com.apple.android.music.download.DownloadingViewModel.a.f43001a
            int r6 = r6.ordinal()
            r5 = r5[r6]
            r6 = 4
            if (r5 == r6) goto L6f
            r6 = 5
            if (r5 == r6) goto L6f
            r6 = 6
            if (r5 == r6) goto L6f
            r6 = 7
            if (r5 == r6) goto L5f
        L5e:
            return
        L5f:
            monitor-enter(r4)
            r4.cloneDataSource()     // Catch: java.lang.Throwable -> L6c
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.w0> r5 = r4.dataSourceMutableLiveData     // Catch: java.lang.Throwable -> L6c
            com.apple.android.music.common.w0 r6 = r4.dataSource     // Catch: java.lang.Throwable -> L6c
            r5.postValue(r6)     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6c
            return
        L6c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6c
            throw r5
        L6f:
            r4.finish()
            return
    }

    public void onSwiped(int r2, long r3) {
            r1 = this;
            monitor-enter(r1)
            r1.cloneDataSource()     // Catch: java.lang.Throwable -> L19
            com.apple.android.music.common.w0 r0 = r1.dataSource     // Catch: java.lang.Throwable -> L19
            com.apple.android.music.download.e r0 = (com.apple.android.music.download.e) r0     // Catch: java.lang.Throwable -> L19
            com.apple.android.music.model.BaseContentItem r2 = r0.n(r2, r3)     // Catch: java.lang.Throwable -> L19
            if (r2 == 0) goto L1b
            com.apple.android.music.download.controller.a.b(r2)     // Catch: java.lang.Throwable -> L19
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.w0> r2 = r1.dataSourceMutableLiveData     // Catch: java.lang.Throwable -> L19
            com.apple.android.music.common.w0 r3 = r1.dataSource     // Catch: java.lang.Throwable -> L19
            r2.postValue(r3)     // Catch: java.lang.Throwable -> L19
            goto L1b
        L19:
            r2 = move-exception
            goto L1d
        L1b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            return
        L1d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            throw r2
    }

    @Override // p398t8.c
    public boolean shouldReceiveDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void tryRegisterDownloadListener() {
            r2 = this;
            com.apple.android.music.common.w0 r0 = r2.dataSource
            if (r0 == 0) goto Le
            int r0 = r0.getItemCount()
            r1 = 1
            if (r0 <= r1) goto Le
            com.apple.android.music.download.controller.a.q(r2)
        Le:
            return
    }
}
