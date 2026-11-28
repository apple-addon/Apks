package p456wa;

import F9.j;
import I.W;
import J3.B;
import J3.C;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Q0 implements B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f81976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f81977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f81979e;

    public Q0(int i10, String str, String str2, String str3, boolean z10) {
        this.f81975a = str;
        this.f81976b = i10;
        this.f81977c = z10;
        this.f81978d = str2;
        this.f81979e = str3;
    }

    @Override // p456wa.B0
    public final String a() {
        return this.f81979e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q0)) {
            return false;
        }
        Q0 q2 = (Q0) obj;
        return l.c(this.f81975a, q2.f81975a) && this.f81976b == q2.f81976b && this.f81977c == q2.f81977c && l.c(this.f81978d, q2.f81978d) && l.c(this.f81979e, q2.f81979e);
    }

    @Override // p456wa.B0
    public final String getDisplayName() {
        return this.f81978d;
    }

    @Override // p456wa.B0
    public final String getId() {
        return this.f81975a;
    }

    @Override // p456wa.B0
    public final int getYear() {
        return this.f81976b;
    }

    public final int hashCode() {
        return this.f81979e.hashCode() + C.a(j.b(W.a(this.f81976b, this.f81975a.hashCode() * 31, 31), 31, this.f81977c), 31, this.f81978d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("YearTab(id=");
        sb2.append(this.f81975a);
        sb2.append(", year=");
        sb2.append(this.f81976b);
        sb2.append(", isLatestYear=");
        sb2.append(this.f81977c);
        sb2.append(", displayName=");
        sb2.append(this.f81978d);
        sb2.append(", contextDescription=");
        return B.a(sb2, this.f81979e, ")");
    }
}
