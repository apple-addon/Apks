package G4;

import Z3.C2802j;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;

/* JADX INFO: renamed from: G4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1136d implements InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1137e f4733a = new C1137e(null, 0, MimeTypes.AUDIO_AC4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4734b = new C3.K(com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4735c;

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f4733a.d(interfaceC2808p, new K.c(0, 1));
        interfaceC2808p.endTracks();
        interfaceC2808p.b(new Z3.F.b(com.google.android.exoplayer2.C.TIME_UNSET));
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        C2802j c2802j;
        int i10;
        C3.K k10 = new C3.K(10);
        int i11 = 0;
        while (true) {
            c2802j = (C2802j) interfaceC2807o;
            c2802j.peekFully(k10.f1638a, 0, 10, false);
            k10.N(0);
            if (k10.D() != 4801587) {
                break;
            }
            k10.O(3);
            int iZ = k10.z();
            i11 += iZ + 10;
            c2802j.c(iZ, false);
        }
        c2802j.f28094f = 0;
        c2802j.c(i11, false);
        int i12 = 0;
        int i13 = i11;
        while (true) {
            int i14 = 7;
            c2802j.peekFully(k10.f1638a, 0, 7, false);
            k10.N(0);
            int iH = k10.H();
            if (iH == 44096 || iH == 44097) {
                i12++;
                if (i12 >= 4) {
                    return true;
                }
                byte[] bArr = k10.f1638a;
                if (bArr.length < 7) {
                    i10 = -1;
                } else {
                    int i15 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i15 == 65535) {
                        i15 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i14 = 4;
                    }
                    if (iH == 44097) {
                        i14 += 2;
                    }
                    i10 = i15 + i14;
                }
                if (i10 == -1) {
                    break;
                }
                c2802j.c(i10 - 7, false);
            } else {
                c2802j.f28094f = 0;
                i13++;
                if (i13 - i11 >= 8192) {
                    break;
                }
                c2802j.c(i13, false);
                i12 = 0;
            }
        }
        return false;
    }

    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, Z3.E e10) throws IOException {
        C3.K k10 = this.f4734b;
        int i10 = ((C2802j) interfaceC2807o).read(k10.f1638a, 0, com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK);
        if (i10 == -1) {
            return -1;
        }
        k10.N(0);
        k10.M(i10);
        boolean z10 = this.f4735c;
        C1137e c1137e = this.f4733a;
        if (!z10) {
            c1137e.f4748n = 0L;
            this.f4735c = true;
        }
        c1137e.b(k10);
        return 0;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f4735c = false;
        this.f4733a.seek();
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
