package p457wb;

import Bd.c;
import Gj.p;
import Nj.C1699g;
import Nj.H;
import Nj.Y;
import Sb.B1;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import p020ai.l;
import p020ai.r;
import p020ai.t;
import p042bi.x;
import p400tb.g;
import p476xb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f82285b = l.b(new B1(4));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82286a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d.b {
        @Override // xb.d.b
        public final List<d> a(Response response) {
            if (response.getStatusCode() == 403 || response.getStatusCode() == 401) {
                String str = response.getHeaders().get(AppleHeaderName.XAppleFPDIAction);
                String str2 = response.getHeaders().get(AppleHeaderName.XAppleAllowAuthTypes);
                if (str2 == null) {
                    str2 = "";
                }
                if (str == null || response.getStatusCode() == 401) {
                    return c.l(new v(str2));
                }
            }
            return x.f36258a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicBoolean f82287a = new AtomicBoolean(false);
    }

    public v(String str) {
        this.f82286a = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p476xb.d
    public final Object a(p476xb.a aVar, p150gi.c cVar) {
        x xVar;
        if (cVar instanceof x) {
            xVar = (x) cVar;
            int i10 = xVar.f82294d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xVar.f82294d = i10 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, cVar);
            }
        } else {
            xVar = new x(this, cVar);
        }
        Object obj = xVar.f82292b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = xVar.f82294d;
        if (i11 == 0) {
            r.b(obj);
            b bVar = (b) f82285b.getValue();
            String str = this.f82286a;
            xVar.f82291a = aVar;
            xVar.f82294d = 1;
            if (bVar.f82287a.compareAndSet(false, true)) {
                try {
                    Xj.c cVar2 = Y.f13596a;
                    C1699g.c(H.a(Xj.b.f26480b.plus(p.c())), null, null, new w(str, bVar, null), 3);
                } catch (Exception e10) {
                    e10.getMessage();
                    Oc.c.h().e().b(p280nb.a.EnumC0778a.Completed);
                }
            }
            if (Unit.f62964a == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = xVar.f82291a;
            r.b(obj);
        }
        g gVar = aVar.f83732d;
        if (gVar == null) {
            return d.a.ReExecute;
        }
        throw gVar;
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.OpenURL;
    }
}
