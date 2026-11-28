package p459wd;

import Ad.n;
import java.util.AbstractMap;
import java.util.HashMap;
import p303od.g;
import p303od.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f82319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractMap f82320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f82321e;

    public k(u uVar, g gVar, AbstractMap abstractMap, HashMap map) {
        super(gVar, uVar.f74283b.f74271c);
        this.f82319c = uVar;
        this.f82320d = abstractMap;
        this.f82321e = map;
    }

    @Override // p440vd.b
    public final String a(Object obj) {
        return c(obj.getClass());
    }

    @Override // p440vd.b
    public final String b(Class cls, Object obj) {
        return obj == null ? c(cls) : c(obj.getClass());
    }

    public final String c(Class<?> cls) {
        String strL;
        if (cls == null) {
            return null;
        }
        Class<?> cls2 = this.f82317a.b(null, cls, n.f464d).f67370b;
        String name = cls2.getName();
        synchronized (this.f82320d) {
            try {
                strL = (String) this.f82320d.get(name);
                if (strL == null) {
                    u uVar = this.f82319c;
                    uVar.getClass();
                    if (uVar.g(p303od.n.USE_ANNOTATIONS)) {
                        u uVar2 = this.f82319c;
                        strL = this.f82319c.c().L(uVar2.f(uVar2.b(cls2)).f76802e);
                    }
                    if (strL == null) {
                        String name2 = cls2.getName();
                        int iLastIndexOf = name2.lastIndexOf(46);
                        if (iLastIndexOf >= 0) {
                            name2 = name2.substring(iLastIndexOf + 1);
                        }
                        strL = name2;
                    }
                    this.f82320d.put(name, strL);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strL;
    }

    public final String toString() {
        return String.format("[%s; id-to-type=%s]", k.class.getName(), this.f82321e);
    }
}
