package p134G4;

import com.google.android.exoplayer2.C16311C;
import p047C3.C0497K;
import p112F3.C1255m;
import p521Z3.C8174D;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1537s implements InterfaceC1530l {

    /* JADX INFO: renamed from: a */
    public final C0497K f4986a;

    /* JADX INFO: renamed from: b */
    public final C8174D.a f4987b;

    /* JADX INFO: renamed from: c */
    public final String f4988c;

    /* JADX INFO: renamed from: d */
    public final int f4989d;

    /* JADX INFO: renamed from: e */
    public final String f4990e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8183M f4991f;

    /* JADX INFO: renamed from: g */
    public String f4992g;

    /* JADX INFO: renamed from: h */
    public int f4993h = 0;

    /* JADX INFO: renamed from: i */
    public int f4994i;

    /* JADX INFO: renamed from: j */
    public boolean f4995j;

    /* JADX INFO: renamed from: k */
    public boolean f4996k;

    /* JADX INFO: renamed from: l */
    public long f4997l;

    /* JADX INFO: renamed from: m */
    public int f4998m;

    /* JADX INFO: renamed from: n */
    public long f4999n;

    public C1537s(String str, int i10, String str2) {
        C0497K c0497k = new C0497K(4);
        this.f4986a = c0497k;
        c0497k.f1631a[0] = -1;
        this.f4987b = new C8174D.a();
        this.f4999n = C16311C.TIME_UNSET;
        this.f4988c = str;
        this.f4989d = i10;
        this.f4990e = str2;
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) {
        this.f4991f.getClass();
        while (c0497k.m885a() > 0) {
            int i10 = this.f4993h;
            C0497K c0497k2 = this.f4986a;
            if (i10 == 0) {
                byte[] bArr = c0497k.f1631a;
                int i11 = c0497k.f1632b;
                int i12 = c0497k.f1633c;
                while (true) {
                    if (i11 >= i12) {
                        c0497k.m883N(i12);
                        break;
                    }
                    byte b10 = bArr[i11];
                    boolean z10 = (b10 & 255) == 255;
                    boolean z11 = this.f4996k && (b10 & 224) == 224;
                    this.f4996k = z10;
                    if (z11) {
                        c0497k.m883N(i11 + 1);
                        this.f4996k = false;
                        c0497k2.f1631a[1] = bArr[i11];
                        this.f4994i = 2;
                        this.f4993h = 1;
                        break;
                    }
                    i11++;
                }
            } else if (i10 == 1) {
                int iMin = Math.min(c0497k.m885a(), 4 - this.f4994i);
                c0497k.m892k(c0497k2.f1631a, this.f4994i, iMin);
                int i13 = this.f4994i + iMin;
                this.f4994i = i13;
                if (i13 >= 4) {
                    c0497k2.m883N(0);
                    int iM894m = c0497k2.m894m();
                    C8174D.a aVar = this.f4987b;
                    if (aVar.m10695a(iM894m)) {
                        this.f4998m = aVar.f28365c;
                        if (!this.f4995j) {
                            this.f4997l = (((long) aVar.f28369g) * 1000000) / ((long) aVar.f28366d);
                            C25739r.a aVar2 = new C25739r.a();
                            aVar2.f88880a = this.f4992g;
                            aVar2.f88892m = C25700A.m32069n(this.f4990e);
                            aVar2.f88893n = C25700A.m32069n(aVar.f28364b);
                            aVar2.f88894o = 4096;
                            aVar2.f88864F = aVar.f28367e;
                            aVar2.f88865G = aVar.f28366d;
                            aVar2.f88883d = this.f4988c;
                            aVar2.f88885f = this.f4989d;
                            this.f4991f.mo5385f(new C25739r(aVar2));
                            this.f4995j = true;
                        }
                        c0497k2.m883N(0);
                        this.f4991f.mo7219b(4, c0497k2);
                        this.f4993h = 2;
                    } else {
                        this.f4994i = 0;
                        this.f4993h = 1;
                    }
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(c0497k.m885a(), this.f4998m - this.f4994i);
                this.f4991f.mo7219b(iMin2, c0497k);
                int i14 = this.f4994i + iMin2;
                this.f4994i = i14;
                if (i14 >= this.f4998m) {
                    C1255m.m2211y(this.f4999n != C16311C.TIME_UNSET);
                    this.f4991f.mo5384e(this.f4999n, 1, this.f4998m, 0, null);
                    this.f4999n += this.f4997l;
                    this.f4994i = 0;
                    this.f4993h = 0;
                }
            }
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        cVar.m2611a();
        cVar.m2612b();
        this.f4992g = cVar.f4733e;
        cVar.m2612b();
        this.f4991f = interfaceC8202p.track(cVar.f4732d, 1);
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        this.f4999n = j10;
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        this.f4993h = 0;
        this.f4994i = 0;
        this.f4996k = false;
        this.f4999n = C16311C.TIME_UNSET;
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
    }
}
