package S9;

import Gj.A;
import I.W0;
import fk.C4961d;
import gk.B;
import gk.C5006d;
import gk.k;
import gk.m;
import gk.p;
import gk.w;
import gk.y;
import gk.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.n;
import p088dk.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements p044bk.c<List<? extends e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f19186a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4961d f19187b;

    static {
        p088dk.e[] eVarArr = new p088dk.e[0];
        W0 w10 = new W0(1);
        if (A.Q("appList")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        p088dk.a aVar = new p088dk.a("appList");
        w10.invoke(aVar);
        f19187b = new C4961d(new p088dk.f("appList", j.a.f56976a, aVar.f56942c.size(), n.m0(eVarArr), aVar));
    }

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            throw new IllegalArgumentException("Error with deserialization of AppPermissionsData");
        }
        ArrayList arrayList = new ArrayList();
        gk.l lVarA = kVar.A();
        if (lVarA instanceof C5006d) {
            for (Object obj : ((C5006d) lVarA).f58903a) {
                if (obj instanceof y) {
                    String strD = null;
                    String strD2 = null;
                    Long lN = null;
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        String str = (String) entry.getKey();
                        gk.l lVar = (gk.l) entry.getValue();
                        int iHashCode = str.hashCode();
                        if (iHashCode != 3355) {
                            if (iHashCode != 3373707) {
                                if (iHashCode == 1028554472 && str.equals("created")) {
                                    lN = m.n(m.l(lVar));
                                }
                            } else if (str.equals("name")) {
                                B bL = m.l(lVar);
                                strD2 = bL instanceof w ? null : bL.d();
                            }
                        } else if (str.equals("id")) {
                            B bL2 = m.l(lVar);
                            strD = bL2 instanceof w ? null : bL2.d();
                        }
                    }
                    if (!f.f19203a.contains(strD)) {
                        arrayList.add(new e(strD, strD2, lN));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f19187b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        List<e> value = (List) obj;
        l.g(encoder, "encoder");
        l.g(value, "value");
        p pVar = encoder instanceof p ? (p) encoder : null;
        if (pVar == null) {
            throw new IllegalArgumentException("Error with serialization of AppPermissionsData");
        }
        gk.e eVar = new gk.e();
        for (e eVar2 : value) {
            z zVar = new z();
            String str = eVar2.f19200a;
            if (str != null) {
                zVar.b(m.c(str), "id");
            }
            String str2 = eVar2.f19201b;
            if (str2 != null) {
                zVar.b(m.c(str2), "name");
            }
            Long l = eVar2.f19202c;
            if (l != null) {
                zVar.b(m.b(Long.valueOf(l.longValue())), "created");
            }
            eVar.a(zVar.a());
        }
        pVar.E(eVar.b());
    }
}
