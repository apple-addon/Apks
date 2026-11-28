package sk;

import android.annotation.SuppressLint;
import android.net.http.X509TrustManagerExtensions;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import jk.z;
import kotlin.jvm.internal.l;
import p042bi.n;
import tk.i;
import tk.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f75800d = h.a.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f75801c;

    public a() {
        List listP = n.P(new j[]{h.a.c() ? new tk.a() : null, new i(tk.f.f76321f), new i(tk.h.f76328a), new i(tk.g.f76327a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listP) {
            if (((j) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.f75801c = arrayList;
    }

    @Override // sk.h
    public final vk.c b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        tk.b bVar = x509TrustManagerExtensions != null ? new tk.b(x509TrustManager, x509TrustManagerExtensions) : null;
        return bVar != null ? bVar : new vk.a(c(x509TrustManager));
    }

    @Override // sk.h
    public final void d(SSLSocket sSLSocket, String str, List<? extends z> protocols) {
        Object next;
        l.g(protocols, "protocols");
        Iterator it = this.f75801c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((j) next).b(sSLSocket));
        j jVar = (j) next;
        if (jVar != null) {
            jVar.d(sSLSocket, str, protocols);
        }
    }

    @Override // sk.h
    public final String e(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.f75801c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((j) next).b(sSLSocket));
        j jVar = (j) next;
        if (jVar != null) {
            return jVar.c(sSLSocket);
        }
        return null;
    }

    @Override // sk.h
    @SuppressLint({"NewApi"})
    public final boolean f(String hostname) {
        l.g(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }
}
