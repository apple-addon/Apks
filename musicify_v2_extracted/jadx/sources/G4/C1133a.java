package G4;

import Z3.C2794b;
import Z3.C2802j;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;

/* JADX INFO: renamed from: G4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1133a implements InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1134b f4717a = new C1134b(MimeTypes.AUDIO_AC3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4718b = new C3.K(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4719c;

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f4717a.d(interfaceC2808p, new K.c(0, 1));
        interfaceC2808p.endTracks();
        interfaceC2808p.b(new Z3.F.b(com.google.android.exoplayer2.C.TIME_UNSET));
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        C2802j c2802j;
        int iA;
        C3.K k10 = new C3.K(10);
        int i10 = 0;
        while (true) {
            c2802j = (C2802j) interfaceC2807o;
            c2802j.peekFully(k10.f1638a, 0, 10, false);
            k10.N(0);
            if (k10.D() != 4801587) {
                break;
            }
            k10.O(3);
            int iZ = k10.z();
            i10 += iZ + 10;
            c2802j.c(iZ, false);
        }
        c2802j.f28094f = 0;
        c2802j.c(i10, false);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            c2802j.peekFully(k10.f1638a, 0, 6, false);
            k10.N(0);
            if (k10.H() != 2935) {
                c2802j.f28094f = 0;
                i12++;
                if (i12 - i10 >= 8192) {
                    break;
                }
                c2802j.c(i12, false);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                byte[] bArr = k10.f1638a;
                if (bArr.length < 6) {
                    iA = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iA = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b10 = bArr[4];
                    iA = C2794b.a((b10 & 192) >> 6, b10 & 63);
                }
                if (iA == -1) {
                    break;
                }
                c2802j.c(iA - 6, false);
            }
        }
        return false;
    }

    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, Z3.E e10) throws IOException {
        C3.K k10 = this.f4718b;
        int i10 = ((C2802j) interfaceC2807o).read(k10.f1638a, 0, 2786);
        if (i10 == -1) {
            return -1;
        }
        k10.N(0);
        k10.M(i10);
        boolean z10 = this.f4719c;
        C1134b c1134b = this.f4717a;
        if (!z10) {
            c1134b.f4732n = 0L;
            this.f4719c = true;
        }
        c1134b.b(k10);
        return 0;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f4719c = false;
        this.f4717a.seek();
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
