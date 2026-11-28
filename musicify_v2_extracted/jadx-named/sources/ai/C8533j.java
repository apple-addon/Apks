package ai;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: ai.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8533j implements Comparable<C8533j> {

    /* JADX INFO: renamed from: e */
    public static final C8533j f29519e = new C8533j(2, 1, 20);

    /* JADX INFO: renamed from: a */
    public final int f29520a;

    /* JADX INFO: renamed from: b */
    public final int f29521b;

    /* JADX INFO: renamed from: c */
    public final int f29522c;

    /* JADX INFO: renamed from: d */
    public final int f29523d;

    public C8533j(int i10, int i11, int i12) {
        this.f29520a = i10;
        this.f29521b = i11;
        this.f29522c = i12;
        if (i10 >= 0 && i10 < 256 && i11 >= 0 && i11 < 256 && i12 >= 0 && i12 < 256) {
            this.f29523d = (i10 << 16) + (i11 << 8) + i12;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i10 + '.' + i11 + '.' + i12).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(C8533j c8533j) {
        C8533j other = c8533j;
        C19981l.m26525g(other, "other");
        return this.f29523d - other.f29523d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C8533j c8533j = obj instanceof C8533j ? (C8533j) obj : null;
        return c8533j != null && this.f29523d == c8533j.f29523d;
    }

    public final int hashCode() {
        return this.f29523d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f29520a);
        sb2.append('.');
        sb2.append(this.f29521b);
        sb2.append('.');
        sb2.append(this.f29522c);
        return sb2.toString();
    }
}
