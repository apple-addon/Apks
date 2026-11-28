package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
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
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.recyclerview.widget.C9447p;
import com.airbnb.epoxy.C10389G;
import com.airbnb.epoxy.C10390H;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C15602v0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.Loader;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0697j0;
import p064Ck.C0699k0;
import p064Ck.C0701l0;
import p138G8.C1590k;
import p212K.C2971P;
import p424U5.C6644e;
import p449Vb.C7087B;
import p457W.C7340n;
import p567b9.C9874a;
import p731k8.C19754V;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22095N4;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ManageCollaboratorsFragment extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public ManageCollabEpoxyController f39960a;

    /* JADX INFO: renamed from: b */
    public ExclusiveViewPoolEpoxyRecyclerView f39961b;

    /* JADX INFO: renamed from: c */
    public final C9163d0 f39962c;

    /* JADX INFO: renamed from: d */
    public Loader f39963d;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10841a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C10841a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ManageCollaboratorsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10842b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10841a f39965a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10842b(C10841a c10841a) {
            super(0);
            this.f39965a = c10841a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f39965a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10843c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39966a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10843c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39966a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f39966a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10844d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39967a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10844d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39967a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39967a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10845e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f39969b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10845e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39969b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39969b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ManageCollaboratorsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ManageCollaboratorsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C10842b(new C10841a()));
        this.f39962c = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ManageCollabViewModel.class), new C10843c(interfaceC8534kM11030a), new C10844d(interfaceC8534kM11030a), new C10845e(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: d1 */
    public final ManageCollabViewModel m15497d1() {
        return (ManageCollabViewModel) this.f39962c.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        C19981l.m26525g(dialog, "dialog");
        super.onCancel(dialog);
        ActivityC9033t activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            baseActivity.m15969O0();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.AppTheme_DialogFlowDialog);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 2;
        int i11 = 1;
        int i12 = 4;
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(inflater, R.layout.fragment_manage_collaborators, viewGroup, false, C8878g.f31039b);
        C19981l.m26524f(viewDataBindingM11715d, "inflate(...)");
        AbstractC22095N4 abstractC22095N4 = (AbstractC22095N4) viewDataBindingM11715d;
        m15497d1().parseArguments(getArguments());
        this.f39961b = abstractC22095N4.f72338e0;
        this.f39963d = abstractC22095N4.f72335b0;
        abstractC22095N4.f72332Y.setOnClickListener(new ViewOnClickListenerC10937U(this, 0));
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        ManageCollabViewModel manageCollabViewModelM15497d1 = m15497d1();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ManageCollabEpoxyController manageCollabEpoxyController = new ManageCollabEpoxyController(contextM15193a, manageCollabViewModelM15497d1, viewLifecycleOwner);
        this.f39960a = manageCollabEpoxyController;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f39961b;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            exclusiveViewPoolEpoxyRecyclerView.setController(manageCollabEpoxyController);
        }
        m15497d1().queryPlaylistCollaborators(m15497d1().isHost());
        m15497d1().getManageCollabLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C7340n(this, 5)));
        getChildFragmentManager().m12191h0("refreshcollabkey", getViewLifecycleOwner(), new C1590k(this));
        m15497d1().getCollaboratorSelectedLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C0697j0(this, 1)));
        m15497d1().getCollabActionsLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C0699k0(this, 3)));
        m15497d1().getEndCollabLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C0701l0(this, i10)));
        m15497d1().getLeaveCollabLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C2971P(this, i12)));
        m15497d1().getSwipeCancelUIRefreshLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C9874a(this, i11)));
        m15497d1().getSwipeProceedUIRefreshLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C6644e(this, i10)));
        m15497d1().getRemoveCollabLiveData().observe(getViewLifecycleOwner(), new ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C7087B(this, i12)));
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = this.f39961b;
        new C9447p(new C10389G(new C10390H(exclusiveViewPoolEpoxyRecyclerView2, C9447p.d.m13766n(0, 4), Arrays.asList(C15602v0.class)), new C10949Y(this))).m13752i(exclusiveViewPoolEpoxyRecyclerView2);
        View view = abstractC22095N4.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        if (m15497d1().getResultBundle() != null) {
            Bundle resultBundle = m15497d1().getResultBundle();
            C19981l.m26522d(resultBundle);
            C19754V.m26291d(resultBundle, this, "managecollabkey");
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
