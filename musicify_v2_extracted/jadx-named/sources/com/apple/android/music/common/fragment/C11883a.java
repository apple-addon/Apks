package com.apple.android.music.common.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.viewmodel.AbstractC12039a;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.ServerException;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15559g0;
import com.apple.android.music.utils.C15565i0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p083Dh.InterfaceC0870b;
import p083Dh.InterfaceC0873e;
import p087E.C0911a;
import p089E1.C0953M;
import p1000zh.AbstractC25927m;
import p137G7.C1573a;
import p167Hh.C1973f;
import p292Nj.C4101g;
import p324P9.C4589a;
import p389Sb.C6121p5;
import p465W7.C7420b;
import p658gc.C18715d;
import p757m1.C20535o;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C11883a extends ComponentCallbacksC9028o implements InterfaceC23302c {
    private static final String TAG = "a";
    private C0135a compositeDisposable;
    public View errorPage;
    private Loader loader;
    public ViewGroup rootView;

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SearchLandingFragment f42720a;

        public a(SearchLandingFragment searchLandingFragment) {
            this.f42720a = searchLandingFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f42720a.reload();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C11883a.this.reload();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends BaseCollectionItemView {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f42722a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f42723b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f42724c;

        public c(String str, String str2, String str3) {
            this.f42722a = str;
            this.f42723b = str2;
            this.f42724c = str3;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            return this.f42723b;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            return this.f42724c;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            return this.f42722a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a f42725a;

        public d(InterfaceC21222a interfaceC21222a) {
            this.f42725a = interfaceC21222a;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC21222a interfaceC21222a = this.f42725a;
            if (interfaceC21222a != null) {
                interfaceC21222a.invoke();
            } else {
                C11883a.this.reload();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$onCreate$0(C4589a c4589a) {
        if (c4589a.f15516a == EnumC15618e.SUBSCRIPTION_STATUS_CHANGED && !isFragmentFinishing()) {
            reload();
        }
        return Unit.f64582a;
    }

    private void unregisterDownloadListenerIfNeeded() {
        if (shouldListenToDownloadState()) {
            C12357a.m16325u(this);
        }
    }

    public InterfaceC0136b bindToUIAndSubscribeSingle(AbstractC25927m abstractC25927m, InterfaceC0873e interfaceC0873e, InterfaceC0873e<Throwable> interfaceC0873e2) {
        return bindToUIAndSubscribeSingle(abstractC25927m, false, interfaceC0873e, interfaceC0873e2);
    }

    public boolean canLoadContent() {
        return ((C20602b) InterfaceC20601a.m27159f()).mo27165h(getContext());
    }

    /* JADX INFO: renamed from: e1 */
    public void mo14179e1() {
        finish();
    }

    public final void finish() {
        C0953M.m1666g(this).m6721f();
    }

    public C0135a getCompositeDisposable() {
        if (isFragmentFinishing()) {
            return null;
        }
        C0135a c0135a = this.compositeDisposable;
        if (c0135a == null || c0135a.f464b) {
            this.compositeDisposable = new C0135a();
        }
        return this.compositeDisposable;
    }

    @Override // p881t8.InterfaceC23302c
    public String getIdForDownloadProgress() {
        return null;
    }

    public AbstractC9187u.b getLifeCycleEventToDispose() {
        return AbstractC9187u.b.CREATED;
    }

    public Loader getLoader() {
        return this.loader;
    }

    public boolean handleError(Throwable th2) {
        return false;
    }

    public void handleFamilyFlowErrors(FamilyViewModel viewModel, InterfaceC21233l<AbstractC12039a, Unit> interfaceC21233l, InterfaceC21233l<AbstractC12039a, Unit> interfaceC21233l2) {
        C20535o c20535o = ExtensionsKt.f52459a;
        C19981l.m26525g(viewModel, "viewModel");
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C15559g0(this, viewModel, interfaceC21233l, interfaceC21233l2, null), 3);
    }

    public boolean initLoadContent() {
        boolean zCanLoadContent = canLoadContent();
        if (zCanLoadContent) {
            removeErrorPage();
            return zCanLoadContent;
        }
        showNetworkErrorPage();
        return zCanLoadContent;
    }

    public boolean isFragmentFinishing() {
        return isRemoving() || isDetached() || !isAdded() || getView() == null;
    }

    public final boolean isTablet() {
        return C15557f1.m19406j(getContext());
    }

    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC9033t activity = getActivity();
        int i10 = 3;
        if (activity != null) {
            activity.setVolumeControlStream(3);
        }
        C6121p5 c6121p5 = new C6121p5(this, i10);
        C20535o c20535o = ExtensionsKt.f52459a;
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C15565i0(c6121p5, null), 3);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        C0135a c0135a = this.compositeDisposable;
        if (c0135a != null && !c0135a.f464b) {
            this.compositeDisposable.dispose();
            this.compositeDisposable = null;
        }
        unregisterDownloadListenerIfNeeded();
        this.rootView = null;
        this.errorPage = null;
        this.loader = null;
        super.onDestroyView();
    }

    public void onDownloadServiceProgressAvailableEvent(DownloadServiceProgressAvailableEvent downloadServiceProgressAvailableEvent) {
        InterfaceC0870b<InterfaceC23302c, Boolean> interfaceC0870bM16328a;
        if (isFragmentFinishing() || (interfaceC0870bM16328a = downloadServiceProgressAvailableEvent.m16328a()) == null) {
            return;
        }
        try {
            interfaceC0870bM16328a.mo1534a(Boolean.TRUE, this);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    @Override // p881t8.InterfaceC23302c
    public void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d) {
        if (getActivity() instanceof BaseActivity) {
            if (enumC23303d == EnumC23303d.SERVICE_DOWNLOAD_START || enumC23303d == EnumC23303d.SERVICE_COMPLETE_ALL || enumC23303d == EnumC23303d.SERVICE_CANCEL_ALL) {
                getActivity().invalidateOptionsMenu();
            }
        }
    }

    public void onResponseError(Throwable th2) {
        if (!(th2 instanceof ServerException)) {
            if (handleError(th2)) {
                return;
            }
            showResponseErrorPage();
        } else if (((ServerException) th2).getErrorCode() != 403) {
            showResponseErrorPage();
        } else {
            SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
            StoreListener.m19379c(new StoreListener.C15523c());
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onStart() {
        super.onStart();
        if (shouldListenToDownloadState()) {
            C12357a.m16321q(this);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onStop() {
        super.onStop();
        unregisterDownloadListenerIfNeeded();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.compositeDisposable = new C0135a();
        this.loader = (Loader) view.findViewById(R.id.fuse_progress_indicator);
        this.rootView = (ViewGroup) view;
    }

    public void removeErrorPage() {
        View view;
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null || (view = this.errorPage) == null) {
            return;
        }
        viewGroup.removeView(view);
        this.rootView.requestLayout();
        this.errorPage = null;
    }

    public boolean shouldListenToDownloadState() {
        return false;
    }

    @Override // p881t8.InterfaceC23302c
    public boolean shouldReceiveDownloadProgress() {
        return false;
    }

    public void showCommonDialog(C11378b.c cVar) {
        if (requireActivity() instanceof BaseActivity) {
            ((BaseActivity) requireActivity()).mo15647l0(cVar);
        }
    }

    public void showLoader(boolean z10) {
        showLoader(z10, false);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003b  */
    /* JADX WARN: Code duplicated, block: B:12:0x0048  */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    public void showNetworkErrorPage() {
        if (this.rootView != null) {
            removeErrorPage();
            if (!MediaPlaybackPreferences.getInstance().getUseCellularData(getContext())) {
                C18715d c18715dM24829d = C18715d.m24829d();
                Context context = getContext();
                c18715dM24829d.getClass();
                if (C18715d.m24830e(context)) {
                    this.errorPage = C7420b.m9860a(getContext(), C7420b.f25124c, false, "NETWORK_ERROR_TAG", null);
                } else if (this instanceof SearchLandingFragment) {
                    this.errorPage = C7420b.m9860a(getContext(), C7420b.f25123b, false, "NETWORK_ERROR_TAG", null);
                } else {
                    this.errorPage = C7420b.m9860a(getContext(), C7420b.f25122a, false, "NETWORK_ERROR_TAG", null);
                }
            } else if (this instanceof SearchLandingFragment) {
                this.errorPage = C7420b.m9860a(getContext(), C7420b.f25123b, false, "NETWORK_ERROR_TAG", null);
            } else {
                this.errorPage = C7420b.m9860a(getContext(), C7420b.f25122a, false, "NETWORK_ERROR_TAG", null);
            }
            this.rootView.addView(this.errorPage, -1, -1);
            this.rootView.requestLayout();
        }
    }

    public void showResponseErrorPage() {
        showResponseErrorPage(true);
    }

    public InterfaceC0136b bindToUIAndSubscribeSingle(AbstractC25927m abstractC25927m, boolean z10, InterfaceC0873e interfaceC0873e, InterfaceC0873e<Throwable> interfaceC0873e2) {
        if (!z10) {
            abstractC25927m = abstractC25927m.m32294i(C25431a.m31570a());
        }
        C1973f c1973fM32295j = abstractC25927m.m32295j(interfaceC0873e, interfaceC0873e2);
        C0135a compositeDisposable = getCompositeDisposable();
        if (compositeDisposable != null) {
            compositeDisposable.mo316c(c1973fM32295j);
        }
        return c1973fM32295j;
    }

    public void showLoader(boolean z10, boolean z11) {
        Loader loader = getLoader();
        if (loader == null || isFragmentFinishing()) {
            return;
        }
        if (z10) {
            loader.m16163e(z11);
        } else {
            loader.m16160b();
        }
    }

    public void showResponseErrorPage(boolean z10) {
        if (isFragmentFinishing() || this.rootView == null) {
            return;
        }
        View view = this.errorPage;
        if (view == null || !view.isShown()) {
            removeErrorPage();
            if (this instanceof SearchLandingFragment) {
                this.errorPage = C7420b.m9860a(getContext(), C7420b.f25126e, z10, "RESPONSE_ERROR_TAG", new a((SearchLandingFragment) this));
            } else {
                this.errorPage = C7420b.m9860a(getContext(), C7420b.f25125d, z10, "RESPONSE_ERROR_TAG", new b());
            }
            this.rootView.addView(this.errorPage, -1, -1);
            this.rootView.requestLayout();
        }
    }

    public void showResponseErrorPage(String str, String str2, String str3, InterfaceC21222a<Unit> interfaceC21222a) {
        if (this.rootView != null) {
            View view = this.errorPage;
            if (view == null || !view.isShown()) {
                removeErrorPage();
                ViewGroup viewGroupM9860a = C7420b.m9860a(getContext(), new c(str, str2, str3), !TextUtils.isEmpty(str3), "RESPONSE_ERROR_TAG", new d(interfaceC21222a));
                this.errorPage = viewGroupM9860a;
                this.rootView.addView(viewGroupM9860a, -1, -1);
                this.rootView.requestLayout();
            }
        }
    }

    public void initUI() {
    }

    public void loadData() {
    }

    public void reload() {
    }

    public void scrollToTop() {
    }

    @Override // p881t8.InterfaceC23302c
    public void onDownloadProgressChanged(float f10) {
    }

    public void refreshAdapter(int i10) {
    }

    public void setActionBarButton(int i10) {
    }

    public void setActionBarSecondaryTitle(String str) {
    }

    public void uncheckCheckboxItemAtPosition(String str, int i10) {
    }
}
