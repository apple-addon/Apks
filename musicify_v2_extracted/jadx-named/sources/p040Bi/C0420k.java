package p040Bi;

import java.util.EnumMap;
import java.util.HashMap;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23547H;

/* JADX INFO: renamed from: Bi.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0420k implements InterfaceC21222a<AbstractC0422m.a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC0422m f1445a;

    public C0420k(AbstractC0422m abstractC0422m) {
        this.f1445a = abstractC0422m;
    }

    @Override // p803oi.InterfaceC21222a
    public final AbstractC0422m.a invoke() {
        EnumMap enumMap = new EnumMap(EnumC0425p.class);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (EnumC0425p enumC0425p : EnumC0425p.values()) {
            String strM24185e = enumC0425p.m796p().m24185e();
            AbstractC0422m abstractC0422m = this.f1445a;
            if (strM24185e == null) {
                abstractC0422m.getClass();
                AbstractC0422m.m765a(47);
                throw null;
            }
            AbstractC23547H abstractC23547HMo1865m = abstractC0422m.m779k(strM24185e).mo1865m();
            if (abstractC23547HMo1865m == null) {
                AbstractC0422m.m765a(48);
                throw null;
            }
            String strM24185e2 = enumC0425p.m794n().m24185e();
            if (strM24185e2 == null) {
                AbstractC0422m.m765a(47);
                throw null;
            }
            AbstractC23547H abstractC23547HMo1865m2 = abstractC0422m.m779k(strM24185e2).mo1865m();
            if (abstractC23547HMo1865m2 == null) {
                AbstractC0422m.m765a(48);
                throw null;
            }
            enumMap.put(enumC0425p, abstractC23547HMo1865m2);
            map.put(abstractC23547HMo1865m, abstractC23547HMo1865m2);
            map2.put(abstractC23547HMo1865m2, abstractC23547HMo1865m);
        }
        return new AbstractC0422m.a(enumMap, map, map2);
    }
}
