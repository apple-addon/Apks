package p170I;

import android.net.Uri;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p234L0.C3428u;
import p295O1.C4292f;
import p438V0.InterfaceC6967M;
import p478X0.C7564a;
import p478X0.InterfaceC7566c;
import p539a0.C8365h;
import p660gk.C18831z;
import p803oi.InterfaceC21233l;
import p985z1.C25650H;
import p985z1.C25654L;
import p985z1.C25660S;

/* JADX INFO: renamed from: I.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2087X0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6753a;

    public /* synthetic */ C2087X0(int i10) {
        this.f6753a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f6753a) {
            case 0:
                return new C2134o(((C4292f) obj).f14580a);
            case 1:
                Uri it = (Uri) obj;
                C19981l.m26525g(it, "it");
                return Boolean.TRUE;
            case 2:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9356v0(true);
                graphicsLayer.mo9339B1(C8365h.f29043a);
                graphicsLayer.mo9346P(1);
                return Unit.f64582a;
            case 3:
                return ((AMSURL) obj).toURL$AMSKit_fullRelease();
            case 4:
                return VerifySMSViewKt.VerifyView$lambda$4$lambda$3$lambda$2((C18831z) obj);
            case 5:
                InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj;
                C7564a.b bVarMo10004E1 = interfaceC7566c.mo10004E1();
                long jM10022d = bVarMo10004E1.m10022d();
                bVarMo10004E1.m10019a().save();
                try {
                    bVarMo10004E1.f25717a.m10032g(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, 1);
                    interfaceC7566c.mo10035Z1();
                    return Unit.f64582a;
                } finally {
                    C1787a.m3023i(bVarMo10004E1, jM10022d);
                }
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                C3428u c3428u = C25650H.f88170i;
                Boolean bool = Boolean.FALSE;
                boolean zM26521c = C19981l.m26521c(obj2, bool);
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) c3428u.f11483b;
                C25654L c25654l = null;
                C25654L c25654l2 = (zM26521c || obj2 == null) ? null : (C25654L) interfaceC21233l.invoke(obj2);
                Object obj3 = list.get(1);
                C25654L c25654l3 = (C19981l.m26521c(obj3, bool) || obj3 == null) ? null : (C25654L) interfaceC21233l.invoke(obj3);
                Object obj4 = list.get(2);
                C25654L c25654l4 = (C19981l.m26521c(obj4, bool) || obj4 == null) ? null : (C25654L) interfaceC21233l.invoke(obj4);
                Object obj5 = list.get(3);
                if (!C19981l.m26521c(obj5, bool) && obj5 != null) {
                    c25654l = (C25654L) interfaceC21233l.invoke(obj5);
                }
                return new C25660S(c25654l2, c25654l3, c25654l4, c25654l);
        }
    }
}
