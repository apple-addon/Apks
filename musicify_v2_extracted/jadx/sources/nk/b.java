package nk;

import java.io.IOException;
import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<jk.k> f66153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f66154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f66155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f66156d;

    public b(List<jk.k> connectionSpecs) {
        kotlin.jvm.internal.l.g(connectionSpecs, "connectionSpecs");
        this.f66153a = connectionSpecs;
    }

    public final jk.k a(SSLSocket sSLSocket) throws IOException {
        jk.k kVar;
        int i10;
        boolean z10;
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        int i11 = this.f66154b;
        List<jk.k> list = this.f66153a;
        int size = list.size();
        while (true) {
            if (i11 >= size) {
                kVar = null;
                break;
            }
            kVar = list.get(i11);
            if (kVar.b(sSLSocket)) {
                this.f66154b = i11 + 1;
                break;
            }
            i11++;
        }
        if (kVar == null) {
            StringBuilder sb2 = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb2.append(this.f66156d);
            sb2.append(", modes=");
            sb2.append(list);
            sb2.append(", supported protocols=");
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            kotlin.jvm.internal.l.d(enabledProtocols);
            String string = Arrays.toString(enabledProtocols);
            kotlin.jvm.internal.l.f(string, "toString(this)");
            sb2.append(string);
            throw new UnknownServiceException(sb2.toString());
        }
        int i12 = this.f66154b;
        int size2 = list.size();
        while (true) {
            i10 = 0;
            if (i12 >= size2) {
                z10 = false;
                break;
            }
            if (list.get(i12).b(sSLSocket)) {
                z10 = true;
                break;
            }
            i12++;
        }
        this.f66155c = z10;
        boolean z11 = this.f66156d;
        String[] strArr = kVar.f61406c;
        if (strArr != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            kotlin.jvm.internal.l.f(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = kk.b.p(enabledCipherSuites, strArr, jk.i.f61384c);
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        String[] strArr2 = kVar.f61407d;
        if (strArr2 != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            kotlin.jvm.internal.l.f(enabledProtocols2, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = kk.b.p(enabledProtocols2, strArr2, p086di.b.f56889a);
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        kotlin.jvm.internal.l.f(supportedCipherSuites, "supportedCipherSuites");
        jk.i.a aVar = jk.i.f61384c;
        byte[] bArr = kk.b.f62957a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            if (aVar.compare(supportedCipherSuites[i10], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i10++;
        }
        if (z11 && i10 != -1) {
            kotlin.jvm.internal.l.f(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i10];
            kotlin.jvm.internal.l.f(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] objArrCopyOf = Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length + 1);
            kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(this, newSize)");
            cipherSuitesIntersection = (String[]) objArrCopyOf;
            cipherSuitesIntersection[cipherSuitesIntersection.length - 1] = str;
        }
        jk.k.a aVar2 = new jk.k.a();
        aVar2.f61408a = kVar.f61404a;
        aVar2.f61409b = strArr;
        aVar2.f61410c = strArr2;
        aVar2.f61411d = kVar.f61405b;
        kotlin.jvm.internal.l.f(cipherSuitesIntersection, "cipherSuitesIntersection");
        aVar2.b((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        kotlin.jvm.internal.l.f(tlsVersionsIntersection, "tlsVersionsIntersection");
        aVar2.d((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length));
        jk.k kVarA = aVar2.a();
        if (kVarA.c() != null) {
            sSLSocket.setEnabledProtocols(kVarA.f61407d);
        }
        if (kVarA.a() != null) {
            sSLSocket.setEnabledCipherSuites(kVarA.f61406c);
        }
        return kVar;
    }
}
