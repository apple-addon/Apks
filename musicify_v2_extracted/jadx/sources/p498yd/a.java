package p498yd;

import Bd.q;
import java.util.Collections;
import java.util.HashMap;
import p164hd.p;
import p303od.g;
import p303od.w;
import p342qd.e;
import p478xd.c;
import p478xd.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends n {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final String f85206V;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(String str, q qVar, Bd.a aVar, g gVar) {
        Object obj;
        p.b bVar = qVar.f1270e;
        boolean z10 = false;
        if (bVar != null) {
            p.a aVar2 = p.a.ALWAYS;
            p.a aVar3 = bVar.f59217a;
            if (aVar3 != aVar2 && aVar3 != p.a.USE_DEFAULTS) {
                z10 = true;
            }
        }
        boolean z11 = z10;
        if (bVar == null) {
            obj = Boolean.FALSE;
        } else {
            p.a aVar4 = p.a.ALWAYS;
            p.a aVar5 = bVar.f59217a;
            obj = (aVar5 == aVar4 || aVar5 == p.a.NON_NULL || aVar5 == p.a.USE_DEFAULTS) ? null : c.f83786U;
        }
        super(qVar, qVar.f1267b, aVar, gVar, null, null, null, z11, obj, null);
        this.f85206V = str;
    }

    @Override // p478xd.n
    public final Object l(w wVar) throws Exception {
        Object obj;
        HashMap map = wVar.f67410d.f74280b;
        String str = this.f85206V;
        if (map == null || (obj = map.get(str)) == null) {
            return Collections.EMPTY_MAP.get(str);
        }
        if (obj == e.a.f74278d) {
            return null;
        }
        return obj;
    }

    @Override // p478xd.n
    public final n m() {
        throw new IllegalStateException("Should not be called on this type");
    }
}
