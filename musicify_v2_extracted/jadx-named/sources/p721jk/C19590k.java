package p721jk;

import bi.C10083v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C19981l;
import p179I8.C2316a;
import p608di.C18160b;
import p739kk.C19958b;

/* JADX INFO: renamed from: jk.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19590k {

    /* JADX INFO: renamed from: e */
    public static final C19590k f62996e;

    /* JADX INFO: renamed from: f */
    public static final C19590k f62997f;

    /* JADX INFO: renamed from: a */
    public final boolean f62998a;

    /* JADX INFO: renamed from: b */
    public final boolean f62999b;

    /* JADX INFO: renamed from: c */
    public final String[] f63000c;

    /* JADX INFO: renamed from: d */
    public final String[] f63001d;

    /* JADX INFO: renamed from: jk.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f63002a = true;

        /* JADX INFO: renamed from: b */
        public String[] f63003b;

        /* JADX INFO: renamed from: c */
        public String[] f63004c;

        /* JADX INFO: renamed from: d */
        public boolean f63005d;

        /* JADX INFO: renamed from: a */
        public final C19590k m26005a() {
            return new C19590k(this.f63002a, this.f63005d, this.f63003b, this.f63004c);
        }

        /* JADX INFO: renamed from: b */
        public final void m26006b(String... cipherSuites) {
            C19981l.m26525g(cipherSuites, "cipherSuites");
            if (!this.f63002a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f63003b = (String[]) cipherSuites.clone();
        }

        /* JADX INFO: renamed from: c */
        public final void m26007c(C19588i... cipherSuites) {
            C19981l.m26525g(cipherSuites, "cipherSuites");
            if (!this.f63002a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(cipherSuites.length);
            for (C19588i c19588i : cipherSuites) {
                arrayList.add(c19588i.f62995a);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            m26006b((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        /* JADX INFO: renamed from: d */
        public final void m26008d(String... tlsVersions) {
            C19981l.m26525g(tlsVersions, "tlsVersions");
            if (!this.f63002a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f63004c = (String[]) tlsVersions.clone();
        }

        /* JADX INFO: renamed from: e */
        public final void m26009e(EnumC19579H... enumC19579HArr) {
            if (!this.f63002a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(enumC19579HArr.length);
            for (EnumC19579H enumC19579H : enumC19579HArr) {
                arrayList.add(enumC19579H.m25982a());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            m26008d((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    static {
        C19588i c19588i = C19588i.f62992r;
        C19588i c19588i2 = C19588i.f62993s;
        C19588i c19588i3 = C19588i.f62994t;
        C19588i c19588i4 = C19588i.f62986l;
        C19588i c19588i5 = C19588i.f62988n;
        C19588i c19588i6 = C19588i.f62987m;
        C19588i c19588i7 = C19588i.f62989o;
        C19588i c19588i8 = C19588i.f62991q;
        C19588i c19588i9 = C19588i.f62990p;
        C19588i[] c19588iArr = {c19588i, c19588i2, c19588i3, c19588i4, c19588i5, c19588i6, c19588i7, c19588i8, c19588i9};
        C19588i[] c19588iArr2 = {c19588i, c19588i2, c19588i3, c19588i4, c19588i5, c19588i6, c19588i7, c19588i8, c19588i9, C19588i.f62984j, C19588i.f62985k, C19588i.f62982h, C19588i.f62983i, C19588i.f62980f, C19588i.f62981g, C19588i.f62979e};
        a aVar = new a();
        aVar.m26007c((C19588i[]) Arrays.copyOf(c19588iArr, 9));
        EnumC19579H enumC19579H = EnumC19579H.TLS_1_3;
        EnumC19579H enumC19579H2 = EnumC19579H.TLS_1_2;
        aVar.m26009e(enumC19579H, enumC19579H2);
        if (!aVar.f63002a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        aVar.f63005d = true;
        aVar.m26005a();
        a aVar2 = new a();
        aVar2.m26007c((C19588i[]) Arrays.copyOf(c19588iArr2, 16));
        aVar2.m26009e(enumC19579H, enumC19579H2);
        if (!aVar2.f63002a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        aVar2.f63005d = true;
        f62996e = aVar2.m26005a();
        a aVar3 = new a();
        aVar3.m26007c((C19588i[]) Arrays.copyOf(c19588iArr2, 16));
        aVar3.m26009e(enumC19579H, enumC19579H2, EnumC19579H.TLS_1_1, EnumC19579H.TLS_1_0);
        if (!aVar3.f63002a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        aVar3.f63005d = true;
        aVar3.m26005a();
        f62997f = new C19590k(false, false, null, null);
    }

    public C19590k(boolean z10, boolean z11, String[] strArr, String[] strArr2) {
        this.f62998a = z10;
        this.f62999b = z11;
        this.f63000c = strArr;
        this.f63001d = strArr2;
    }

    /* JADX INFO: renamed from: a */
    public final List<C19588i> m26002a() {
        String[] strArr = this.f63000c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C19588i.f62976b.m26001b(str));
        }
        return C10083v.m14426M0(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m26003b(SSLSocket sSLSocket) {
        if (!this.f62998a) {
            return false;
        }
        String[] strArr = this.f63001d;
        if (strArr != null && !C19958b.m26468j(strArr, sSLSocket.getEnabledProtocols(), C18160b.f58398a)) {
            return false;
        }
        String[] strArr2 = this.f63000c;
        return strArr2 == null || C19958b.m26468j(strArr2, sSLSocket.getEnabledCipherSuites(), C19588i.f62977c);
    }

    /* JADX INFO: renamed from: c */
    public final List<EnumC19579H> m26004c() {
        String[] strArr = this.f63001d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            EnumC19579H.Companion.getClass();
            arrayList.add(EnumC19579H.a.m25983a(str));
        }
        return C10083v.m14426M0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C19590k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C19590k c19590k = (C19590k) obj;
        boolean z10 = c19590k.f62998a;
        boolean z11 = this.f62998a;
        if (z11 != z10) {
            return false;
        }
        if (z11) {
            return Arrays.equals(this.f63000c, c19590k.f63000c) && Arrays.equals(this.f63001d, c19590k.f63001d) && this.f62999b == c19590k.f62999b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.f62998a) {
            return 17;
        }
        String[] strArr = this.f63000c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f63001d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f62999b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f62998a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb2 = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb2.append(Objects.toString(m26002a(), "[all enabled]"));
        sb2.append(", tlsVersions=");
        sb2.append(Objects.toString(m26004c(), "[all enabled]"));
        sb2.append(", supportsTlsExtensions=");
        return C2316a.m3648a(sb2, this.f62999b, ')');
    }
}
