package jk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f61402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f61403f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f61405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f61406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f61407d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f61408a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String[] f61409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String[] f61410c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f61411d;

        public final k a() {
            return new k(this.f61408a, this.f61411d, this.f61409b, this.f61410c);
        }

        public final void b(String... cipherSuites) {
            kotlin.jvm.internal.l.g(cipherSuites, "cipherSuites");
            if (!this.f61408a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f61409b = (String[]) cipherSuites.clone();
        }

        public final void c(i... cipherSuites) {
            kotlin.jvm.internal.l.g(cipherSuites, "cipherSuites");
            if (!this.f61408a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(cipherSuites.length);
            for (i iVar : cipherSuites) {
                arrayList.add(iVar.f61401a);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            b((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public final void d(String... tlsVersions) {
            kotlin.jvm.internal.l.g(tlsVersions, "tlsVersions");
            if (!this.f61408a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f61410c = (String[]) tlsVersions.clone();
        }

        public final void e(H... hArr) {
            if (!this.f61408a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(hArr.length);
            for (H h3 : hArr) {
                arrayList.add(h3.a());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            d((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    static {
        i iVar = i.f61398r;
        i iVar2 = i.f61399s;
        i iVar3 = i.f61400t;
        i iVar4 = i.l;
        i iVar5 = i.f61394n;
        i iVar6 = i.f61393m;
        i iVar7 = i.f61395o;
        i iVar8 = i.f61397q;
        i iVar9 = i.f61396p;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9};
        i[] iVarArr2 = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, i.f61391j, i.f61392k, i.f61389h, i.f61390i, i.f61387f, i.f61388g, i.f61386e};
        a aVar = new a();
        aVar.c((i[]) Arrays.copyOf(iVarArr, 9));
        H h3 = H.TLS_1_3;
        H h10 = H.TLS_1_2;
        aVar.e(h3, h10);
        if (!aVar.f61408a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        aVar.f61411d = true;
        aVar.a();
        a aVar2 = new a();
        aVar2.c((i[]) Arrays.copyOf(iVarArr2, 16));
        aVar2.e(h3, h10);
        if (!aVar2.f61408a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        aVar2.f61411d = true;
        f61402e = aVar2.a();
        a aVar3 = new a();
        aVar3.c((i[]) Arrays.copyOf(iVarArr2, 16));
        aVar3.e(h3, h10, H.TLS_1_1, H.TLS_1_0);
        if (!aVar3.f61408a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        aVar3.f61411d = true;
        aVar3.a();
        f61403f = new k(false, false, null, null);
    }

    public k(boolean z10, boolean z11, String[] strArr, String[] strArr2) {
        this.f61404a = z10;
        this.f61405b = z11;
        this.f61406c = strArr;
        this.f61407d = strArr2;
    }

    public final List<i> a() {
        String[] strArr = this.f61406c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(i.f61383b.b(str));
        }
        return p042bi.v.M0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.f61404a) {
            return false;
        }
        String[] strArr = this.f61407d;
        if (strArr != null && !kk.b.j(strArr, sSLSocket.getEnabledProtocols(), p086di.b.f56889a)) {
            return false;
        }
        String[] strArr2 = this.f61406c;
        return strArr2 == null || kk.b.j(strArr2, sSLSocket.getEnabledCipherSuites(), i.f61384c);
    }

    public final List<H> c() {
        String[] strArr = this.f61407d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            H.Companion.getClass();
            arrayList.add(H.a.a(str));
        }
        return p042bi.v.M0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        k kVar = (k) obj;
        boolean z10 = kVar.f61404a;
        boolean z11 = this.f61404a;
        if (z11 != z10) {
            return false;
        }
        if (z11) {
            return Arrays.equals(this.f61406c, kVar.f61406c) && Arrays.equals(this.f61407d, kVar.f61407d) && this.f61405b == kVar.f61405b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.f61404a) {
            return 17;
        }
        String[] strArr = this.f61406c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f61407d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f61405b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f61404a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb2 = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb2.append(Objects.toString(a(), "[all enabled]"));
        sb2.append(", tlsVersions=");
        sb2.append(Objects.toString(c(), "[all enabled]"));
        sb2.append(", supportsTlsExtensions=");
        return I8.a.a(sb2, this.f61405b, ')');
    }
}
