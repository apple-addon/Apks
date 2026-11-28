package p783nk;

import java.io.IOException;
import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C19981l;
import p608di.C18160b;
import p721jk.C19588i;
import p721jk.C19590k;
import p739kk.C19958b;

/* JADX INFO: renamed from: nk.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20910b {

    /* JADX INFO: renamed from: a */
    public final List<C19590k> f67814a;

    /* JADX INFO: renamed from: b */
    public int f67815b;

    /* JADX INFO: renamed from: c */
    public boolean f67816c;

    /* JADX INFO: renamed from: d */
    public boolean f67817d;

    public C20910b(List<C19590k> connectionSpecs) {
        C19981l.m26525g(connectionSpecs, "connectionSpecs");
        this.f67814a = connectionSpecs;
    }

    /* JADX INFO: renamed from: a */
    public final C19590k m27466a(SSLSocket sSLSocket) throws IOException {
        C19590k c19590k;
        int i10;
        boolean z10;
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        int i11 = this.f67815b;
        List<C19590k> list = this.f67814a;
        int size = list.size();
        while (true) {
            if (i11 >= size) {
                c19590k = null;
                break;
            }
            c19590k = list.get(i11);
            if (c19590k.m26003b(sSLSocket)) {
                this.f67815b = i11 + 1;
                break;
            }
            i11++;
        }
        if (c19590k == null) {
            StringBuilder sb2 = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb2.append(this.f67817d);
            sb2.append(", modes=");
            sb2.append(list);
            sb2.append(", supported protocols=");
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            C19981l.m26522d(enabledProtocols);
            String string = Arrays.toString(enabledProtocols);
            C19981l.m26524f(string, "toString(this)");
            sb2.append(string);
            throw new UnknownServiceException(sb2.toString());
        }
        int i12 = this.f67815b;
        int size2 = list.size();
        while (true) {
            i10 = 0;
            if (i12 >= size2) {
                z10 = false;
                break;
            }
            if (list.get(i12).m26003b(sSLSocket)) {
                z10 = true;
                break;
            }
            i12++;
        }
        this.f67816c = z10;
        boolean z11 = this.f67817d;
        String[] strArr = c19590k.f63000c;
        if (strArr != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            C19981l.m26524f(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = C19958b.m26474p(enabledCipherSuites, strArr, C19588i.f62977c);
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        String[] strArr2 = c19590k.f63001d;
        if (strArr2 != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            C19981l.m26524f(enabledProtocols2, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = C19958b.m26474p(enabledProtocols2, strArr2, C18160b.f58398a);
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        C19981l.m26524f(supportedCipherSuites, "supportedCipherSuites");
        C19588i.a aVar = C19588i.f62977c;
        byte[] bArr = C19958b.f64575a;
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
            C19981l.m26524f(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i10];
            C19981l.m26524f(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] objArrCopyOf = Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length + 1);
            C19981l.m26524f(objArrCopyOf, "copyOf(this, newSize)");
            cipherSuitesIntersection = (String[]) objArrCopyOf;
            cipherSuitesIntersection[cipherSuitesIntersection.length - 1] = str;
        }
        C19590k.a aVar2 = new C19590k.a();
        aVar2.f63002a = c19590k.f62998a;
        aVar2.f63003b = strArr;
        aVar2.f63004c = strArr2;
        aVar2.f63005d = c19590k.f62999b;
        C19981l.m26524f(cipherSuitesIntersection, "cipherSuitesIntersection");
        aVar2.m26006b((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        C19981l.m26524f(tlsVersionsIntersection, "tlsVersionsIntersection");
        aVar2.m26008d((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length));
        C19590k c19590kM26005a = aVar2.m26005a();
        if (c19590kM26005a.m26004c() != null) {
            sSLSocket.setEnabledProtocols(c19590kM26005a.f63001d);
        }
        if (c19590kM26005a.m26002a() != null) {
            sSLSocket.setEnabledCipherSuites(c19590kM26005a.f63000c);
        }
        return c19590k;
    }
}
