package p919vk;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: vk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23860a extends AbstractC23862c {

    /* JADX INFO: renamed from: a */
    public final C23861b f79697a;

    public C23860a(C23861b trustRootIndex) {
        C19981l.m26525g(trustRootIndex, "trustRootIndex");
        this.f79697a = trustRootIndex;
    }

    @Override // p919vk.AbstractC23862c
    /* JADX INFO: renamed from: a */
    public final List mo29676a(String hostname, List chain) throws SSLPeerUnverifiedException {
        C19981l.m26525g(chain, "chain");
        C19981l.m26525g(hostname, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(chain);
        ArrayList arrayList = new ArrayList();
        Object objRemoveFirst = arrayDeque.removeFirst();
        C19981l.m26524f(objRemoveFirst, "queue.removeFirst()");
        arrayList.add(objRemoveFirst);
        int i10 = 0;
        boolean z10 = false;
        while (i10 < 9) {
            Object obj = arrayList.get(arrayList.size() - 1);
            C19981l.m26523e(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            C23861b c23861b = this.f79697a;
            c23861b.getClass();
            Set set = (Set) c23861b.f79698a.get(x509Certificate.getIssuerX500Principal());
            X509Certificate x509Certificate2 = null;
            Object obj2 = null;
            if (set != null) {
                for (Object obj3 : set) {
                    try {
                        x509Certificate.verify(((X509Certificate) obj3).getPublicKey());
                        obj2 = obj3;
                        break;
                    } catch (Exception unused) {
                    }
                }
                x509Certificate2 = (X509Certificate) obj2;
            }
            if (x509Certificate2 != null) {
                if (arrayList.size() > 1 || !x509Certificate.equals(x509Certificate2)) {
                    arrayList.add(x509Certificate2);
                }
                if (C19981l.m26521c(x509Certificate2.getIssuerDN(), x509Certificate2.getSubjectDN())) {
                    try {
                        x509Certificate2.verify(x509Certificate2.getPublicKey());
                        return arrayList;
                    } catch (GeneralSecurityException unused2) {
                    }
                }
                z10 = true;
                i10++;
                z10 = z10;
            } else {
                Iterator it = arrayDeque.iterator();
                C19981l.m26524f(it, "queue.iterator()");
                while (true) {
                    if (!it.hasNext()) {
                        if (!z10) {
                            throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
                        }
                        return arrayList;
                    }
                    Object next = it.next();
                    C19981l.m26523e(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate3 = (X509Certificate) next;
                    if (C19981l.m26521c(x509Certificate.getIssuerDN(), x509Certificate3.getSubjectDN())) {
                        try {
                            x509Certificate.verify(x509Certificate3.getPublicKey());
                            it.remove();
                            arrayList.add(x509Certificate3);
                            break;
                        } catch (GeneralSecurityException unused3) {
                            continue;
                        }
                    }
                }
                i10++;
                z10 = z10;
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C23860a) && C19981l.m26521c(((C23860a) obj).f79697a, this.f79697a);
    }

    public final int hashCode() {
        return this.f79697a.hashCode();
    }
}
