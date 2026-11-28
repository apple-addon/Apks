package com.apple.android.music.commerce.fragments;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.apple.android.music.R;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.common.views.Loader;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p137G7.C1577e;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11339P extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ StorePageFragment f41296a;

    public C11339P(StorePageFragment storePageFragment) {
        this.f41296a = storePageFragment;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView view, String url) {
        String url2;
        C19981l.m26525g(view, "view");
        C19981l.m26525g(url, "url");
        StorePageFragment storePageFragment = this.f41296a;
        WebViewModel webViewModelMo15664A1 = storePageFragment.mo15664A1();
        C1577e c1577e = storePageFragment.f41318c;
        if (c1577e == null || (url2 = c1577e.getUrl()) == null) {
            url2 = "";
        }
        webViewModelMo15664A1.setCurrentlyLoadedUrl(url2);
        storePageFragment.showLoader(false);
        if (storePageFragment.mo15664A1().getUpdateJSButtons()) {
            new Handler(Looper.getMainLooper()).post(new RunnableC11329L(storePageFragment, 0));
            storePageFragment.mo15664A1().updateButtonsOnPageFinished(false);
            String str = storePageFragment.f41326l;
            storePageFragment.mo15664A1().getUrl();
            storePageFragment.toString();
            if (str != null && str.length() != 0) {
                storePageFragment.m15699B1(str);
                return;
            }
            Objects.toString(storePageFragment.getActivity());
            if (storePageFragment.mo15664A1().getIsSubscriptionWasSuccess()) {
                Objects.toString(storePageFragment.mo15664A1().getSubscriptionStatus());
                storePageFragment.m15707M1("javascript:Android.subscriptionStatusChange( '" + ITunes.getSubscriptionResponseWrapped(storePageFragment.mo15664A1().getSubscriptionStatus()) + "');");
                storePageFragment.showLoader(false);
                return;
            }
            if (!storePageFragment.mo15664A1().getIsCarrierLinked() || storePageFragment.mo15664A1().getIsCarrierDoubled() || storePageFragment.mo15664A1().getIsCarrierDoubledExternal()) {
                storePageFragment.showLoader(false);
                return;
            }
            if (storePageFragment.mo15664A1().getCarrierStatus() == null) {
                storePageFragment.showLoader(false);
                return;
            }
            Loader loader = storePageFragment.f41320e;
            if (loader != null) {
                loader.setBackgroundColor(-1);
            }
            storePageFragment.showLoader(true);
            Objects.toString(storePageFragment.mo15664A1().getCarrierStatus());
            storePageFragment.m15707M1("javascript:Android.carrierStatusChange( '" + storePageFragment.mo15664A1().getCarrierStatus() + "');");
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView view, String url, Bitmap bitmap) {
        C19981l.m26525g(view, "view");
        C19981l.m26525g(url, "url");
        StorePageFragment storePageFragment = this.f41296a;
        storePageFragment.showLoader(false);
        Loader loader = storePageFragment.f41320e;
        if (loader != null) {
            loader.setBackgroundColor(storePageFragment.requireActivity().getResources().getColor(R.color.black_alpha_30));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        C19981l.m26525g(view, "view");
        C19981l.m26525g(request, "request");
        C19981l.m26525g(error, "error");
        super.onReceivedError(view, request, error);
        error.toString();
        this.f41296a.showLoader(false);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
        C19981l.m26525g(view, "view");
        C19981l.m26525g(request, "request");
        C19981l.m26525g(errorResponse, "errorResponse");
        super.onReceivedHttpError(view, request, errorResponse);
        errorResponse.getStatusCode();
        this.f41296a.showLoader(false);
    }
}
