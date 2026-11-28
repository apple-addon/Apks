package p128fh;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f58163d;

    public final Object clone() throws CloneNotSupportedException {
        int[] iArr = (int[]) this.f58163d.clone();
        b bVar = new b();
        bVar.f58160a = this.f58160a;
        bVar.f58161b = this.f58161b;
        bVar.f58162c = this.f58162c;
        bVar.f58163d = iArr;
        return bVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f58160a == bVar.f58160a && this.f58161b == bVar.f58161b && this.f58162c == bVar.f58162c && Arrays.equals(this.f58163d, bVar.f58163d);
    }

    public final int hashCode() {
        int i10 = this.f58160a;
        return Arrays.hashCode(this.f58163d) + ((((H4.b.a(i10, 31, i10, 31) + this.f58161b) * 31) + this.f58162c) * 31);
    }

    public final String toString() {
        int i10 = this.f58160a;
        int i11 = this.f58161b;
        StringBuilder sb2 = new StringBuilder((i10 + 1) * i11);
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i10; i13++) {
                sb2.append(((this.f58163d[(i13 / 32) + (this.f58162c * i12)] >>> (i13 & 31)) & 1) != 0 ? "X " : "  ");
            }
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
