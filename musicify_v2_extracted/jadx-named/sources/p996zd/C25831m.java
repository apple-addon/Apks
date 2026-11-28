package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import p035Bd.C0360i;
import p195J3.C2446B;
import p674hd.InterfaceC18939i;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p954xd.InterfaceC25105h;

/* JADX INFO: renamed from: zd.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25831m extends AbstractC25812T<Enum<?>> implements InterfaceC25105h {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c */
    public final C0360i f89364c;

    /* JADX INFO: renamed from: d */
    public final Boolean f89365d;

    public C25831m(C0360i c0360i, Boolean bool) {
        super(c0360i.f1236a);
        this.f89364c = c0360i;
        this.f89365d = bool;
    }

    /* JADX INFO: renamed from: o */
    public static Boolean m32227o(Class<?> cls, InterfaceC18939i.d dVar, boolean z10, Boolean bool) {
        InterfaceC18939i.c cVar = dVar == null ? null : dVar.f60764b;
        if (cVar == null || cVar == InterfaceC18939i.c.ANY || cVar == InterfaceC18939i.c.SCALAR) {
            return bool;
        }
        if (cVar == InterfaceC18939i.c.STRING || cVar == InterfaceC18939i.c.NATURAL) {
            return Boolean.FALSE;
        }
        if (cVar.m25139a() || cVar == InterfaceC18939i.c.ARRAY) {
            return Boolean.TRUE;
        }
        String name = cls.getName();
        String str = z10 ? "class" : "property";
        StringBuilder sb2 = new StringBuilder("Unsupported serialization shape (");
        sb2.append(cVar);
        sb2.append(") for Enum ");
        sb2.append(name);
        sb2.append(", not supported as ");
        throw new IllegalArgumentException(C2446B.m3847a(sb2, str, " annotation"));
    }

    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        Boolean bool;
        Boolean boolM32227o;
        Class<T> cls = this.f89335a;
        InterfaceC18939i.d dVarM32210k = AbstractC25813U.m32210k(abstractC21205w, interfaceC21185c, cls);
        return (dVarM32210k == null || (boolM32227o = m32227o(cls, dVarM32210k, false, (bool = this.f89365d))) == bool) ? this : new C25831m(this.f89364c, boolM32227o);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        boolean zM27962j;
        Enum r10 = (Enum) obj;
        Boolean bool = this.f89365d;
        if (bool != null) {
            zM27962j = bool.booleanValue();
        } else {
            zM27962j = abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_ENUMS_USING_INDEX);
        }
        if (zM27962j) {
            abstractC16302f.mo641u(r10.ordinal());
            return;
        }
        if (abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_ENUMS_USING_TO_STRING)) {
            abstractC16302f.mo637o0(r10.toString());
        } else {
            abstractC16302f.mo643v0(this.f89364c.f1237b[r10.ordinal()]);
        }
    }
}
