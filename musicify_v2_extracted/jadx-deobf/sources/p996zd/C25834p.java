package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.net.InetAddress;
import md.C20652a;
import p674hd.InterfaceC18939i;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.InterfaceC21185c;
import p915vd.AbstractC23742d;
import p954xd.InterfaceC25105h;

/* JADX INFO: renamed from: zd.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25834p extends AbstractC25812T<InetAddress> implements InterfaceC25105h {

    /* JADX INFO: renamed from: c */
    public final boolean f89366c;

    public C25834p(boolean z10) {
        super(InetAddress.class);
        this.f89366c = z10;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        boolean z10;
        InterfaceC18939i.d dVarM32210k = AbstractC25813U.m32210k(abstractC21205w, interfaceC21185c, this.f89335a);
        if (dVarM32210k != null) {
            InterfaceC18939i.c cVar = dVarM32210k.f60764b;
            if (cVar.m25139a() || cVar == InterfaceC18939i.c.ARRAY) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return z10 != this.f89366c ? new C25834p(z10) : this;
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        m32229o((InetAddress) obj, abstractC16302f);
    }

    @Override // p996zd.AbstractC25812T, p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        InetAddress inetAddress = (InetAddress) obj;
        C20652a c20652aM30094d = abstractC23742d.m30094d(inetAddress, EnumC16307k.VALUE_STRING);
        c20652aM30094d.f67116b = InetAddress.class;
        C20652a c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, c20652aM30094d);
        m32229o(inetAddress, abstractC16302f);
        abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
    }

    /* JADX INFO: renamed from: o */
    public final void m32229o(InetAddress inetAddress, AbstractC16302f abstractC16302f) throws IOException {
        String strTrim;
        if (this.f89366c) {
            strTrim = inetAddress.getHostAddress();
        } else {
            strTrim = inetAddress.toString().trim();
            int iIndexOf = strTrim.indexOf(47);
            if (iIndexOf >= 0) {
                strTrim = iIndexOf == 0 ? strTrim.substring(1) : strTrim.substring(0, iIndexOf);
            }
        }
        abstractC16302f.mo637o0(strTrim);
    }
}
