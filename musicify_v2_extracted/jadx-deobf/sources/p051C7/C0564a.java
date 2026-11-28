package p051C7;

import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p195J3.C2501h;

/* JADX INFO: renamed from: C7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0564a {

    /* JADX INFO: renamed from: a */
    public final String f1911a;

    /* JADX INFO: renamed from: b */
    public final String f1912b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f1913c;

    /* JADX INFO: renamed from: d */
    public final boolean f1914d;

    public C0564a(String key, String str, ArrayList arrayList, boolean z10) {
        C19981l.m26525g(key, "key");
        this.f1911a = key;
        this.f1912b = str;
        this.f1913c = arrayList;
        this.f1914d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0564a)) {
            return false;
        }
        C0564a c0564a = (C0564a) obj;
        return C19981l.m26521c(this.f1911a, c0564a.f1911a) && C19981l.m26521c(this.f1912b, c0564a.f1912b) && this.f1913c.equals(c0564a.f1913c) && this.f1914d == c0564a.f1914d;
    }

    public final int hashCode() {
        int iHashCode = this.f1911a.hashCode() * 31;
        String str = this.f1912b;
        return Boolean.hashCode(this.f1914d) + ((this.f1913c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionRelatedContent(key=");
        sb2.append(this.f1911a);
        sb2.append(", title=");
        sb2.append(this.f1912b);
        sb2.append(", entities=");
        sb2.append(this.f1913c);
        sb2.append(", hasSeeAll=");
        return C2501h.m3991b(sb2, this.f1914d, ")");
    }
}
