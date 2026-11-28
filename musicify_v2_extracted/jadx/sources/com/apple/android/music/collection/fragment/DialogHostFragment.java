package com.apple.android.music.collection.fragment;

import Ba.c0;
import M0.s;
import Sa.C2143q;
import Sb.N2;
import W.C2655n;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogFlowViewModel;
import com.apple.android.music.collection.DialogHostViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p020ai.k;
import p020ai.m;
import p338q8.AbstractC6074q4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/collection/fragment/DialogHostFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogHostFragment extends DialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f38410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f38411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f38412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f38413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f38414h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f38415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f38416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f38417c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2143q f38418a;

        public a(C2143q c2143q) {
            this.f38418a = c2143q;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        default Drawable getItemDrawable() {
            return null;
        }

        void onActionItemClicked(a aVar);

        void onDestroyActionMode();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<f0> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return DialogHostFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<p374s3.a> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return DialogHostFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<e0.c> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = DialogHostFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return DialogHostFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f38423a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(f fVar) {
            super(0);
            this.f38423a = fVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f38423a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38424a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(k kVar) {
            super(0);
            this.f38424a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f38424a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38425a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(k kVar) {
            super(0);
            this.f38425a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f38425a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f38427b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(k kVar) {
            super(0);
            this.f38427b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f38427b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = DialogHostFragment.this.getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    static {
        H h3 = G.f62970a;
        f38410d = A.c.d(h3.b(DialogHostFragment.class).h(), ".BUNDLE_KEY_CLASS");
        f38411e = A.c.d(h3.b(DialogHostFragment.class).h(), ".BUNDLE_KEY_THEME");
        f38412f = A.c.d(h3.b(DialogHostFragment.class).h(), ".BUNDLE_WIDTH_RESOURCE");
        f38413g = A.c.d(h3.b(DialogHostFragment.class).h(), ".BUNDLE_HEIGHT_RESOURCE");
        f38414h = A.c.d(h3.b(DialogHostFragment.class).h(), ".KEY_GUEST_FRAGMENT_TAG");
    }

    public DialogHostFragment() {
        H h3 = G.f62970a;
        this.f38416b = a0.a(this, h3.b(DialogFlowViewModel.class), new c(), new d(), new e());
        k kVarA = p020ai.l.a(m.NONE, new g(new f()));
        this.f38417c = a0.a(this, h3.b(DialogHostViewModel.class), new h(kVarA), new i(kVarA), new j(kVarA));
    }

    public final DialogHostViewModel d1() {
        return (DialogHostViewModel) this.f38417c.getValue();
    }

    public final void e1() {
        if (getChildFragmentManager().Q()) {
            return;
        }
        ComponentCallbacksC2867o componentCallbacksC2867oE = getChildFragmentManager().E(this.f38415a);
        BaseActivityFragment baseActivityFragment = componentCallbacksC2867oE instanceof BaseActivityFragment ? (BaseActivityFragment) componentCallbacksC2867oE : null;
        if (baseActivityFragment != null) {
            baseActivityFragment.toString();
            baseActivityFragment.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        l.g(dialog, "dialog");
        super.onCancel(dialog);
        e1();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt(f38411e)) : null;
        if (numValueOf == null || numValueOf.intValue() == 0) {
            return;
        }
        setStyle(0, numValueOf.intValue());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        l.g(inflater, "inflater");
        final AbstractC6074q4 abstractC6074q4 = (AbstractC6074q4) androidx.databinding.g.d(inflater, R.layout.fragment_dialog_host, viewGroup, false, androidx.databinding.g.f30585b);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("intent_key_is_dialog_flow_origin")) {
            abstractC6074q4.r0(abstractC6074q4.f30564d.getContext().getDrawable(R.drawable.ic_close));
            abstractC6074q4.f73249c0.setContentDescription(abstractC6074q4.f30564d.getContext().getString(R.string.cancel));
        }
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable(f38410d) : null;
        Class cls = serializable instanceof Class ? (Class) serializable : null;
        Object objNewInstance = cls != null ? cls.newInstance() : null;
        if (objNewInstance instanceof b) {
            abstractC6074q4.o0(((b) objNewInstance).getItemDrawable());
        }
        boolean z10 = objNewInstance instanceof ComponentCallbacksC2867o;
        if (z10 && bundle == null) {
            if (!getChildFragmentManager().Q()) {
                ComponentCallbacksC2867o componentCallbacksC2867o = (ComponentCallbacksC2867o) objNewInstance;
                componentCallbacksC2867o.setArguments(getArguments());
                androidx.fragment.app.G childFragmentManager = getChildFragmentManager();
                childFragmentManager.getClass();
                C2853a c2853a = new C2853a(childFragmentManager);
                String simpleName = objNewInstance.getClass().getSimpleName();
                this.f38415a = simpleName;
                c2853a.d(R.id.dialog_host_view_stub, componentCallbacksC2867o, simpleName, 1);
                final ComponentCallbacksC2867o componentCallbacksC2867o2 = (ComponentCallbacksC2867o) objNewInstance;
                c2853a.f(new Runnable() { // from class: com.apple.android.music.collection.fragment.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str = DialogHostFragment.f38410d;
                        ComponentCallbacksC2867o componentCallbacksC2867o3 = componentCallbacksC2867o2;
                        componentCallbacksC2867o3.getViewLifecycleOwnerLiveData().observe(componentCallbacksC2867o3, new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new Ba.d0(componentCallbacksC2867o3, 2, this)));
                    }
                });
                c2853a.h(false);
            }
        } else if (!z10) {
            Objects.toString(objNewInstance);
        } else if (bundle != null) {
            this.f38415a = bundle.getString(f38414h);
        }
        l.d(abstractC6074q4);
        abstractC6074q4.g0(getViewLifecycleOwner());
        d0 d0Var = this.f38416b;
        abstractC6074q4.t0(((DialogFlowViewModel) d0Var.getValue()).getPromptMessageLiveResult());
        abstractC6074q4.p0(d1().getActionModeTitleLiveResult());
        ((DialogFlowViewModel) d0Var.getValue()).getPromptMessageLiveResult().observe(getViewLifecycleOwner(), new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new Y9.g(abstractC6074q4, 1, this)));
        abstractC6074q4.f73249c0.setOnClickListener(new com.apple.android.music.collection.fragment.b(this, 0));
        abstractC6074q4.f73250d0.setOnClickListener(new com.apple.android.music.collection.fragment.c(this, 0));
        abstractC6074q4.f73245Y.setOnClickListener(new View.OnClickListener(abstractC6074q4, abstractC6074q4) { // from class: com.apple.android.music.collection.fragment.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractC6074q4 f38435b;

            {
                this.f38435b = abstractC6074q4;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str = DialogHostFragment.f38410d;
                DialogHostFragment dialogHostFragment = this.f38434a;
                p218k5.e eVarE = dialogHostFragment.getChildFragmentManager().E(dialogHostFragment.f38415a);
                DialogHostFragment.b bVar = eVarE instanceof DialogHostFragment.b ? (DialogHostFragment.b) eVarE : null;
                if (bVar != null) {
                    bVar.toString();
                    bVar.onDestroyActionMode();
                    this.f38435b.q0(false);
                }
            }
        });
        abstractC6074q4.f73246Z.setOnClickListener(new View.OnClickListener(abstractC6074q4, abstractC6074q4) { // from class: com.apple.android.music.collection.fragment.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractC6074q4 f38437b;

            {
                this.f38437b = abstractC6074q4;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str = DialogHostFragment.f38410d;
                DialogHostFragment dialogHostFragment = this.f38436a;
                p218k5.e eVarE = dialogHostFragment.getChildFragmentManager().E(dialogHostFragment.f38415a);
                DialogHostFragment.b bVar = eVarE instanceof DialogHostFragment.b ? (DialogHostFragment.b) eVarE : null;
                if (bVar != null) {
                    bVar.toString();
                    bVar.onActionItemClicked(new DialogHostFragment.a(new C2143q(dialogHostFragment, bVar, this.f38437b)));
                }
            }
        });
        d1().getPositiveOptionEnabledLiveResult().observe(getViewLifecycleOwner(), new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new s(abstractC6074q4, 4)));
        d1().getPositiveOptionVisibleLiveResult().observe(getViewLifecycleOwner(), new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new Y9.i(abstractC6074q4, 2)));
        d1().getActionModeActiveLiveResult().observe(getViewLifecycleOwner(), new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new N2(abstractC6074q4, 2)));
        d1().getNegativeOptionDrawableLiveResult().observe(getViewLifecycleOwner(), new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new C2655n(abstractC6074q4, 4)));
        d1().getPositiveOptionDrawableLiveResult().observe(getViewLifecycleOwner(), new DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0(new c0(abstractC6074q4, 3)));
        return abstractC6074q4.f30564d;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString(f38414h, this.f38415a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        int iIntValue;
        Dialog dialog;
        Window window;
        Window window2;
        int integer;
        int integer2;
        Integer numValueOf;
        l.g(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        int iIntValue2 = -1;
        Integer numValueOf2 = null;
        if (arguments == null) {
            iIntValue = -1;
        } else {
            int i10 = arguments.getInt(f38412f);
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
            int i11 = arguments2.getInt(f38413g);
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
