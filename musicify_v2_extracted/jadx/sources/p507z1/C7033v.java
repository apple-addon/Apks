package p507z1;

import H1.d;
import I.W;
import J3.C1366x;

/* JADX INFO: renamed from: z1.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7033v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f86417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86419c;

    public C7033v(d dVar, int i10, int i11) {
        this.f86417a = dVar;
        this.f86418b = i10;
        this.f86419c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7033v)) {
            return false;
        }
        C7033v c7033v = (C7033v) obj;
        return this.f86417a.equals(c7033v.f86417a) && this.f86418b == c7033v.f86418b && this.f86419c == c7033v.f86419c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f86419c) + W.a(this.f86418b, this.f86417a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb2.append(this.f86417a);
        sb2.append(", startIndex=");
        sb2.append(this.f86418b);
        sb2.append(", endIndex=");
        return C1366x.d(sb2, this.f86419c, ')');
    }
}
