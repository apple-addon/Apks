package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StoreResponseViewModel<T> extends com.apple.android.music.common.BaseViewModel {
    private static final java.lang.String TAG = "StoreResponseViewModel";
    protected Ah.a compositeDisposable;
    protected androidx.lifecycle.MutableLiveData<java.lang.Boolean> mShowLoaderData;
    protected java.lang.String mainDataMetricsPageUrl;
    protected com.apple.android.music.figarometrics.events.PageRenderEvent metricsPageRenderEvent;
    private androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<T>> pageResponse;
    private Nj.InterfaceC1721r0 socialJob;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p308oi.l<P9.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.StoreResponseViewModel f40661a;

        public a(com.apple.android.music.common.StoreResponseViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f40661a = r1
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(P9.a r2) {
                r1 = this;
                P9.a r2 = (P9.a) r2
                if (r2 != 0) goto L7
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L7:
                com.apple.android.music.viewmodel.e r0 = com.apple.android.music.viewmodel.e.SOCIAL_ONBOARDED_CHANGED
                com.apple.android.music.viewmodel.e r2 = r2.f15327a
                if (r2 != r0) goto L12
                com.apple.android.music.common.StoreResponseViewModel r1 = r1.f40661a
                r1.forceReloadForSocialBadging()
            L12:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public StoreResponseViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.socialJob = r0
            r1.init(r2)
            return
    }

    public StoreResponseViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r1, com.apple.android.music.viewmodel.a r2, com.apple.android.music.viewmodel.a r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.viewmodel.c r5) {
            r0 = this;
            r0.<init>(r2, r3, r4, r5)
            r2 = 0
            r0.socialJob = r2
            r0.init(r1)
            return
    }

    public StoreResponseViewModel(com.apple.android.music.viewmodel.a r1, com.apple.android.music.viewmodel.a r2, com.apple.android.music.library2.LibraryViewModel r3, com.apple.android.music.viewmodel.c r4) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            r1 = 0
            r0.socialJob = r1
            r0.init(r1)
            return
    }

    public static android.content.Context getContext() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            return r0
    }

    private void init(com.apple.android.music.figarometrics.events.PageRenderEvent r2) {
            r1 = this;
            r1.metricsPageRenderEvent = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.pageResponse = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.mShowLoaderData = r2
            Xj.c r2 = Nj.Y.f13596a
            Oj.e r2 = Uj.q.f22955a
            java.lang.String r0 = "dispatcher"
            kotlin.jvm.internal.l.g(r2, r0)
            Uj.d r2 = Nj.H.a(r2)
            com.apple.android.music.common.StoreResponseViewModel$a r0 = new com.apple.android.music.common.StoreResponseViewModel$a
            r0.<init>(r1)
            Nj.J0 r2 = P9.f.b(r2, r0)
            r1.socialJob = r2
            return
    }

    public void forceReloadForSocialBadging() {
            r2 = this;
            androidx.lifecycle.MutableLiveData r0 = r2.getPageResponse()
            r1 = 0
            r0.setValue(r1)
            r2.reload()
            return
    }

    public Ah.a getCompositeDisposable() {
            r1 = this;
            Ah.a r0 = r1.compositeDisposable
            java.util.Objects.toString(r0)
            Ah.a r0 = r1.compositeDisposable
            if (r0 == 0) goto Ld
            boolean r0 = r0.f492b
            if (r0 == 0) goto L14
        Ld:
            Ah.a r0 = new Ah.a
            r0.<init>()
            r1.compositeDisposable = r0
        L14:
            Ah.a r1 = r1.compositeDisposable
            return r1
    }

    public java.lang.String getMainDataMetricsPageUrl() {
            r0 = this;
            java.lang.String r0 = r0.mainDataMetricsPageUrl
            return r0
    }

    public androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<T>> getPageResponse() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<T>> r0 = r0.pageResponse
            return r0
    }

    public android.content.res.Resources getResources() {
            r0 = this;
            android.content.Context r0 = getContext()
            android.content.res.Resources r0 = r0.getResources()
            return r0
    }

    public java.lang.String getString(int r1) {
            r0 = this;
            android.content.Context r0 = getContext()
            java.lang.String r0 = r0.getString(r1)
            return r0
    }

    public java.lang.String getString(int r1, java.lang.Object... r2) {
            r0 = this;
            android.content.Context r0 = getContext()
            java.lang.String r0 = r0.getString(r1, r2)
            return r0
    }

    public void invalidate() {
            r1 = this;
            androidx.lifecycle.MutableLiveData r1 = r1.getPageResponse()
            r0 = 0
            r1.setValue(r0)
            return
    }

    public void observeOnShowLoaderData(androidx.lifecycle.C r1, androidx.lifecycle.K<java.lang.Boolean> r2) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.mShowLoaderData
            r0.observe(r1, r2)
            return
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
            r2 = this;
            super.onCleared()
            Ah.a r0 = r2.compositeDisposable
            if (r0 == 0) goto Lf
            r0.g()
            Ah.a r0 = r2.compositeDisposable
            r0.d()
        Lf:
            Nj.r0 r0 = r2.socialJob
            if (r0 == 0) goto L1b
            java.lang.String r1 = "Stop listening to Social Onboarded events."
            J3.I.a(r0, r1)
            r0 = 0
            r2.socialJob = r0
        L1b:
            return
    }

    public void prepareStoreData() {
            r3 = this;
            boolean r0 = r3.canLoadContent()
            if (r0 != 0) goto L15
            androidx.lifecycle.MutableLiveData r3 = r3.getPageResponse()
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            r2 = 0
            r0.<init>(r1, r2, r2)
            r3.setValue(r0)
        L15:
            return
    }

    public void reload() {
            r0 = this;
            r0.prepareStoreData()
            return
    }
}
