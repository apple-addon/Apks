package com.apple.android.music.common.fragment;

import E1.M;
import Nj.C1699g;
import Sb.C2263p5;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.ServerException;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.utils.C4150g0;
import com.apple.android.music.utils.C4154i0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import kotlin.Unit;
import p252m1.C5461o;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3464a extends ComponentCallbacksC2867o implements p398t8.c {
    private static final String TAG = "a";
    private Ah.a compositeDisposable;
    public View errorPage;
    private Loader loader;
    public ViewGroup rootView;

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC0503a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SearchLandingFragment f41527a;

        public ViewOnClickListenerC0503a(SearchLandingFragment searchLandingFragment) {
            this.f41527a = searchLandingFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f41527a.reload();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C3464a.this.reload();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends BaseCollectionItemView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f41529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f41530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f41531c;

        public c(String str, String str2, String str3) {
            this.f41529a = str;
            this.f41530b = str2;
            this.f41531c = str3;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            return this.f41530b;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            return this.f41531c;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            return this.f41529a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a f41532a;

        public d(p308oi.a aVar) {
            this.f41532a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p308oi.a aVar = this.f41532a;
            if (aVar != null) {
                aVar.invoke();
            } else {
                C3464a.this.reload();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$onCreate$0(P9.a aVar) {
        if (aVar.f15327a == com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED && !isFragmentFinishing()) {
            reload();
        }
        return Unit.f62964a;
    }

    private void unregisterDownloadListenerIfNeeded() {
        if (shouldListenToDownloadState()) {
            com.apple.android.music.download.controller.a.u(this);
        }
    }

    public Ah.b bindToUIAndSubscribeSingle(p522zh.m mVar, Dh.e eVar, Dh.e<Throwable> eVar2) {
        return bindToUIAndSubscribeSingle(mVar, false, eVar, eVar2);
    }

    public boolean canLoadContent() {
        return ((p262mb.b) p262mb.a.f()).h(getContext());
    }

    public void e1() {
        finish();
    }

    public final void finish() {
        M.g(this).f();
    }

    public Ah.a getCompositeDisposable() {
        if (isFragmentFinishing()) {
            return null;
        }
        Ah.a aVar = this.compositeDisposable;
        if (aVar == null || aVar.f492b) {
            this.compositeDisposable = new Ah.a();
        }
        return this.compositeDisposable;
    }

    @Override // p398t8.c
    public String getIdForDownloadProgress() {
        return null;
    }

    public AbstractC2922u.b getLifeCycleEventToDispose() {
        return AbstractC2922u.b.CREATED;
    }

    public Loader getLoader() {
        return this.loader;
    }

    public boolean handleError(Throwable th2) {
        return false;
    }

    public void handleFamilyFlowErrors(FamilyViewModel viewModel, p308oi.l<com.apple.android.music.common.viewmodel.a, Unit> lVar, p308oi.l<com.apple.android.music.common.viewmodel.a, Unit> lVar2) {
        C5461o c5461o = ExtensionsKt.f51081a;
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new C4150g0(this, viewModel, lVar, lVar2, null), 3);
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
        return f1.j(getContext());
    }

    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC2871t activity = getActivity();
        int i10 = 3;
        if (activity != null) {
            activity.setVolumeControlStream(3);
        }
        C2263p5 c2263p5 = new C2263p5(this, i10);
        C5461o c5461o = ExtensionsKt.f51081a;
        C1699g.c(E.a.g(this), null, null, new C4154i0(c2263p5, null), 3);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        Ah.a aVar = this.compositeDisposable;
        if (aVar != null && !aVar.f492b) {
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
        Dh.b<p398t8.c, Boolean> bVarA;
        if (isFragmentFinishing() || (bVarA = downloadServiceProgressAvailableEvent.a()) == null) {
            return;
        }
        try {
            bVarA.a(Boolean.TRUE, this);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    @Override // p398t8.c
    public void onDownloadStateChanged(p398t8.b bVar, p398t8.d dVar) {
        if (getActivity() instanceof BaseActivity) {
            if (dVar == p398t8.d.SERVICE_DOWNLOAD_START || dVar == p398t8.d.SERVICE_COMPLETE_ALL || dVar == p398t8.d.SERVICE_CANCEL_ALL) {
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
            SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
            StoreListener.c(new StoreListener.c());
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onStart() {
        super.onStart();
        if (shouldListenToDownloadState()) {
            com.apple.android.music.download.controller.a.q(this);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
        super.onStop();
        unregisterDownloadListenerIfNeeded();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.compositeDisposable = new Ah.a();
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

    @Override // p398t8.c
    public boolean shouldReceiveDownloadProgress() {
        return false;
    }

    public void showCommonDialog(C3368b.c cVar) {
        if (requireActivity() instanceof BaseActivity) {
            ((BaseActivity) requireActivity()).l0(cVar);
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
                p144gc.d dVarD = p144gc.d.d();
                Context context = getContext();
                dVarD.getClass();
                if (p144gc.d.e(context)) {
                    this.errorPage = W7.b.a(getContext(), W7.b.f24794c, false, "NETWORK_ERROR_TAG", null);
                } else if (this instanceof SearchLandingFragment) {
                    this.errorPage = W7.b.a(getContext(), W7.b.f24793b, false, "NETWORK_ERROR_TAG", null);
                } else {
                    this.errorPage = W7.b.a(getContext(), W7.b.f24792a, false, "NETWORK_ERROR_TAG", null);
                }
            } else if (this instanceof SearchLandingFragment) {
                this.errorPage = W7.b.a(getContext(), W7.b.f24793b, false, "NETWORK_ERROR_TAG", null);
            } else {
                this.errorPage = W7.b.a(getContext(), W7.b.f24792a, false, "NETWORK_ERROR_TAG", null);
            }
            this.rootView.addView(this.errorPage, -1, -1);
            this.rootView.requestLayout();
        }
    }

    public void showResponseErrorPage() {
        showResponseErrorPage(true);
    }

    public Ah.b bindToUIAndSubscribeSingle(p522zh.m mVar, boolean z10, Dh.e eVar, Dh.e<Throwable> eVar2) {
        if (!z10) {
            mVar = mVar.i(p502yh.a.a());
        }
        Hh.f fVarJ = mVar.j(eVar, eVar2);
        Ah.a compositeDisposable = getCompositeDisposable();
        if (compositeDisposable != null) {
            compositeDisposable.c(fVarJ);
        }
        return fVarJ;
    }

    public void showLoader(boolean z10, boolean z11) {
        Loader loader = getLoader();
        if (loader == null || isFragmentFinishing()) {
            return;
        }
        if (z10) {
            loader.e(z11);
        } else {
            loader.b();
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
                this.errorPage = W7.b.a(getContext(), W7.b.f24796e, z10, "RESPONSE_ERROR_TAG", new ViewOnClickListenerC0503a((SearchLandingFragment) this));
            } else {
                this.errorPage = W7.b.a(getContext(), W7.b.f24795d, z10, "RESPONSE_ERROR_TAG", new b());
            }
            this.rootView.addView(this.errorPage, -1, -1);
            this.rootView.requestLayout();
        }
    }

    public void showResponseErrorPage(String str, String str2, String str3, p308oi.a<Unit> aVar) {
        if (this.rootView != null) {
            View view = this.errorPage;
            if (view == null || !view.isShown()) {
                removeErrorPage();
                ViewGroup viewGroupA = W7.b.a(getContext(), new c(str, str2, str3), !TextUtils.isEmpty(str3), "RESPONSE_ERROR_TAG", new d(aVar));
                this.errorPage = viewGroupA;
                this.rootView.addView(viewGroupA, -1, -1);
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

    @Override // p398t8.c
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
