package com.apple.android.music.social.activities;

import Dh.e;
import I.W;
import Xa.c;
import android.content.Intent;
import android.net.Uri;
import android.webkit.CookieManager;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.apple.android.music.model.BaseResponse;
import kotlin.jvm.internal.l;
import p224kb.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SocialWebActivity f50030a;

    /* JADX INFO: renamed from: com.apple.android.music.social.activities.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0604a implements e<BaseResponse> {
        public C0604a() {
        }

        @Override // Dh.e
        public final void accept(BaseResponse baseResponse) throws Throwable {
            if (baseResponse.isSuccess()) {
                Intent intent = new Intent();
                a aVar = a.this;
                intent.putExtra("intent_key_social_network", aVar.f50030a.f50029W0);
                SocialWebActivity socialWebActivity = aVar.f50030a;
                socialWebActivity.setResult(-1, intent);
                socialWebActivity.finish();
            }
        }
    }

    public a(SocialWebActivity socialWebActivity) {
        this.f50030a = socialWebActivity;
    }

    public final boolean a(Uri uri) {
        String string = uri.toString();
        SocialWebActivity socialWebActivity = this.f50030a;
        if (!string.startsWith(socialWebActivity.f50027U0)) {
            return false;
        }
        int i10 = SocialWebActivity.f50024X0;
        uri.toString();
        if (uri.getQueryParameter("error_code") != null) {
            CookieManager.getInstance().removeAllCookies(null);
            uri.getQueryParameter("error_code");
            socialWebActivity.finish();
            return true;
        }
        socialWebActivity.f50028V0 = uri.toString();
        new c();
        String url = socialWebActivity.f50028V0;
        l.g(url, "url");
        Mh.a aVar = new Mh.a(new C(url));
        socialWebActivity.f41152G0.c(aVar.i(p502yh.a.a()).j(new C0604a(), new W(5)));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        int i10 = SocialWebActivity.f50024X0;
        this.f50030a.R0(false);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (a(webResourceRequest.getUrl())) {
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (a(Uri.parse(str))) {
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
