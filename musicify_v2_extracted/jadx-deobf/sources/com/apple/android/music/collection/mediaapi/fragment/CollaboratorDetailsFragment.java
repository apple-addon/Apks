package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.C15557f1;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p116F7.C1335r;
import p293O.C4214g1;
import p388Sa.C5775L;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22095N4;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CollaboratorDetailsFragment extends DialogFragment {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f39858d = 0;

    /* JADX INFO: renamed from: a */
    public ExclusiveViewPoolEpoxyRecyclerView f39859a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f39860b;

    /* JADX INFO: renamed from: c */
    public Loader f39861c;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10791a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C10791a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return CollaboratorDetailsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10792b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10791a f39863a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10792b(C10791a c10791a) {
            super(0);
            this.f39863a = c10791a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f39863a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10793c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39864a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10793c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39864a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f39864a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10794d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39865a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10794d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39865a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39865a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10795e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f39867b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10795e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39867b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39867b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = CollaboratorDetailsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public CollaboratorDetailsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C10792b(new C10791a()));
        this.f39860b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ManageCollabViewModel.class), new C10793c(interfaceC8534kM11030a), new C10794d(interfaceC8534kM11030a), new C10795e(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: d1 */
    public final ManageCollabViewModel m15464d1() {
        return (ManageCollabViewModel) this.f39860b.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.AppTheme_DialogFlowDialog);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(inflater, R.layout.fragment_manage_collaborators, viewGroup, false, C8878g.f31039b);
        C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
        AbstractC22095N4 abstractC22095N4 = (AbstractC22095N4) viewDataBindingM11715d;
        m15464d1().parseArguments(getArguments());
        this.f39861c = abstractC22095N4.f72335b0;
        this.f39859a = abstractC22095N4.f72338e0;
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        CollaboratorsEpoxyController collaboratorsEpoxyController = new CollaboratorsEpoxyController(contextRequireContext, m15464d1());
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f39859a;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            exclusiveViewPoolEpoxyRecyclerView.setController(collaboratorsEpoxyController);
        }
        Context context = getContext();
        abstractC22095N4.mo28680o0(context != null ? context.getString(R.string.collaborator_detailpage) : null);
        abstractC22095N4.f72332Y.setOnClickListener(new ViewOnClickListenerC11023t(this, 0));
        MediaEntity collaboratorItem = m15464d1().getCollaboratorItem();
        if (collaboratorItem != null) {
            collaboratorsEpoxyController.setData(null, C10076o.m14392v(collaboratorItem));
        }
        m15464d1().getRemoveCollabLiveData().observe(getViewLifecycleOwner(), new CollaboratorDetailsFragment$sam$androidx_lifecycle_Observer$0(new C1335r(this, 4)));
        m15464d1().getLeaveCollabLiveData().observe(getViewLifecycleOwner(), new CollaboratorDetailsFragment$sam$androidx_lifecycle_Observer$0(new C4214g1(this, 1)));
        m15464d1().getCollabActionsLiveData().observe(getViewLifecycleOwner(), new CollaboratorDetailsFragment$sam$androidx_lifecycle_Observer$0(new C5775L(this, 2)));
        View view = abstractC22095N4.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        super.onDestroy();
        Objects.toString(m15464d1().getResultBundle());
        if (m15464d1().getResultBundle() != null) {
            AbstractC8989G parentFragmentManager = getParentFragmentManager();
            Bundle resultBundle = m15464d1().getResultBundle();
            C19981l.m26522d(resultBundle);
            parentFragmentManager.m12189g0("refreshcollabkey", resultBundle);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        WindowManager.LayoutParams attributes;
        Window window3;
        C19981l.m26525g(view, "view");
        try {
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.manage_collab_width);
            int dimensionPixelSize2 = view.getResources().getDimensionPixelSize(R.dimen.manage_collab_height);
            Dialog dialog = getDialog();
            if (dialog != null && (window3 = dialog.getWindow()) != null) {
                if (dimensionPixelSize == 0) {
                    dimensionPixelSize = C15557f1.m19403g().widthPixels;
                }
                if (dimensionPixelSize2 == 0) {
                    dimensionPixelSize2 = C15557f1.m19403g().heightPixels;
                }
                window3.setLayout(dimensionPixelSize, dimensionPixelSize2);
            }
        } catch (Resources.NotFoundException unused) {
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                window.setLayout(C15557f1.m19403g().widthPixels, C15557f1.m19403g().heightPixels);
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
