package p389Sb;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import java.util.List;
import kotlin.Unit;
import la.C20168K;
import la.C20238f2;
import p294O0.InterfaceC4280i;
import p520Z2.C8106c;
import p757m1.InterfaceC20527k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.T2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5957T2 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20075a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20076b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f20077c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f20078d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f20079e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f20080f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC8529f f20081g;

    public /* synthetic */ C5957T2(InterfaceC5943R2 interfaceC5943R2, int i10, InterfaceC20527k interfaceC20527k, InterfaceC4280i interfaceC4280i, InterfaceC21222a interfaceC21222a, int i11) {
        this.f20078d = interfaceC5943R2;
        this.f20076b = i10;
        this.f20079e = interfaceC20527k;
        this.f20080f = interfaceC4280i;
        this.f20081g = interfaceC21222a;
        this.f20077c = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20075a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f20077c | 1);
                InterfaceC5943R2 interfaceC5943R2 = (InterfaceC5943R2) this.f20078d;
                InterfaceC20527k interfaceC20527k = (InterfaceC20527k) this.f20079e;
                InterfaceC4280i interfaceC4280i = (InterfaceC4280i) this.f20080f;
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) this.f20081g;
                C5971V2.m8371a(interfaceC5943R2, this.f20076b, interfaceC20527k, interfaceC4280i, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                return Unit.f64582a;
            case 1:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                return PageEventMetricsHandlerKt.PageEventMetricsHandler$lambda$1((PageViewState) this.f20078d, (InterfaceC25623t0) this.f20079e, (AMSAnyMap) this.f20080f, (InterfaceC21233l) this.f20081g, this.f20076b, this.f20077c, interfaceC25604n, iIntValue);
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(1);
                List list = (List) this.f20078d;
                C8106c c8106c = (C8106c) this.f20080f;
                C20168K c20168k = (C20168K) this.f20081g;
                C20238f2.m26750f(list, this.f20076b, this.f20077c, (String) this.f20079e, c8106c, c20168k, (InterfaceC25604n) obj, iM16738m2);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C5957T2(PageViewState pageViewState, InterfaceC25623t0 interfaceC25623t0, AMSAnyMap aMSAnyMap, InterfaceC21233l interfaceC21233l, int i10, int i11) {
        this.f20078d = pageViewState;
        this.f20079e = interfaceC25623t0;
        this.f20080f = aMSAnyMap;
        this.f20081g = interfaceC21233l;
        this.f20076b = i10;
        this.f20077c = i11;
    }

    public /* synthetic */ C5957T2(List list, int i10, int i11, String str, C8106c c8106c, C20168K c20168k, int i12) {
        this.f20078d = list;
        this.f20076b = i10;
        this.f20077c = i11;
        this.f20079e = str;
        this.f20080f = c8106c;
        this.f20081g = c20168k;
    }
}
