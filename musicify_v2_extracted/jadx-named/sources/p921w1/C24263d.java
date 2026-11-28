package p921w1;

import p195J3.C2533x;

/* JADX INFO: renamed from: w1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24263d {

    /* JADX INFO: renamed from: a */
    public final int f81957a;

    /* JADX INFO: renamed from: b */
    public final int f81958b;

    public C24263d(int i10, int i11) {
        this.f81957a = i10;
        this.f81958b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24263d)) {
            return false;
        }
        C24263d c24263d = (C24263d) obj;
        return this.f81957a == c24263d.f81957a && this.f81958b == c24263d.f81958b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f81958b) + (Integer.hashCode(this.f81957a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionInfo(rowCount=");
        sb2.append(this.f81957a);
        sb2.append(", columnCount=");
        return C2533x.m4043d(sb2, this.f81958b, ')');
    }
}
