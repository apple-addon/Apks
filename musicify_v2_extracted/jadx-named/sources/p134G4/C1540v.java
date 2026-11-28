package p134G4;

import java.util.Arrays;
import p112F3.C1255m;

/* JADX INFO: renamed from: G4.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1540v {

    /* JADX INFO: renamed from: a */
    public final int f5024a;

    /* JADX INFO: renamed from: b */
    public boolean f5025b;

    /* JADX INFO: renamed from: c */
    public boolean f5026c;

    /* JADX INFO: renamed from: d */
    public byte[] f5027d;

    /* JADX INFO: renamed from: e */
    public int f5028e;

    public C1540v(int i10) {
        this.f5024a = i10;
        byte[] bArr = new byte[131];
        this.f5027d = bArr;
        bArr[2] = 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m2648a(byte[] bArr, int i10, int i11) {
        if (this.f5025b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f5027d;
            int length = bArr2.length;
            int i13 = this.f5028e;
            if (length < i13 + i12) {
                this.f5027d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f5027d, this.f5028e, i12);
            this.f5028e += i12;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2649b(int i10) {
        if (!this.f5025b) {
            return false;
        }
        this.f5028e -= i10;
        this.f5025b = false;
        this.f5026c = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m2650c() {
        this.f5025b = false;
        this.f5026c = false;
    }

    /* JADX INFO: renamed from: d */
    public final void m2651d(int i10) {
        C1255m.m2211y(!this.f5025b);
        boolean z10 = i10 == this.f5024a;
        this.f5025b = z10;
        if (z10) {
            this.f5028e = 3;
            this.f5026c = false;
        }
    }
}
