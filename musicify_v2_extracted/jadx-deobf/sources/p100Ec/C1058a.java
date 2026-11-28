package p100Ec;

import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0973h;
import p128Fj.InterfaceC1460i;
import p803oi.InterfaceC21233l;
import p807p0.C21335g0;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.InterfaceC24253L;
import p985z1.C25664W;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Ec.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1058a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3365a;

    public /* synthetic */ C1058a(int i10) {
        this.f3365a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f3365a) {
            case 0:
                return URLPatternMatcher.match$lambda$1((Byte) obj);
            case 1:
                InterfaceC1460i it = (InterfaceC1460i) obj;
                C19981l.m26525g(it, "it");
                return it.iterator();
            case 2:
                C21335g0 c21335g0 = (C21335g0) obj;
                Integer numM28094c = c21335g0.m28094c();
                if (numM28094c == null) {
                    return null;
                }
                int iIntValue = numM28094c.intValue();
                long j10 = c21335g0.f69312f;
                int i10 = C25664W.f88246c;
                return new C0973h(0, iIntValue - ((int) (j10 & 4294967295L)));
            case 3:
                return VerifyEligibilityTask.perform$lambda$0((ExecuteHTTPRequestTask.OptionsBuilder) obj);
            case 4:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                C24252K<Unit> c24252k = C24245D.f81896h;
                Unit unit = Unit.f64582a;
                semantics.mo11527d(c24252k, unit);
                return unit;
            default:
                String it2 = (String) obj;
                C19981l.m26525g(it2, "it");
                return "{\"id\":\"" + it2 + "\",\"type\":\"social-profiles\"}";
        }
    }
}
