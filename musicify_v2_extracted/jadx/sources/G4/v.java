package G4;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f4990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4991e;

    public v(int i10) {
        this.f4987a = i10;
        byte[] bArr = new byte[131];
        this.f4990d = bArr;
        bArr[2] = 1;
    }

    public final void a(byte[] bArr, int i10, int i11) {
        if (this.f4988b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f4990d;
            int length = bArr2.length;
            int i13 = this.f4991e;
            if (length < i13 + i12) {
                this.f4990d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f4990d, this.f4991e, i12);
            this.f4991e += i12;
        }
    }

    public final boolean b(int i10) {
        if (!this.f4988b) {
            return false;
        }
        this.f4991e -= i10;
        this.f4988b = false;
        this.f4989c = true;
        return true;
    }

    public final void c() {
        this.f4988b = false;
        this.f4989c = false;
    }

    public final void d(int i10) {
        F3.m.y(!this.f4988b);
        boolean z10 = i10 == this.f4987a;
        this.f4988b = z10;
        if (z10) {
            this.f4991e = 3;
            this.f4989c = false;
        }
    }
}
