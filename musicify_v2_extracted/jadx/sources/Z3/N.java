package Z3;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27999a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f28002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28005g;

    public final void a(M m10, M.a aVar) {
        if (this.f28001c > 0) {
            m10.e(this.f28002d, this.f28003e, this.f28004f, this.f28005g, aVar);
            this.f28001c = 0;
        }
    }

    public final void b(M m10, long j10, int i10, int i11, int i12, M.a aVar) {
        F3.m.x("TrueHD chunk samples must be contiguous in the sample queue.", this.f28005g <= i11 + i12);
        if (this.f28000b) {
            int i13 = this.f28001c;
            int i14 = i13 + 1;
            this.f28001c = i14;
            if (i13 == 0) {
                this.f28002d = j10;
                this.f28003e = i10;
                this.f28004f = 0;
            }
            this.f28004f += i11;
            this.f28005g = i12;
            if (i14 >= 16) {
                a(m10, aVar);
            }
        }
    }

    public final void c(InterfaceC2807o interfaceC2807o) throws IOException {
        if (this.f28000b) {
            return;
        }
        byte[] bArr = this.f27999a;
        int i10 = 0;
        interfaceC2807o.peekFully(bArr, 0, 10);
        interfaceC2807o.resetPeekPosition();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b10 = bArr[7];
            if ((b10 & 254) == 186) {
                i10 = 40 << ((bArr[(b10 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i10 == 0) {
            return;
        }
        this.f28000b = true;
    }
}
