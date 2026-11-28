package com.apple.android.music.common;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p017Ah.C0135a;
import p195J3.C2460I;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4124r0;
import p313Oj.AbstractC4538e;
import p324P9.C4589a;
import p324P9.C4594f;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StoreResponseViewModel<T> extends BaseViewModel {
    private static final String TAG = "StoreResponseViewModel";
    protected C0135a compositeDisposable;
    protected MutableLiveData<Boolean> mShowLoaderData;
    protected String mainDataMetricsPageUrl;
    protected PageRenderEvent metricsPageRenderEvent;
    private MutableLiveData<C11590T0<T>> pageResponse;
    private InterfaceC4124r0 socialJob;

    /* JADX INFO: renamed from: com.apple.android.music.common.StoreResponseViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C11586a implements InterfaceC21233l<C4589a, Unit> {
        public C11586a() {
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(C4589a c4589a) {
            C4589a c4589a2 = c4589a;
            if (c4589a2 == null) {
                return Unit.f64582a;
            }
            if (c4589a2.f15516a == EnumC15618e.SOCIAL_ONBOARDED_CHANGED) {
                StoreResponseViewModel.this.forceReloadForSocialBadging();
            }
            return Unit.f64582a;
        }
    }

    public StoreResponseViewModel(PageRenderEvent pageRenderEvent) {
        this.socialJob = null;
        init(pageRenderEvent);
    }

    public static Context getContext() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15193a();
    }

    private void init(PageRenderEvent pageRenderEvent) {
        this.metricsPageRenderEvent = pageRenderEvent;
        this.pageResponse = new MutableLiveData<>();
        this.mShowLoaderData = new MutableLiveData<>();
        C7858c c7858c = C4087Y.f13770a;
        AbstractC4538e dispatcher = C6890q.f23247a;
        C19981l.m26525g(dispatcher, "dispatcher");
        this.socialJob = C4594f.m6897b(C4054H.m6142a(dispatcher), new C11586a());
    }

    public void forceReloadForSocialBadging() {
        getPageResponse().setValue(null);
        reload();
    }

    public C0135a getCompositeDisposable() {
        Objects.toString(this.compositeDisposable);
        C0135a c0135a = this.compositeDisposable;
        if (c0135a == null || c0135a.f464b) {
            this.compositeDisposable = new C0135a();
        }
        return this.compositeDisposable;
    }

    public String getMainDataMetricsPageUrl() {
        return this.mainDataMetricsPageUrl;
    }

    public MutableLiveData<C11590T0<T>> getPageResponse() {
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

    public void observeOnShowLoaderData(InterfaceC9131C interfaceC9131C, InterfaceC9141K<Boolean> interfaceC9141K) {
        this.mShowLoaderData.observe(interfaceC9131C, interfaceC9141K);
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        C0135a c0135a = this.compositeDisposable;
        if (c0135a != null) {
            c0135a.m319g();
            this.compositeDisposable.m317d();
        }
        InterfaceC4124r0 interfaceC4124r0 = this.socialJob;
        if (interfaceC4124r0 != null) {
            C2460I.m3873a(interfaceC4124r0, "Stop listening to Social Onboarded events.");
            this.socialJob = null;
        }
    }

    public void prepareStoreData() {
        if (canLoadContent()) {
            return;
        }
        getPageResponse().setValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
    }

    public void reload() {
        prepareStoreData();
    }

    public String getString(int i10) {
        return getContext().getString(i10);
    }

    public StoreResponseViewModel(PageRenderEvent pageRenderEvent, InterfaceC15614a interfaceC15614a, InterfaceC15614a interfaceC15614a2, LibraryViewModel libraryViewModel, InterfaceC15616c interfaceC15616c) {
        super(interfaceC15614a, interfaceC15614a2, libraryViewModel, interfaceC15616c);
        this.socialJob = null;
        init(pageRenderEvent);
    }

    public StoreResponseViewModel(InterfaceC15614a interfaceC15614a, InterfaceC15614a interfaceC15614a2, LibraryViewModel libraryViewModel, InterfaceC15616c interfaceC15616c) {
        super(interfaceC15614a, interfaceC15614a2, libraryViewModel, interfaceC15616c);
        this.socialJob = null;
        init(null);
    }
}
