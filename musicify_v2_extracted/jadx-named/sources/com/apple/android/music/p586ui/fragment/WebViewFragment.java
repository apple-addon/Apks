package com.apple.android.music.p586ui.fragment;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.apple.android.music.playback.C13449BR;
import kotlin.Metadata;
import p000A.C0001b;
import p032Ba.C0280C;
import p048C4.C0558f;
import p128Fj.C1466o;
import p292Nj.C4060K;
import p293O.C4198b0;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p358R1.C4926e;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p389Sb.C6157v;
import p397T.C6218a;
import p508Yb.AbstractC7972f;
import p508Yb.C7976j;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p984z0.C25506A0;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0007\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/ui/fragment/WebViewFragment;", "LYb/f;", "<init>", "()V", "", "jsInjectedPadding", "", "prevBottomPaddingDp", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebViewFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f52016a = 0;

    /* JADX INFO: renamed from: com.apple.android.music.ui.fragment.WebViewFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15360a extends WebViewClient {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f52017a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f52018b;

        public C15360a(InterfaceC25623t0 interfaceC25623t0, String str) {
            this.f52017a = str;
            this.f52018b = interfaceC25623t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (webView != null) {
                int i10 = WebViewFragment.f52016a;
                webView.evaluateJavascript((String) this.f52018b.getValue(), null);
            }
            String str2 = this.f52017a;
            if (str2 == null || webView == null) {
                return;
            }
            webView.evaluateJavascript(str2, null);
        }
    }

    @Override // p508Yb.AbstractC7972f
    @SuppressLint({"SetJavaScriptEnabled"})
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(27036647);
        Object string = requireArguments().getString("webpage_url");
        String string2 = requireArguments().getString("webpage_title");
        String string3 = requireArguments().getString("webpage_javascript");
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        C6157v c6157v = C6157v.f20766a;
        boolean z10 = string2 == null;
        c6157v.getClass();
        InterfaceC4280i interfaceC4280iM8147e = C5550O0.m8147e(aVar, C6157v.m8447g(z10, interfaceC25604n, 48, 0));
        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n, 0);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8147e, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar2);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
        interfaceC25604n.mo31810P(1660279146);
        if (string2 != null) {
            C0280C.f970a.m530d(string2, 0, interfaceC25604n, C13449BR.showDescription, 2);
        }
        interfaceC25604n.mo31804J();
        int iM29134b = C22829a.m29134b(C6157v.m8444d(0.0f, interfaceC25604n, 48, 1).f18914e);
        InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j("document.body.style.paddingBottom = '" + iM29134b + "px';", interfaceC25604n);
        interfaceC25604n.mo31810P(1660297034);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C15360a(interfaceC25623t0M1095j, string3);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C15360a c15360a = (C15360a) objMo31795A;
        Object objM3c = C0001b.m3c(interfaceC25604n, 1660312864);
        if (objM3c == obj) {
            objM3c = new C25506A0(Integer.MIN_VALUE);
            interfaceC25604n.mo31830t(objM3c);
        }
        InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objM3c;
        interfaceC25604n.mo31804J();
        if (1.0f <= 0.0d) {
            C6218a.m8500a("invalid weight; must be greater than zero");
        }
        C5642x0 c5642x0 = new C5642x0(1.0f, true);
        interfaceC25604n.mo31810P(1660328315);
        boolean zMo31809O = interfaceC25604n.mo31809O(string);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            objMo31795A2 = new C4198b0(c15360a, 2, string);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A2;
        Object objM3c2 = C0001b.m3c(interfaceC25604n, 1660389799);
        if (objM3c2 == obj) {
            objM3c2 = new C1466o(4);
            interfaceC25604n.mo31830t(objM3c2);
        }
        InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objM3c2;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1660371525);
        boolean zMo31815e = interfaceC25604n.mo31815e(iM29134b) | interfaceC25604n.mo31809O(interfaceC25623t0M1095j);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31815e || objMo31795A3 == obj) {
            objMo31795A3 = new C7976j(iM29134b, c15360a, interfaceC25617r0, interfaceC25623t0M1095j);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C4926e.m7170a(interfaceC21233l, c5642x0, null, interfaceC21233l2, (InterfaceC21233l) objMo31795A3, interfaceC25604n, 3072, 4);
        interfaceC25604n.mo31831u();
        C0280C.f970a.m527a(null, null, null, null, interfaceC25604n, 24576, 15);
        interfaceC25604n.mo31804J();
    }
}
