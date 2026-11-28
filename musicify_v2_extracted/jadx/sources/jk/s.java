package jk;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f61443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f61444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Certificate> f61445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f61446d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: jk.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0733a extends kotlin.jvm.internal.n implements p308oi.a<List<? extends Certificate>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ List<Certificate> f61447a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0733a(List<? extends Certificate> list) {
                super(0);
                this.f61447a = list;
            }

            @Override // p308oi.a
            public final List<? extends Certificate> invoke() {
                return this.f61447a;
            }
        }

        public static s a(SSLSession sSLSession) throws IOException {
            List listL;
            List listL2 = p042bi.x.f36258a;
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null");
            }
            if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == ".concat(cipherSuite));
            }
            i iVarB = i.f61383b.b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            }
            if ("NONE".equals(protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            H.Companion.getClass();
            H hA = H.a.a(protocol);
            try {
                Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                listL = peerCertificates != null ? kk.b.l(Arrays.copyOf(peerCertificates, peerCertificates.length)) : listL2;
            } catch (SSLPeerUnverifiedException unused) {
            }
            Certificate[] localCertificates = sSLSession.getLocalCertificates();
            if (localCertificates != null) {
                listL2 = kk.b.l(Arrays.copyOf(localCertificates, localCertificates.length));
            }
            return new s(hA, iVarB, listL2, new C0733a(listL));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<List<? extends Certificate>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.n f61448a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(p308oi.a<? extends List<? extends Certificate>> aVar) {
            super(0);
            this.f61448a = (kotlin.jvm.internal.n) aVar;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.n, oi.a] */
        @Override // p308oi.a
        public final List<? extends Certificate> invoke() {
            try {
                return (List) this.f61448a.invoke();
            } catch (SSLPeerUnverifiedException unused) {
                return p042bi.x.f36258a;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s(H tlsVersion, i iVar, List<? extends Certificate> list, p308oi.a<? extends List<? extends Certificate>> aVar) {
        kotlin.jvm.internal.l.g(tlsVersion, "tlsVersion");
        this.f61443a = tlsVersion;
        this.f61444b = iVar;
        this.f61445c = list;
        this.f61446d = p020ai.l.b(new b(aVar));
    }

    public final List<Certificate> a() {
        return (List) this.f61446d.getValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return sVar.f61443a == this.f61443a && kotlin.jvm.internal.l.c(sVar.f61444b, this.f61444b) && kotlin.jvm.internal.l.c(sVar.a(), a()) && kotlin.jvm.internal.l.c(sVar.f61445c, this.f61445c);
    }

    public final int hashCode() {
        return this.f61445c.hashCode() + ((a().hashCode() + ((this.f61444b.hashCode() + ((this.f61443a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> listA = a();
        ArrayList arrayList = new ArrayList(p042bi.p.A(listA, 10));
        for (Certificate certificate : listA) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                kotlin.jvm.internal.l.f(type2, "type");
            }
            arrayList.add(type2);
        }
        String string = arrayList.toString();
        StringBuilder sb2 = new StringBuilder("Handshake{tlsVersion=");
        sb2.append(this.f61443a);
        sb2.append(" cipherSuite=");
        sb2.append(this.f61444b);
        sb2.append(" peerCertificates=");
        sb2.append(string);
        sb2.append(" localCertificates=");
        List<Certificate> list = this.f61445c;
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(list, 10));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                kotlin.jvm.internal.l.f(type, "type");
            }
            arrayList2.add(type);
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}
