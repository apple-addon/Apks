package p798od;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import p013Ad.C0128n;
import p035Bd.AbstractC0365n;
import p195J3.C2505j;
import p915vd.AbstractC23742d;
import p976yd.C25393s;

/* JADX INFO: renamed from: od.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC21194l<T> {

    /* JADX INFO: renamed from: od.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends AbstractC21194l<Object> {
    }

    /* JADX INFO: renamed from: c */
    public Class<T> mo27944c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo27946e() {
        return this instanceof C25393s;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo27947f(T t9, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException;

    /* JADX INFO: renamed from: g */
    public void mo27948g(T t9, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        Class clsMo27944c = mo27944c();
        if (clsMo27944c == null) {
            clsMo27944c = t9.getClass();
        }
        String strM3999e = C2505j.m3999e("Type id handling not implemented for type ", clsMo27944c.getName(), " (by serializer of type ", getClass().getName(), ")");
        abstractC21205w.m27975o().m302b(null, clsMo27944c, C0128n.f434d);
        abstractC21205w.m27981u(strM3999e);
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo27950i() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC21194l<T> mo27949h(AbstractC0365n abstractC0365n) {
        return this;
    }
}
