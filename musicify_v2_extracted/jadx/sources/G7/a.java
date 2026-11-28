package G7;

import J3.B;
import java.util.HashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5070d;

    /* JADX INFO: renamed from: G7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0056a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f5072b;

        public C0056a(String url, String str) {
            l.g(url, "url");
            this.f5071a = url;
            this.f5072b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0056a)) {
                return false;
            }
            C0056a c0056a = (C0056a) obj;
            return l.c(this.f5071a, c0056a.f5071a) && l.c(this.f5072b, c0056a.f5072b);
        }

        public final int hashCode() {
            return this.f5072b.hashCode() + (this.f5071a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("OpenUrlJsonResponse(url=");
            sb2.append(this.f5071a);
            sb2.append(", jsonBody=");
            return B.a(sb2, this.f5072b, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HashMap<String, String> f5074b;

        public b() {
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(String url, boolean z10) {
        this(12, url, z10);
        l.g(url, "url");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OpenUrlData(callback=");
        sb2.append(this.f5067a);
        sb2.append(", body=null, isExternal=");
        sb2.append(this.f5068b);
        sb2.append(", url=");
        sb2.append(this.f5069c);
        sb2.append(", urlTag=");
        return B.a(sb2, this.f5070d, ")");
    }

    public /* synthetic */ a(int i10, String str, boolean z10) {
        this(str, null, null, (i10 & 2) != 0 ? false : z10);
    }

    public a(String url, String str, String str2, boolean z10) {
        l.g(url, "url");
        this.f5069c = url;
        this.f5068b = z10;
        this.f5070d = str;
        this.f5067a = str2;
    }
}
