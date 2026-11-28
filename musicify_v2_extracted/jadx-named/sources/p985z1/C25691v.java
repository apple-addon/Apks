package p985z1;

import p152H1.C1868d;
import p170I.C2084W;
import p195J3.C2533x;

/* JADX INFO: renamed from: z1.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25691v {

    /* JADX INFO: renamed from: a */
    public final C1868d f88335a;

    /* JADX INFO: renamed from: b */
    public final int f88336b;

    /* JADX INFO: renamed from: c */
    public final int f88337c;

    public C25691v(C1868d c1868d, int i10, int i11) {
        this.f88335a = c1868d;
        this.f88336b = i10;
        this.f88337c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25691v)) {
            return false;
        }
        C25691v c25691v = (C25691v) obj;
        return this.f88335a.equals(c25691v.f88335a) && this.f88336b == c25691v.f88336b && this.f88337c == c25691v.f88337c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f88337c) + C2084W.m3470a(this.f88336b, this.f88335a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb2.append(this.f88335a);
        sb2.append(", startIndex=");
        sb2.append(this.f88336b);
        sb2.append(", endIndex=");
        return C2533x.m4043d(sb2, this.f88337c, ')');
    }
}
