package com.apple.android.music.ui.fragment;

import A.b;
import Ba.C;
import Fj.o;
import Nj.K;
import O.C1740b0;
import O0.c;
import O0.h;
import O0.i;
import R1.e;
import S.C2057e;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import Sb.C2298v;
import Yb.f;
import Yb.j;
import android.annotation.SuppressLint;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p506z0.A0;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0007\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/ui/fragment/WebViewFragment;", "LYb/f;", "<init>", "()V", "", "jsInjectedPadding", "", "prevBottomPaddingDp", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewFragment extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f50643a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f50644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f50645b;

        public a(InterfaceC7000t0 interfaceC7000t0, String str) {
            this.f50644a = str;
            this.f50645b = interfaceC7000t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (webView != null) {
                int i10 = WebViewFragment.f50643a;
                webView.evaluateJavascript((String) this.f50645b.getValue(), null);
            }
            String str2 = this.f50644a;
            if (str2 == null || webView == null) {
                return;
            }
            webView.evaluateJavascript(str2, null);
        }
    }

    @Override // Yb.f
    @SuppressLint({"SetJavaScriptEnabled"})
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(27036647);
        Object string = requireArguments().getString("webpage_url");
        String string2 = requireArguments().getString("webpage_title");
        String string3 = requireArguments().getString("webpage_javascript");
        i.a aVar = i.a.f14365a;
        C2298v c2298v = C2298v.f20504a;
        boolean z10 = string2 == null;
        c2298v.getClass();
        i iVarE = O0.e(aVar, C2298v.g(z10, interfaceC6988n, 48, 0));
        C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n, 0);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        i iVarC = h.c(iVarE, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar2 = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar2);
        } else {
            interfaceC6988n.r();
        }
        H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
        H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
        interfaceC6988n.P(1660279146);
        if (string2 != null) {
            C.f988a.d(string2, 0, interfaceC6988n, BR.showDescription, 2);
        }
        interfaceC6988n.J();
        int iB = p347qi.a.b(C2298v.d(0.0f, interfaceC6988n, 48, 1).f18673e);
        InterfaceC7000t0 interfaceC7000t0J = C4.f.j("document.body.style.paddingBottom = '" + iB + "px';", interfaceC6988n);
        interfaceC6988n.P(1660297034);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = new a(interfaceC7000t0J, string3);
            interfaceC6988n.t(objA);
        }
        a aVar3 = (a) objA;
        Object objC = b.c(interfaceC6988n, 1660312864);
        if (objC == obj) {
            objC = new A0(Integer.MIN_VALUE);
            interfaceC6988n.t(objC);
        }
        InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) objC;
        interfaceC6988n.J();
        if (1.0f <= 0.0d) {
            T.a.a("invalid weight; must be greater than zero");
        }
        C2100x0 c2100x0 = new C2100x0(1.0f, true);
        interfaceC6988n.P(1660328315);
        boolean zO = interfaceC6988n.O(string);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            objA2 = new C1740b0(aVar3, 2, string);
            interfaceC6988n.t(objA2);
        }
        l lVar = (l) objA2;
        Object objC2 = b.c(interfaceC6988n, 1660389799);
        if (objC2 == obj) {
            objC2 = new o(4);
            interfaceC6988n.t(objC2);
        }
        l lVar2 = (l) objC2;
        interfaceC6988n.J();
        interfaceC6988n.P(1660371525);
        boolean zE = interfaceC6988n.e(iB) | interfaceC6988n.O(interfaceC7000t0J);
        Object objA3 = interfaceC6988n.A();
        if (zE || objA3 == obj) {
            objA3 = new j(iB, aVar3, interfaceC6996r0, interfaceC7000t0J);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        e.a(lVar, c2100x0, null, lVar2, (l) objA3, interfaceC6988n, 3072, 4);
        interfaceC6988n.u();
        C.f988a.a(null, null, null, null, interfaceC6988n, 24576, 15);
        interfaceC6988n.J();
    }
}
