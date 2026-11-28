package C7;

import J3.C1340h;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1918d;

    public a(String key, String str, ArrayList arrayList, boolean z10) {
        l.g(key, "key");
        this.f1915a = key;
        this.f1916b = str;
        this.f1917c = arrayList;
        this.f1918d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f1915a, aVar.f1915a) && l.c(this.f1916b, aVar.f1916b) && this.f1917c.equals(aVar.f1917c) && this.f1918d == aVar.f1918d;
    }

    public final int hashCode() {
        int iHashCode = this.f1915a.hashCode() * 31;
        String str = this.f1916b;
        return Boolean.hashCode(this.f1918d) + ((this.f1917c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionRelatedContent(key=");
        sb2.append(this.f1915a);
        sb2.append(", title=");
        sb2.append(this.f1916b);
        sb2.append(", entities=");
        sb2.append(this.f1917c);
        sb2.append(", hasSeeAll=");
        return C1340h.b(sb2, this.f1918d, ")");
    }
}
