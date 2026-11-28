package p721jk;

import ai.C8535l;
import ai.C8543t;
import bi.C10077p;
import bi.C10085x;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p739kk.C19958b;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: jk.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19598s {

    /* JADX INFO: renamed from: a */
    public final EnumC19579H f63038a;

    /* JADX INFO: renamed from: b */
    public final C19588i f63039b;

    /* JADX INFO: renamed from: c */
    public final List<Certificate> f63040c;

    /* JADX INFO: renamed from: d */
    public final C8543t f63041d;

    /* JADX INFO: renamed from: jk.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: jk.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26235a extends AbstractC19983n implements InterfaceC21222a<List<? extends Certificate>> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ List<Certificate> f63042a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26235a(List<? extends Certificate> list) {
                super(0);
                this.f63042a = list;
            }

            @Override // p803oi.InterfaceC21222a
            public final List<? extends Certificate> invoke() {
                return this.f63042a;
            }
        }

        /* JADX INFO: renamed from: a */
        public static C19598s m26021a(SSLSession sSLSession) throws IOException {
            List listM26470l;
            List listM26470l2 = C10085x.f36819a;
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null");
            }
            if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == ".concat(cipherSuite));
            }
            C19588i c19588iM26001b = C19588i.f62976b.m26001b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            }
            if ("NONE".equals(protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            EnumC19579H.Companion.getClass();
            EnumC19579H enumC19579HM25983a = EnumC19579H.a.m25983a(protocol);
            try {
                Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                listM26470l = peerCertificates != null ? C19958b.m26470l(Arrays.copyOf(peerCertificates, peerCertificates.length)) : listM26470l2;
            } catch (SSLPeerUnverifiedException unused) {
            }
            Certificate[] localCertificates = sSLSession.getLocalCertificates();
            if (localCertificates != null) {
                listM26470l2 = C19958b.m26470l(Arrays.copyOf(localCertificates, localCertificates.length));
            }
            return new C19598s(enumC19579HM25983a, c19588iM26001b, listM26470l2, new C26235a(listM26470l));
        }
    }

    /* JADX INFO: renamed from: jk.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<List<? extends Certificate>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC19983n f63043a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC21222a<? extends List<? extends Certificate>> interfaceC21222a) {
            super(0);
            this.f63043a = (AbstractC19983n) interfaceC21222a;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.n, oi.a] */
        @Override // p803oi.InterfaceC21222a
        public final List<? extends Certificate> invoke() {
            try {
                return (List) this.f63043a.invoke();
            } catch (SSLPeerUnverifiedException unused) {
                return C10085x.f36819a;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19598s(EnumC19579H tlsVersion, C19588i c19588i, List<? extends Certificate> list, InterfaceC21222a<? extends List<? extends Certificate>> interfaceC21222a) {
        C19981l.m26525g(tlsVersion, "tlsVersion");
        this.f63038a = tlsVersion;
        this.f63039b = c19588i;
        this.f63040c = list;
        this.f63041d = C8535l.m11031b(new b(interfaceC21222a));
    }

    /* JADX INFO: renamed from: a */
    public final List<Certificate> m26020a() {
        return (List) this.f63041d.getValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C19598s)) {
            return false;
        }
        C19598s c19598s = (C19598s) obj;
        return c19598s.f63038a == this.f63038a && C19981l.m26521c(c19598s.f63039b, this.f63039b) && C19981l.m26521c(c19598s.m26020a(), m26020a()) && C19981l.m26521c(c19598s.f63040c, this.f63040c);
    }

    public final int hashCode() {
        return this.f63040c.hashCode() + ((m26020a().hashCode() + ((this.f63039b.hashCode() + ((this.f63038a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> listM26020a = m26020a();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listM26020a, 10));
        for (Certificate certificate : listM26020a) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                C19981l.m26524f(type2, "type");
            }
            arrayList.add(type2);
        }
        String string = arrayList.toString();
        StringBuilder sb2 = new StringBuilder("Handshake{tlsVersion=");
        sb2.append(this.f63038a);
        sb2.append(" cipherSuite=");
        sb2.append(this.f63039b);
        sb2.append(" peerCertificates=");
        sb2.append(string);
        sb2.append(" localCertificates=");
        List<Certificate> list = this.f63040c;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list, 10));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                C19981l.m26524f(type, "type");
            }
            arrayList2.add(type);
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}
