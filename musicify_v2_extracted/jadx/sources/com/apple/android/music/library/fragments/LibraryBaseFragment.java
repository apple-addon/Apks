package com.apple.android.music.library.fragments;

import C3.C0993k;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.R;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.events.ConnectedToNetworkEvent;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.library.LibraryBaseViewModelIMPL;
import com.apple.android.music.medialibrary.BaseLibraryChildrenFragment;
import com.apple.android.music.utils.f1;
import java.text.DateFormat;
import java.util.Objects;
import p338q8.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LibraryBaseFragment extends BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f43787Q = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public FrameLayout f43788H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public View f43789L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public LibraryBaseViewModel f43790M;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ViewDataBinding f43791x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Loader f43792y;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43793a;

        static {
            int[] iArr = new int[MediaLibrary.MediaLibraryState.values().length];
            f43793a = iArr;
            try {
                iArr[MediaLibrary.MediaLibraryState.VALIDATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43793a[MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43793a[MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43793a[MediaLibrary.MediaLibraryState.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (A.b.g()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.j()) {
                    int i10 = LibraryBaseFragment.f43787Q;
                    LibraryBaseFragment.this.f43790M.recoverLibraryFromStateError();
                }
            }
        }
    }

    public void A1(boolean z10) {
        int i10 = z10 ? 0 : 8;
        Loader loader = this.f43792y;
        if (loader == null || loader.getVisibility() == i10) {
            return;
        }
        loader.setVisibility(i10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.lifecycle.f0 store = getViewModelStore();
        androidx.lifecycle.e0.c factory = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK = p287ni.a.k(w1());
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f43790M = (LibraryBaseViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        ActivityC2871t owner = getActivity();
        kotlin.jvm.internal.l.g(owner, "owner");
        androidx.lifecycle.f0 viewModelStore = owner.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK2 = p287ni.a.k(ActivityViewModel.class);
        String strH2 = dVarK2.h();
        if (strH2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f43790M.init((ActivityViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2), this.f45372a, this.f45373b);
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(layoutInflater, x1(), viewGroup, false, androidx.databinding.g.f30585b);
        this.f43791x = viewDataBindingD;
        View view = viewDataBindingD.f30564d;
        this.f43792y = (Loader) view.findViewById(R.id.progress_loader);
        this.f43788H = (FrameLayout) view.findViewById(R.id.fragment_container);
        this.rootView = (ViewGroup) view;
        Loader loader = this.f43792y;
        DateFormat dateFormat = G0.f69971a;
        if (f1.j(loader.getContext())) {
            loader.setLoaderSize(f1.g().widthPixels / 2);
        }
        y1();
        this.f43789L = layoutInflater.inflate(R.layout.library_error_page, (ViewGroup) null);
        this.f43788H.setVisibility(0);
        this.f43788H.removeAllViews();
        this.f43788H.addView(this.f43789L);
        this.f43789L.setClickable(true);
        final CustomTextView customTextView = (CustomTextView) this.f43789L.findViewById(R.id.error_page_title);
        final CustomTextView customTextView2 = (CustomTextView) this.f43789L.findViewById(R.id.error_page_description);
        final CustomTextButton customTextButton = (CustomTextButton) this.f43789L.findViewById(R.id.error_page_btn);
        this.f43790M.getLibraryProgressLoaderVisibileLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.1
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryBaseFragment.this.A1(bool.booleanValue());
            }
        });
        this.f43790M.getLibraryProgressLoaderisIndeterminateLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.2
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                Loader loader2 = LibraryBaseFragment.this.f43792y;
                if (loader2 == null || loader2.getVisibility() != 0) {
                    return;
                }
                loader2.setIsIndeterminate(bool.booleanValue());
            }
        });
        this.f43790M.getLibraryProgressLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Integer>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.3
            @Override // androidx.lifecycle.K
            public void onChanged(Integer num) {
                Loader loader2 = LibraryBaseFragment.this.f43792y;
                if (loader2 == null || loader2.getVisibility() != 0) {
                    return;
                }
                loader2.setProgress(num.intValue());
            }
        });
        this.f43790M.getLibraryProgressTextLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<String>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.4
            @Override // androidx.lifecycle.K
            public void onChanged(String str) {
                Loader loader2 = LibraryBaseFragment.this.f43792y;
                if (loader2 == null || loader2.getVisibility() != 0) {
                    return;
                }
                loader2.setLoaderText(str);
            }
        });
        this.f43790M.getShowErrorLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.5
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryBaseFragment.this.f43788H.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f43790M.getErrorTitleTextLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<String>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.6
            @Override // androidx.lifecycle.K
            public void onChanged(String str) {
                customTextView.setText(str);
            }
        });
        this.f43790M.getErrorDescriptionTextLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<String>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.7
            @Override // androidx.lifecycle.K
            public void onChanged(String str) {
                customTextView2.setText(str);
            }
        });
        this.f43790M.getButtonVisibleLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.8
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                customTextButton.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f43790M.getButtonTextLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<String>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.9
            @Override // androidx.lifecycle.K
            public void onChanged(String str) {
                customTextButton.setText(str);
            }
        });
        this.f43790M.getMediaLibraryInitializeTypeLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Integer>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.10
            @Override // androidx.lifecycle.K
            public void onChanged(Integer num) {
                CustomTextButton customTextButton2 = customTextButton;
                LibraryBaseFragment libraryBaseFragment = LibraryBaseFragment.this;
                num.getClass();
                customTextButton2.setOnClickListener(libraryBaseFragment.new b());
            }
        });
        this.f43790M.getUpdateToolBarView().observe(getViewLifecycleOwner(), new androidx.lifecycle.K() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.11
            @Override // androidx.lifecycle.K
            public void onChanged(Object obj) {
                LibraryBaseFragment libraryBaseFragment = LibraryBaseFragment.this;
                int i10 = LibraryBaseFragment.f43787Q;
                if (libraryBaseFragment.getParentFragment() == null || !(libraryBaseFragment.getParentFragment() instanceof LibraryActivityFragment)) {
                    return;
                }
                LibraryActivityFragment libraryActivityFragment = (LibraryActivityFragment) libraryBaseFragment.getParentFragment();
                libraryActivityFragment.getClass();
                if (D1.v.e().a().isLoggedIn() && libraryActivityFragment.f43780b && F9.o.t()) {
                    libraryActivityFragment.s1();
                }
            }
        });
        return this.rootView;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        this.f43790M = null;
        super.onDestroy();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        View view;
        if (this.f43788H != null && (view = this.f43789L) != null && view.isAttachedToWindow()) {
            this.f43788H.removeView(this.f43789L);
        }
        this.f43788H = null;
        this.f43792y = null;
        this.f43789L = null;
        this.rootView = null;
        this.f43791x = null;
        super.onDestroyView();
    }

    public void onEventMainThread(ConnectedToNetworkEvent connectedToNetworkEvent) {
        this.f43790M.onEventMainThread(connectedToNetworkEvent);
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStart() {
        super.onStart();
        p248lh.b.b().j(0, this, false);
        this.f43790M.onStart();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
        super.onStop();
        p248lh.b.b().l(this);
        this.f43790M.onStop();
    }

    public Class<? extends LibraryBaseViewModel> w1() {
        return LibraryBaseViewModelIMPL.class;
    }

    public int x1() {
        return R.layout.library_main;
    }

    public void y1() {
        LibraryBaseViewModel libraryBaseViewModel = this.f43790M;
        if (libraryBaseViewModel != null) {
            libraryBaseViewModel.hideProgressBars();
        }
    }

    public final void z1() {
        com.apple.android.medialibrary.library.a aVar;
        MediaLibrary.MediaLibraryState mediaLibraryState;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || (mediaLibraryState = (aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h) == MediaLibrary.MediaLibraryState.IDLE) {
            this.f43790M.showErrorView(SVMediaError.a.CloudServiceSessionNotInitialized);
            return;
        }
        if (mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || aVar.E()) {
            Objects.toString(aVar.f37779h);
            return;
        }
        SVMediaError sVMediaError = aVar.f37782k;
        SVMediaError.a aVarCode = sVMediaError.code();
        SVMediaError.a aVar2 = SVMediaError.a.CloudServiceSagaAddComputerError;
        if (aVarCode == aVar2) {
            this.f43790M.showErrorView(aVar2);
            return;
        }
        SVMediaError.a aVarCode2 = sVMediaError.code();
        SVMediaError.a aVar3 = SVMediaError.a.DeviceOutOfMemory;
        if (aVarCode2 == aVar3) {
            this.f43790M.showErrorView(aVar3);
        } else {
            this.f43790M.showErrorView(false);
        }
    }

    public void onEventMainThread(LibraryFragment.ReinitializeLibraryUpdateEvent reinitializeLibraryUpdateEvent) {
        this.f43790M.recoverLibraryFromStateError();
    }
}
