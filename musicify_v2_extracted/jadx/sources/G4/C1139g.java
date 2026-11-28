package G4;

import Z3.C2802j;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;

/* JADX INFO: renamed from: G4.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1139g implements InterfaceC2806n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f4752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.I f4753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC2808p f4754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4755f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4758i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1140h f4750a = new C1140h(null, MimeTypes.AUDIO_AAC, 0, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4751b = new C3.K(com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4756g = -1;

    public C1139g() {
        C3.K k10 = new C3.K(10);
        this.f4752c = k10;
        byte[] bArr = k10.f1638a;
        this.f4753d = new C3.I(bArr, bArr.length);
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f4754e = interfaceC2808p;
        this.f4750a.d(interfaceC2808p, new K.c(0, 1));
        interfaceC2808p.endTracks();
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        C2802j c2802j = (C2802j) interfaceC2807o;
        int i10 = 0;
        while (true) {
            C3.K k10 = this.f4752c;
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
        if (this.f4756g == -1) {
            this.f4756g = i10;
        }
        int i11 = i10;
        int i12 = 0;
        int i13 = 0;
        do {
            C3.K k11 = this.f4752c;
            c2802j.peekFully(k11.f1638a, 0, 2, false);
            k11.N(0);
            if ((k11.H() & 65526) == 65520) {
                i12++;
                if (i12 >= 4 && i13 > 188) {
                    return true;
                }
                c2802j.peekFully(k11.f1638a, 0, 4, false);
                C3.I i14 = this.f4753d;
                i14.m(14);
                int iG = i14.g(13);
                if (iG <= 6) {
                    i11++;
                    c2802j.f28094f = 0;
                    c2802j.c(i11, false);
                } else {
                    c2802j.c(iG - 6, false);
                    i13 += iG;
                }
            } else {
                i11++;
                c2802j.f28094f = 0;
                c2802j.c(i11, false);
            }
            i12 = 0;
            i13 = 0;
        } while (i11 - i10 < 8192);
        return false;
    }

    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, Z3.E e10) throws IOException {
        this.f4754e.getClass();
        long j10 = ((C2802j) interfaceC2807o).f28091c;
        C3.K k10 = this.f4751b;
        int i10 = ((C2802j) interfaceC2807o).read(k10.f1638a, 0, com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
        boolean z10 = i10 == -1;
        if (!this.f4758i) {
            this.f4754e.b(new Z3.F.b(com.google.android.exoplayer2.C.TIME_UNSET));
            this.f4758i = true;
        }
        if (z10) {
            return -1;
        }
        k10.N(0);
        k10.M(i10);
        boolean z11 = this.f4757h;
        C1140h c1140h = this.f4750a;
        if (!z11) {
            c1140h.f4779u = this.f4755f;
            this.f4757h = true;
        }
        c1140h.b(k10);
        return 0;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f4757h = false;
        this.f4750a.seek();
        this.f4755f = j11;
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
