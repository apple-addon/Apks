package p457wb;

import Bd.c;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.List;
import java.util.Map;
import p042bi.x;
import p203jb.i;
import p476xb.d;
import p476xb.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f82274a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d.b {
        @Override // xb.d.b
        public final List<d> a(Response response) {
            Map<String, Object> mapA = e.a(response);
            Object obj = mapA != null ? mapA.get("invalidate-url-bags") : null;
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool == null) {
                return x.f36258a;
            }
            boolean zBooleanValue = bool.booleanValue();
            o oVar = new o();
            oVar.f82274a = zBooleanValue;
            return c.l(oVar);
        }
    }

    @Override // p476xb.d
    public final Object a(p476xb.a aVar, p150gi.c cVar) {
        if (this.f82274a) {
            i.f61050a.getClass();
            i.a();
        }
        return d.a.Success;
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.InvalidateURLBags;
    }
}
