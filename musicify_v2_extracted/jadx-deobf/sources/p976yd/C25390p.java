package p976yd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.InterfaceC21185c;
import p915vd.AbstractC23742d;
import p954xd.InterfaceC25105h;

/* JADX INFO: renamed from: yd.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25390p extends AbstractC21194l<Object> implements InterfaceC25105h {

    /* JADX INFO: renamed from: a */
    public final AbstractC23742d f87147a;

    /* JADX INFO: renamed from: b */
    public final AbstractC21194l<Object> f87148b;

    public C25390p(AbstractC23742d abstractC23742d, AbstractC21194l<?> abstractC21194l) {
        this.f87147a = abstractC23742d;
        this.f87148b = abstractC21194l;
    }

    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l<?> abstractC21194l = this.f87148b;
        AbstractC21194l<?> abstractC21194lM27978r = abstractC21194l instanceof InterfaceC25105h ? abstractC21205w.m27978r(abstractC21194l, interfaceC21185c) : abstractC21194l;
        return abstractC21194lM27978r == abstractC21194l ? this : new C25390p(this.f87147a, abstractC21194lM27978r);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: c */
    public final Class<Object> mo27944c() {
        return Object.class;
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        this.f87148b.mo27948g(obj, abstractC16302f, abstractC21205w, this.f87147a);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        this.f87148b.mo27948g(obj, abstractC16302f, abstractC21205w, abstractC23742d);
    }
}
