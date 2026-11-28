package com.apple.android.music.collection.mediaapi.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Objects;
import kotlin.Metadata;
import p338q8.N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollaboratorDetailsFragment extends DialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f38687d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ExclusiveViewPoolEpoxyRecyclerView f38688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Loader f38690c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return CollaboratorDetailsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f38692a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f38692a = aVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f38692a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38693a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f38693a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f38693a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38694a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f38694a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38694a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f38696b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f38696b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f38696b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = CollaboratorDetailsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public CollaboratorDetailsFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f38689b = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(ManageCollabViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    public final ManageCollabViewModel d1() {
        return (ManageCollabViewModel) this.f38689b.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.AppTheme_DialogFlowDialog);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(inflater, R.layout.fragment_manage_collaborators, viewGroup, false, androidx.databinding.g.f30585b);
        kotlin.jvm.internal.l.f(viewDataBindingD, "inflate(...)");
        N4 n10 = (N4) viewDataBindingD;
        d1().parseArguments(getArguments());
        this.f38690c = n10.f70627b0;
        this.f38688a = n10.f70630e0;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        CollaboratorsEpoxyController collaboratorsEpoxyController = new CollaboratorsEpoxyController(contextRequireContext, d1());
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f38688a;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            exclusiveViewPoolEpoxyRecyclerView.setController(collaboratorsEpoxyController);
        }
        Context context = getContext();
        n10.o0(context != null ? context.getString(R.string.collaborator_detailpage) : null);
        n10.f70624Y.setOnClickListener(new ViewOnClickListenerC3320t(this, 0));
        MediaEntity collaboratorItem = d1().getCollaboratorItem();
        if (collaboratorItem != null) {
            collaboratorsEpoxyController.setData(null, p042bi.o.v(collaboratorItem));
        }
        d1().getRemoveCollabLiveData().observe(getViewLifecycleOwner(), new CollaboratorDetailsFragment$sam$androidx_lifecycle_Observer$0(new F7.r(this, 4)));
        d1().getLeaveCollabLiveData().observe(getViewLifecycleOwner(), new CollaboratorDetailsFragment$sam$androidx_lifecycle_Observer$0(new O.g1(this, 1)));
        d1().getCollabActionsLiveData().observe(getViewLifecycleOwner(), new CollaboratorDetailsFragment$sam$androidx_lifecycle_Observer$0(new Sa.L(this, 2)));
        View view = n10.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        super.onDestroy();
        Objects.toString(d1().getResultBundle());
        if (d1().getResultBundle() != null) {
            androidx.fragment.app.G parentFragmentManager = getParentFragmentManager();
            Bundle resultBundle = d1().getResultBundle();
            kotlin.jvm.internal.l.d(resultBundle);
            parentFragmentManager.g0("refreshcollabkey", resultBundle);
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
                    dimensionPixelSize = com.apple.android.music.utils.f1.g().widthPixels;
                }
                if (dimensionPixelSize2 == 0) {
                    dimensionPixelSize2 = com.apple.android.music.utils.f1.g().heightPixels;
                }
                window3.setLayout(dimensionPixelSize, dimensionPixelSize2);
            }
        } catch (Resources.NotFoundException unused) {
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                window.setLayout(com.apple.android.music.utils.f1.g().widthPixels, com.apple.android.music.utils.f1.g().heightPixels);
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
