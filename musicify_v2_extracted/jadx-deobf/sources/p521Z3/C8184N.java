package p521Z3;

import java.io.IOException;
import p112F3.C1255m;

/* JADX INFO: renamed from: Z3.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8184N {

    /* JADX INFO: renamed from: a */
    public final byte[] f28395a = new byte[10];

    /* JADX INFO: renamed from: b */
    public boolean f28396b;

    /* JADX INFO: renamed from: c */
    public int f28397c;

    /* JADX INFO: renamed from: d */
    public long f28398d;

    /* JADX INFO: renamed from: e */
    public int f28399e;

    /* JADX INFO: renamed from: f */
    public int f28400f;

    /* JADX INFO: renamed from: g */
    public int f28401g;

    /* JADX INFO: renamed from: a */
    public final void m10698a(InterfaceC8183M interfaceC8183M, InterfaceC8183M.a aVar) {
        if (this.f28397c > 0) {
            interfaceC8183M.mo5384e(this.f28398d, this.f28399e, this.f28400f, this.f28401g, aVar);
            this.f28397c = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10699b(InterfaceC8183M interfaceC8183M, long j10, int i10, int i11, int i12, InterfaceC8183M.a aVar) {
        C1255m.m2210x("TrueHD chunk samples must be contiguous in the sample queue.", this.f28401g <= i11 + i12);
        if (this.f28396b) {
            int i13 = this.f28397c;
            int i14 = i13 + 1;
            this.f28397c = i14;
            if (i13 == 0) {
                this.f28398d = j10;
                this.f28399e = i10;
                this.f28400f = 0;
            }
            this.f28400f += i11;
            this.f28401g = i12;
            if (i14 >= 16) {
                m10698a(interfaceC8183M, aVar);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10700c(InterfaceC8201o interfaceC8201o) throws IOException {
        if (this.f28396b) {
            return;
        }
        byte[] bArr = this.f28395a;
        int i10 = 0;
        interfaceC8201o.peekFully(bArr, 0, 10);
        interfaceC8201o.resetPeekPosition();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b10 = bArr[7];
            if ((b10 & 254) == 186) {
                i10 = 40 << ((bArr[(b10 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i10 == 0) {
            return;
        }
        this.f28396b = true;
    }
}
