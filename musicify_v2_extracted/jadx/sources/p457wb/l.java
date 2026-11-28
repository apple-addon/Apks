package p457wb;

import Bd.c;
import Gj.A;
import android.net.Uri;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p042bi.x;
import p476xb.d;
import p476xb.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82267a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d.b {
        @Override // xb.d.b
        public final List<d> a(Response response) {
            Map<String, Object> mapA = e.a(response);
            Object obj = mapA != null ? mapA.get("action") : null;
            Map map = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map != null ? map.get("kind") : null;
            String str = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = map != null ? map.get("url") : null;
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            if (!kotlin.jvm.internal.l.c(str, "Goto") || str2 == null) {
                return x.f36258a;
            }
            return A.F(str2, "finance-app", false) ? c.l(new r(str2)) : c.l(new l(str2));
        }
    }

    public l() {
        this(null);
    }

    @Override // p476xb.d
    public final Object a(p476xb.a aVar, p150gi.c cVar) {
        Uri uri;
        String str = this.f82267a;
        if (str != null && (uri = Uri.parse(str)) != null) {
            Objects.toString(aVar.f83729a.getUri());
            uri.toString();
            Request request = aVar.f83729a;
            request.setUri(uri);
            request.getHeaders().remove("host");
            d.a aVar2 = d.a.ReExecute;
            if (aVar2 != null) {
                return aVar2;
            }
        }
        return d.a.Success;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!l.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.GoToAction");
        return kotlin.jvm.internal.l.c(this.f82267a, ((l) obj).f82267a);
    }

    public final int hashCode() {
        String str = this.f82267a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.GoTo;
    }

    public l(String str) {
        this.f82267a = str;
    }
}
