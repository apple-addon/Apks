package G9;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5151b;

    public c() {
        this(null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.l.c(this.f5150a, cVar.f5150a) && kotlin.jvm.internal.l.c(this.f5151b, cVar.f5151b);
    }

    public final int hashCode() {
        String str = this.f5150a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f5151b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnthemIdea(displayText=");
        sb2.append(this.f5150a);
        sb2.append(", queryText=");
        return B.a(sb2, this.f5151b, ")");
    }

    public c(String str, String str2) {
        this.f5150a = str;
        this.f5151b = str2;
    }
}
