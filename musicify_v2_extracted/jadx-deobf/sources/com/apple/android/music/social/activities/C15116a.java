package com.apple.android.music.social.activities;

import android.content.Intent;
import android.net.Uri;
import android.webkit.CookieManager;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.apple.android.music.model.BaseResponse;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p170I.C2084W;
import p270Mh.C3747a;
import p487Xa.C7754c;
import p734kb.C19879C;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.social.activities.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15116a extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SocialWebActivity f51401a;

    /* JADX INFO: renamed from: com.apple.android.music.social.activities.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC0873e<BaseResponse> {
        public a() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(BaseResponse baseResponse) throws Throwable {
            if (baseResponse.isSuccess()) {
                Intent intent = new Intent();
                C15116a c15116a = C15116a.this;
                intent.putExtra("intent_key_social_network", c15116a.f51401a.f51400W0);
                SocialWebActivity socialWebActivity = c15116a.f51401a;
                socialWebActivity.setResult(-1, intent);
                socialWebActivity.finish();
            }
        }
    }

    public C15116a(SocialWebActivity socialWebActivity) {
        this.f51401a = socialWebActivity;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m19135a(Uri uri) {
        String string = uri.toString();
        SocialWebActivity socialWebActivity = this.f51401a;
        if (!string.startsWith(socialWebActivity.f51398U0)) {
            return false;
        }
        int i10 = SocialWebActivity.f51395X0;
        uri.toString();
        if (uri.getQueryParameter("error_code") != null) {
            CookieManager.getInstance().removeAllCookies(null);
            uri.getQueryParameter("error_code");
            socialWebActivity.finish();
            return true;
        }
        socialWebActivity.f51399V0 = uri.toString();
        new C7754c();
        String url = socialWebActivity.f51399V0;
        C19981l.m26525g(url, "url");
        C3747a c3747a = new C3747a(new C19879C(url));
        socialWebActivity.f42344G0.mo316c(c3747a.m32294i(C25431a.m31570a()).m32295j(new a(), new C2084W(5)));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        int i10 = SocialWebActivity.f51395X0;
        this.f51401a.m15972R0(false);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (m19135a(webResourceRequest.getUrl())) {
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (m19135a(Uri.parse(str))) {
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
