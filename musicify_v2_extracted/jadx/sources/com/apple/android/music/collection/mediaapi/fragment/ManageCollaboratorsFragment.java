package com.apple.android.music.collection.mediaapi.fragment;

import U5.C2431e;
import W.C2655n;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C4189v0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.Loader;
import java.util.Arrays;
import kotlin.Metadata;
import p033b9.C3087a;
import p338q8.N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ManageCollaboratorsFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ManageCollabEpoxyController f38789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ExclusiveViewPoolEpoxyRecyclerView f38790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Loader f38792d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ManageCollaboratorsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f38794a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f38794a = aVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f38794a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38795a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f38795a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f38795a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38796a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f38796a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38796a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f38798b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f38798b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38798b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = ManageCollaboratorsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ManageCollaboratorsFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f38791c = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(ManageCollabViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    public final ManageCollabViewModel d1() {
        return (ManageCollabViewModel) this.f38791c.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        kotlin.jvm.internal.l.g(dialog, "dialog");
        super.onCancel(dialog);
        ActivityC2871t activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            baseActivity.O0();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.AppTheme_DialogFlowDialog);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 2;
        int i11 = 1;
        int i12 = 4;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(inflater, R.layout.fragment_manage_collaborators, viewGroup, false, androidx.databinding.g.f30585b);
        kotlin.jvm.internal.l.f(viewDataBindingD, "inflate(...)");
        N4 n10 = (N4) viewDataBindingD;
        d1().parseArguments(getArguments());
        this.f38790b = n10.f70630e0;
        this.f38792d = n10.f70627b0;
        n10.f70624Y.setOnClickListener(new U(this, 0));
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        ManageCollabViewModel manageCollabViewModelD1 = d1();
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ManageCollabEpoxyController manageCollabEpoxyController = new ManageCollabEpoxyController(contextA, manageCollabViewModelD1, viewLifecycleOwner);
        this.f38789a = manageCollabEpoxyController;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38790b;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            exclusiveViewPoolEpoxyRecyclerView.setController(manageCollabEpoxyController);
        }
        d1().queryPlaylistCollaborators(d1().isHost());
        d1().getManageCollabLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C2655n(this, 5)));
        getChildFragmentManager().h0("refreshcollabkey", getViewLifecycleOwner(), new G8.k(this));
        d1().getCollaboratorSelectedLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new Ck.j0(this, 1)));
        d1().getCollabActionsLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new Ck.k0(this, 3)));
        d1().getEndCollabLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new Ck.l0(this, i10)));
        d1().getLeaveCollabLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new K.P(this, i12)));
        d1().getSwipeCancelUIRefreshLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C3087a(this, i11)));
        d1().getSwipeProceedUIRefreshLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C2431e(this, i10)));
        d1().getRemoveCollabLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new Vb.B(this, i12)));
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f38790b;
        new androidx.recyclerview.widget.p(new com.airbnb.epoxy.G(new com.airbnb.epoxy.H(exclusiveViewPoolEpoxyRecyclerView2, androidx.recyclerview.widget.p.d.n(0, 4), Arrays.asList(C4189v0.class)), new Y(this))).i(exclusiveViewPoolEpoxyRecyclerView2);
        View view = n10.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        if (d1().getResultBundle() != null) {
            Bundle resultBundle = d1().getResultBundle();
            kotlin.jvm.internal.l.d(resultBundle);
            p221k8.V.d(resultBundle, this, "managecollabkey");
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        WindowManager.LayoutParams attributes;
        Window window3;
        kotlin.jvm.internal.l.g(view, "view");
        try {
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.manage_collab_width);
            int dimensionPixelSize2 = view.getResources().getDimensionPixelSize(R.dimen.manage_collab_height);
            Dialog dialog = getDialog();
            if (dialog != null && (window3 = dialog.getWindow()) != null) {
                if (dimensionPixelSize == 0) {
                    dimensionPixelSize = -1;
                }
                if (dimensionPixelSize2 == 0) {
                    dimensionPixelSize2 = -1;
                }
                window3.setLayout(dimensionPixelSize, dimensionPixelSize2);
            }
        } catch (Resources.NotFoundException unused) {
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                window.setLayout(-1, -1);
            }
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCanceledOnTouchOutside(true);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 == null || (window2 = dialog4.getWindow()) == null || (attributes = window2.getAttributes()) == null) {
            return;
        }
        attributes.windowAnimations = R.style.AppTheme_DialogFlowDialog_WindowAnimations;
    }
}
