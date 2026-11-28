package sk;

import android.annotation.SuppressLint;
import android.net.http.X509TrustManagerExtensions;
import android.security.NetworkSecurityPolicy;
import bi.C10075n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.C19981l;
import p721jk.EnumC19605z;
import p919vk.AbstractC23862c;
import p919vk.C23860a;
import tk.C23370a;
import tk.C23371b;
import tk.C23375f;
import tk.C23376g;
import tk.C23377h;
import tk.C23378i;
import tk.InterfaceC23379j;

/* JADX INFO: renamed from: sk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23235a extends C23242h {

    /* JADX INFO: renamed from: d */
    public static final boolean f77537d = C23242h.a.m29547c();

    /* JADX INFO: renamed from: c */
    public final ArrayList f77538c;

    public C23235a() {
        List listM14356P = C10075n.m14356P(new InterfaceC23379j[]{C23242h.a.m29547c() ? new C23370a() : null, new C23378i(C23375f.f78067f), new C23378i(C23377h.f78074a), new C23378i(C23376g.f78073a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM14356P) {
            if (((InterfaceC23379j) obj).mo29672a()) {
                arrayList.add(obj);
            }
        }
        this.f77538c = arrayList;
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: b */
    public final AbstractC23862c mo29534b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        C23371b c23371b = x509TrustManagerExtensions != null ? new C23371b(x509TrustManager, x509TrustManagerExtensions) : null;
        return c23371b != null ? c23371b : new C23860a(m29544c(x509TrustManager));
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: d */
    public final void mo29535d(SSLSocket sSLSocket, String str, List<? extends EnumC19605z> protocols) {
        Object next;
        C19981l.m26525g(protocols, "protocols");
        Iterator it = this.f77538c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((InterfaceC23379j) next).mo29673b(sSLSocket));
        InterfaceC23379j interfaceC23379j = (InterfaceC23379j) next;
        if (interfaceC23379j != null) {
            interfaceC23379j.mo29675d(sSLSocket, str, protocols);
        }
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: e */
    public final String mo29536e(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.f77538c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((InterfaceC23379j) next).mo29673b(sSLSocket));
        InterfaceC23379j interfaceC23379j = (InterfaceC23379j) next;
        if (interfaceC23379j != null) {
            return interfaceC23379j.mo29674c(sSLSocket);
        }
        return null;
    }

    @Override // sk.C23242h
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: f */
    public final boolean mo29537f(String hostname) {
        C19981l.m26525g(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }
}
