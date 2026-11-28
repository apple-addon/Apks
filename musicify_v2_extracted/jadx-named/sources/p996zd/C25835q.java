package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import md.C20652a;
import p000A.C0004e;
import p798od.AbstractC21205w;
import p915vd.AbstractC23742d;

/* JADX INFO: renamed from: zd.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25835q extends AbstractC25812T<InetSocketAddress> {
    /* JADX INFO: renamed from: o */
    public static void m32230o(InetSocketAddress inetSocketAddress, AbstractC16302f abstractC16302f) throws IOException {
        String strSubstring;
        InetAddress address = inetSocketAddress.getAddress();
        String hostName = address == null ? inetSocketAddress.getHostName() : address.toString().trim();
        int iIndexOf = hostName.indexOf(47);
        if (iIndexOf >= 0) {
            if (iIndexOf == 0) {
                if (address instanceof Inet6Address) {
                    strSubstring = "[" + hostName.substring(1) + "]";
                } else {
                    strSubstring = hostName.substring(1);
                }
                hostName = strSubstring;
            } else {
                hostName = hostName.substring(0, iIndexOf);
            }
        }
        StringBuilder sbM32e = C0004e.m32e(hostName, ":");
        sbM32e.append(inetSocketAddress.getPort());
        abstractC16302f.mo637o0(sbM32e.toString());
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        m32230o((InetSocketAddress) obj, abstractC16302f);
    }

    @Override // p996zd.AbstractC25812T, p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        InetSocketAddress inetSocketAddress = (InetSocketAddress) obj;
        C20652a c20652aM30094d = abstractC23742d.m30094d(inetSocketAddress, EnumC16307k.VALUE_STRING);
        c20652aM30094d.f67116b = InetSocketAddress.class;
        C20652a c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, c20652aM30094d);
        m32230o(inetSocketAddress, abstractC16302f);
        abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
    }
}
