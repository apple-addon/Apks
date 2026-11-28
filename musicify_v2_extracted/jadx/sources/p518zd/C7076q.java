package p518zd;

import A.e;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import p264md.a;
import p303od.w;
import p440vd.d;

/* JADX INFO: renamed from: zd.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7076q extends T<InetSocketAddress> {
    public static void o(InetSocketAddress inetSocketAddress, f fVar) throws IOException {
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
        StringBuilder sbE = e.e(hostName, ":");
        sbE.append(inetSocketAddress.getPort());
        fVar.o0(sbE.toString());
    }

    @Override // p303od.l
    public final /* bridge */ /* synthetic */ void f(Object obj, f fVar, w wVar) throws IOException {
        o((InetSocketAddress) obj, fVar);
    }

    @Override // p518zd.T, p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        InetSocketAddress inetSocketAddress = (InetSocketAddress) obj;
        a aVarD = dVar.d(inetSocketAddress, k.VALUE_STRING);
        aVarD.f65460b = InetSocketAddress.class;
        a aVarE = dVar.e(fVar, aVarD);
        o(inetSocketAddress, fVar);
        dVar.f(fVar, aVarE);
    }
}
