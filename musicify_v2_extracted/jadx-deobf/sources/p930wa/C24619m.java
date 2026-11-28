package p930wa;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p170I.C2084W;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: renamed from: wa.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24619m implements InterfaceC24556B0 {

    /* JADX INFO: renamed from: a */
    public final String f83948a;

    /* JADX INFO: renamed from: b */
    public final int f83949b;

    /* JADX INFO: renamed from: c */
    public final boolean f83950c;

    /* JADX INFO: renamed from: d */
    public final String f83951d;

    /* JADX INFO: renamed from: e */
    public final String f83952e;

    /* JADX INFO: renamed from: f */
    public final int f83953f;

    /* JADX INFO: renamed from: g */
    public final String f83954g;

    public C24619m(String str, int i10, boolean z10, String str2, String str3, int i11, String str4) {
        this.f83948a = str;
        this.f83949b = i10;
        this.f83950c = z10;
        this.f83951d = str2;
        this.f83952e = str3;
        this.f83953f = i11;
        this.f83954g = str4;
    }

    @Override // p930wa.InterfaceC24556B0
    /* JADX INFO: renamed from: a */
    public final String mo30651a() {
        return this.f83952e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24619m)) {
            return false;
        }
        C24619m c24619m = (C24619m) obj;
        return C19981l.m26521c(this.f83948a, c24619m.f83948a) && this.f83949b == c24619m.f83949b && this.f83950c == c24619m.f83950c && C19981l.m26521c(this.f83951d, c24619m.f83951d) && C19981l.m26521c(this.f83952e, c24619m.f83952e) && this.f83953f == c24619m.f83953f && C19981l.m26521c(this.f83954g, c24619m.f83954g);
    }

    @Override // p930wa.InterfaceC24556B0
    public final String getDisplayName() {
        return this.f83951d;
    }

    @Override // p930wa.InterfaceC24556B0
    public final String getId() {
        return this.f83948a;
    }

    @Override // p930wa.InterfaceC24556B0
    public final int getYear() {
        return this.f83949b;
    }

    public final int hashCode() {
        int iM3470a = C2084W.m3470a(this.f83953f, C2448C.m3853a(C2448C.m3853a(C1364j.m2296b(C2084W.m3470a(this.f83949b, this.f83948a.hashCode() * 31, 31), 31, this.f83950c), 31, this.f83951d), 31, this.f83952e), 31);
        String str = this.f83954g;
        return iM3470a + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MonthTab(id=");
        sb2.append(this.f83948a);
        sb2.append(", year=");
        sb2.append(this.f83949b);
        sb2.append(", isLatestYear=");
        sb2.append(this.f83950c);
        sb2.append(", displayName=");
        sb2.append(this.f83951d);
        sb2.append(", contextDescription=");
        sb2.append(this.f83952e);
        sb2.append(", month=");
        sb2.append(this.f83953f);
        sb2.append(", emptyMessage=");
        return C2446B.m3847a(sb2, this.f83954g, ")");
    }
}
