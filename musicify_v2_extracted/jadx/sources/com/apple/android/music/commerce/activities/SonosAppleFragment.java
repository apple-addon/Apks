package com.apple.android.music.commerce.activities;

import D1.v;
import E1.M;
import Nj.C1699g;
import Nj.G;
import Qj.InterfaceC1833h;
import Qj.k0;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.commerce.SonosViewModel;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.K0;
import com.apple.android.music.utils.f1;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.InterfaceC2824d;
import p020ai.q;
import p020ai.r;
import p338q8.AbstractC5985l0;
import p338q8.Vf;
import p338q8.jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/activities/SonosAppleFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SonosAppleFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC5985l0 f39953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap<String, String> f39954b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f39955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f39956d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.activities.SonosAppleFragment$onCreate$1", f = "SonosAppleFragment.kt", l = {61}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39957a;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAppleFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0476a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SonosAppleFragment f39959a;

            /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAppleFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0477a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f39960a;

                static {
                    int[] iArr = new int[com.apple.android.music.viewmodel.e.values().length];
                    try {
                        iArr[com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f39960a = iArr;
                }
            }

            public C0476a(SonosAppleFragment sonosAppleFragment) {
                this.f39959a = sonosAppleFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                if (C0477a.f39960a[((P9.a) obj).f15327a.ordinal()] == 1) {
                    boolean zG = A.b.g();
                    SonosAppleFragment sonosAppleFragment = this.f39959a;
                    if (zG) {
                        Qb.a.f15781a.getClass();
                        if (Qb.a.j()) {
                            sonosAppleFragment.f1();
                        } else {
                            ActivityC2871t activity = sonosAppleFragment.getActivity();
                            p pVar = activity instanceof p ? (p) activity : null;
                            if (pVar != null) {
                                pVar.W(new K0("sonosauth"));
                            }
                        }
                    } else {
                        sonosAppleFragment.d1(0, sonosAppleFragment.e1().getErrorIntent("User Cancelled"));
                    }
                }
                return Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SonosAppleFragment.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39957a;
            if (i10 == 0) {
                r.b(obj);
                P9.f.f15333a.getClass();
                k0 k0Var = P9.f.f15342j;
                C0476a c0476a = new C0476a(SonosAppleFragment.this);
                this.f39957a = 1;
                if (k0Var.f16132a.collect(c0476a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            throw new p020ai.h();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SonosAppleFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f39962a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f39962a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f39962a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f39963a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f39963a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f39963a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f39964a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f39964a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f39964a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f39966b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f39966b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f39966b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = SonosAppleFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SonosAppleFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new c(new b()));
        this.f39955c = a0.a(this, kotlin.jvm.internal.G.f62970a.b(SonosViewModel.class), new d(kVarA), new e(kVarA), new f(kVarA));
    }

    public final void d1(int i10, Intent intent) {
        Object objA;
        if (this.f39956d) {
            return;
        }
        this.f39956d = true;
        P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.SONOS_AUTH_RESULT, new com.apple.android.music.commerce.activities.d(i10, intent)));
        try {
            objA = Boolean.valueOf(M.g(this).f());
        } catch (Throwable th2) {
            objA = r.a(th2);
        }
        if (q.a(objA) == null) {
            return;
        }
        dismissAllowingStateLoss();
    }

    public final SonosViewModel e1() {
        return (SonosViewModel) this.f39955c.getValue();
    }

    public final void f1() {
        jg jgVar;
        jg jgVar2;
        jg jgVar3;
        CustomTextView customTextView;
        jg jgVar4;
        CustomTextView customTextView2;
        jg jgVar5;
        CustomTextView customTextView3;
        jg jgVar6;
        CustomTextView customTextView4;
        jg jgVar7;
        CustomTextView customTextView5;
        jg jgVar8;
        View view;
        jg jgVar9;
        View view2;
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("url")) != null) {
            Uri uri = Uri.parse(string);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Bundle bundle = new Bundle();
            HashMap map = new HashMap();
            kotlin.jvm.internal.l.d(queryParameterNames);
            for (String str : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str);
                if (queryParameter != null) {
                    map.put(str, queryParameter);
                }
            }
            bundle.putSerializable("request_params", map);
            e1().parseArguments(bundle);
        }
        AbstractC5985l0 abstractC5985l0 = this.f39953a;
        if (abstractC5985l0 != null && (jgVar9 = abstractC5985l0.f72827Z) != null && (view2 = jgVar9.f30564d) != null) {
            view2.setVisibility(0);
        }
        AbstractC5985l0 abstractC5985l1 = this.f39953a;
        if (abstractC5985l1 != null && (jgVar8 = abstractC5985l1.f72827Z) != null && (view = jgVar8.f30564d) != null) {
            view.setBackground(requireContext().getDrawable(R.drawable.rounded_background_system_dialog));
        }
        AbstractC5985l0 abstractC5985l2 = this.f39953a;
        if (abstractC5985l2 != null && (jgVar7 = abstractC5985l2.f72827Z) != null && (customTextView5 = jgVar7.f72757d0) != null) {
            customTextView5.setVisibility(8);
        }
        AbstractC5985l0 abstractC5985l3 = this.f39953a;
        if (abstractC5985l3 != null && (jgVar6 = abstractC5985l3.f72827Z) != null && (customTextView4 = jgVar6.f72751X) != null) {
            customTextView4.setVisibility(8);
        }
        AbstractC5985l0 abstractC5985l4 = this.f39953a;
        if (abstractC5985l4 != null && (jgVar5 = abstractC5985l4.f72827Z) != null && (customTextView3 = jgVar5.f72753Z) != null) {
            customTextView3.setVisibility(8);
        }
        AbstractC5985l0 abstractC5985l5 = this.f39953a;
        if (abstractC5985l5 != null && (jgVar4 = abstractC5985l5.f72827Z) != null && (customTextView2 = jgVar4.f72758e0) != null) {
            customTextView2.setText(getString(R.string.sonos_link_title));
        }
        AbstractC5985l0 abstractC5985l6 = this.f39953a;
        if (abstractC5985l6 != null && (jgVar3 = abstractC5985l6.f72827Z) != null && (customTextView = jgVar3.f72754a0) != null) {
            customTextView.setText(getString(R.string.sonos_link_description, v.e().a().userEmail()));
        }
        AbstractC5985l0 abstractC5985l7 = this.f39953a;
        ImageView imageView = null;
        CustomTextButton customTextButton = (abstractC5985l7 == null || (jgVar2 = abstractC5985l7.f72827Z) == null) ? null : jgVar2.f72755b0;
        if (customTextButton != null) {
            customTextButton.setText(getString(R.string.continue_button));
        }
        if (customTextButton != null) {
            customTextButton.setOnClickListener(new p009a7.f(this, 1));
        }
        AbstractC5985l0 abstractC5985l8 = this.f39953a;
        if (abstractC5985l8 != null && (jgVar = abstractC5985l8.f72827Z) != null) {
            imageView = jgVar.f72752Y;
        }
        if (imageView != null) {
            imageView.setOnClickListener(new p009a7.g(this, 1));
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @InterfaceC2824d
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 1007 && i11 == -1) {
            Objects.toString(intent);
            f1();
        } else if (i10 == 1009) {
            d1(i11, intent);
        } else {
            d1(0, null);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1699g.c(E.a.g(this), null, null, new a(null), 3);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        AbstractC5985l0 abstractC5985l0 = (AbstractC5985l0) androidx.databinding.g.d(inflater, R.layout.activity_sonos_layout, viewGroup, false, androidx.databinding.g.f30585b);
        this.f39953a = abstractC5985l0;
        if (abstractC5985l0 != null) {
            return abstractC5985l0.f30564d;
        }
        return null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        this.f39953a = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        WindowManager.LayoutParams attributes;
        if (f1.j(getActivity())) {
            if (getDialog() != null) {
                Dialog dialog = getDialog();
                kotlin.jvm.internal.l.d(dialog);
                Window window = dialog.getWindow();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ActivityC2871t activity = getActivity();
                Object systemService = activity != null ? activity.getSystemService("window") : null;
                kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
                Resources resources = getResources();
                kotlin.jvm.internal.l.f(resources, "getResources(...)");
                int dimension = (int) resources.getDimension(R.dimen.dialog_width_tablet);
                int dimension2 = (int) resources.getDimension(R.dimen.dialog_height_tablet);
                int i10 = displayMetrics.heightPixels;
                int i11 = f1.i(getActivity());
                if (i11 == 0) {
                    i11 = ((int) displayMetrics.density) * 21;
                }
                int iMin = Math.min(i10 - (i11 * 2), dimension2);
                if (window != null) {
                    window.setLayout(dimension, iMin);
                }
                if (window != null) {
                    window.setGravity(17);
                }
                attributes = window != null ? window.getAttributes() : null;
                if (attributes != null) {
                    attributes.x = 0;
                }
                if (attributes != null) {
                    attributes.y = 0;
                }
                if (window != null) {
                    window.setAttributes(attributes);
                }
            }
        } else if (getDialog() != null) {
            Dialog dialog2 = getDialog();
            kotlin.jvm.internal.l.d(dialog2);
            Window window2 = dialog2.getWindow();
            if (window2 != null) {
                window2.setLayout(-1, -1);
            }
            if (window2 != null) {
                window2.setGravity(80);
            }
            attributes = window2 != null ? window2.getAttributes() : null;
            if (attributes != null) {
                attributes.x = 0;
            }
            if (attributes != null) {
                attributes.y = 0;
            }
            if (window2 != null) {
                window2.setAttributes(attributes);
            }
        }
        super.onResume();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        Vf vf2;
        Loader loader;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        Uri uri = null;
        uri = null;
        if (J0.h(getContext(), "sonosauth")) {
            AbstractC5985l0 abstractC5985l0 = this.f39953a;
            if (abstractC5985l0 != null && (vf2 = abstractC5985l0.f72826Y) != null && (loader = vf2.f71396X) != null) {
                loader.e(true);
            }
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                if (Qb.a.j()) {
                    f1();
                    return;
                }
                return;
            } else {
                ActivityC2871t activity = getActivity();
                p pVar = activity instanceof p ? (p) activity : null;
                if (pVar != null) {
                    pVar.W(new K0("sonosauth"));
                    return;
                }
                return;
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("content_uri")) != null) {
            uri = Uri.parse(string);
        }
        Objects.toString(uri);
        if (uri != null) {
            this.f39954b = new HashMap<>();
            for (String str : uri.getQueryParameterNames()) {
                this.f39954b.put(str, uri.getQueryParameter(str));
            }
            Bundle bundle2 = new Bundle();
            this.f39954b.put("deepLink", "true");
            bundle2.putString("url", uri.toString());
            bundle2.putString("bag_key", "sonosauth");
            bundle2.putSerializable("request_params", this.f39954b);
            bundle2.putInt("intentFlag", 33554432);
            M9.p.p(M.g(this), R.id.sonos_page_commerce_view, bundle2, null, null, 12);
        }
    }
}
