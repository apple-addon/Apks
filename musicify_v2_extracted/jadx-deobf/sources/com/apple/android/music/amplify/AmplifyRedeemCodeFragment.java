package com.apple.android.music.amplify;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p087E.C0911a;
import p149Gj.C1708A;
import p150H.C1787a;
import p177I6.C2282P;
import p485X8.C7745u;
import p485X8.C7746v;
import p546a7.C8429b;
import p546a7.C8437j;
import p546a7.C8438k;
import p546a7.ViewOnClickListenerC8430c;
import p546a7.ViewOnClickListenerC8433f;
import p546a7.ViewOnClickListenerC8434g;
import p546a7.ViewOnClickListenerC8435h;
import p546a7.ViewOnClickListenerC8436i;
import p658gc.C18715d;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22441h4;
import p829q8.AbstractC22477j4;
import p829q8.AbstractC22513l4;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AmplifyRedeemCodeFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f39475k = 0;

    /* JADX INFO: renamed from: a */
    public AbstractC22513l4 f39476a;

    /* JADX INFO: renamed from: b */
    public ImageView f39477b;

    /* JADX INFO: renamed from: c */
    public CustomTextButton f39478c;

    /* JADX INFO: renamed from: d */
    public CustomEditText f39479d;

    /* JADX INFO: renamed from: e */
    public Loader f39480e;

    /* JADX INFO: renamed from: f */
    public ImageView f39481f;

    /* JADX INFO: renamed from: g */
    public CustomTextButton f39482g;

    /* JADX INFO: renamed from: h */
    public final C9163d0 f39483h;

    /* JADX INFO: renamed from: j */
    public String f39484j;

    /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyRedeemCodeFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10619a {
        public C10619a() {
        }

        /* JADX INFO: renamed from: a */
        public final void m15224a() {
            AmplifyRedeemCodeFragment.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyRedeemCodeFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10620b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C10620b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return AmplifyRedeemCodeFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyRedeemCodeFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10621c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10620b f39487a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10621c(C10620b c10620b) {
            super(0);
            this.f39487a = c10620b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f39487a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyRedeemCodeFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10622d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39488a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10622d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39488a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f39488a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyRedeemCodeFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10623e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39489a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10623e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39489a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39489a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.amplify.AmplifyRedeemCodeFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10624f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f39491b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10624f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39491b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39491b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = AmplifyRedeemCodeFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AmplifyRedeemCodeFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C10621c(new C10620b()));
        this.f39483h = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(AmplifyLoadingViewModel.class), new C10622d(interfaceC8534kM11030a), new C10623e(interfaceC8534kM11030a), new C10624f(interfaceC8534kM11030a));
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    /* JADX INFO: renamed from: getLoader, reason: from getter */
    public final Loader getF39480e() {
        return this.f39480e;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        AbstractC22513l4 abstractC22513l4 = (AbstractC22513l4) C8878g.m11715d(inflater, R.layout.fragment_amplify_redeem_code, viewGroup, false, C8878g.f31039b);
        this.f39476a = abstractC22513l4;
        if (abstractC22513l4 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        CustomTextView customTextView = abstractC22513l4.f74560a0.f74014X;
        AbstractC22441h4 abstractC22441h4 = abstractC22513l4.f74558Y;
        this.f39477b = abstractC22441h4.f74222X;
        this.f39478c = abstractC22441h4.f74224Z;
        this.f39479d = abstractC22441h4.f74225a0;
        this.f39480e = abstractC22513l4.f74557X;
        AbstractC22477j4 abstractC22477j4 = abstractC22513l4.f74559Z;
        this.f39481f = abstractC22477j4.f74410Z;
        this.f39482g = abstractC22477j4.f74411a0;
        if (customTextView != null) {
            customTextView.setOnClickListener(new View.OnClickListener() { // from class: a7.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i10 = AmplifyRedeemCodeFragment.f39475k;
                    this.f29240a.finish();
                }
            });
        }
        ImageView imageView = this.f39477b;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC8433f(this, 0));
        }
        ImageView imageView2 = this.f39481f;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new ViewOnClickListenerC8434g(this, 0));
        }
        CustomTextButton customTextButton = this.f39482g;
        if (customTextButton != null) {
            customTextButton.setOnClickListener(new ViewOnClickListenerC8435h(this, 0));
        }
        CustomTextButton customTextButton2 = this.f39478c;
        if (customTextButton2 != null) {
            customTextButton2.setOnClickListener(new ViewOnClickListenerC8436i(this, 0));
        }
        CustomEditText customEditText = this.f39479d;
        if (customEditText != null) {
            customEditText.setOnEditorActionListener(new C8438k(this));
        }
        Bundle arguments = getArguments();
        this.f39484j = arguments != null ? arguments.getString("intent_fragment_redeem_code") : null;
        AbstractC22513l4 abstractC22513l5 = this.f39476a;
        if (abstractC22513l5 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        View view = abstractC22513l5.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        AbstractC22513l4 abstractC22513l4 = this.f39476a;
        if (abstractC22513l4 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        String str = this.f39484j;
        abstractC22513l4.mo28968p0(str == null || C1708A.m2860Q(str));
        String str2 = this.f39484j;
        if (str2 != null) {
            C1708A.m2860Q(str2);
        }
        View view2 = getView();
        if (view2 != null) {
            view2.setOnTouchListener(new View.OnTouchListener() { // from class: a7.d
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view3, MotionEvent motionEvent) {
                    int i10 = AmplifyRedeemCodeFragment.f39475k;
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            return false;
                        }
                        return view3.performClick();
                    }
                    AmplifyRedeemCodeFragment amplifyRedeemCodeFragment = this.f29239a;
                    amplifyRedeemCodeFragment.dismissKeyboard();
                    CustomEditText customEditText = amplifyRedeemCodeFragment.f39479d;
                    if (customEditText == null) {
                        return false;
                    }
                    customEditText.clearFocus();
                    return false;
                }
            });
        }
        int i10 = 1;
        m15221r1().getLoadingLiveData().observe(getViewLifecycleOwner(), new C7745u(this, i10));
        m15221r1().getResponseLiveData().observe(getViewLifecycleOwner(), new C7746v(this, i10));
        String str3 = this.f39484j;
        if (str3 != null) {
            C18715d c18715dM24829d = C18715d.m24829d();
            Context context = getContext();
            c18715dM24829d.getClass();
            if (C18715d.m24831f(context)) {
                m15222s1(str3);
                return;
            }
            C18715d c18715dM24829d2 = C18715d.m24829d();
            Context context2 = getContext();
            C10619a c10619a = new C10619a();
            c18715dM24829d2.getClass();
            C18715d.m24835j(context2, -1, c10619a);
        }
    }

    /* JADX INFO: renamed from: r1 */
    public final AmplifyLoadingViewModel m15221r1() {
        return (AmplifyLoadingViewModel) this.f39483h.getValue();
    }

    /* JADX INFO: renamed from: s1 */
    public final void m15222s1(String str) {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b == null && !canLoadContent()) {
            m15223t1();
            return;
        }
        if (bagConfigM3016b != null) {
            m15221r1().redeemCode(str);
            return;
        }
        ConfigurationStore configurationStoreM26792d = C0767v.m1394e().m26792d();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ConfigurationStore.awaitBagConfigWithTimeout$default(configurationStoreM26792d, C0911a.m1575g(viewLifecycleOwner), new C8437j(this, 0, str), new C8429b(this, 0), 0L, 8, null);
    }

    /* JADX INFO: renamed from: t1 */
    public final void m15223t1() {
        ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(getString(R.string.ok), new ViewOnClickListenerC8430c(this, 0)));
        cVarM3638d.f41406a = getString(R.string.network_error_title);
        cVarM3638d.f41407b = getString(R.string.network_error_description);
        cVarM3638d.f41408c = arrayList;
        showCommonDialog(cVarM3638d);
    }
}
