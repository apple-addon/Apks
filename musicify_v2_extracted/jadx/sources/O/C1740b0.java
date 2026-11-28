package O;

import U5.C2439m;
import U5.C2443q;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection.mediaapi.fragment.C3303n;
import com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment;
import com.apple.android.music.ui.fragment.WebViewFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p202ja.C5107c;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: O.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1740b0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13953c;

    public /* synthetic */ C1740b0(Object obj, int i10, Object obj2) {
        this.f13951a = i10;
        this.f13952b = obj;
        this.f13953c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01a8  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        String str;
        Object obj2 = this.f13953c;
        Object obj3 = this.f13952b;
        switch (this.f13951a) {
            case 0:
                C1745d0 c1745d0 = (C1745d0) obj2;
                long jG = U0.c.g(((F.b) obj).f13740a, c1745d0.f13973p0 ? -1.0f : 1.0f);
                D0 d10 = c1745d0.f13969l0;
                C1737a0.a aVar = C1737a0.f13929a;
                ((X) obj3).a(Float.intBitsToFloat((int) (d10 == D0.Vertical ? jG & 4294967295L : jG >> 32)));
                return Unit.f62964a;
            case 1:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                ((C2443q) obj3).f22154b.insert(_connection, (C2439m) obj2);
                return Unit.f62964a;
            case 2:
                Context context = (Context) obj;
                int i10 = WebViewFragment.f50643a;
                kotlin.jvm.internal.l.g(context, "context");
                WebView webView = new WebView(context);
                webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                webView.setWebViewClient((WebViewFragment.a) obj3);
                webView.getSettings().setJavaScriptEnabled(true);
                webView.getSettings().setDomStorageEnabled(true);
                webView.getSettings().setAllowFileAccess(false);
                webView.getSettings().setAllowContentAccess(false);
                D5.g.a aVar2 = D5.g.f2667a;
                Set<D5.d> setUnmodifiableSet = Collections.unmodifiableSet(D5.a.f2660c);
                HashSet hashSet = new HashSet();
                for (D5.d dVar : setUnmodifiableSet) {
                    if (dVar.b().equals("ALGORITHMIC_DARKENING")) {
                        hashSet.add(dVar);
                    }
                }
                if (hashSet.isEmpty()) {
                    throw new RuntimeException("Unknown feature ALGORITHMIC_DARKENING");
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    if (((D5.d) it.next()).a()) {
                        WebSettings settings = webView.getSettings();
                        if (!D5.g.f2667a.d()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        ((WebSettingsBoundaryInterface) yk.a.a(WebSettingsBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) D5.h.a.f2668a.f29070a).convertSettings(settings))).setAlgorithmicDarkeningAllowed(true);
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
                p506z0.S DisposableEffect = (p506z0.S) obj;
                int i11 = AlbumFragment.f38618a0;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                AlbumFragment albumFragment = (AlbumFragment) obj3;
                if (!((Boolean) ((InterfaceC7000t0) obj2).getValue()).booleanValue() && !C5107c.c()) {
                    View view = albumFragment.f38641y;
                    if (view == null) {
                        kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                        throw null;
                    }
                    if (view.getVisibility() != 0) {
                        View view2 = albumFragment.f38641y;
                        if (view2 == null) {
                            kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                            throw null;
                        }
                        view2.setVisibility(0);
                        N8.d dVar2 = albumFragment.impressionLogger;
                        String str2 = p220k7.f.f61884a;
                        if (dVar2.e(str2) == null) {
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList(1);
                            N8.c cVar = new N8.c();
                            new ArrayList();
                            cVar.f13212a = str2;
                            cVar.f13213b = 0;
                            cVar.f13214c = "bubbleTip";
                            cVar.f13215d = null;
                            cVar.f13216e = -1;
                            cVar.f13217f = arrayList;
                            cVar.f13218g = null;
                            cVar.f13220i = null;
                            cVar.f13221j = null;
                            cVar.f13224n = str2;
                            cVar.f13225o = null;
                            cVar.f13222k = arrayList2;
                            cVar.f13226p = null;
                            cVar.f13227q = null;
                            cVar.f13228r = false;
                            cVar.f13229s = false;
                            cVar.l = null;
                            cVar.f13223m = null;
                            cVar.f13219h = null;
                            cVar.f13230t = null;
                            albumFragment.impressionLogger.h(cVar, "0");
                        } else {
                            albumFragment.impressionLogger.b(str2);
                        }
                    }
                }
                N8.q qVar = albumFragment.f38620L;
                if (qVar == null) {
                    kotlin.jvm.internal.l.m("metricProvider");
                    throw null;
                }
                N8.d metricImpressionLogger = qVar.getF26924a();
                if (metricImpressionLogger != null) {
                    metricImpressionLogger.h(p220k7.f.a(), "0");
                }
                N8.q qVar2 = albumFragment.f38620L;
                if (qVar2 == null) {
                    kotlin.jvm.internal.l.m("metricProvider");
                    throw null;
                }
                N8.d metricImpressionLogger2 = qVar2.getF26924a();
                if (metricImpressionLogger2 != null) {
                    metricImpressionLogger2.b("OpenInAppleClassical");
                }
                return new C3303n();
            default:
                int i12 = SocialProfileFollowRequestsFragment.f50059b;
                if (((Boolean) obj).booleanValue()) {
                    View view3 = (View) obj3;
                    Context context2 = W7.d.f24797a;
                    W7.d.c(view3, view3.getResources().getText(R.string.network_error_title), -1).l();
                    ((SocialProfileFollowRequestsFragment) obj2).r1().onActionFailureShown();
                }
                return Unit.f62964a;
        }
    }
}
