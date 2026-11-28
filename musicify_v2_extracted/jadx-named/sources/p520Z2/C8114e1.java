package p520Z2;

import p118F9.C1364j;
import p179I8.C2316a;

/* JADX INFO: renamed from: Z2.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8114e1 {

    /* JADX INFO: renamed from: a */
    public final EnumC8062G0 f28142a;

    /* JADX INFO: renamed from: b */
    public final boolean f28143b;

    /* JADX INFO: renamed from: c */
    public final boolean f28144c;

    public C8114e1(EnumC8062G0 enumC8062G0, boolean z10, boolean z11) {
        this.f28142a = enumC8062G0;
        this.f28143b = z10;
        this.f28144c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8114e1)) {
            return false;
        }
        C8114e1 c8114e1 = (C8114e1) obj;
        return this.f28142a == c8114e1.f28142a && this.f28143b == c8114e1.f28143b && this.f28144c == c8114e1.f28144c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28144c) + C1364j.m2296b(this.f28142a.hashCode() * 31, 31, this.f28143b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RowColumnChildSelector(type=");
        sb2.append(this.f28142a);
        sb2.append(", expandWidth=");
        sb2.append(this.f28143b);
        sb2.append(", expandHeight=");
        return C2316a.m3648a(sb2, this.f28144c, ')');
    }
}
