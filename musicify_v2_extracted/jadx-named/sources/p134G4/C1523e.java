package p134G4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import p047C3.C0495I;
import p047C3.C0497K;
import p112F3.C1255m;
import p521Z3.C8189c;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1523e implements InterfaceC1530l {

    /* JADX INFO: renamed from: a */
    public final C0495I f4759a;

    /* JADX INFO: renamed from: b */
    public final C0497K f4760b;

    /* JADX INFO: renamed from: c */
    public final String f4761c;

    /* JADX INFO: renamed from: d */
    public final int f4762d;

    /* JADX INFO: renamed from: e */
    public final String f4763e;

    /* JADX INFO: renamed from: f */
    public String f4764f;

    /* JADX INFO: renamed from: g */
    public InterfaceC8183M f4765g;

    /* JADX INFO: renamed from: h */
    public int f4766h;

    /* JADX INFO: renamed from: i */
    public int f4767i;

    /* JADX INFO: renamed from: j */
    public boolean f4768j;

    /* JADX INFO: renamed from: k */
    public long f4769k;

    /* JADX INFO: renamed from: l */
    public C25739r f4770l;

    /* JADX INFO: renamed from: m */
    public int f4771m;

    /* JADX INFO: renamed from: n */
    public long f4772n;

    public C1523e(String str, int i10, String str2) {
        C0495I c0495i = new C0495I(new byte[16], 16);
        this.f4759a = c0495i;
        this.f4760b = new C0497K(c0495i.f1623a);
        this.f4766h = 0;
        this.f4767i = 0;
        this.f4768j = false;
        this.f4772n = C16311C.TIME_UNSET;
        this.f4761c = str;
        this.f4762d = i10;
        this.f4763e = str2;
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) {
        this.f4765g.getClass();
        while (c0497k.m885a() > 0) {
            int i10 = this.f4766h;
            C0497K c0497k2 = this.f4760b;
            if (i10 == 0) {
                while (c0497k.m885a() > 0) {
                    if (this.f4768j) {
                        int iM870A = c0497k.m870A();
                        this.f4768j = iM870A == 172;
                        if (iM870A == 64 || iM870A == 65) {
                            boolean z10 = iM870A == 65;
                            this.f4766h = 1;
                            byte[] bArr = c0497k2.f1631a;
                            bArr[0] = -84;
                            bArr[1] = (byte) (z10 ? 65 : 64);
                            this.f4767i = 2;
                            break;
                        }
                    } else {
                        this.f4768j = c0497k.m870A() == 172;
                    }
                }
            } else if (i10 == 1) {
                byte[] bArr2 = c0497k2.f1631a;
                int iMin = Math.min(c0497k.m885a(), 16 - this.f4767i);
                c0497k.m892k(bArr2, this.f4767i, iMin);
                int i11 = this.f4767i + iMin;
                this.f4767i = i11;
                if (i11 == 16) {
                    C0495I c0495i = this.f4759a;
                    c0495i.m861m(0);
                    C8189c.b bVarM10712b = C8189c.m10712b(c0495i);
                    C25739r c25739r = this.f4770l;
                    int i12 = bVarM10712b.f28434a;
                    if (c25739r == null || 2 != c25739r.f88816G || i12 != c25739r.f88817H || !MimeTypes.AUDIO_AC4.equals(c25739r.f88847o)) {
                        C25739r.a aVar = new C25739r.a();
                        aVar.f88880a = this.f4764f;
                        aVar.f88892m = C25700A.m32069n(this.f4763e);
                        aVar.f88893n = C25700A.m32069n(MimeTypes.AUDIO_AC4);
                        aVar.f88864F = 2;
                        aVar.f88865G = i12;
                        aVar.f88883d = this.f4761c;
                        aVar.f88885f = this.f4762d;
                        C25739r c25739r2 = new C25739r(aVar);
                        this.f4770l = c25739r2;
                        this.f4765g.mo5385f(c25739r2);
                    }
                    this.f4771m = bVarM10712b.f28435b;
                    this.f4769k = (((long) bVarM10712b.f28436c) * 1000000) / ((long) this.f4770l.f88817H);
                    c0497k2.m883N(0);
                    this.f4765g.mo7219b(16, c0497k2);
                    this.f4766h = 2;
                }
            } else if (i10 == 2) {
                int iMin2 = Math.min(c0497k.m885a(), this.f4771m - this.f4767i);
                this.f4765g.mo7219b(iMin2, c0497k);
                int i13 = this.f4767i + iMin2;
                this.f4767i = i13;
                if (i13 == this.f4771m) {
                    C1255m.m2211y(this.f4772n != C16311C.TIME_UNSET);
                    this.f4765g.mo5384e(this.f4772n, 1, this.f4771m, 0, null);
                    this.f4772n += this.f4769k;
                    this.f4766h = 0;
                }
            }
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        cVar.m2611a();
        cVar.m2612b();
        this.f4764f = cVar.f4733e;
        cVar.m2612b();
        this.f4765g = interfaceC8202p.track(cVar.f4732d, 1);
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        this.f4772n = j10;
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        this.f4766h = 0;
        this.f4767i = 0;
        this.f4768j = false;
        this.f4772n = C16311C.TIME_UNSET;
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
    }
}
