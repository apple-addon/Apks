package p387S9;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: S9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5762e {

    /* JADX INFO: renamed from: a */
    public final String f19447a;

    /* JADX INFO: renamed from: b */
    public final String f19448b;

    /* JADX INFO: renamed from: c */
    public final Long f19449c;

    public C5762e() {
        this(null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5762e)) {
            return false;
        }
        C5762e c5762e = (C5762e) obj;
        return C19981l.m26521c(this.f19447a, c5762e.f19447a) && C19981l.m26521c(this.f19448b, c5762e.f19448b) && C19981l.m26521c(this.f19449c, c5762e.f19449c);
    }

    public final int hashCode() {
        String str = this.f19447a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f19448b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f19449c;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "SDKAppAuthorizationsData(id=" + this.f19447a + ", name=" + this.f19448b + ", created=" + this.f19449c + ")";
    }

    public C5762e(String str, String str2, Long l) {
        this.f19447a = str;
        this.f19448b = str2;
        this.f19449c = l;
    }
}
