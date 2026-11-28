package p930wa;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p170I.C2084W;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: renamed from: wa.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24586Q0 implements InterfaceC24556B0 {

    /* JADX INFO: renamed from: a */
    public final String f83816a;

    /* JADX INFO: renamed from: b */
    public final int f83817b;

    /* JADX INFO: renamed from: c */
    public final boolean f83818c;

    /* JADX INFO: renamed from: d */
    public final String f83819d;

    /* JADX INFO: renamed from: e */
    public final String f83820e;

    public C24586Q0(int i10, String str, String str2, String str3, boolean z10) {
        this.f83816a = str;
        this.f83817b = i10;
        this.f83818c = z10;
        this.f83819d = str2;
        this.f83820e = str3;
    }

    @Override // p930wa.InterfaceC24556B0
    /* JADX INFO: renamed from: a */
    public final String mo30651a() {
        return this.f83820e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24586Q0)) {
            return false;
        }
        C24586Q0 c24586q0 = (C24586Q0) obj;
        return C19981l.m26521c(this.f83816a, c24586q0.f83816a) && this.f83817b == c24586q0.f83817b && this.f83818c == c24586q0.f83818c && C19981l.m26521c(this.f83819d, c24586q0.f83819d) && C19981l.m26521c(this.f83820e, c24586q0.f83820e);
    }

    @Override // p930wa.InterfaceC24556B0
    public final String getDisplayName() {
        return this.f83819d;
    }

    @Override // p930wa.InterfaceC24556B0
    public final String getId() {
        return this.f83816a;
    }

    @Override // p930wa.InterfaceC24556B0
    public final int getYear() {
        return this.f83817b;
    }

    public final int hashCode() {
        return this.f83820e.hashCode() + C2448C.m3853a(C1364j.m2296b(C2084W.m3470a(this.f83817b, this.f83816a.hashCode() * 31, 31), 31, this.f83818c), 31, this.f83819d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("YearTab(id=");
        sb2.append(this.f83816a);
        sb2.append(", year=");
        sb2.append(this.f83817b);
        sb2.append(", isLatestYear=");
        sb2.append(this.f83818c);
        sb2.append(", displayName=");
        sb2.append(this.f83819d);
        sb2.append(", contextDescription=");
        return C2446B.m3847a(sb2, this.f83820e, ")");
    }
}
