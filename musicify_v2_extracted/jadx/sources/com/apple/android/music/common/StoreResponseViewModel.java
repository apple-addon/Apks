package com.apple.android.music.common;

import Nj.InterfaceC1721r0;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.LibraryViewModel;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StoreResponseViewModel<T> extends BaseViewModel {
    private static final String TAG = "StoreResponseViewModel";
    protected Ah.a compositeDisposable;
    protected MutableLiveData<Boolean> mShowLoaderData;
    protected String mainDataMetricsPageUrl;
    protected PageRenderEvent metricsPageRenderEvent;
    private MutableLiveData<T0<T>> pageResponse;
    private InterfaceC1721r0 socialJob;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p308oi.l<P9.a, Unit> {
        public a() {
        }

        @Override // p308oi.l
        public final Unit invoke(P9.a aVar) {
            P9.a aVar2 = aVar;
            if (aVar2 == null) {
                return Unit.f62964a;
            }
            if (aVar2.f15327a == com.apple.android.music.viewmodel.e.SOCIAL_ONBOARDED_CHANGED) {
                StoreResponseViewModel.this.forceReloadForSocialBadging();
            }
            return Unit.f62964a;
        }
    }

    public StoreResponseViewModel(PageRenderEvent pageRenderEvent) {
        this.socialJob = null;
        init(pageRenderEvent);
    }

    public static Context getContext() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.a();
    }

    private void init(PageRenderEvent pageRenderEvent) {
        this.metricsPageRenderEvent = pageRenderEvent;
        this.pageResponse = new MutableLiveData<>();
        this.mShowLoaderData = new MutableLiveData<>();
        Xj.c cVar = Nj.Y.f13596a;
        Oj.e dispatcher = Uj.q.f22955a;
        kotlin.jvm.internal.l.g(dispatcher, "dispatcher");
        this.socialJob = P9.f.b(Nj.H.a(dispatcher), new a());
    }

    public void forceReloadForSocialBadging() {
        getPageResponse().setValue(null);
        reload();
    }

    public Ah.a getCompositeDisposable() {
        Objects.toString(this.compositeDisposable);
        Ah.a aVar = this.compositeDisposable;
        if (aVar == null || aVar.f492b) {
            this.compositeDisposable = new Ah.a();
        }
        return this.compositeDisposable;
    }

    public String getMainDataMetricsPageUrl() {
        return this.mainDataMetricsPageUrl;
    }

    public MutableLiveData<T0<T>> getPageResponse() {
        return this.pageResponse;
    }

    public Resources getResources() {
        return getContext().getResources();
    }

    public String getString(int i10, Object... objArr) {
        return getContext().getString(i10, objArr);
    }

    public void invalidate() {
        getPageResponse().setValue(null);
    }

    public void observeOnShowLoaderData(androidx.lifecycle.C c10, androidx.lifecycle.K<Boolean> k10) {
        this.mShowLoaderData.observe(c10, k10);
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        Ah.a aVar = this.compositeDisposable;
        if (aVar != null) {
            aVar.g();
            this.compositeDisposable.d();
        }
        InterfaceC1721r0 interfaceC1721r0 = this.socialJob;
        if (interfaceC1721r0 != null) {
            J3.I.a(interfaceC1721r0, "Stop listening to Social Onboarded events.");
            this.socialJob = null;
        }
    }

    public void prepareStoreData() {
        if (canLoadContent()) {
            return;
        }
        getPageResponse().setValue(new T0<>(U0.FAIL, null, null));
    }

    public void reload() {
        prepareStoreData();
    }

    public String getString(int i10) {
        return getContext().getString(i10);
    }

    public StoreResponseViewModel(PageRenderEvent pageRenderEvent, com.apple.android.music.viewmodel.a aVar, com.apple.android.music.viewmodel.a aVar2, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c cVar) {
        super(aVar, aVar2, libraryViewModel, cVar);
        this.socialJob = null;
        init(pageRenderEvent);
    }

    public StoreResponseViewModel(com.apple.android.music.viewmodel.a aVar, com.apple.android.music.viewmodel.a aVar2, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c cVar) {
        super(aVar, aVar2, libraryViewModel, cVar);
        this.socialJob = null;
        init(null);
    }
}
