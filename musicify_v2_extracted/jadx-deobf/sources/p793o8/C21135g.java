package p793o8;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p118F9.C1365k;
import p195J3.C2448C;

/* JADX INFO: renamed from: o8.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21135g<T> {

    /* JADX INFO: renamed from: a */
    public final String f68761a;

    /* JADX INFO: renamed from: b */
    public final String f68762b;

    /* JADX INFO: renamed from: c */
    public final T f68763c;

    /* JADX INFO: renamed from: d */
    public final String f68764d;

    /* JADX INFO: renamed from: e */
    public final boolean f68765e;

    /* JADX INFO: renamed from: f */
    public final long f68766f;

    public C21135g(String id2, String positionUUID, T t9, String str, boolean z10, long j10) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(positionUUID, "positionUUID");
        this.f68761a = id2;
        this.f68762b = positionUUID;
        this.f68763c = t9;
        this.f68764d = str;
        this.f68765e = z10;
        this.f68766f = j10;
    }

    /* JADX INFO: renamed from: a */
    public static C21135g m27851a(C21135g c21135g, String str, String str2, long j10, int i10) {
        if ((i10 & 2) != 0) {
            str = c21135g.f68762b;
        }
        String positionUUID = str;
        if ((i10 & 8) != 0) {
            str2 = c21135g.f68764d;
        }
        String str3 = str2;
        boolean z10 = (i10 & 16) != 0 ? c21135g.f68765e : true;
        if ((i10 & 32) != 0) {
            j10 = c21135g.f68766f;
        }
        String id2 = c21135g.f68761a;
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(positionUUID, "positionUUID");
        return new C21135g(id2, positionUUID, c21135g.f68763c, str3, z10, j10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21135g)) {
            return false;
        }
        C21135g c21135g = (C21135g) obj;
        return C19981l.m26521c(this.f68761a, c21135g.f68761a) && C19981l.m26521c(this.f68762b, c21135g.f68762b) && C19981l.m26521c(this.f68763c, c21135g.f68763c) && C19981l.m26521c(this.f68764d, c21135g.f68764d) && this.f68765e == c21135g.f68765e && this.f68766f == c21135g.f68766f;
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(this.f68761a.hashCode() * 31, 31, this.f68762b);
        T t9 = this.f68763c;
        int iHashCode = (iM3853a + (t9 == null ? 0 : t9.hashCode())) * 31;
        String str = this.f68764d;
        return Long.hashCode(this.f68766f) + C1364j.m2296b((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.f68765e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RGANode(id=");
        sb2.append(this.f68761a);
        sb2.append(", positionUUID=");
        sb2.append(this.f68762b);
        sb2.append(", value=");
        sb2.append(this.f68763c);
        sb2.append(", predecessorPositionUUID=");
        sb2.append(this.f68764d);
        sb2.append(", tombstone=");
        sb2.append(this.f68765e);
        sb2.append(", timestamp=");
        return C1365k.m2298b(this.f68766f, ")", sb2);
    }
}
