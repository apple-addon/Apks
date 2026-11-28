package p457wb;

import Bd.c;
import Hb.v;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.x;
import p476xb.d;
import p476xb.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class u implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82284a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d.b {
        @Override // xb.d.b
        public final List<d> a(Response response) {
            Map<String, Object> mapA = e.a(response);
            x xVar = x.f36258a;
            if (mapA != null) {
                Object obj = mapA.get("kind");
                if (!(obj instanceof String)) {
                    obj = null;
                }
                if (l.c((String) obj, "purchase")) {
                    Object obj2 = mapA.get("buyParams");
                    String str = (String) (obj2 instanceof String ? obj2 : null);
                    if (str != null) {
                        return c.l(new u(str));
                    }
                }
            }
            return xVar;
        }
    }

    public u(String str) {
        this.f82284a = str;
    }

    @Override // p476xb.d
    public final Object a(p476xb.a aVar, p150gi.c cVar) {
        aVar.f83729a.setBody(v.a(this.f82284a));
        return d.a.ReExecute;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!u.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.PurchaseAction");
        return l.c(this.f82284a, ((u) obj).f82284a);
    }

    public final int hashCode() {
        return this.f82284a.hashCode();
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.Purchase;
    }
}
