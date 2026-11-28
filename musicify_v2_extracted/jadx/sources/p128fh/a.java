package p128fh;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f58157c = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58159b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f58158a = f58157c;

    public final void a(boolean z10) {
        c(this.f58159b + 1);
        if (z10) {
            int[] iArr = this.f58158a;
            int i10 = this.f58159b;
            int i11 = i10 / 32;
            iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
        }
        this.f58159b++;
    }

    public final void b(int i10, int i11) {
        if (i11 < 0 || i11 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        int i12 = this.f58159b;
        c(i12 + i11);
        for (int i13 = i11 - 1; i13 >= 0; i13--) {
            if (((1 << i13) & i10) != 0) {
                int[] iArr = this.f58158a;
                int i14 = i12 / 32;
                iArr[i14] = iArr[i14] | (1 << (i12 & 31));
            }
            i12++;
        }
        this.f58159b = i12;
    }

    public final void c(int i10) {
        if (i10 > this.f58158a.length * 32) {
            int[] iArr = new int[(((int) Math.ceil(i10 / 0.75f)) + 31) / 32];
            int[] iArr2 = this.f58158a;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            this.f58158a = iArr;
        }
    }

    public final Object clone() throws CloneNotSupportedException {
        int[] iArr = (int[]) this.f58158a.clone();
        int i10 = this.f58159b;
        a aVar = new a();
        aVar.f58158a = iArr;
        aVar.f58159b = i10;
        return aVar;
    }

    public final boolean e(int i10) {
        return (this.f58158a[i10 / 32] & (1 << (i10 & 31))) != 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f58159b == aVar.f58159b && Arrays.equals(this.f58158a, aVar.f58158a);
    }

    public final int f() {
        return (this.f58159b + 7) / 8;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f58158a) + (this.f58159b * 31);
    }

    public final String toString() {
        int i10 = this.f58159b;
        StringBuilder sb2 = new StringBuilder((i10 / 8) + i10 + 1);
        for (int i11 = 0; i11 < this.f58159b; i11++) {
            if ((i11 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(e(i11) ? 'X' : '.');
        }
        return sb2.toString();
    }
}
