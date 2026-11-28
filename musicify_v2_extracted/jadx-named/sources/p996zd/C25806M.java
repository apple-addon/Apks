package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import ge.C18720A;
import java.io.IOException;
import p035Bd.C0358g;
import p035Bd.InterfaceC0359h;
import p798od.AbstractC21189g;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.InterfaceC21185c;
import p915vd.AbstractC23742d;
import p954xd.InterfaceC25105h;
import p954xd.InterfaceC25109l;

/* JADX INFO: renamed from: zd.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25806M extends AbstractC25813U<Object> implements InterfaceC25105h, InterfaceC25109l {

    /* JADX INFO: renamed from: c */
    public final InterfaceC0359h<Object, ?> f89327c;

    /* JADX INFO: renamed from: d */
    public final AbstractC21189g f89328d;

    /* JADX INFO: renamed from: e */
    public final AbstractC21194l<Object> f89329e;

    public C25806M(InterfaceC0359h<Object, ?> interfaceC0359h, AbstractC21189g abstractC21189g, AbstractC21194l<?> abstractC21194l) {
        super(abstractC21189g);
        this.f89327c = interfaceC0359h;
        this.f89328d = abstractC21189g;
        this.f89329e = abstractC21194l;
    }

    /* JADX INFO: renamed from: o */
    public static AbstractC21194l m32207o(Object obj, AbstractC21205w abstractC21205w) throws C21191i {
        Class cls = obj.getClass();
        AbstractC21194l<Object> abstractC21194lM31404a = abstractC21205w.f69092h.m31404a(cls);
        if (abstractC21194lM31404a != null) {
            return abstractC21194lM31404a;
        }
        C18720A c18720a = abstractC21205w.f69087c;
        AbstractC21194l abstractC21194lM24838a = c18720a.m24838a(cls);
        if (abstractC21194lM24838a != null) {
            return abstractC21194lM24838a;
        }
        AbstractC21194l abstractC21194lM24839b = c18720a.m24839b(abstractC21205w.f69085a.m29120b(cls));
        return (abstractC21194lM24839b == null && (abstractC21194lM24839b = abstractC21205w.m27964d(cls)) == null) ? abstractC21205w.m27976p(cls) : abstractC21194lM24839b;
    }

    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l abstractC21194lM27978r;
        AbstractC21189g abstractC21189gM596a;
        InterfaceC0359h<Object, ?> interfaceC0359h = this.f89327c;
        AbstractC21194l abstractC21194l = this.f89329e;
        AbstractC21189g abstractC21189g = this.f89328d;
        if (abstractC21194l == null) {
            if (abstractC21189g == null) {
                abstractC21205w.m27975o();
                abstractC21189gM596a = interfaceC0359h.m596a();
            } else {
                abstractC21189gM596a = abstractC21189g;
            }
            if (abstractC21189gM596a.m27940y1()) {
                abstractC21194lM27978r = abstractC21194l;
            } else {
                abstractC21194lM27978r = abstractC21205w.f69092h.m31405b(abstractC21189gM596a);
                if (abstractC21194lM27978r == null && (abstractC21194lM27978r = abstractC21205w.f69087c.m24839b(abstractC21189gM596a)) == null && (abstractC21194lM27978r = abstractC21205w.m27965e(abstractC21189gM596a)) == null) {
                    abstractC21194lM27978r = abstractC21205w.m27976p(abstractC21189gM596a.f69047b);
                }
            }
        } else {
            abstractC21194lM27978r = abstractC21194l;
            abstractC21189gM596a = abstractC21189g;
        }
        if (abstractC21194lM27978r instanceof InterfaceC25105h) {
            abstractC21194lM27978r = abstractC21205w.m27978r(abstractC21194lM27978r, interfaceC21185c);
        }
        if (abstractC21194lM27978r == abstractC21194l && abstractC21189gM596a == abstractC21189g) {
            return this;
        }
        C0358g.m594r(C25806M.class, this, "withDelegate");
        return new C25806M(interfaceC0359h, abstractC21189gM596a, abstractC21194lM27978r);
    }

    @Override // p954xd.InterfaceC25109l
    /* JADX INFO: renamed from: b */
    public final void mo31219b(AbstractC21205w abstractC21205w) throws C21191i {
        Object obj = this.f89329e;
        if (obj == null || !(obj instanceof InterfaceC25109l)) {
            return;
        }
        ((InterfaceC25109l) obj).mo31219b(abstractC21205w);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        Object objM597b = this.f89327c.m597b();
        if (objM597b == null) {
            return true;
        }
        AbstractC21194l<Object> abstractC21194l = this.f89329e;
        if (abstractC21194l == null) {
            return false;
        }
        return abstractC21194l.mo27945d(objM597b, abstractC21205w);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Object objM597b = this.f89327c.m597b();
        if (objM597b == null) {
            abstractC21205w.m27968h(abstractC16302f);
            return;
        }
        AbstractC21194l<Object> abstractC21194lM32207o = this.f89329e;
        if (abstractC21194lM32207o == null) {
            abstractC21194lM32207o = m32207o(objM597b, abstractC21205w);
        }
        abstractC21194lM32207o.mo27947f(objM597b, abstractC16302f, abstractC21205w);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        Object objM597b = this.f89327c.m597b();
        AbstractC21194l<Object> abstractC21194lM32207o = this.f89329e;
        if (abstractC21194lM32207o == null) {
            abstractC21194lM32207o = m32207o(obj, abstractC21205w);
        }
        abstractC21194lM32207o.mo27948g(objM597b, abstractC16302f, abstractC21205w, abstractC23742d);
    }
}
