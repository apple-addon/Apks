package p930wa;

import p118F9.C1364j;
import p138G8.C1592m;
import p170I.C2084W;
import p195J3.C2448C;

/* JADX INFO: renamed from: wa.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24595a implements InterfaceC24556B0 {

    /* JADX INFO: renamed from: a */
    public final String f83877a = "all-time";

    /* JADX INFO: renamed from: b */
    public final String f83878b;

    /* JADX INFO: renamed from: c */
    public final String f83879c;

    /* JADX INFO: renamed from: d */
    public final int f83880d;

    public C24595a(String str, String str2, int i10) {
        this.f83878b = str;
        this.f83879c = str2;
        this.f83880d = i10;
    }

    @Override // p930wa.InterfaceC24556B0
    /* JADX INFO: renamed from: a */
    public final String mo30651a() {
        return this.f83879c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24595a)) {
            return false;
        }
        C24595a c24595a = (C24595a) obj;
        return this.f83877a.equals(c24595a.f83877a) && this.f83878b.equals(c24595a.f83878b) && this.f83879c.equals(c24595a.f83879c) && this.f83880d == c24595a.f83880d;
    }

    @Override // p930wa.InterfaceC24556B0
    public final String getDisplayName() {
        return this.f83878b;
    }

    @Override // p930wa.InterfaceC24556B0
    public final String getId() {
        return this.f83877a;
    }

    @Override // p930wa.InterfaceC24556B0
    public final int getYear() {
        return -1;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f83880d) + C2448C.m3853a(C2448C.m3853a(C1364j.m2296b(C2084W.m3470a(-1, this.f83877a.hashCode() * 31, 31), 31, false), 31, this.f83878b), 31, this.f83879c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AllTimeTab(id=");
        sb2.append(this.f83877a);
        sb2.append(", year=-1, isLatestYear=false, displayName=");
        sb2.append(this.f83878b);
        sb2.append(", contextDescription=");
        sb2.append(this.f83879c);
        sb2.append(", firstYearOfListening=");
        return C1592m.m2677b(this.f83880d, ")", sb2);
    }
}
