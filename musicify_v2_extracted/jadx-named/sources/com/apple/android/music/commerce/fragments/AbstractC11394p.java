package com.apple.android.music.commerce.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9170h;
import com.apple.android.music.R;
import com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p145Gf.ViewOnClickListenerC1696x;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.C4101g;
import p324P9.C4597i;
import p722k.ActivityC19609d;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;
import p943x2.InterfaceC24886h;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/commerce/fragments/p;", "Landroidx/fragment/app/DialogFragment;", "LN8/q;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC11394p extends DialogFragment implements InterfaceC3945q {

    /* JADX INFO: renamed from: a */
    public final String f41451a = AbstractC11394p.class.getName();

    /* JADX INFO: renamed from: b */
    public final C9163d0 f41452b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(OffersOrStorePageVisibilityViewModel.class), new c(), new d(), new e());

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC9170h {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC9170h
        public final void onStart(InterfaceC9131C owner) {
            C19981l.m26525g(owner, "owner");
            ((OffersOrStorePageVisibilityViewModel) AbstractC11394p.this.f41452b.getValue()).onOffersPageStarted();
        }

        @Override // androidx.lifecycle.InterfaceC9170h
        public final void onStop(InterfaceC9131C interfaceC9131C) {
            ((OffersOrStorePageVisibilityViewModel) AbstractC11394p.this.f41452b.getValue()).onOffersPageStopped();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ClickableSpan {
        public b() {
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(View widget) {
            C19981l.m26525g(widget, "widget");
            AbstractC11394p abstractC11394p = AbstractC11394p.this;
            C15564i.f52666a.getClass();
            String country = Locale.getDefault().getCountry();
            String str = Locale.getDefault().getLanguage() + "-" + country;
            C19981l.m26522d(country);
            String strM2970B = C1732w.m2970B(C1732w.m2970B("https://www.myunidays.com/{country}/{language}/privacy-policy", "{country}", country), "{language}", str);
            EnumC13331b.m16921t(abstractC11394p.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "PrivacyPolicy", null, null, null);
            abstractC11394p.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strM2970B)));
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint ds) {
            C19981l.m26525g(ds, "ds");
            ds.setUnderlineText(false);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return AbstractC11394p.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return AbstractC11394p.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = AbstractC11394p.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: d1 */
    public static void m15728d1(AbstractC11394p abstractC11394p, int i10) {
        abstractC11394p.m15730j1((i10 & 1) == 0, (i10 & 2) == 0);
    }

    /* JADX INFO: renamed from: i1 */
    public static boolean m15729i1(FuseSkuDetailsResponse fuseSkuDetailsResponse, FuseSkuDetails fuseSkuDetails) {
        String sku;
        C19981l.m26525g(fuseSkuDetailsResponse, "fuseSkuDetailsResponse");
        List<FuseSkuDetails> skuList = fuseSkuDetailsResponse.getSkuList();
        if (skuList == null) {
            return false;
        }
        for (FuseSkuDetails fuseSkuDetails2 : skuList) {
            if (fuseSkuDetails != null && (sku = fuseSkuDetails.getSku()) != null && sku.equals(fuseSkuDetails2.getSku())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e1 */
    public int mo15720e1() {
        return 1007;
    }

    /* JADX INFO: renamed from: f1 */
    public abstract Intent mo15683f1();

    /* JADX INFO: renamed from: g1 */
    public void mo15694g1(int i10, Bundle bundle) {
        toString();
        if (i10 == 1) {
            m15728d1(this, 3);
            return;
        }
        if (i10 == 2) {
            mo15685k1();
            return;
        }
        switch (i10) {
            case 103:
                showLoader(true, false);
                break;
            case 104:
                showLoader(false, false);
                break;
            case 105:
                showLoader(false, false);
                Objects.toString(bundle);
                if (bundle != null) {
                    ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
                    if (bundle.getBoolean("closePageOnCancelDialog", false)) {
                        arrayList.add(new C11378b.d(getString(R.string.ok), new ViewOnClickListenerC1696x(this, 2)));
                    } else {
                        arrayList.add(new C11378b.d(getString(R.string.ok), null));
                    }
                    C11378b.c cVar = new C11378b.c();
                    String string = bundle.getString("dialog_title");
                    if (string == null) {
                        string = requireContext().getString(R.string.library_error_common_title);
                        C19981l.m26524f(string, "getString(...)");
                    }
                    cVar.f41406a = string;
                    cVar.f41407b = bundle.getString("dialog_message");
                    cVar.f41408c = arrayList;
                    C11378b c11378bM15723e1 = C11378b.m15723e1(cVar);
                    BaseActivity baseActivity = (BaseActivity) getContext();
                    C19981l.m26522d(baseActivity);
                    c11378bM15723e1.show(baseActivity.m12337M(), "b");
                }
                break;
        }
    }

    /* JADX INFO: renamed from: getLoader */
    public Loader getF41375k() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final C3932d getMetricImpressionLogger() {
        return new C3932d();
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return "";
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return EnumC13331b.INSTANCE.m16929n();
    }

    public HashMap<String, Object> getMetricPageDetails() {
        return new HashMap<>();
    }

    public String getMetricPageId() {
        return "";
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageSearchTerm() {
        return "";
    }

    public String getMetricPageType() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getRefApp() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getRefUrl() {
        return null;
    }

    /* JADX INFO: renamed from: h1 */
    public boolean mo15684h1(C4597i event) {
        C19981l.m26525g(event, "event");
        return true;
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF50278l0() {
        return true;
    }

    @Override // p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return false;
    }

    /* JADX INFO: renamed from: isPageReadyForMetric */
    public boolean getIsPageReadyForMetric() {
        return true;
    }

    /* JADX INFO: renamed from: j1 */
    public final void m15730j1(boolean z10, boolean z11) {
        ComponentCallbacksC9028o componentCallbacksC9028oPrevious;
        Context context;
        if (z10 && (context = getContext()) != null) {
            EnumC13331b.m16921t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.CANCEL, "NotNow", null, null, null);
        }
        List<ComponentCallbacksC9028o> listM12262f = getParentFragmentManager().f31340c.m12262f();
        C19981l.m26524f(listM12262f, "getFragments(...)");
        ListIterator<ComponentCallbacksC9028o> listIterator = listM12262f.listIterator(listM12262f.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                componentCallbacksC9028oPrevious = null;
                break;
            }
            componentCallbacksC9028oPrevious = listIterator.previous();
            ComponentCallbacksC9028o componentCallbacksC9028o = componentCallbacksC9028oPrevious;
            if ((componentCallbacksC9028o instanceof DialogFragment) && ((DialogFragment) componentCallbacksC9028o).isAdded()) {
                break;
            }
        }
        ComponentCallbacksC9028o componentCallbacksC9028o2 = componentCallbacksC9028oPrevious;
        boolean z12 = componentCallbacksC9028o2 == null || componentCallbacksC9028o2 == this;
        toString();
        toString();
        if (z12) {
            Intent intentMo15683f1 = mo15683f1();
            Objects.toString(intentMo15683f1);
            toString();
            if (z11) {
                if (intentMo15683f1 == null) {
                    intentMo15683f1 = new Intent();
                }
                intentMo15683f1.putExtra("navigate_to_home", z11);
            }
            ActivityC9033t activity = getActivity();
            boolean z13 = getActivity() instanceof InterfaceC11380c;
            Objects.toString(activity);
            Objects.toString(intentMo15683f1);
            InterfaceC24886h activity2 = getActivity();
            InterfaceC11380c interfaceC11380c = activity2 instanceof InterfaceC11380c ? (InterfaceC11380c) activity2 : null;
            if (intentMo15683f1 != null) {
                List<ComponentCallbacksC9028o> listM12262f2 = getParentFragmentManager().f31340c.m12262f();
                C19981l.m26524f(listM12262f2, "getFragments(...)");
                ArrayList<AbstractC11394p> arrayList = new ArrayList();
                for (Object obj : listM12262f2) {
                    if (obj instanceof AbstractC11394p) {
                        arrayList.add(obj);
                    }
                }
                for (AbstractC11394p abstractC11394p : arrayList) {
                    Objects.toString(abstractC11394p);
                    abstractC11394p.dismissAllowingStateLoss();
                }
                if (!getParentFragmentManager().m12166Q()) {
                    getParentFragmentManager().m12155B();
                }
                if (interfaceC11380c != null) {
                    interfaceC11380c.m15726f(mo15720e1(), -1, intentMo15683f1);
                    return;
                }
                return;
            }
            if (interfaceC11380c != null) {
                interfaceC11380c.m15726f(mo15720e1(), 0, new Intent());
            }
        } else {
            toString();
        }
        if (isRemoving() || isDetached() || !isAdded() || getView() == null) {
            return;
        }
        dismissAllowingStateLoss();
    }

    /* JADX INFO: renamed from: k1 */
    public abstract void mo15685k1();

    /* JADX INFO: renamed from: l1 */
    public final void m15731l1(CustomTextView customTextView, String str) {
        if (str == null) {
            if (customTextView != null) {
                customTextView.setVisibility(8);
                return;
            }
            return;
        }
        String string = getResources().getString(R.string.unidays_privacy_policy);
        C19981l.m26524f(string, "getString(...)");
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(requireContext().getColor(R.color.color_primary));
        b bVar = new b();
        SpannableString spannableStringValueOf = SpannableString.valueOf(new SpannableStringBuilder(str));
        int iM2855L = C1708A.m2855L(spannableStringValueOf, string, 0, true);
        if (iM2855L >= 0) {
            spannableStringValueOf.setSpan(foregroundColorSpan, iM2855L, string.length() + iM2855L, 17);
            spannableStringValueOf.setSpan(bVar, iM2855L, string.length() + iM2855L, 17);
        }
        if (customTextView != null) {
            customTextView.setText(spannableStringValueOf);
        }
        if (customTextView != null) {
            customTextView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (customTextView != null) {
            customTextView.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: m1 */
    public final void m15732m1(ActivityC9033t activityC9033t) {
        ActivityC9033t activity = getActivity();
        Objects.toString(activity instanceof ActivityC19609d ? (ActivityC19609d) activity : null);
        ArrayList<C11378b.d> arrayList = new ArrayList<>(3);
        arrayList.add(new C11378b.d(activityC9033t.getString(R.string.OK), new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str = this.f41438a.f41451a;
            }
        }));
        if (activityC9033t instanceof BaseActivity) {
            BaseActivity baseActivity = (BaseActivity) activityC9033t;
            C11378b.c cVar = new C11378b.c();
            cVar.f41406a = activityC9033t.getString(R.string.offer_not_available);
            cVar.f41408c = arrayList;
            cVar.f41409d = true;
            C11378b.e eVar = C11378b.e.VERTICAL;
            if (eVar != null) {
                cVar.f41411f = eVar;
            }
            baseActivity.mo15647l0(cVar);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        toString();
        SingleLiveEventObservable<StoreListener.EnumC15521a> singleLiveEventObservable = StoreListener.f52556f;
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.commerce.fragments.l
                @Override // androidx.lifecycle.InterfaceC9141K
                public final void onChanged(Object obj) {
                    StoreListener.EnumC15521a signinEvent = (StoreListener.EnumC15521a) obj;
                    C19981l.m26525g(signinEvent, "signinEvent");
                    AbstractC11394p abstractC11394p = this.f41437a;
                    String str = abstractC11394p.f41451a;
                    signinEvent.toString();
                    if (signinEvent == StoreListener.EnumC15521a.SIGN_IN_CANCELLED) {
                        abstractC11394p.showLoader(false, false);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.AppTheme_FullScreenDialog);
        getLifecycle().mo12769a(new a());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        Window window;
        int integer;
        int integer2;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.AppTheme_DialogFlowDialog_WindowAnimations);
            if (getResources().getBoolean(R.bool.is_tablet)) {
                try {
                    integer = getResources().getDimensionPixelSize(R.dimen.dialog_flow_container_width);
                } catch (Resources.NotFoundException unused) {
                    integer = getResources().getInteger(R.dimen.dialog_flow_container_width);
                }
                try {
                    integer2 = getResources().getDimensionPixelSize(R.dimen.dialog_flow_container_height);
                } catch (Resources.NotFoundException unused2) {
                    integer2 = getResources().getInteger(R.dimen.dialog_flow_container_height);
                }
                window.setLayout(integer, integer2);
            }
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C11392n(this, null), 3);
    }

    public final void showLoader(boolean z10, boolean z11) {
        Loader f41375k = getF41375k();
        if (f41375k == null || isRemoving() || isDetached() || !isAdded() || getView() == null) {
            return;
        }
        if (z10) {
            f41375k.m16163e(z11);
        } else {
            f41375k.m16160b();
        }
    }

    public void onSignInSuccessful() {
    }
}
