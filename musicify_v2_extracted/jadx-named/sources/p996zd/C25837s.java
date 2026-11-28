package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.lang.reflect.Modifier;
import md.C20652a;
import p035Bd.C0358g;
import p674hd.InterfaceC18919A;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.EnumC21196n;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p898ud.AbstractC23492g;
import p915vd.AbstractC23742d;
import p954xd.InterfaceC25105h;

/* JADX INFO: renamed from: zd.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25837s extends AbstractC25813U<Object> implements InterfaceC25105h {

    /* JADX INFO: renamed from: c */
    public final AbstractC23492g f89367c;

    /* JADX INFO: renamed from: d */
    public final AbstractC21194l<Object> f89368d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21185c f89369e;

    /* JADX INFO: renamed from: f */
    public final boolean f89370f;

    /* JADX INFO: renamed from: zd.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC23742d {

        /* JADX INFO: renamed from: a */
        public final AbstractC23742d f89371a;

        /* JADX INFO: renamed from: b */
        public final Object f89372b;

        public a(AbstractC23742d abstractC23742d, Object obj) {
            this.f89371a = abstractC23742d;
            this.f89372b = obj;
        }

        @Override // p915vd.AbstractC23742d
        /* JADX INFO: renamed from: a */
        public final AbstractC23742d mo30091a(InterfaceC21185c interfaceC21185c) {
            throw new UnsupportedOperationException();
        }

        @Override // p915vd.AbstractC23742d
        /* JADX INFO: renamed from: b */
        public final String mo30092b() {
            return this.f89371a.mo30092b();
        }

        @Override // p915vd.AbstractC23742d
        /* JADX INFO: renamed from: c */
        public final InterfaceC18919A.a mo30093c() {
            return this.f89371a.mo30093c();
        }

        @Override // p915vd.AbstractC23742d
        /* JADX INFO: renamed from: e */
        public final C20652a mo30095e(AbstractC16302f abstractC16302f, C20652a c20652a) throws IOException {
            c20652a.f67115a = this.f89372b;
            return this.f89371a.mo30095e(abstractC16302f, c20652a);
        }

        @Override // p915vd.AbstractC23742d
        /* JADX INFO: renamed from: f */
        public final C20652a mo30096f(AbstractC16302f abstractC16302f, C20652a c20652a) throws IOException {
            return this.f89371a.mo30096f(abstractC16302f, c20652a);
        }
    }

    public C25837s(AbstractC23492g abstractC23492g, AbstractC21194l<?> abstractC21194l) {
        super(abstractC23492g.mo24115V0());
        this.f89367c = abstractC23492g;
        this.f89368d = abstractC21194l;
        this.f89369e = null;
        this.f89370f = true;
    }

    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        boolean z10 = this.f89370f;
        InterfaceC21185c interfaceC21185c2 = this.f89369e;
        AbstractC21194l<?> abstractC21194l = this.f89368d;
        if (abstractC21194l == null) {
            AbstractC21189g abstractC21189gMo24115V0 = this.f89367c.mo24115V0();
            if (abstractC21205w.f69085a.m29125g(EnumC21196n.USE_STATIC_TYPING) || Modifier.isFinal(abstractC21189gMo24115V0.f69047b.getModifiers())) {
                AbstractC21194l<?> abstractC21194lM27971k = abstractC21205w.m27971k(abstractC21189gMo24115V0, interfaceC21185c);
                Class<?> cls = abstractC21189gMo24115V0.f69047b;
                boolean zM589m = false;
                if (!cls.isPrimitive() ? cls == String.class || cls == Integer.class || cls == Boolean.class || cls == Double.class : cls == Integer.TYPE || cls == Boolean.TYPE || cls == Double.TYPE) {
                    zM589m = C0358g.m589m(abstractC21194lM27971k);
                }
                if (interfaceC21185c2 != interfaceC21185c || abstractC21194l != abstractC21194lM27971k || zM589m != z10) {
                    return new C25837s(this, interfaceC21185c, abstractC21194lM27971k, zM589m);
                }
            }
        } else {
            AbstractC21194l<?> abstractC21194lM27977q = abstractC21205w.m27977q(abstractC21194l, interfaceC21185c);
            if (interfaceC21185c2 != interfaceC21185c || abstractC21194l != abstractC21194lM27977q) {
                return new C25837s(this, interfaceC21185c, abstractC21194lM27977q, z10);
            }
        }
        return this;
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        AbstractC23492g abstractC23492g = this.f89367c;
        try {
            Object objMo29753k1 = abstractC23492g.mo29753k1(obj);
            if (objMo29753k1 == null) {
                abstractC21205w.m27968h(abstractC16302f);
                return;
            }
            AbstractC21194l<Object> abstractC21194lM27972l = this.f89368d;
            if (abstractC21194lM27972l == null) {
                abstractC21194lM27972l = abstractC21205w.m27972l(objMo29753k1.getClass(), this.f89369e);
            }
            abstractC21194lM27972l.mo27947f(objMo29753k1, abstractC16302f, abstractC21205w);
        } catch (Exception e10) {
            AbstractC25813U.m32212n(abstractC21205w, e10, obj, abstractC23492g.getName() + "()");
            throw null;
        }
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        AbstractC23492g abstractC23492g = this.f89367c;
        try {
            Object objMo29753k1 = abstractC23492g.mo29753k1(obj);
            if (objMo29753k1 == null) {
                abstractC21205w.m27968h(abstractC16302f);
                return;
            }
            AbstractC21194l<Object> abstractC21194lM27973m = this.f89368d;
            if (abstractC21194lM27973m == null) {
                abstractC21194lM27973m = abstractC21205w.m27973m(objMo29753k1.getClass(), this.f89369e);
            } else if (this.f89370f) {
                C20652a c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, abstractC23742d.m30094d(obj, EnumC16307k.VALUE_STRING));
                abstractC21194lM27973m.mo27947f(objMo29753k1, abstractC16302f, abstractC21205w);
                abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
                return;
            }
            abstractC21194lM27973m.mo27948g(objMo29753k1, abstractC16302f, abstractC21205w, new a(abstractC23742d, obj));
        } catch (Exception e10) {
            AbstractC25813U.m32212n(abstractC21205w, e10, obj, abstractC23492g.getName() + "()");
            throw null;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(@JsonValue serializer for method ");
        AbstractC23492g abstractC23492g = this.f89367c;
        sb2.append(abstractC23492g.mo29751h1());
        sb2.append("#");
        sb2.append(abstractC23492g.getName());
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C25837s(C25837s c25837s, InterfaceC21185c interfaceC21185c, AbstractC21194l<?> abstractC21194l, boolean z10) {
        Class cls = c25837s.f89335a;
        super(cls == null ? Object.class : cls);
        this.f89367c = c25837s.f89367c;
        this.f89368d = abstractC21194l;
        this.f89369e = interfaceC21185c;
        this.f89370f = z10;
    }
}
