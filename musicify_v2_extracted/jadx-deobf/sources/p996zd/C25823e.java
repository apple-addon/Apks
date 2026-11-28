package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import p674hd.InterfaceC18939i;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p915vd.AbstractC23742d;
import p954xd.InterfaceC25105h;

/* JADX INFO: renamed from: zd.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25823e extends AbstractC25812T<Object> implements InterfaceC25105h {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c */
    public final boolean f89357c;

    /* JADX INFO: renamed from: zd.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25812T<Object> implements InterfaceC25105h {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: c */
        public final boolean f89358c;

        public a(boolean z10) {
            super(z10 ? Boolean.TYPE : Boolean.class);
            this.f89358c = z10;
        }

        @Override // p954xd.InterfaceC25105h
        /* JADX INFO: renamed from: a */
        public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
            InterfaceC18939i.d dVarM32210k = AbstractC25813U.m32210k(abstractC21205w, interfaceC21185c, Boolean.class);
            return (dVarM32210k == null || dVarM32210k.f60764b.m25139a()) ? this : new C25823e(this.f89358c);
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: f */
        public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            abstractC16302f.mo641u(!Boolean.FALSE.equals(obj) ? 1 : 0);
        }

        @Override // p996zd.AbstractC25812T, p798od.AbstractC21194l
        /* JADX INFO: renamed from: g */
        public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
            abstractC16302f.mo631k(Boolean.TRUE.equals(obj));
        }
    }

    public C25823e(boolean z10) {
        super(z10 ? Boolean.TYPE : Boolean.class);
        this.f89357c = z10;
    }

    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        InterfaceC18939i.d dVarM32210k = AbstractC25813U.m32210k(abstractC21205w, interfaceC21185c, Boolean.class);
        return (dVarM32210k == null || !dVarM32210k.f60764b.m25139a()) ? this : new a(this.f89357c);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        abstractC16302f.mo631k(Boolean.TRUE.equals(obj));
    }

    @Override // p996zd.AbstractC25812T, p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        abstractC16302f.mo631k(Boolean.TRUE.equals(obj));
    }
}
