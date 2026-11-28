package p933wd;

import java.util.AbstractMap;
import java.util.HashMap;
import p013Ad.C0128n;
import p798od.AbstractC21189g;
import p798od.C21203u;
import p798od.EnumC21196n;

/* JADX INFO: renamed from: wd.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24688k extends AbstractC24687j {

    /* JADX INFO: renamed from: c */
    public final C21203u f84163c;

    /* JADX INFO: renamed from: d */
    public final AbstractMap f84164d;

    /* JADX INFO: renamed from: e */
    public final HashMap f84165e;

    public C24688k(C21203u c21203u, AbstractC21189g abstractC21189g, AbstractMap abstractMap, HashMap map) {
        super(abstractC21189g, c21203u.f75995b.f75983c);
        this.f84163c = c21203u;
        this.f84164d = abstractMap;
        this.f84165e = map;
    }

    @Override // p915vd.InterfaceC23740b
    /* JADX INFO: renamed from: a */
    public final String mo30087a(Object obj) {
        return m30694c(obj.getClass());
    }

    @Override // p915vd.InterfaceC23740b
    /* JADX INFO: renamed from: b */
    public final String mo30088b(Class cls, Object obj) {
        return obj == null ? m30694c(cls) : m30694c(obj.getClass());
    }

    /* JADX INFO: renamed from: c */
    public final String m30694c(Class<?> cls) {
        String strMo27888L;
        if (cls == null) {
            return null;
        }
        Class<?> cls2 = this.f84161a.m302b(null, cls, C0128n.f434d).f69047b;
        String name = cls2.getName();
        synchronized (this.f84164d) {
            try {
                strMo27888L = (String) this.f84164d.get(name);
                if (strMo27888L == null) {
                    C21203u c21203u = this.f84163c;
                    c21203u.getClass();
                    if (c21203u.m29125g(EnumC21196n.USE_ANNOTATIONS)) {
                        C21203u c21203u2 = this.f84163c;
                        strMo27888L = this.f84163c.m29121c().mo27888L(c21203u2.m29124f(c21203u2.m29120b(cls2)).f78554e);
                    }
                    if (strMo27888L == null) {
                        String name2 = cls2.getName();
                        int iLastIndexOf = name2.lastIndexOf(46);
                        if (iLastIndexOf >= 0) {
                            name2 = name2.substring(iLastIndexOf + 1);
                        }
                        strMo27888L = name2;
                    }
                    this.f84164d.put(name, strMo27888L);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strMo27888L;
    }

    public final String toString() {
        return String.format("[%s; id-to-type=%s]", C24688k.class.getName(), this.f84165e);
    }
}
