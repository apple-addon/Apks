package p414u4;

import C3.K;
import C3.d0;
import Z3.C2802j;
import Z3.E;
import Z3.F;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.M;
import Z3.P;
import com.google.android.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.IOException;
import java.util.Arrays;
import p509z3.B;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC2808p f76435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f76436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f76437c;

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f76435a = interfaceC2808p;
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        try {
            return f((C2802j) interfaceC2807o);
        } catch (B unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0179 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x017a  */
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        byte[] bArr;
        this.f76435a.getClass();
        if (this.f76436b == null) {
            C2802j c2802j = (C2802j) interfaceC2807o;
            if (!f(c2802j)) {
                throw B.a(null, "Failed to determine bitstream type");
            }
            c2802j.f28094f = 0;
        }
        if (!this.f76437c) {
            M mTrack = this.f76435a.track(0, 1);
            this.f76435a.endTracks();
            h hVar = this.f76436b;
            hVar.f76455c = this.f76435a;
            hVar.f76454b = mTrack;
            hVar.d(true);
            this.f76437c = true;
        }
        h hVar2 = this.f76436b;
        hVar2.f76454b.getClass();
        int i10 = d0.f1720a;
        int i11 = hVar2.f76460h;
        d dVar = hVar2.f76453a;
        if (i11 != 0) {
            if (i11 == 1) {
                ((C2802j) interfaceC2807o).h((int) hVar2.f76458f, false);
                hVar2.f76460h = 2;
                return 0;
            }
            if (i11 != 2) {
                if (i11 == 3) {
                    return -1;
                }
                throw new IllegalStateException();
            }
            C2802j c2802j2 = (C2802j) interfaceC2807o;
            long jA = hVar2.f76456d.a(c2802j2);
            if (jA >= 0) {
                e10.f27974a = jA;
                return 1;
            }
            if (jA < -1) {
                hVar2.a(-(jA + 2));
            }
            if (!hVar2.l) {
                F fCreateSeekMap = hVar2.f76456d.createSeekMap();
                fCreateSeekMap.getClass();
                hVar2.f76455c.b(fCreateSeekMap);
                hVar2.f76454b.g(fCreateSeekMap.getDurationUs());
                hVar2.l = true;
            }
            if (hVar2.f76463k <= 0 && !dVar.b(c2802j2)) {
                hVar2.f76460h = 3;
                return -1;
            }
            hVar2.f76463k = 0L;
            K k10 = dVar.f76439b;
            long jB = hVar2.b(k10);
            if (jB >= 0) {
                long j10 = hVar2.f76459g;
                if (j10 + jB >= hVar2.f76457e) {
                    long j11 = (j10 * 1000000) / ((long) hVar2.f76461i);
                    hVar2.f76454b.b(k10.f1640c, k10);
                    hVar2.f76454b.e(j11, 1, k10.f1640c, 0, null);
                    hVar2.f76457e = -1L;
                }
            }
            hVar2.f76459g += jB;
            return 0;
        }
        while (true) {
            C2802j c2802j3 = (C2802j) interfaceC2807o;
            if (!dVar.b(c2802j3)) {
                hVar2.f76460h = 3;
                return -1;
            }
            long j12 = c2802j3.f28092d;
            long j13 = hVar2.f76458f;
            hVar2.f76463k = j12 - j13;
            h.a aVar = hVar2.f76462j;
            K k11 = dVar.f76439b;
            if (!hVar2.c(k11, j13, aVar)) {
                r rVar = hVar2.f76462j.f76465a;
                hVar2.f76461i = rVar.f86886H;
                if (!hVar2.f76464m) {
                    hVar2.f76454b.f(rVar);
                    hVar2.f76464m = true;
                }
                b.a aVar2 = hVar2.f76462j.f76466b;
                if (aVar2 == null) {
                    long j14 = ((C2802j) interfaceC2807o).f28091c;
                    if (j14 == -1) {
                        hVar2.f76456d = new h.b();
                    } else {
                        e eVar = dVar.f76438a;
                        hVar2.f76456d = new a(hVar2, hVar2.f76458f, j14, eVar.f76446d + eVar.f76447e, eVar.f76444b, (eVar.f76443a & 4) != 0);
                    }
                    hVar2.f76460h = 2;
                    bArr = k11.f1638a;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    k11.L(Arrays.copyOf(bArr, Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, k11.f1640c)), k11.f1640c);
                    return 0;
                }
                hVar2.f76456d = aVar2;
                hVar2.f76460h = 2;
                bArr = k11.f1638a;
                if (bArr.length == 65025) {
                    return 0;
                }
                k11.L(Arrays.copyOf(bArr, Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, k11.f1640c)), k11.f1640c);
                return 0;
            }
            hVar2.f76458f = ((C2802j) interfaceC2807o).f28092d;
        }
    }

    public final boolean f(C2802j c2802j) throws IOException {
        boolean zD;
        e eVar = new e();
        if (eVar.a(c2802j, true) && (eVar.f76443a & 2) == 2) {
            int iMin = Math.min(eVar.f76447e, 8);
            K k10 = new K(iMin);
            c2802j.peekFully(k10.f1638a, 0, iMin, false);
            k10.N(0);
            if (k10.a() >= 5 && k10.A() == 127 && k10.C() == 1179402563) {
                this.f76436b = new b();
                return true;
            }
            k10.N(0);
            try {
                zD = P.d(1, k10, true);
            } catch (B unused) {
                zD = false;
            }
            if (zD) {
                this.f76436b = new i();
            } else {
                k10.N(0);
                if (g.e(k10, g.f76450o)) {
                    this.f76436b = new g();
                }
            }
            return true;
        }
        return false;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        h hVar = this.f76436b;
        if (hVar != null) {
            d dVar = hVar.f76453a;
            e eVar = dVar.f76438a;
            eVar.f76443a = 0;
            eVar.f76444b = 0L;
            eVar.f76445c = 0;
            eVar.f76446d = 0;
            eVar.f76447e = 0;
            dVar.f76439b.K(0);
            dVar.f76440c = -1;
            dVar.f76442e = false;
            if (j10 == 0) {
                hVar.d(!hVar.l);
                return;
            }
            if (hVar.f76460h != 0) {
                long j12 = (((long) hVar.f76461i) * j11) / 1000000;
                hVar.f76457e = j12;
                f fVar = hVar.f76456d;
                int i10 = d0.f1720a;
                fVar.startSeek(j12);
                hVar.f76460h = 2;
            }
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
