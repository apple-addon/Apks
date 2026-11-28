package p933wd;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p798od.AbstractC21183a;
import p798od.AbstractC21189g;
import p832qd.AbstractC22801f;
import p898ud.AbstractC23492g;
import p898ud.C23486a;
import p898ud.C23487b;
import p903uj.AbstractC23577g;
import p915vd.C23739a;

/* JADX INFO: renamed from: wd.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24685h extends AbstractC23577g implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d */
    public static void m30692d(C23486a c23486a, C23739a c23739a, AbstractC22801f abstractC22801f, AbstractC21183a abstractC21183a, HashMap map) {
        String strMo27888L;
        if (c23739a.f79421c == null && (strMo27888L = abstractC21183a.mo27888L(c23486a)) != null) {
            c23739a = new C23739a(c23739a.f79419a, strMo27888L);
        }
        if (map.containsKey(c23739a)) {
            if (c23739a.f79421c == null || ((C23739a) map.get(c23739a)).f79421c != null) {
                return;
            }
            map.put(c23739a, c23739a);
            return;
        }
        map.put(c23739a, c23739a);
        List<C23739a> listMo27887K = abstractC21183a.mo27887K(c23486a);
        if (listMo27887K != null) {
            ArrayList<C23739a> arrayList = (ArrayList) listMo27887K;
            if (arrayList.isEmpty()) {
                return;
            }
            for (C23739a c23739a2 : arrayList) {
                m30692d(C23487b.m29758d(abstractC22801f, c23739a2.f79419a), c23739a2, abstractC22801f, abstractC21183a, map);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m30693e(AbstractC22801f abstractC22801f, AbstractC23492g abstractC23492g, AbstractC21189g abstractC21189g) {
        List<C23739a> listMo27887K;
        AbstractC21183a abstractC21183aM29121c = abstractC22801f.m29121c();
        Class<?> clsMo24114T0 = abstractC21189g == null ? abstractC23492g.mo24114T0() : abstractC21189g.f69047b;
        HashMap map = new HashMap();
        if (abstractC23492g != null && (listMo27887K = abstractC21183aM29121c.mo27887K(abstractC23492g)) != null) {
            for (C23739a c23739a : (ArrayList) listMo27887K) {
                m30692d(C23487b.m29758d(abstractC22801f, c23739a.f79419a), c23739a, abstractC22801f, abstractC21183aM29121c, map);
            }
        }
        m30692d(C23487b.m29758d(abstractC22801f, clsMo24114T0), new C23739a(clsMo24114T0, null), abstractC22801f, abstractC21183aM29121c, map);
        return new ArrayList(map.values());
    }
}
