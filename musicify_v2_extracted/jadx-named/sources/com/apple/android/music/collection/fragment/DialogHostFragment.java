package com.apple.android.music.collection.fragment;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.databinding.C8878g;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogFlowViewModel;
import com.apple.android.music.collection.DialogHostViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p032Ba.C0308c0;
import p032Ba.C0310d0;
import p253M0.C3586s;
import p388Sa.C5812q;
import p389Sb.C5916N2;
import p457W.C7340n;
import p507Y9.C7956g;
import p507Y9.C7958i;
import p728k5.InterfaceC19679e;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22598q4;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/collection/fragment/DialogHostFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DialogHostFragment extends DialogFragment {

    /* JADX INFO: renamed from: d */
    public static final String f39579d;

    /* JADX INFO: renamed from: e */
    public static final String f39580e;

    /* JADX INFO: renamed from: f */
    public static final String f39581f;

    /* JADX INFO: renamed from: g */
    public static final String f39582g;

    /* JADX INFO: renamed from: h */
    public static final String f39583h;

    /* JADX INFO: renamed from: a */
    public String f39584a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f39585b;

    /* JADX INFO: renamed from: c */
    public final C9163d0 f39586c;

    /* JADX INFO: renamed from: com.apple.android.music.collection.fragment.DialogHostFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10659a {

        /* JADX INFO: renamed from: a */
        public final C5812q f39587a;

        public C10659a(C5812q c5812q) {
            this.f39587a = c5812q;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.fragment.DialogHostFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC10660b {
        default Drawable getItemDrawable() {
            return null;
        }

        void onActionItemClicked(C10659a c10659a);

        void onDestroyActionMode();
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.fragment.DialogHostFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10661c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C10661c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return DialogHostFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.fragment.DialogHostFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10662d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C10662d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return DialogHostFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.fragment.DialogHostFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10663e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C10663e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = DialogHostFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.fragment.DialogHostFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10664f extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C10664f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return DialogHostFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.fragment.DialogHostFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10665g extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10664f f39592a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10665g(C10664f c10664f) {
            super(0);
            this.f39592a = c10664f;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f39592a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.fragment.DialogHostFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10666h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39593a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10666h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39593a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f39593a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.fragment.DialogHostFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10667i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39594a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10667i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39594a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39594a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.fragment.DialogHostFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10668j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f39596b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10668j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39596b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39596b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = DialogHostFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    static {
        C19966H c19966h = C19965G.f64588a;
        f39579d = C0002c.m10d(c19966h.mo26494b(DialogHostFragment.class).mo26514h(), ".BUNDLE_KEY_CLASS");
        f39580e = C0002c.m10d(c19966h.mo26494b(DialogHostFragment.class).mo26514h(), ".BUNDLE_KEY_THEME");
        f39581f = C0002c.m10d(c19966h.mo26494b(DialogHostFragment.class).mo26514h(), ".BUNDLE_WIDTH_RESOURCE");
        f39582g = C0002c.m10d(c19966h.mo26494b(DialogHostFragment.class).mo26514h(), ".BUNDLE_HEIGHT_RESOURCE");
        f39583h = C0002c.m10d(c19966h.mo26494b(DialogHostFragment.class).mo26514h(), ".KEY_GUEST_FRAGMENT_TAG");
    }

    public DialogHostFragment() {
        C19966H c19966h = C19965G.f64588a;
        this.f39585b = C9009a0.m12306a(this, c19966h.mo26494b(DialogFlowViewModel.class), new C10661c(), new C10662d(), new C10663e());
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C10665g(new C10664f()));
        this.f39586c = C9009a0.m12306a(this, c19966h.mo26494b(DialogHostViewModel.class), new C10666h(interfaceC8534kM11030a), new C10667i(interfaceC8534kM11030a), new C10668j(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: d1 */
    public final DialogHostViewModel m15256d1() {
        return (DialogHostViewModel) this.f39586c.getValue();
    }

    /* JADX INFO: renamed from: e1 */
    public final void m15257e1() {
        if (getChildFragmentManager().m12166Q()) {
            return;
        }
        ComponentCallbacksC9028o componentCallbacksC9028oM12158E = getChildFragmentManager().m12158E(this.f39584a);
        BaseActivityFragment baseActivityFragment = componentCallbacksC9028oM12158E instanceof BaseActivityFragment ? (BaseActivityFragment) componentCallbacksC9028oM12158E : null;
        if (baseActivityFragment != null) {
            baseActivityFragment.toString();
            baseActivityFragment.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        C19981l.m26525g(dialog, "dialog");
        super.onCancel(dialog);
        m15257e1();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt(f39580e)) : null;
        if (numValueOf == null || numValueOf.intValue() == 0) {
            return;
        }
        setStyle(0, numValueOf.intValue());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        final AbstractC22598q4 abstractC22598q4 = (AbstractC22598q4) C8878g.m11715d(inflater, R.layout.fragment_dialog_host, viewGroup, false, C8878g.f31039b);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("intent_key_is_dialog_flow_origin")) {
            abstractC22598q4.mo29025r0(abstractC22598q4.f31017d.getContext().getDrawable(R.drawable.ic_close));
            abstractC22598q4.f74957c0.setContentDescription(abstractC22598q4.f31017d.getContext().getString(R.string.cancel));
        }
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable(f39579d) : null;
        Class cls = serializable instanceof Class ? (Class) serializable : null;
        Object objNewInstance = cls != null ? cls.newInstance() : null;
        if (objNewInstance instanceof InterfaceC10660b) {
            abstractC22598q4.mo29022o0(((InterfaceC10660b) objNewInstance).getItemDrawable());
        }
        boolean z10 = objNewInstance instanceof ComponentCallbacksC9028o;
        if (z10 && bundle == null) {
            if (!getChildFragmentManager().m12166Q()) {
                ComponentCallbacksC9028o componentCallbacksC9028o = (ComponentCallbacksC9028o) objNewInstance;
                componentCallbacksC9028o.setArguments(getArguments());
                AbstractC8989G childFragmentManager = getChildFragmentManager();
                childFragmentManager.getClass();
                C9008a c9008a = new C9008a(childFragmentManager);
                String simpleName = objNewInstance.getClass().getSimpleName();
                this.f39584a = simpleName;
                c9008a.mo12268d(R.id.dialog_host_view_stub, componentCallbacksC9028o, simpleName, 1);
                final ComponentCallbacksC9028o componentCallbacksC9028o2 = (ComponentCallbacksC9028o) objNewInstance;
                c9008a.m12270f(new Runnable() { // from class: com.apple.android.music.collection.fragment.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str = DialogHostFragment.f39579d;
                        ComponentCallbacksC9028o componentCallbacksC9028o3 = componentCallbacksC9028o2;
                        componentCallbacksC9028o3.getViewLifecycleOwnerLiveData().observe(componentCallbacksC9028o3, new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new C0310d0(componentCallbacksC9028o3, 2, this)));
                    }
                });
                c9008a.m12297h(false);
            }
        } else if (!z10) {
            Objects.toString(objNewInstance);
        } else if (bundle != null) {
            this.f39584a = bundle.getString(f39583h);
        }
        C19981l.m26522d(abstractC22598q4);
        abstractC22598q4.mo11685g0(getViewLifecycleOwner());
        C9163d0 c9163d0 = this.f39585b;
        abstractC22598q4.mo29027t0(((DialogFlowViewModel) c9163d0.getValue()).getPromptMessageLiveResult());
        abstractC22598q4.mo29023p0(m15256d1().getActionModeTitleLiveResult());
        ((DialogFlowViewModel) c9163d0.getValue()).getPromptMessageLiveResult().observe(getViewLifecycleOwner(), new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new C7956g(abstractC22598q4, 1, this)));
        abstractC22598q4.f74957c0.setOnClickListener(new ViewOnClickListenerC10671b(this, 0));
        abstractC22598q4.f74958d0.setOnClickListener(new ViewOnClickListenerC10672c(this, 0));
        abstractC22598q4.f74953Y.setOnClickListener(new View.OnClickListener(abstractC22598q4, abstractC22598q4) { // from class: com.apple.android.music.collection.fragment.d

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC22598q4 f39604b;

            {
                this.f39604b = abstractC22598q4;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str = DialogHostFragment.f39579d;
                DialogHostFragment dialogHostFragment = this.f39603a;
                InterfaceC19679e interfaceC19679eM12158E = dialogHostFragment.getChildFragmentManager().m12158E(dialogHostFragment.f39584a);
                DialogHostFragment.InterfaceC10660b interfaceC10660b = interfaceC19679eM12158E instanceof DialogHostFragment.InterfaceC10660b ? (DialogHostFragment.InterfaceC10660b) interfaceC19679eM12158E : null;
                if (interfaceC10660b != null) {
                    interfaceC10660b.toString();
                    interfaceC10660b.onDestroyActionMode();
                    this.f39604b.mo29024q0(false);
                }
            }
        });
        abstractC22598q4.f74954Z.setOnClickListener(new View.OnClickListener(abstractC22598q4, abstractC22598q4) { // from class: com.apple.android.music.collection.fragment.e

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC22598q4 f39606b;

            {
                this.f39606b = abstractC22598q4;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str = DialogHostFragment.f39579d;
                DialogHostFragment dialogHostFragment = this.f39605a;
                InterfaceC19679e interfaceC19679eM12158E = dialogHostFragment.getChildFragmentManager().m12158E(dialogHostFragment.f39584a);
                DialogHostFragment.InterfaceC10660b interfaceC10660b = interfaceC19679eM12158E instanceof DialogHostFragment.InterfaceC10660b ? (DialogHostFragment.InterfaceC10660b) interfaceC19679eM12158E : null;
                if (interfaceC10660b != null) {
                    interfaceC10660b.toString();
                    interfaceC10660b.onActionItemClicked(new DialogHostFragment.C10659a(new C5812q(dialogHostFragment, interfaceC10660b, this.f39606b)));
                }
            }
        });
        m15256d1().getPositiveOptionEnabledLiveResult().observe(getViewLifecycleOwner(), new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new C3586s(abstractC22598q4, 4)));
        m15256d1().getPositiveOptionVisibleLiveResult().observe(getViewLifecycleOwner(), new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new C7958i(abstractC22598q4, 2)));
        m15256d1().getActionModeActiveLiveResult().observe(getViewLifecycleOwner(), new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new C5916N2(abstractC22598q4, 2)));
        m15256d1().getNegativeOptionDrawableLiveResult().observe(getViewLifecycleOwner(), new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new C7340n(abstractC22598q4, 4)));
        m15256d1().getPositiveOptionDrawableLiveResult().observe(getViewLifecycleOwner(), new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new C0308c0(abstractC22598q4, 3)));
        return abstractC22598q4.f31017d;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString(f39583h, this.f39584a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        int iIntValue;
        Dialog dialog;
        Window window;
        Window window2;
        int integer;
        int integer2;
        Integer numValueOf;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        int iIntValue2 = -1;
        Integer numValueOf2 = null;
        if (arguments == null) {
            iIntValue = -1;
        } else {
            int i10 = arguments.getInt(f39581f);
            if (i10 != 0) {
                try {
                    integer2 = view.getResources().getDimensionPixelSize(i10);
                } catch (Resources.NotFoundException unused) {
                    integer2 = view.getResources().getInteger(i10);
                }
                numValueOf = Integer.valueOf(integer2);
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = -1;
            }
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            int i11 = arguments2.getInt(f39582g);
            if (i11 != 0) {
                try {
                    integer = view.getResources().getDimensionPixelSize(i11);
                } catch (Resources.NotFoundException unused2) {
                    integer = view.getResources().getInteger(i11);
                }
                numValueOf2 = Integer.valueOf(integer);
            }
            if (numValueOf2 != null) {
                iIntValue2 = numValueOf2.intValue();
            }
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setLayout(iIntValue, iIntValue2);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCanceledOnTouchOutside(false);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 == null || !arguments3.getBoolean("intent_key_is_dialog_flow_origin") || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(R.style.AppTheme_DialogFlowDialog_WindowAnimations);
    }
}
