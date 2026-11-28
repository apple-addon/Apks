package sk;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1731v;
import p721jk.EnumC19605z;

/* JADX INFO: renamed from: sk.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23240f extends C23242h {

    /* JADX INFO: renamed from: c */
    public static final boolean f77553c;

    static {
        String property = System.getProperty("java.specification.version");
        Integer numM2967q = property != null ? C1731v.m2967q(property) : null;
        boolean z10 = true;
        if (numM2967q == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
            } catch (NoSuchMethodException unused) {
                z10 = false;
            }
        } else if (numM2967q.intValue() < 9) {
            z10 = false;
        }
        f77553c = z10;
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: d */
    public final void mo29535d(SSLSocket sSLSocket, String str, List<EnumC19605z> protocols) {
        C19981l.m26525g(protocols, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : protocols) {
            if (((EnumC19605z) obj) != EnumC19605z.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((EnumC19605z) it.next()).toString());
        }
        sSLParameters.setApplicationProtocols((String[]) arrayList2.toArray(new String[0]));
        sSLSocket.setSSLParameters(sSLParameters);
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: e */
    public final String mo29536e(SSLSocket sSLSocket) {
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
