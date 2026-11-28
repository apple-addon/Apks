package p456wa;

import F9.j;
import I.W;
import J3.B;
import J3.C;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: wa.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6690m implements B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f82105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f82106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f82109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f82110g;

    public C6690m(String str, int i10, boolean z10, String str2, String str3, int i11, String str4) {
        this.f82104a = str;
        this.f82105b = i10;
        this.f82106c = z10;
        this.f82107d = str2;
        this.f82108e = str3;
        this.f82109f = i11;
        this.f82110g = str4;
    }

    @Override // p456wa.B0
    public final String a() {
        return this.f82108e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6690m)) {
            return false;
        }
        C6690m c6690m = (C6690m) obj;
        return l.c(this.f82104a, c6690m.f82104a) && this.f82105b == c6690m.f82105b && this.f82106c == c6690m.f82106c && l.c(this.f82107d, c6690m.f82107d) && l.c(this.f82108e, c6690m.f82108e) && this.f82109f == c6690m.f82109f && l.c(this.f82110g, c6690m.f82110g);
    }

    @Override // p456wa.B0
    public final String getDisplayName() {
        return this.f82107d;
    }

    @Override // p456wa.B0
    public final String getId() {
        return this.f82104a;
    }

    @Override // p456wa.B0
    public final int getYear() {
        return this.f82105b;
    }

    public final int hashCode() {
        int iA = W.a(this.f82109f, C.a(C.a(j.b(W.a(this.f82105b, this.f82104a.hashCode() * 31, 31), 31, this.f82106c), 31, this.f82107d), 31, this.f82108e), 31);
        String str = this.f82110g;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MonthTab(id=");
        sb2.append(this.f82104a);
        sb2.append(", year=");
        sb2.append(this.f82105b);
        sb2.append(", isLatestYear=");
        sb2.append(this.f82106c);
        sb2.append(", displayName=");
        sb2.append(this.f82107d);
        sb2.append(", contextDescription=");
        sb2.append(this.f82108e);
        sb2.append(", month=");
        sb2.append(this.f82109f);
        sb2.append(", emptyMessage=");
        return B.a(sb2, this.f82110g, ")");
    }
}
