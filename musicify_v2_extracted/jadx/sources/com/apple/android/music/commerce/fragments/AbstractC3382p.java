package com.apple.android.music.commerce.fragments;

import Nj.C1699g;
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
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.InterfaceC2910h;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import p468x2.InterfaceC6764h;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/commerce/fragments/p;", "Landroidx/fragment/app/DialogFragment;", "LN8/q;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3382p extends DialogFragment implements N8.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40268a = AbstractC3382p.class.getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f40269b = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(OffersOrStorePageVisibilityViewModel.class), new c(), new d(), new e());

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC2910h {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onStart(androidx.lifecycle.C owner) {
            kotlin.jvm.internal.l.g(owner, "owner");
            ((OffersOrStorePageVisibilityViewModel) AbstractC3382p.this.f40269b.getValue()).onOffersPageStarted();
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onStop(androidx.lifecycle.C c10) {
            ((OffersOrStorePageVisibilityViewModel) AbstractC3382p.this.f40269b.getValue()).onOffersPageStopped();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ClickableSpan {
        public b() {
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(View widget) {
            kotlin.jvm.internal.l.g(widget, "widget");
            AbstractC3382p abstractC3382p = AbstractC3382p.this;
            C4153i.f51285a.getClass();
            String country = Locale.getDefault().getCountry();
            String str = Locale.getDefault().getLanguage() + "-" + country;
            kotlin.jvm.internal.l.d(country);
            String strB = Gj.w.B(Gj.w.B("https://www.myunidays.com/{country}/{language}/privacy-policy", "{country}", country), "{language}", str);
            com.apple.android.music.metrics.b.t(abstractC3382p.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "PrivacyPolicy", null, null, null);
            abstractC3382p.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strB)));
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint ds) {
            kotlin.jvm.internal.l.g(ds, "ds");
            ds.setUnderlineText(false);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return AbstractC3382p.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return AbstractC3382p.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = AbstractC3382p.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public static void d1(AbstractC3382p abstractC3382p, int i10) {
        abstractC3382p.j1((i10 & 1) == 0, (i10 & 2) == 0);
    }

    public static boolean i1(FuseSkuDetailsResponse fuseSkuDetailsResponse, FuseSkuDetails fuseSkuDetails) {
        String sku;
        kotlin.jvm.internal.l.g(fuseSkuDetailsResponse, "fuseSkuDetailsResponse");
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

    public int e1() {
        return 1007;
    }

    public abstract Intent f1();

    public void g1(int i10, Bundle bundle) {
        toString();
        if (i10 == 1) {
            d1(this, 3);
            return;
        }
        if (i10 == 2) {
            k1();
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
                    ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
                    if (bundle.getBoolean("closePageOnCancelDialog", false)) {
                        arrayList.add(new C3368b.d(getString(R.string.ok), new Gf.x(this, 2)));
                    } else {
                        arrayList.add(new C3368b.d(getString(R.string.ok), null));
                    }
                    C3368b.c cVar = new C3368b.c();
                    String string = bundle.getString("dialog_title");
                    if (string == null) {
                        string = requireContext().getString(R.string.library_error_common_title);
                        kotlin.jvm.internal.l.f(string, "getString(...)");
                    }
                    cVar.f40223a = string;
                    cVar.f40224b = bundle.getString("dialog_message");
                    cVar.f40225c = arrayList;
                    C3368b c3368bE1 = C3368b.e1(cVar);
                    BaseActivity baseActivity = (BaseActivity) getContext();
                    kotlin.jvm.internal.l.d(baseActivity);
                    c3368bE1.show(baseActivity.M(), "b");
                }
                break;
        }
    }

    /* JADX INFO: renamed from: getLoader */
    public Loader getF40193k() {
        return null;
    }

    @Override // N8.q
    public final N8.d getMetricImpressionLogger() {
        return new N8.d();
    }

    @Override // N8.q
    public final String getMetricPage() {
        return "";
    }

    @Override // N8.q
    public final String getMetricPageContext() {
        return com.apple.android.music.metrics.b.INSTANCE.n();
    }

    public HashMap<String, Object> getMetricPageDetails() {
        return new HashMap<>();
    }

    public String getMetricPageId() {
        return "";
    }

    @Override // N8.q
    public final String getMetricPageSearchTerm() {
        return "";
    }

    public String getMetricPageType() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // N8.q
    public final String getRefApp() {
        return null;
    }

    @Override // N8.q
    public final String getRefUrl() {
        return null;
    }

    public boolean h1(P9.i event) {
        kotlin.jvm.internal.l.g(event, "event");
        return true;
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF48913l0() {
        return true;
    }

    @Override // N8.q
    public final boolean isMetricImpressionEnabled() {
        return false;
    }

    /* JADX INFO: renamed from: isPageReadyForMetric */
    public boolean getIsPageReadyForMetric() {
        return true;
    }

    public final void j1(boolean z10, boolean z11) {
        ComponentCallbacksC2867o componentCallbacksC2867oPrevious;
        Context context;
        if (z10 && (context = getContext()) != null) {
            com.apple.android.music.metrics.b.t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.CANCEL, "NotNow", null, null, null);
        }
        List<ComponentCallbacksC2867o> listF = getParentFragmentManager().f30883c.f();
        kotlin.jvm.internal.l.f(listF, "getFragments(...)");
        ListIterator<ComponentCallbacksC2867o> listIterator = listF.listIterator(listF.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                componentCallbacksC2867oPrevious = null;
                break;
            }
            componentCallbacksC2867oPrevious = listIterator.previous();
            ComponentCallbacksC2867o componentCallbacksC2867o = componentCallbacksC2867oPrevious;
            if ((componentCallbacksC2867o instanceof DialogFragment) && ((DialogFragment) componentCallbacksC2867o).isAdded()) {
                break;
            }
        }
        ComponentCallbacksC2867o componentCallbacksC2867o2 = componentCallbacksC2867oPrevious;
        boolean z12 = componentCallbacksC2867o2 == null || componentCallbacksC2867o2 == this;
        toString();
        toString();
        if (z12) {
            Intent intentF1 = f1();
            Objects.toString(intentF1);
            toString();
            if (z11) {
                if (intentF1 == null) {
                    intentF1 = new Intent();
                }
                intentF1.putExtra("navigate_to_home", z11);
            }
            ActivityC2871t activity = getActivity();
            boolean z13 = getActivity() instanceof InterfaceC3369c;
            Objects.toString(activity);
            Objects.toString(intentF1);
            InterfaceC6764h activity2 = getActivity();
            InterfaceC3369c interfaceC3369c = activity2 instanceof InterfaceC3369c ? (InterfaceC3369c) activity2 : null;
            if (intentF1 != null) {
                List<ComponentCallbacksC2867o> listF2 = getParentFragmentManager().f30883c.f();
                kotlin.jvm.internal.l.f(listF2, "getFragments(...)");
                ArrayList<AbstractC3382p> arrayList = new ArrayList();
                for (Object obj : listF2) {
                    if (obj instanceof AbstractC3382p) {
                        arrayList.add(obj);
                    }
                }
                for (AbstractC3382p abstractC3382p : arrayList) {
                    Objects.toString(abstractC3382p);
                    abstractC3382p.dismissAllowingStateLoss();
                }
                if (!getParentFragmentManager().Q()) {
                    getParentFragmentManager().B();
                }
                if (interfaceC3369c != null) {
                    interfaceC3369c.f(e1(), -1, intentF1);
                    return;
                }
                return;
            }
            if (interfaceC3369c != null) {
                interfaceC3369c.f(e1(), 0, new Intent());
            }
        } else {
            toString();
        }
        if (isRemoving() || isDetached() || !isAdded() || getView() == null) {
            return;
        }
        dismissAllowingStateLoss();
    }

    public abstract void k1();

    public final void l1(CustomTextView customTextView, String str) {
        if (str == null) {
            if (customTextView != null) {
                customTextView.setVisibility(8);
                return;
            }
            return;
        }
        String string = getResources().getString(R.string.unidays_privacy_policy);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(requireContext().getColor(R.color.color_primary));
        b bVar = new b();
        SpannableString spannableStringValueOf = SpannableString.valueOf(new SpannableStringBuilder(str));
        int iL = Gj.A.L(spannableStringValueOf, string, 0, true);
        if (iL >= 0) {
            spannableStringValueOf.setSpan(foregroundColorSpan, iL, string.length() + iL, 17);
            spannableStringValueOf.setSpan(bVar, iL, string.length() + iL, 17);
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

    public final void m1(ActivityC2871t activityC2871t) {
        ActivityC2871t activity = getActivity();
        Objects.toString(activity instanceof p212k.d ? (p212k.d) activity : null);
        ArrayList<C3368b.d> arrayList = new ArrayList<>(3);
        arrayList.add(new C3368b.d(activityC2871t.getString(R.string.OK), new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str = this.f40255a.f40268a;
            }
        }));
        if (activityC2871t instanceof BaseActivity) {
            BaseActivity baseActivity = (BaseActivity) activityC2871t;
            C3368b.c cVar = new C3368b.c();
            cVar.f40223a = activityC2871t.getString(R.string.offer_not_available);
            cVar.f40225c = arrayList;
            cVar.f40226d = true;
            C3368b.e eVar = C3368b.e.VERTICAL;
            if (eVar != null) {
                cVar.f40228f = eVar;
            }
            baseActivity.l0(cVar);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        toString();
        SingleLiveEventObservable<StoreListener.a> singleLiveEventObservable = StoreListener.f51176f;
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.observe(getViewLifecycleOwner(), new androidx.lifecycle.K() { // from class: com.apple.android.music.commerce.fragments.l
                @Override // androidx.lifecycle.K
                public final void onChanged(Object obj) {
                    StoreListener.a signinEvent = (StoreListener.a) obj;
                    kotlin.jvm.internal.l.g(signinEvent, "signinEvent");
                    AbstractC3382p abstractC3382p = this.f40254a;
                    String str = abstractC3382p.f40268a;
                    signinEvent.toString();
                    if (signinEvent == StoreListener.a.SIGN_IN_CANCELLED) {
                        abstractC3382p.showLoader(false, false);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.AppTheme_FullScreenDialog);
        getLifecycle().a(new a());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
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

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        C1699g.c(E.a.g(this), null, null, new C3380n(this, null), 3);
    }

    public final void showLoader(boolean z10, boolean z11) {
        Loader f40193k = getF40193k();
        if (f40193k == null || isRemoving() || isDetached() || !isAdded() || getView() == null) {
            return;
        }
        if (z10) {
            f40193k.e(z11);
        } else {
            f40193k.b();
        }
    }

    public void onSignInSuccessful() {
    }
}
