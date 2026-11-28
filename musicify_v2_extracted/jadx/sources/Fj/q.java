package Fj;

import E1.C1049h;
import J4.C1480w1;
import Vb.N;
import com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask;
import com.apple.mediaservices.amskit.bindings.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.webcontainers.JSAccountOption;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt;
import gk.z;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p311p0.g0;
import p507z1.H;
import p507z1.I;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4502a;

    public /* synthetic */ q(int i10) {
        this.f4502a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String string;
        switch (this.f4502a) {
            case 0:
                return Boolean.valueOf(obj == null);
            case 1:
                g0 g0Var = (g0) obj;
                Integer numA = g0Var.a();
                if (numA == null) {
                    return null;
                }
                int iIntValue = numA.intValue();
                long j10 = g0Var.f67632f;
                int i10 = W.f86328c;
                return new C1049h(0, iIntValue - ((int) (j10 & 4294967295L)));
            case 2:
                X0.e LinearProgressIndicator = (X0.e) obj;
                kotlin.jvm.internal.l.g(LinearProgressIndicator, "$this$LinearProgressIndicator");
                return Unit.f62964a;
            case 3:
                return BootstrapAuthenticateTask.perform$lambda$0((AuthenticateResult) obj);
            case 4:
                return JSAccountOption.resolveAccountWithCreateFallback$lambda$1((MediaAccountAdaptor) obj);
            case 5:
                return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$1$lambda$0((z) obj);
            case 6:
                Map.Entry entry = (Map.Entry) obj;
                kotlin.jvm.internal.l.g(entry, "<destruct>");
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if ((value instanceof Boolean) || (value instanceof Number)) {
                    string = value.toString();
                } else if (value instanceof List) {
                    string = p042bi.v.j0((Iterable) value, null, "[", "]", new N(5), 25);
                } else {
                    string = "\"" + value + "\"";
                }
                return C1480w1.d("\"", str, "\":", string);
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                float f10 = K1.f.a.f9868b;
                I i11 = H.f86244D;
                Boolean bool = Boolean.FALSE;
                kotlin.jvm.internal.l.c(obj2, bool);
                K1.f.a aVar = obj2 != null ? (K1.f.a) i11.f86275b.invoke(obj2) : null;
                kotlin.jvm.internal.l.d(aVar);
                Object obj3 = list.get(1);
                I i12 = H.f86245E;
                kotlin.jvm.internal.l.c(obj3, bool);
                K1.f.c cVar = obj3 != null ? (K1.f.c) i12.f86275b.invoke(obj3) : null;
                kotlin.jvm.internal.l.d(cVar);
                Object obj4 = list.get(2);
                I i13 = H.f86246F;
                kotlin.jvm.internal.l.c(obj4, bool);
                K1.f.b bVar = obj4 != null ? (K1.f.b) i13.f86275b.invoke(obj4) : null;
                kotlin.jvm.internal.l.d(bVar);
                return new K1.f(aVar.f9871a, cVar.f9873a, bVar.f9872a);
        }
    }
}
