package com.apple.android.music.mli;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.JavascriptInterface;
import android.widget.FrameLayout;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import bi.C10056H;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library3.C12977e;
import com.apple.android.music.mediaapi.models.internals.ContentRating;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p150H.C1787a;
import p196J4.C2594L;
import p196J4.RunnableC2562E2;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p358R1.RunnableC4922a;
import p661h.AbstractC18834c;
import p681i.C19026f;
import p712ja.C19404U;
import p712ja.C19412Y;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22321aa;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/android/music/mli/MLIFragment;", "Landroidx/fragment/app/DialogFragment;", "Lcom/apple/android/music/mli/MLIViewModel$c;", "Lcom/apple/android/music/mli/k$c;", "LN8/q;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MLIFragment extends DialogFragment implements MLIViewModel.InterfaceC13344c, C13362k.c, InterfaceC3945q {

    /* JADX INFO: renamed from: a */
    public DialogInterfaceC8598d f46672a;

    /* JADX INFO: renamed from: b */
    public C13362k f46673b;

    /* JADX INFO: renamed from: c */
    public final C9163d0 f46674c = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(MLIViewModel.class), new C13339c(), new C13340d(), new C13341e());

    /* JADX INFO: renamed from: d */
    public final AbstractC18834c<Intent> f46675d;

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13337a {

        /* JADX INFO: renamed from: a */
        public final Handler f46676a = new Handler(Looper.getMainLooper());

        public C13337a() {
        }

        @JavascriptInterface
        public final void postMessage(String str) {
            this.f46676a.post(new RunnableC2562E2(MLIFragment.this, 1, str));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class DialogInterfaceOnClickListenerC13338b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13338b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
            MLIFragment mLIFragment = MLIFragment.this;
            mLIFragment.m16949e1();
            ExtensionsKt.m19317w(mLIFragment);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13339c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C13339c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return MLIFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13340d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C13340d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return MLIFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mli.MLIFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13341e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C13341e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = MLIFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public MLIFragment() {
        AbstractC18834c<Intent> abstractC18834cRegisterForActivityResult = registerForActivityResult(new C19026f(), new C2594L(this));
        C19981l.m26524f(abstractC18834cRegisterForActivityResult, "registerForActivityResult(...)");
        this.f46675d = abstractC18834cRegisterForActivityResult;
    }

    @Override // com.apple.android.music.mli.C13362k.c
    /* JADX INFO: renamed from: A0 */
    public final void mo16945A0(String str) {
        Intent intent = new Intent(requireContext(), (Class<?>) MLIChromeTabActivity.class);
        intent.putExtra("chrometab_url", str);
        this.f46675d.mo12333a(intent, null);
    }

    @Override // com.apple.android.music.mli.MLIViewModel.InterfaceC13344c
    /* JADX INFO: renamed from: a */
    public final void mo16946a() {
        new Handler(Looper.getMainLooper()).post(new RunnableC4922a(this, 2));
    }

    @Override // com.apple.android.music.mli.C13362k.c
    /* JADX INFO: renamed from: b */
    public final void mo16947b() {
        DialogInterfaceOnClickListenerC13338b dialogInterfaceOnClickListenerC13338b = new DialogInterfaceOnClickListenerC13338b();
        String string = getString(R.string.mli_error_alert_title);
        C19981l.m26524f(string, "getString(...)");
        String string2 = getString(R.string.mli_generic_error_message);
        C19981l.m26524f(string2, "getString(...)");
        String string3 = getString(R.string.ok);
        C19981l.m26524f(string3, "getString(...)");
        m16950f1(string, string2, string3, null, dialogInterfaceOnClickListenerC13338b);
    }

    /* JADX INFO: renamed from: d1 */
    public final MLIViewModel m16948d1() {
        return (MLIViewModel) this.f46674c.getValue();
    }

    /* JADX INFO: renamed from: e1 */
    public final void m16949e1() {
        C13362k c13362k = this.f46673b;
        if (c13362k != null) {
            c13362k.removeJavascriptInterface("bridge");
        }
        C13362k c13362k2 = this.f46673b;
        if (c13362k2 != null) {
            c13362k2.loadUrl("about:blank");
        }
        C13362k c13362k3 = this.f46673b;
        if (c13362k3 != null) {
            c13362k3.setTag(null);
        }
        C13362k c13362k4 = this.f46673b;
        if (c13362k4 != null) {
            c13362k4.clearHistory();
        }
        C13362k c13362k5 = this.f46673b;
        if (c13362k5 != null) {
            c13362k5.removeAllViews();
        }
        C13362k c13362k6 = this.f46673b;
        if (c13362k6 != null) {
            c13362k6.destroy();
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final void m16950f1(String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener) {
        DialogInterfaceC8598d dialogInterfaceC8598d;
        Context context = getContext();
        if (context == null) {
            onClickListener.onClick(null, -1);
            return;
        }
        DialogInterfaceC8598d dialogInterfaceC8598d2 = this.f46672a;
        if (dialogInterfaceC8598d2 != null && dialogInterfaceC8598d2.isShowing() && (dialogInterfaceC8598d = this.f46672a) != null) {
            dialogInterfaceC8598d.dismiss();
        }
        DialogInterfaceC8598d.a title = new DialogInterfaceC8598d.a(context).setTitle(str);
        title.f29760a.f29736f = str2;
        title.m11194c(str3, onClickListener);
        if (str4 != null) {
            title.m11193b(str4, onClickListener);
        }
        this.f46672a = title.m11195d();
    }

    @Override // com.apple.android.music.mli.MLIViewModel.InterfaceC13344c
    /* JADX INFO: renamed from: g */
    public final void mo16951g(final String replyId) {
        C19981l.m26525g(replyId, "replyId");
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.apple.android.music.mli.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                MLIFragment mLIFragment = this.f46721a;
                mLIFragment.m16948d1().setCloseButtonWithAlert(false);
                C19412Y.m25750t(true);
                String str = replyId;
                if (i10 == -1) {
                    mLIFragment.m16948d1().sendCloseButtonClickNotification(str, 0);
                } else {
                    mLIFragment.m16948d1().sendCloseButtonClickNotification(str, 1);
                }
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
            }
        };
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b != null) {
            m16950f1(bagConfigM3016b.getMliReviewDismissTitle(), bagConfigM3016b.getMliReviewDismissMessage(), bagConfigM3016b.getMliReviewDismissNegativeButton(), bagConfigM3016b.getMliReviewDismissPositiveButton(), onClickListener);
        }
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final C3932d getF27290a() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return "Library_LibraryMenuSelection";
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Library";
    }

    @Override // p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        return C10056H.m14323r(new Pair("referralStatus", m16948d1().getProgressStatus().m16965a()));
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "LibraryMenuSelection";
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Library";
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
        m16948d1().getMetricsRefUrl();
        return m16948d1().getMetricsRefUrl();
    }

    @Override // com.apple.android.music.mli.MLIViewModel.InterfaceC13344c
    /* JADX INFO: renamed from: h */
    public final void mo16952h(final String str, Integer num) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.apple.android.music.mli.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                MLIFragment mLIFragment = this.f46717a;
                mLIFragment.m16948d1().setCloseButtonWithAlert(false);
                String str2 = str;
                if (i10 == -1) {
                    mLIFragment.m16948d1().sendCloseButtonClickNotification(str2, 1);
                } else {
                    mLIFragment.m16948d1().sendCloseButtonClickNotification(str2, 0);
                }
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
            }
        };
        String string = getString(((num != null && num.intValue() == 1) || (num != null && num.intValue() == 3) || (num != null && num.intValue() == 5)) ? R.string.mli_error_alert_message : R.string.mli_error_alert_message_alternative);
        C19981l.m26524f(string, "getString(...)");
        String string2 = getString(R.string.mli_error_alert_title);
        C19981l.m26524f(string2, "getString(...)");
        String string3 = getString(R.string.mli_error_alert_positive_button);
        C19981l.m26524f(string3, "getString(...)");
        m16950f1(string2, string, string3, getString(R.string.mli_error_alert_negative_button), onClickListener);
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

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.AppTheme_DialogFlowDialog);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        AbstractC22321aa abstractC22321aa = (AbstractC22321aa) C8878g.m11715d(inflater, R.layout.mli_page_layout, viewGroup, false, C8878g.f31039b);
        C13362k c13362k = this.f46673b;
        if (c13362k == null) {
            Context contextRequireContext = requireContext();
            C19981l.m26524f(contextRequireContext, "requireContext(...)");
            this.f46673b = new C13362k(contextRequireContext);
        } else {
            LinkedHashSet linkedHashSet = c13362k.f46757b;
            if (linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
            }
        }
        C13362k c13362k2 = this.f46673b;
        if (c13362k2 != null) {
            synchronized (c13362k2.f46757b) {
                c13362k2.f46757b.add(this);
            }
        }
        m16948d1().setCallbacks(this);
        abstractC22321aa.f73551X.addView(this.f46673b, new FrameLayout.LayoutParams(-1, -1));
        BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
        if (bagConfigLastBagConfig != null) {
            Toolbar toolbarActionbar = abstractC22321aa.f73553Z;
            C19981l.m26524f(toolbarActionbar, "toolbarActionbar");
            toolbarActionbar.setNavigationIcon(R.drawable.ic_close);
            abstractC22321aa.f73552Y.setText((CharSequence) C10083v.m14449e0(0, bagConfigLastBagConfig.getMliAppDomains()));
            toolbarActionbar.setVisibility(0);
            toolbarActionbar.setNavigationContentDescription(getString(R.string.ax_close_button));
            toolbarActionbar.setNavigationOnClickListener(new ViewOnClickListenerC13353b(this, 0));
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("mliPageType") : null;
            String mliReviewMatchesUrl = C19981l.m26521c(string, "mliPageTypeReview") ? bagConfigLastBagConfig.getMliReviewMatchesUrl() : bagConfigLastBagConfig.getMliEntryUrl();
            String strStoreFrontLanguageOrDefault = C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
            String strM25742k = C19412Y.m25742k();
            int songs = m16948d1().getSongs();
            int albums = m16948d1().getAlbums();
            Uri.Builder builderAppendQueryParameter = Uri.parse(mliReviewMatchesUrl).buildUpon().appendQueryParameter("l", strStoreFrontLanguageOrDefault).appendQueryParameter("platform", "android");
            if (C19981l.m26521c(string, "mliPageTypeReview")) {
                builderAppendQueryParameter.appendQueryParameter(ReportConcernViewModel.RAC_REQUEST_PARAM_SESSION_ID, strM25742k);
                if (songs == 0 && albums == 0) {
                    C19412Y.f62180a.getClass();
                    songs = ((Number) C19412Y.m25741j().m25679d(C19412Y.f62165A, 0)).intValue();
                    albums = ((Number) C19412Y.m25741j().m25679d(C19412Y.f62200u, 0)).intValue();
                }
                builderAppendQueryParameter.appendQueryParameter("songsCount", String.valueOf(songs));
                builderAppendQueryParameter.appendQueryParameter("albumsCount", String.valueOf(albums));
            }
            if (!C19404U.m25731c()) {
                builderAppendQueryParameter.appendQueryParameter("restrict", ContentRating.EXPLICIT_VALUE);
            }
            String string2 = builderAppendQueryParameter.build().toString();
            C19981l.m26524f(string2, "toString(...)");
            m16948d1().setMetricsRefUrl(mliReviewMatchesUrl);
            C13362k c13362k3 = this.f46673b;
            if (c13362k3 != null) {
                c13362k3.setMliAllowedUrls(bagConfigLastBagConfig.getMliAllowedUrls());
            }
            C13362k c13362k4 = this.f46673b;
            if (c13362k4 != null) {
                m16948d1().getPostJsLiveData().observe(getViewLifecycleOwner(), new MLIFragment$sam$androidx_lifecycle_Observer$0(new C12977e(this, 1)));
                c13362k4.loadUrl(string2);
                c13362k4.addJavascriptInterface(new C13337a(), "bridge");
            }
        }
        View view = abstractC22321aa.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        m16948d1().notifyLifecycleStarted(true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        m16948d1().notifyLifecycleStarted(false);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    @SuppressLint({"ResourceType"})
    public final void onViewCreated(View view, Bundle bundle) {
        int integer;
        int integer2;
        Window window;
        Window window2;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        try {
            integer = view.getResources().getDimensionPixelSize(R.dimen.dialog_flow_container_width);
        } catch (Resources.NotFoundException unused) {
            integer = view.getResources().getInteger(R.dimen.dialog_flow_container_width);
        }
        try {
            integer2 = view.getResources().getDimensionPixelSize(R.dimen.dialog_flow_container_height);
        } catch (Resources.NotFoundException unused2) {
            integer2 = view.getResources().getInteger(R.dimen.dialog_flow_container_height);
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setLayout(integer, integer2);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 == null || (window = dialog3.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(R.style.AppTheme_DialogFlowDialog_WindowAnimations);
    }
}
