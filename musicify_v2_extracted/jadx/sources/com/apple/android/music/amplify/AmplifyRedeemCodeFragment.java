package com.apple.android.music.amplify;

import D1.v;
import Gj.A;
import H.C1151a;
import I6.P;
import X8.C2736u;
import X8.C2737v;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.g;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p009a7.h;
import p009a7.i;
import p009a7.j;
import p020ai.k;
import p020ai.m;
import p338q8.AbstractC5922h4;
import p338q8.AbstractC5955j4;
import p338q8.AbstractC5989l4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AmplifyRedeemCodeFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f38311k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC5989l4 f38312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f38313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CustomTextButton f38314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CustomEditText f38315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Loader f38316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f38317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CustomTextButton f38318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f38319h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f38320j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public a() {
        }

        public final void a() {
            AmplifyRedeemCodeFragment.this.finish();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return AmplifyRedeemCodeFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f38323a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f38323a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f38323a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38324a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(k kVar) {
            super(0);
            this.f38324a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f38324a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f38325a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(k kVar) {
            super(0);
            this.f38325a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f38325a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f38327b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(k kVar) {
            super(0);
            this.f38327b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f38327b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = AmplifyRedeemCodeFragment.this.getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AmplifyRedeemCodeFragment() {
        k kVarA = p020ai.l.a(m.NONE, new c(new b()));
        this.f38319h = a0.a(this, G.f62970a.b(AmplifyLoadingViewModel.class), new d(kVarA), new e(kVarA), new f(kVarA));
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    /* JADX INFO: renamed from: getLoader, reason: from getter */
    public final Loader getF38316e() {
        return this.f38316e;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        AbstractC5989l4 abstractC5989l4 = (AbstractC5989l4) g.d(inflater, R.layout.fragment_amplify_redeem_code, viewGroup, false, g.f30585b);
        this.f38312a = abstractC5989l4;
        if (abstractC5989l4 == null) {
            l.m("mBinding");
            throw null;
        }
        CustomTextView customTextView = abstractC5989l4.f72852a0.f72306X;
        AbstractC5922h4 abstractC5922h4 = abstractC5989l4.f72850Y;
        this.f38313b = abstractC5922h4.f72514X;
        this.f38314c = abstractC5922h4.f72516Z;
        this.f38315d = abstractC5922h4.f72517a0;
        this.f38316e = abstractC5989l4.f72849X;
        AbstractC5955j4 abstractC5955j4 = abstractC5989l4.f72851Z;
        this.f38317f = abstractC5955j4.f72702Z;
        this.f38318g = abstractC5955j4.f72703a0;
        if (customTextView != null) {
            customTextView.setOnClickListener(new View.OnClickListener() { // from class: a7.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i10 = AmplifyRedeemCodeFragment.f38311k;
                    this.f28830a.finish();
                }
            });
        }
        ImageView imageView = this.f38313b;
        if (imageView != null) {
            imageView.setOnClickListener(new p009a7.f(this, 0));
        }
        ImageView imageView2 = this.f38317f;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new p009a7.g(this, 0));
        }
        CustomTextButton customTextButton = this.f38318g;
        if (customTextButton != null) {
            customTextButton.setOnClickListener(new h(this, 0));
        }
        CustomTextButton customTextButton2 = this.f38314c;
        if (customTextButton2 != null) {
            customTextButton2.setOnClickListener(new i(this, 0));
        }
        CustomEditText customEditText = this.f38315d;
        if (customEditText != null) {
            customEditText.setOnEditorActionListener(new p009a7.k(this));
        }
        Bundle arguments = getArguments();
        this.f38320j = arguments != null ? arguments.getString("intent_fragment_redeem_code") : null;
        AbstractC5989l4 abstractC5989l5 = this.f38312a;
        if (abstractC5989l5 == null) {
            l.m("mBinding");
            throw null;
        }
        View view = abstractC5989l5.f30564d;
        l.f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        l.g(view, "view");
        super.onViewCreated(view, bundle);
        AbstractC5989l4 abstractC5989l4 = this.f38312a;
        if (abstractC5989l4 == null) {
            l.m("mBinding");
            throw null;
        }
        String str = this.f38320j;
        abstractC5989l4.p0(str == null || A.Q(str));
        String str2 = this.f38320j;
        if (str2 != null) {
            A.Q(str2);
        }
        View view2 = getView();
        if (view2 != null) {
            view2.setOnTouchListener(new View.OnTouchListener() { // from class: a7.d
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view3, MotionEvent motionEvent) {
                    int i10 = AmplifyRedeemCodeFragment.f38311k;
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            return false;
                        }
                        return view3.performClick();
                    }
                    AmplifyRedeemCodeFragment amplifyRedeemCodeFragment = this.f28829a;
                    amplifyRedeemCodeFragment.dismissKeyboard();
                    CustomEditText customEditText = amplifyRedeemCodeFragment.f38315d;
                    if (customEditText == null) {
                        return false;
                    }
                    customEditText.clearFocus();
                    return false;
                }
            });
        }
        int i10 = 1;
        r1().getLoadingLiveData().observe(getViewLifecycleOwner(), new C2736u(this, i10));
        r1().getResponseLiveData().observe(getViewLifecycleOwner(), new C2737v(this, i10));
        String str3 = this.f38320j;
        if (str3 != null) {
            p144gc.d dVarD = p144gc.d.d();
            Context context = getContext();
            dVarD.getClass();
            if (p144gc.d.f(context)) {
                s1(str3);
                return;
            }
            p144gc.d dVarD2 = p144gc.d.d();
            Context context2 = getContext();
            a aVar = new a();
            dVarD2.getClass();
            p144gc.d.j(context2, -1, aVar);
        }
    }

    public final AmplifyLoadingViewModel r1() {
        return (AmplifyLoadingViewModel) this.f38319h.getValue();
    }

    public final void s1(String str) {
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB == null && !canLoadContent()) {
            t1();
            return;
        }
        if (bagConfigB != null) {
            r1().redeemCode(str);
            return;
        }
        ConfigurationStore configurationStoreD = v.e().d();
        C viewLifecycleOwner = getViewLifecycleOwner();
        l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ConfigurationStore.awaitBagConfigWithTimeout$default(configurationStoreD, E.a.g(viewLifecycleOwner), new j(this, 0, str), new p009a7.b(this, 0), 0L, 8, null);
    }

    public final void t1() {
        ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
        C3368b.c cVarD = P.d(arrayList, new C3368b.d(getString(R.string.ok), new p009a7.c(this, 0)));
        cVarD.f40223a = getString(R.string.network_error_title);
        cVarD.f40224b = getString(R.string.network_error_description);
        cVarD.f40225c = arrayList;
        showCommonDialog(cVarD);
    }
}
