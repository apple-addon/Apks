package p456wa;

import F9.j;
import G8.m;
import I.W;
import J3.C;

/* JADX INFO: renamed from: wa.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6666a implements B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82033a = "all-time";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f82034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82036d;

    public C6666a(String str, String str2, int i10) {
        this.f82034b = str;
        this.f82035c = str2;
        this.f82036d = i10;
    }

    @Override // p456wa.B0
    public final String a() {
        return this.f82035c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6666a)) {
            return false;
        }
        C6666a c6666a = (C6666a) obj;
        return this.f82033a.equals(c6666a.f82033a) && this.f82034b.equals(c6666a.f82034b) && this.f82035c.equals(c6666a.f82035c) && this.f82036d == c6666a.f82036d;
    }

    @Override // p456wa.B0
    public final String getDisplayName() {
        return this.f82034b;
    }

    @Override // p456wa.B0
    public final String getId() {
        return this.f82033a;
    }

    @Override // p456wa.B0
    public final int getYear() {
        return -1;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f82036d) + C.a(C.a(j.b(W.a(-1, this.f82033a.hashCode() * 31, 31), 31, false), 31, this.f82034b), 31, this.f82035c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AllTimeTab(id=");
        sb2.append(this.f82033a);
        sb2.append(", year=-1, isLatestYear=false, displayName=");
        sb2.append(this.f82034b);
        sb2.append(", contextDescription=");
        sb2.append(this.f82035c);
        sb2.append(", firstYearOfListening=");
        return m.b(this.f82036d, ")", sb2);
    }
}
