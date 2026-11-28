package com.apple.android.music.library.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.medialibrary.library.C10503a;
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
import com.apple.android.music.utils.C15557f1;
import java.text.DateFormat;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p000A.C0001b;
import p025B3.C0230b;
import p047C3.C0532k;
import p067D1.C0767v;
import p118F9.C1369o;
import p347Qb.C4777a;
import p753lh.C20390b;
import p829q8.C21972G0;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LibraryBaseFragment extends BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: Q */
    public static final /* synthetic */ int f45013Q = 0;

    /* JADX INFO: renamed from: H */
    public FrameLayout f45014H;

    /* JADX INFO: renamed from: L */
    public View f45015L;

    /* JADX INFO: renamed from: M */
    public LibraryBaseViewModel f45016M;

    /* JADX INFO: renamed from: x */
    public ViewDataBinding f45017x;

    /* JADX INFO: renamed from: y */
    public Loader f45018y;

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryBaseFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C12643a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f45019a;

        static {
            int[] iArr = new int[MediaLibrary.MediaLibraryState.values().length];
            f45019a = iArr;
            try {
                iArr[MediaLibrary.MediaLibraryState.VALIDATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45019a[MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45019a[MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45019a[MediaLibrary.MediaLibraryState.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryBaseFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC12644b implements View.OnClickListener {
        public ViewOnClickListenerC12644b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (C0001b.m7g()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7056j()) {
                    int i10 = LibraryBaseFragment.f45013Q;
                    LibraryBaseFragment.this.f45016M.recoverLibraryFromStateError();
                }
            }
        }
    }

    /* JADX INFO: renamed from: A1 */
    public void mo16467A1(boolean z10) {
        int i10 = z10 ? 0 : 8;
        Loader loader = this.f45018y;
        if (loader == null || loader.getVisibility() == i10) {
            return;
        }
        loader.setVisibility(i10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C9167f0 store = getViewModelStore();
        C9165e0.c factory = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(mo16468w1());
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f45016M = (LibraryBaseViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        ActivityC9033t owner = getActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(ActivityViewModel.class);
        String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
        if (strMo26514h2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f45016M.init((ActivityViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2), this.f46613a, this.f46614b);
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(layoutInflater, mo16469x1(), viewGroup, false, C8878g.f31039b);
        this.f45017x = viewDataBindingM11715d;
        View view = viewDataBindingM11715d.f31017d;
        this.f45018y = (Loader) view.findViewById(R.id.progress_loader);
        this.f45014H = (FrameLayout) view.findViewById(R.id.fragment_container);
        this.rootView = (ViewGroup) view;
        Loader loader = this.f45018y;
        DateFormat dateFormat = C21972G0.f71679a;
        if (C15557f1.m19406j(loader.getContext())) {
            loader.setLoaderSize(C15557f1.m19403g().widthPixels / 2);
        }
        mo16470y1();
        this.f45015L = layoutInflater.inflate(R.layout.library_error_page, (ViewGroup) null);
        this.f45014H.setVisibility(0);
        this.f45014H.removeAllViews();
        this.f45014H.addView(this.f45015L);
        this.f45015L.setClickable(true);
        final CustomTextView customTextView = (CustomTextView) this.f45015L.findViewById(R.id.error_page_title);
        final CustomTextView customTextView2 = (CustomTextView) this.f45015L.findViewById(R.id.error_page_description);
        final CustomTextButton customTextButton = (CustomTextButton) this.f45015L.findViewById(R.id.error_page_btn);
        this.f45016M.getLibraryProgressLoaderVisibileLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.1
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryBaseFragment.this.mo16467A1(bool.booleanValue());
            }
        });
        this.f45016M.getLibraryProgressLoaderisIndeterminateLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.2
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                Loader loader2 = LibraryBaseFragment.this.f45018y;
                if (loader2 == null || loader2.getVisibility() != 0) {
                    return;
                }
                loader2.setIsIndeterminate(bool.booleanValue());
            }
        });
        this.f45016M.getLibraryProgressLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Integer>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.3
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Integer num) {
                Loader loader2 = LibraryBaseFragment.this.f45018y;
                if (loader2 == null || loader2.getVisibility() != 0) {
                    return;
                }
                loader2.setProgress(num.intValue());
            }
        });
        this.f45016M.getLibraryProgressTextLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<String>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.4
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(String str) {
                Loader loader2 = LibraryBaseFragment.this.f45018y;
                if (loader2 == null || loader2.getVisibility() != 0) {
                    return;
                }
                loader2.setLoaderText(str);
            }
        });
        this.f45016M.getShowErrorLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.5
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryBaseFragment.this.f45014H.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f45016M.getErrorTitleTextLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<String>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.6
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(String str) {
                customTextView.setText(str);
            }
        });
        this.f45016M.getErrorDescriptionTextLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<String>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.7
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(String str) {
                customTextView2.setText(str);
            }
        });
        this.f45016M.getButtonVisibleLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.8
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                customTextButton.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f45016M.getButtonTextLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<String>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.9
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(String str) {
                customTextButton.setText(str);
            }
        });
        this.f45016M.getMediaLibraryInitializeTypeLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Integer>() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.10
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Integer num) {
                CustomTextButton customTextButton2 = customTextButton;
                LibraryBaseFragment libraryBaseFragment = LibraryBaseFragment.this;
                num.getClass();
                customTextButton2.setOnClickListener(libraryBaseFragment.new ViewOnClickListenerC12644b());
            }
        });
        this.f45016M.getUpdateToolBarView().observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.library.fragments.LibraryBaseFragment.11
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Object obj) {
                LibraryBaseFragment libraryBaseFragment = LibraryBaseFragment.this;
                int i10 = LibraryBaseFragment.f45013Q;
                if (libraryBaseFragment.getParentFragment() == null || !(libraryBaseFragment.getParentFragment() instanceof LibraryActivityFragment)) {
                    return;
                }
                LibraryActivityFragment libraryActivityFragment = (LibraryActivityFragment) libraryBaseFragment.getParentFragment();
                libraryActivityFragment.getClass();
                if (C0767v.m1394e().m26791a().isLoggedIn() && libraryActivityFragment.f45006b && C1369o.m2323t()) {
                    libraryActivityFragment.m16466s1();
                }
            }
        });
        return this.rootView;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        this.f45016M = null;
        super.onDestroy();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        View view;
        if (this.f45014H != null && (view = this.f45015L) != null && view.isAttachedToWindow()) {
            this.f45014H.removeView(this.f45015L);
        }
        this.f45014H = null;
        this.f45018y = null;
        this.f45015L = null;
        this.rootView = null;
        this.f45017x = null;
        super.onDestroyView();
    }

    public void onEventMainThread(ConnectedToNetworkEvent connectedToNetworkEvent) {
        this.f45016M.onEventMainThread(connectedToNetworkEvent);
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onStart() {
        super.onStart();
        C20390b.m26863b().m26871j(0, this, false);
        this.f45016M.onStart();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onStop() {
        super.onStop();
        C20390b.m26863b().m26873l(this);
        this.f45016M.onStop();
    }

    /* JADX INFO: renamed from: w1 */
    public Class<? extends LibraryBaseViewModel> mo16468w1() {
        return LibraryBaseViewModelIMPL.class;
    }

    /* JADX INFO: renamed from: x1 */
    public int mo16469x1() {
        return R.layout.library_main;
    }

    /* JADX INFO: renamed from: y1 */
    public void mo16470y1() {
        LibraryBaseViewModel libraryBaseViewModel = this.f45016M;
        if (libraryBaseViewModel != null) {
            libraryBaseViewModel.hideProgressBars();
        }
    }

    /* JADX INFO: renamed from: z1 */
    public final void m16471z1() {
        C10503a c10503a;
        MediaLibrary.MediaLibraryState mediaLibraryState;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || (mediaLibraryState = (c10503a = (C10503a) mediaLibraryM15114d0).f38372h) == MediaLibrary.MediaLibraryState.IDLE) {
            this.f45016M.showErrorView(SVMediaError.EnumC10513a.CloudServiceSessionNotInitialized);
            return;
        }
        if (mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || c10503a.mo2670E()) {
            Objects.toString(c10503a.f38372h);
            return;
        }
        SVMediaError sVMediaError = c10503a.f38375k;
        SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
        SVMediaError.EnumC10513a enumC10513a = SVMediaError.EnumC10513a.CloudServiceSagaAddComputerError;
        if (enumC10513aCode == enumC10513a) {
            this.f45016M.showErrorView(enumC10513a);
            return;
        }
        SVMediaError.EnumC10513a enumC10513aCode2 = sVMediaError.code();
        SVMediaError.EnumC10513a enumC10513a2 = SVMediaError.EnumC10513a.DeviceOutOfMemory;
        if (enumC10513aCode2 == enumC10513a2) {
            this.f45016M.showErrorView(enumC10513a2);
        } else {
            this.f45016M.showErrorView(false);
        }
    }

    public void onEventMainThread(LibraryFragment.ReinitializeLibraryUpdateEvent reinitializeLibraryUpdateEvent) {
        this.f45016M.recoverLibraryFromStateError();
    }
}
