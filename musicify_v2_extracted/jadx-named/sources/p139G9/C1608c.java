package p139G9;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: G9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1608c {

    /* JADX INFO: renamed from: a */
    public final String f5188a;

    /* JADX INFO: renamed from: b */
    public final String f5189b;

    public C1608c() {
        this(null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1608c)) {
            return false;
        }
        C1608c c1608c = (C1608c) obj;
        return C19981l.m26521c(this.f5188a, c1608c.f5188a) && C19981l.m26521c(this.f5189b, c1608c.f5189b);
    }

    public final int hashCode() {
        String str = this.f5188a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f5189b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnthemIdea(displayText=");
        sb2.append(this.f5188a);
        sb2.append(", queryText=");
        return C2446B.m3847a(sb2, this.f5189b, ")");
    }

    public C1608c(String str, String str2) {
        this.f5188a = str;
        this.f5189b = str2;
    }
}
