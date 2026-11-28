package p134G4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import p047C3.C0497K;
import p047C3.C0550x;
import p112F3.C1255m;
import p195J3.C2531w;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1535q implements InterfaceC1530l {

    /* JADX INFO: renamed from: b */
    public InterfaceC8183M f4959b;

    /* JADX INFO: renamed from: c */
    public boolean f4960c;

    /* JADX INFO: renamed from: e */
    public int f4962e;

    /* JADX INFO: renamed from: f */
    public int f4963f;

    /* JADX INFO: renamed from: a */
    public final C0497K f4958a = new C0497K(10);

    /* JADX INFO: renamed from: d */
    public long f4961d = C16311C.TIME_UNSET;

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) {
        this.f4959b.getClass();
        if (this.f4960c) {
            int iM885a = c0497k.m885a();
            int i10 = this.f4963f;
            if (i10 < 10) {
                int iMin = Math.min(iM885a, 10 - i10);
                byte[] bArr = c0497k.f1631a;
                int i11 = c0497k.f1632b;
                C0497K c0497k2 = this.f4958a;
                System.arraycopy(bArr, i11, c0497k2.f1631a, this.f4963f, iMin);
                if (this.f4963f + iMin == 10) {
                    c0497k2.m883N(0);
                    if (73 != c0497k2.m870A() || 68 != c0497k2.m870A() || 51 != c0497k2.m870A()) {
                        C0550x.m1062g("Discarding invalid ID3 tag");
                        this.f4960c = false;
                        return;
                    } else {
                        c0497k2.m884O(3);
                        this.f4962e = c0497k2.m907z() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM885a, this.f4962e - this.f4963f);
            this.f4959b.mo7219b(iMin2, c0497k);
            this.f4963f += iMin2;
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
        int i10;
        this.f4959b.getClass();
        if (this.f4960c && (i10 = this.f4962e) != 0 && this.f4963f == i10) {
            C1255m.m2211y(this.f4961d != C16311C.TIME_UNSET);
            this.f4959b.mo5384e(this.f4961d, 1, this.f4962e, 0, null);
            this.f4960c = false;
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        cVar.m2611a();
        cVar.m2612b();
        InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(cVar.f4732d, 5);
        this.f4959b = interfaceC8183MTrack;
        C25739r.a aVar = new C25739r.a();
        cVar.m2612b();
        aVar.f88880a = cVar.f4733e;
        aVar.f88892m = C25700A.m32069n("video/mp2t");
        aVar.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_ID3);
        C2531w.m4039a(aVar, interfaceC8183MTrack);
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f4960c = true;
        this.f4961d = j10;
        this.f4962e = 0;
        this.f4963f = 0;
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        this.f4960c = false;
        this.f4961d = C16311C.TIME_UNSET;
    }
}
