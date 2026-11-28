package Bi;

import java.util.EnumMap;
import java.util.HashMap;
import p426uj.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements p308oi.a<m.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f1457a;

    public k(m mVar) {
        this.f1457a = mVar;
    }

    @Override // p308oi.a
    public final m.a invoke() {
        EnumMap enumMap = new EnumMap(p.class);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (p pVar : p.values()) {
            String strE = pVar.p().e();
            m mVar = this.f1457a;
            if (strE == null) {
                mVar.getClass();
                m.a(47);
                throw null;
            }
            H hM = mVar.k(strE).m();
            if (hM == null) {
                m.a(48);
                throw null;
            }
            String strE2 = pVar.n().e();
            if (strE2 == null) {
                m.a(47);
                throw null;
            }
            H hM2 = mVar.k(strE2).m();
            if (hM2 == null) {
                m.a(48);
                throw null;
            }
            enumMap.put(pVar, hM2);
            map.put(hM, hM2);
            map2.put(hM2, hM);
        }
        return new m.a(enumMap, map, map2);
    }
}
