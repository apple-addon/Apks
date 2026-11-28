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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StorePageFragment f40115a;

    public P(StorePageFragment storePageFragment) {
        this.f40115a = storePageFragment;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView view, String url) {
        String url2;
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(url, "url");
        StorePageFragment storePageFragment = this.f40115a;
        WebViewModel webViewModelA1 = storePageFragment.A1();
        G7.e eVar = storePageFragment.f40137c;
        if (eVar == null || (url2 = eVar.getUrl()) == null) {
            url2 = "";
        }
        webViewModelA1.setCurrentlyLoadedUrl(url2);
        storePageFragment.showLoader(false);
        if (storePageFragment.A1().getUpdateJSButtons()) {
            new Handler(Looper.getMainLooper()).post(new L(storePageFragment, 0));
            storePageFragment.A1().updateButtonsOnPageFinished(false);
            String str = storePageFragment.l;
            storePageFragment.A1().getUrl();
            storePageFragment.toString();
            if (str != null && str.length() != 0) {
                storePageFragment.B1(str);
                return;
            }
            Objects.toString(storePageFragment.getActivity());
            if (storePageFragment.A1().getIsSubscriptionWasSuccess()) {
                Objects.toString(storePageFragment.A1().getSubscriptionStatus());
                storePageFragment.M1("javascript:Android.subscriptionStatusChange( '" + ITunes.getSubscriptionResponseWrapped(storePageFragment.A1().getSubscriptionStatus()) + "');");
                storePageFragment.showLoader(false);
                return;
            }
            if (!storePageFragment.A1().getIsCarrierLinked() || storePageFragment.A1().getIsCarrierDoubled() || storePageFragment.A1().getIsCarrierDoubledExternal()) {
                storePageFragment.showLoader(false);
                return;
            }
            if (storePageFragment.A1().getCarrierStatus() == null) {
                storePageFragment.showLoader(false);
                return;
            }
            Loader loader = storePageFragment.f40139e;
            if (loader != null) {
                loader.setBackgroundColor(-1);
            }
            storePageFragment.showLoader(true);
            Objects.toString(storePageFragment.A1().getCarrierStatus());
            storePageFragment.M1("javascript:Android.carrierStatusChange( '" + storePageFragment.A1().getCarrierStatus() + "');");
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView view, String url, Bitmap bitmap) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(url, "url");
        StorePageFragment storePageFragment = this.f40115a;
        storePageFragment.showLoader(false);
        Loader loader = storePageFragment.f40139e;
        if (loader != null) {
            loader.setBackgroundColor(storePageFragment.requireActivity().getResources().getColor(R.color.black_alpha_30));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(request, "request");
        kotlin.jvm.internal.l.g(error, "error");
        super.onReceivedError(view, request, error);
        error.toString();
        this.f40115a.showLoader(false);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(request, "request");
        kotlin.jvm.internal.l.g(errorResponse, "errorResponse");
        super.onReceivedHttpError(view, request, errorResponse);
        errorResponse.getStatusCode();
        this.f40115a.showLoader(false);
    }
}
