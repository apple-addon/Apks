package p020ai;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements Comparable<j> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f29105e = new j(2, 1, 20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29109d;

    public j(int i10, int i11, int i12) {
        this.f29106a = i10;
        this.f29107b = i11;
        this.f29108c = i12;
        if (i10 >= 0 && i10 < 256 && i11 >= 0 && i11 < 256 && i12 >= 0 && i12 < 256) {
            this.f29109d = (i10 << 16) + (i11 << 8) + i12;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i10 + '.' + i11 + '.' + i12).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(j jVar) {
        j other = jVar;
        l.g(other, "other");
        return this.f29109d - other.f29109d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        j jVar = obj instanceof j ? (j) obj : null;
        return jVar != null && this.f29109d == jVar.f29109d;
    }

    public final int hashCode() {
        return this.f29109d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f29106a);
        sb2.append('.');
        sb2.append(this.f29107b);
        sb2.append('.');
        sb2.append(this.f29108c);
        return sb2.toString();
    }
}
