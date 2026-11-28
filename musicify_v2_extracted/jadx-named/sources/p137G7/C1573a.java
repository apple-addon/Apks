package p137G7;

import java.util.HashMap;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: G7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1573a {

    /* JADX INFO: renamed from: a */
    public final String f5105a;

    /* JADX INFO: renamed from: b */
    public final boolean f5106b;

    /* JADX INFO: renamed from: c */
    public final String f5107c;

    /* JADX INFO: renamed from: d */
    public final String f5108d;

    /* JADX INFO: renamed from: G7.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f5109a;

        /* JADX INFO: renamed from: b */
        public final String f5110b;

        public a(String url, String str) {
            C19981l.m26525g(url, "url");
            this.f5109a = url;
            this.f5110b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f5109a, aVar.f5109a) && C19981l.m26521c(this.f5110b, aVar.f5110b);
        }

        public final int hashCode() {
            return this.f5110b.hashCode() + (this.f5109a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("OpenUrlJsonResponse(url=");
            sb2.append(this.f5109a);
            sb2.append(", jsonBody=");
            return C2446B.m3847a(sb2, this.f5110b, ")");
        }
    }

    /* JADX INFO: renamed from: G7.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public String f5111a;

        /* JADX INFO: renamed from: b */
        public HashMap<String, String> f5112b;

        public b() {
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1573a(String url, boolean z10) {
        this(12, url, z10);
        C19981l.m26525g(url, "url");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OpenUrlData(callback=");
        sb2.append(this.f5105a);
        sb2.append(", body=null, isExternal=");
        sb2.append(this.f5106b);
        sb2.append(", url=");
        sb2.append(this.f5107c);
        sb2.append(", urlTag=");
        return C2446B.m3847a(sb2, this.f5108d, ")");
    }

    public /* synthetic */ C1573a(int i10, String str, boolean z10) {
        this(str, null, null, (i10 & 2) != 0 ? false : z10);
    }

    public C1573a(String url, String str, String str2, boolean z10) {
        C19981l.m26525g(url, "url");
        this.f5107c = url;
        this.f5106b = z10;
        this.f5108d = str;
        this.f5105a = str2;
    }
}
