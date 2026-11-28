package p293O;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection.mediaapi.fragment.C11005n;
import com.apple.android.music.p586ui.fragment.WebViewFragment;
import com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p071D5.AbstractC0784a;
import p071D5.C0790g;
import p071D5.C0791h;
import p071D5.InterfaceC0787d;
import p282N8.C3931c;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p419U0.C6543c;
import p424U5.C6652m;
import p424U5.C6656q;
import p465W7.C7422d;
import p712ja.C19422c;
import p730k7.C19688f;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p982yk.C25503a;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: O.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4198b0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14127a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14128b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14129c;

    public /* synthetic */ C4198b0(Object obj, int i10, Object obj2) {
        this.f14127a = i10;
        this.f14128b = obj;
        this.f14129c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01a8  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        String str;
        Object obj2 = this.f14129c;
        Object obj3 = this.f14128b;
        switch (this.f14127a) {
            case 0:
                C4204d0 c4204d0 = (C4204d0) obj2;
                long jM8817g = C6543c.m8817g(((AbstractC4153F.b) obj).f13915a, c4204d0.f14149p0 ? -1.0f : 1.0f);
                EnumC4150D0 enumC4150D0 = c4204d0.f14145l0;
                C4195a0.a aVar = C4195a0.f14105a;
                ((InterfaceC4188X) obj3).mo6358a(Float.intBitsToFloat((int) (enumC4150D0 == EnumC4150D0.Vertical ? jM8817g & 4294967295L : jM8817g >> 32)));
                return Unit.f64582a;
            case 1:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                ((C6656q) obj3).f22437b.insert(_connection, (C6652m) obj2);
                return Unit.f64582a;
            case 2:
                Context context = (Context) obj;
                int i10 = WebViewFragment.f52016a;
                C19981l.m26525g(context, "context");
                WebView webView = new WebView(context);
                webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                webView.setWebViewClient((WebViewFragment.C15360a) obj3);
                webView.getSettings().setJavaScriptEnabled(true);
                webView.getSettings().setDomStorageEnabled(true);
                webView.getSettings().setAllowFileAccess(false);
                webView.getSettings().setAllowContentAccess(false);
                C0790g.a aVar2 = C0790g.f2669a;
                Set<InterfaceC0787d> setUnmodifiableSet = Collections.unmodifiableSet(AbstractC0784a.f2662c);
                HashSet hashSet = new HashSet();
                for (InterfaceC0787d interfaceC0787d : setUnmodifiableSet) {
                    if (interfaceC0787d.mo1440b().equals("ALGORITHMIC_DARKENING")) {
                        hashSet.add(interfaceC0787d);
                    }
                }
                if (hashSet.isEmpty()) {
                    throw new RuntimeException("Unknown feature ALGORITHMIC_DARKENING");
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC0787d) it.next()).mo1439a()) {
                        WebSettings settings = webView.getSettings();
                        if (!C0790g.f2669a.m1442d()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        ((WebSettingsBoundaryInterface) C25503a.m31639a(WebSettingsBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) C0791h.a.f2670a.f29484a).convertSettings(settings))).setAlgorithmicDarkeningAllowed(true);
                        str = (String) obj2;
                        if (str != null) {
                            webView.loadUrl(str);
                        }
                        return webView;
                    }
                }
                str = (String) obj2;
                if (str != null) {
                    webView.loadUrl(str);
                }
                return webView;
            case 3:
                C25549S DisposableEffect = (C25549S) obj;
                int i11 = AlbumFragment.f39787a0;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                AlbumFragment albumFragment = (AlbumFragment) obj3;
                if (!((Boolean) ((InterfaceC25623t0) obj2).getValue()).booleanValue() && !C19422c.m25777c()) {
                    View view = albumFragment.f39811y;
                    if (view == null) {
                        C19981l.m26531m("classicalPrestoTooltipViewLayout");
                        throw null;
                    }
                    if (view.getVisibility() != 0) {
                        View view2 = albumFragment.f39811y;
                        if (view2 == null) {
                            C19981l.m26531m("classicalPrestoTooltipViewLayout");
                            throw null;
                        }
                        view2.setVisibility(0);
                        C3932d c3932d = albumFragment.impressionLogger;
                        String str2 = C19688f.f63488a;
                        if (c3932d.m6032e(str2) == null) {
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList(1);
                            C3931c c3931c = new C3931c();
                            new ArrayList();
                            c3931c.f13379a = str2;
                            c3931c.f13380b = 0;
                            c3931c.f13381c = "bubbleTip";
                            c3931c.f13382d = null;
                            c3931c.f13383e = -1;
                            c3931c.f13384f = arrayList;
                            c3931c.f13385g = null;
                            c3931c.f13387i = null;
                            c3931c.f13388j = null;
                            c3931c.f13392n = str2;
                            c3931c.f13393o = null;
                            c3931c.f13389k = arrayList2;
                            c3931c.f13394p = null;
                            c3931c.f13395q = null;
                            c3931c.f13396r = false;
                            c3931c.f13397s = false;
                            c3931c.f13390l = null;
                            c3931c.f13391m = null;
                            c3931c.f13386h = null;
                            c3931c.f13398t = null;
                            albumFragment.impressionLogger.m6035h(c3931c, "0");
                        } else {
                            albumFragment.impressionLogger.m6029b(str2);
                        }
                    }
                }
                InterfaceC3945q interfaceC3945q = albumFragment.f39789L;
                if (interfaceC3945q == null) {
                    C19981l.m26531m("metricProvider");
                    throw null;
                }
                C3932d metricImpressionLogger = interfaceC3945q.getF27290a();
                if (metricImpressionLogger != null) {
                    metricImpressionLogger.m6035h(C19688f.m26273a(), "0");
                }
                InterfaceC3945q interfaceC3945q2 = albumFragment.f39789L;
                if (interfaceC3945q2 == null) {
                    C19981l.m26531m("metricProvider");
                    throw null;
                }
                C3932d metricImpressionLogger2 = interfaceC3945q2.getF27290a();
                if (metricImpressionLogger2 != null) {
                    metricImpressionLogger2.m6029b("OpenInAppleClassical");
                }
                return new C11005n();
            default:
                int i12 = SocialProfileFollowRequestsFragment.f51430b;
                if (((Boolean) obj).booleanValue()) {
                    View view3 = (View) obj3;
                    Context context2 = C7422d.f25127a;
                    C7422d.m9864c(view3, view3.getResources().getText(R.string.network_error_title), -1).m22495l();
                    ((SocialProfileFollowRequestsFragment) obj2).m19140r1().onActionFailureShown();
                }
                return Unit.f64582a;
        }
    }
}
