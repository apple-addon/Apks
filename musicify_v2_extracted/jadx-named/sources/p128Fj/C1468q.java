package p128Fj;

import bi.C10083v;
import com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask;
import com.apple.mediaservices.amskit.bindings.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.webcontainers.JSAccountOption;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0973h;
import p196J4.C2802w1;
import p214K1.C3074f;
import p449Vb.C7109N;
import p478X0.InterfaceC7568e;
import p660gk.C18831z;
import p803oi.InterfaceC21233l;
import p807p0.C21335g0;
import p985z1.C25650H;
import p985z1.C25651I;
import p985z1.C25664W;

/* JADX INFO: renamed from: Fj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1468q implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4522a;

    public /* synthetic */ C1468q(int i10) {
        this.f4522a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        String string;
        switch (this.f4522a) {
            case 0:
                return Boolean.valueOf(obj == null);
            case 1:
                C21335g0 c21335g0 = (C21335g0) obj;
                Integer numM28092a = c21335g0.m28092a();
                if (numM28092a == null) {
                    return null;
                }
                int iIntValue = numM28092a.intValue();
                long j10 = c21335g0.f69312f;
                int i10 = C25664W.f88246c;
                return new C0973h(0, iIntValue - ((int) (j10 & 4294967295L)));
            case 2:
                InterfaceC7568e LinearProgressIndicator = (InterfaceC7568e) obj;
                C19981l.m26525g(LinearProgressIndicator, "$this$LinearProgressIndicator");
                return Unit.f64582a;
            case 3:
                return BootstrapAuthenticateTask.perform$lambda$0((AuthenticateResult) obj);
            case 4:
                return JSAccountOption.resolveAccountWithCreateFallback$lambda$1((MediaAccountAdaptor) obj);
            case 5:
                return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$1$lambda$0((C18831z) obj);
            case 6:
                Map.Entry entry = (Map.Entry) obj;
                C19981l.m26525g(entry, "<destruct>");
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if ((value instanceof Boolean) || (value instanceof Number)) {
                    string = value.toString();
                } else if (value instanceof List) {
                    string = C10083v.m14454j0((Iterable) value, null, "[", "]", new C7109N(5), 25);
                } else {
                    string = "\"" + value + "\"";
                }
                return C2802w1.m4655d("\"", str, "\":", string);
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                float f10 = C3074f.a.f9980b;
                C25651I c25651i = C25650H.f88159D;
                Boolean bool = Boolean.FALSE;
                C19981l.m26521c(obj2, bool);
                C3074f.a aVar = obj2 != null ? (C3074f.a) c25651i.f88192b.invoke(obj2) : null;
                C19981l.m26522d(aVar);
                Object obj3 = list.get(1);
                C25651I c25651i2 = C25650H.f88160E;
                C19981l.m26521c(obj3, bool);
                C3074f.c cVar = obj3 != null ? (C3074f.c) c25651i2.f88192b.invoke(obj3) : null;
                C19981l.m26522d(cVar);
                Object obj4 = list.get(2);
                C25651I c25651i3 = C25650H.f88161F;
                C19981l.m26521c(obj4, bool);
                C3074f.b bVar = obj4 != null ? (C3074f.b) c25651i3.f88192b.invoke(obj4) : null;
                C19981l.m26522d(bVar);
                return new C3074f(aVar.f9983a, cVar.f9985a, bVar.f9984a);
        }
    }
}
