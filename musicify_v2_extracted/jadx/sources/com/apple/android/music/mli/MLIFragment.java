package com.apple.android.music.mli;

import D1.v;
import H.C1151a;
import J4.E2;
import J4.L;
import N8.q;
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
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.a0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library3.C3682e;
import com.apple.android.music.mediaapi.models.internals.ContentRating;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.G;
import p042bi.H;
import p202ja.U;
import p202ja.Y;
import p338q8.AbstractC5809aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/mli/MLIFragment;", "Landroidx/fragment/app/DialogFragment;", "Lcom/apple/android/music/mli/MLIViewModel$c;", "Lcom/apple/android/music/mli/k$c;", "LN8/q;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MLIFragment extends DialogFragment implements MLIViewModel.c, k.c, q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.app.d f45429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f45430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f45431c = a0.a(this, G.f62970a.b(MLIViewModel.class), new c(), new d(), new e());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p152h.c<Intent> f45432d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f45433a = new Handler(Looper.getMainLooper());

        public a() {
        }

        @JavascriptInterface
        public final void postMessage(String str) {
            this.f45433a.post(new E2(MLIFragment.this, 1, str));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
            MLIFragment mLIFragment = MLIFragment.this;
            mLIFragment.e1();
            ExtensionsKt.w(mLIFragment);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return MLIFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return MLIFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = MLIFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public MLIFragment() {
        p152h.c<Intent> cVarRegisterForActivityResult = registerForActivityResult(new p171i.f(), new L(this));
        kotlin.jvm.internal.l.f(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.f45432d = cVarRegisterForActivityResult;
    }

    @Override // com.apple.android.music.mli.k.c
    public final void A0(String str) {
        Intent intent = new Intent(requireContext(), (Class<?>) MLIChromeTabActivity.class);
        intent.putExtra("chrometab_url", str);
        this.f45432d.a(intent, null);
    }

    @Override // com.apple.android.music.mli.MLIViewModel.c
    public final void a() {
        new Handler(Looper.getMainLooper()).post(new R1.a(this, 2));
    }

    @Override // com.apple.android.music.mli.k.c
    public final void b() {
        b bVar = new b();
        String string = getString(R.string.mli_error_alert_title);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        String string2 = getString(R.string.mli_generic_error_message);
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        String string3 = getString(R.string.ok);
        kotlin.jvm.internal.l.f(string3, "getString(...)");
        f1(string, string2, string3, null, bVar);
    }

    public final MLIViewModel d1() {
        return (MLIViewModel) this.f45431c.getValue();
    }

    public final void e1() {
        k kVar = this.f45430b;
        if (kVar != null) {
            kVar.removeJavascriptInterface("bridge");
        }
        k kVar2 = this.f45430b;
        if (kVar2 != null) {
            kVar2.loadUrl("about:blank");
        }
        k kVar3 = this.f45430b;
        if (kVar3 != null) {
            kVar3.setTag(null);
        }
        k kVar4 = this.f45430b;
        if (kVar4 != null) {
            kVar4.clearHistory();
        }
        k kVar5 = this.f45430b;
        if (kVar5 != null) {
            kVar5.removeAllViews();
        }
        k kVar6 = this.f45430b;
        if (kVar6 != null) {
            kVar6.destroy();
        }
    }

    public final void f1(String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener) {
        androidx.appcompat.app.d dVar;
        Context context = getContext();
        if (context == null) {
            onClickListener.onClick(null, -1);
            return;
        }
        androidx.appcompat.app.d dVar2 = this.f45429a;
        if (dVar2 != null && dVar2.isShowing() && (dVar = this.f45429a) != null) {
            dVar.dismiss();
        }
        androidx.appcompat.app.d.a title = new androidx.appcompat.app.d.a(context).setTitle(str);
        title.f29340a.f29317f = str2;
        title.c(str3, onClickListener);
        if (str4 != null) {
            title.b(str4, onClickListener);
        }
        this.f45429a = title.d();
    }

    @Override // com.apple.android.music.mli.MLIViewModel.c
    public final void g(final String replyId) {
        kotlin.jvm.internal.l.g(replyId, "replyId");
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.apple.android.music.mli.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                MLIFragment mLIFragment = this.f45478a;
                mLIFragment.d1().setCloseButtonWithAlert(false);
                Y.t(true);
                String str = replyId;
                if (i10 == -1) {
                    mLIFragment.d1().sendCloseButtonClickNotification(str, 0);
                } else {
                    mLIFragment.d1().sendCloseButtonClickNotification(str, 1);
                }
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
            }
        };
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB != null) {
            f1(bagConfigB.getMliReviewDismissTitle(), bagConfigB.getMliReviewDismissMessage(), bagConfigB.getMliReviewDismissNegativeButton(), bagConfigB.getMliReviewDismissPositiveButton(), onClickListener);
        }
    }

    @Override // N8.q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final N8.d getF26924a() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPage() {
        return "Library_LibraryMenuSelection";
    }

    @Override // N8.q
    public final String getMetricPageContext() {
        return "Library";
    }

    @Override // N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        return H.r(new Pair("referralStatus", d1().getProgressStatus().a()));
    }

    @Override // N8.q
    public final String getMetricPageId() {
        return "LibraryMenuSelection";
    }

    @Override // N8.q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPageType() {
        return "Library";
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
        d1().getMetricsRefUrl();
        return d1().getMetricsRefUrl();
    }

    @Override // com.apple.android.music.mli.MLIViewModel.c
    public final void h(final String str, Integer num) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.apple.android.music.mli.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                MLIFragment mLIFragment = this.f45474a;
                mLIFragment.d1().setCloseButtonWithAlert(false);
                String str2 = str;
                if (i10 == -1) {
                    mLIFragment.d1().sendCloseButtonClickNotification(str2, 1);
                } else {
                    mLIFragment.d1().sendCloseButtonClickNotification(str2, 0);
                }
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
            }
        };
        String string = getString(((num != null && num.intValue() == 1) || (num != null && num.intValue() == 3) || (num != null && num.intValue() == 5)) ? R.string.mli_error_alert_message : R.string.mli_error_alert_message_alternative);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        String string2 = getString(R.string.mli_error_alert_title);
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        String string3 = getString(R.string.mli_error_alert_positive_button);
        kotlin.jvm.internal.l.f(string3, "getString(...)");
        f1(string2, string, string3, getString(R.string.mli_error_alert_negative_button), onClickListener);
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

    @Override // N8.q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.AppTheme_DialogFlowDialog);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        AbstractC5809aa abstractC5809aa = (AbstractC5809aa) androidx.databinding.g.d(inflater, R.layout.mli_page_layout, viewGroup, false, androidx.databinding.g.f30585b);
        k kVar = this.f45430b;
        if (kVar == null) {
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
            this.f45430b = new k(contextRequireContext);
        } else {
            LinkedHashSet linkedHashSet = kVar.f45514b;
            if (linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
            }
        }
        k kVar2 = this.f45430b;
        if (kVar2 != null) {
            synchronized (kVar2.f45514b) {
                kVar2.f45514b.add(this);
            }
        }
        d1().setCallbacks(this);
        abstractC5809aa.f71843X.addView(this.f45430b, new FrameLayout.LayoutParams(-1, -1));
        BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
        if (bagConfigLastBagConfig != null) {
            Toolbar toolbarActionbar = abstractC5809aa.f71845Z;
            kotlin.jvm.internal.l.f(toolbarActionbar, "toolbarActionbar");
            toolbarActionbar.setNavigationIcon(R.drawable.ic_close);
            abstractC5809aa.f71844Y.setText((CharSequence) p042bi.v.e0(0, bagConfigLastBagConfig.getMliAppDomains()));
            toolbarActionbar.setVisibility(0);
            toolbarActionbar.setNavigationContentDescription(getString(R.string.ax_close_button));
            toolbarActionbar.setNavigationOnClickListener(new com.apple.android.music.mli.b(this, 0));
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("mliPageType") : null;
            String mliReviewMatchesUrl = kotlin.jvm.internal.l.c(string, "mliPageTypeReview") ? bagConfigLastBagConfig.getMliReviewMatchesUrl() : bagConfigLastBagConfig.getMliEntryUrl();
            String strStoreFrontLanguageOrDefault = v.e().d().storeFrontLanguageOrDefault();
            String strK = Y.k();
            int songs = d1().getSongs();
            int albums = d1().getAlbums();
            Uri.Builder builderAppendQueryParameter = Uri.parse(mliReviewMatchesUrl).buildUpon().appendQueryParameter("l", strStoreFrontLanguageOrDefault).appendQueryParameter("platform", "android");
            if (kotlin.jvm.internal.l.c(string, "mliPageTypeReview")) {
                builderAppendQueryParameter.appendQueryParameter(ReportConcernViewModel.RAC_REQUEST_PARAM_SESSION_ID, strK);
                if (songs == 0 && albums == 0) {
                    Y.f60604a.getClass();
                    songs = ((Number) Y.j().d(Y.f60589A, 0)).intValue();
                    albums = ((Number) Y.j().d(Y.f60623u, 0)).intValue();
                }
                builderAppendQueryParameter.appendQueryParameter("songsCount", String.valueOf(songs));
                builderAppendQueryParameter.appendQueryParameter("albumsCount", String.valueOf(albums));
            }
            if (!U.c()) {
                builderAppendQueryParameter.appendQueryParameter("restrict", ContentRating.EXPLICIT_VALUE);
            }
            String string2 = builderAppendQueryParameter.build().toString();
            kotlin.jvm.internal.l.f(string2, "toString(...)");
            d1().setMetricsRefUrl(mliReviewMatchesUrl);
            k kVar3 = this.f45430b;
            if (kVar3 != null) {
                kVar3.setMliAllowedUrls(bagConfigLastBagConfig.getMliAllowedUrls());
            }
            k kVar4 = this.f45430b;
            if (kVar4 != null) {
                d1().getPostJsLiveData().observe(getViewLifecycleOwner(), new MLIFragment$sam$androidx_lifecycle_Observer$0(new C3682e(this, 1)));
                kVar4.loadUrl(string2);
                kVar4.addJavascriptInterface(new a(), "bridge");
            }
        }
        View view = abstractC5809aa.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        d1().notifyLifecycleStarted(true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        d1().notifyLifecycleStarted(false);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @SuppressLint({"ResourceType"})
    public final void onViewCreated(View view, Bundle bundle) {
        int integer;
        int integer2;
        Window window;
        Window window2;
        kotlin.jvm.internal.l.g(view, "view");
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
