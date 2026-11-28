package p134G4;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import p047C3.C0495I;
import p047C3.C0497K;
import p112F3.C1255m;
import p521Z3.C8187a;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1536r implements InterfaceC1530l {

    /* JADX INFO: renamed from: a */
    public final String f4964a;

    /* JADX INFO: renamed from: b */
    public final int f4965b;

    /* JADX INFO: renamed from: c */
    public final C0497K f4966c;

    /* JADX INFO: renamed from: d */
    public final C0495I f4967d;

    /* JADX INFO: renamed from: e */
    public InterfaceC8183M f4968e;

    /* JADX INFO: renamed from: f */
    public String f4969f;

    /* JADX INFO: renamed from: g */
    public C25739r f4970g;

    /* JADX INFO: renamed from: h */
    public int f4971h;

    /* JADX INFO: renamed from: i */
    public int f4972i;

    /* JADX INFO: renamed from: j */
    public int f4973j;

    /* JADX INFO: renamed from: k */
    public int f4974k;

    /* JADX INFO: renamed from: l */
    public long f4975l;

    /* JADX INFO: renamed from: m */
    public boolean f4976m;

    /* JADX INFO: renamed from: n */
    public int f4977n;

    /* JADX INFO: renamed from: o */
    public int f4978o;

    /* JADX INFO: renamed from: p */
    public int f4979p;

    /* JADX INFO: renamed from: q */
    public boolean f4980q;

    /* JADX INFO: renamed from: r */
    public long f4981r;

    /* JADX INFO: renamed from: s */
    public int f4982s;

    /* JADX INFO: renamed from: t */
    public long f4983t;

    /* JADX INFO: renamed from: u */
    public int f4984u;

    /* JADX INFO: renamed from: v */
    public String f4985v;

    public C1536r(String str, int i10) {
        this.f4964a = str;
        this.f4965b = i10;
        C0497K c0497k = new C0497K(1024);
        this.f4966c = c0497k;
        byte[] bArr = c0497k.f1631a;
        this.f4967d = new C0495I(bArr, bArr.length);
        this.f4975l = C16311C.TIME_UNSET;
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: b */
    public final void mo2621b(C0497K c0497k) throws C25701B {
        int iM855g;
        boolean zM854f;
        this.f4968e.getClass();
        while (c0497k.m885a() > 0) {
            int i10 = this.f4971h;
            if (i10 != 0) {
                if (i10 != 1) {
                    C0497K c0497k2 = this.f4966c;
                    C0495I c0495i = this.f4967d;
                    if (i10 == 2) {
                        int iM870A = ((this.f4974k & (-225)) << 8) | c0497k.m870A();
                        this.f4973j = iM870A;
                        if (iM870A > c0497k2.f1631a.length) {
                            c0497k2.m880K(iM870A);
                            byte[] bArr = c0497k2.f1631a;
                            c0495i.getClass();
                            c0495i.m860l(bArr, bArr.length);
                        }
                        this.f4972i = 0;
                        this.f4971h = 3;
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException();
                        }
                        int iMin = Math.min(c0497k.m885a(), this.f4973j - this.f4972i);
                        c0497k.m892k(c0495i.f1623a, this.f4972i, iMin);
                        int i11 = this.f4972i + iMin;
                        this.f4972i = i11;
                        if (i11 == this.f4973j) {
                            c0495i.m861m(0);
                            if (c0495i.m854f()) {
                                if (this.f4976m) {
                                }
                                this.f4971h = 0;
                            } else {
                                this.f4976m = true;
                                int iM855g2 = c0495i.m855g(1);
                                int iM855g3 = iM855g2 == 1 ? c0495i.m855g(1) : 0;
                                this.f4977n = iM855g3;
                                if (iM855g3 != 0) {
                                    throw C25701B.m32071a(null, null);
                                }
                                if (iM855g2 == 1) {
                                    c0495i.m855g((c0495i.m855g(2) + 1) * 8);
                                }
                                if (!c0495i.m854f()) {
                                    throw C25701B.m32071a(null, null);
                                }
                                this.f4978o = c0495i.m855g(6);
                                int iM855g4 = c0495i.m855g(4);
                                int iM855g5 = c0495i.m855g(3);
                                if (iM855g4 != 0 || iM855g5 != 0) {
                                    throw C25701B.m32071a(null, null);
                                }
                                if (iM855g2 == 0) {
                                    int iM853e = c0495i.m853e();
                                    int iM850b = c0495i.m850b();
                                    C8187a.a aVarM10709b = C8187a.m10709b(c0495i, true);
                                    this.f4985v = aVarM10709b.f28419c;
                                    this.f4982s = aVarM10709b.f28417a;
                                    this.f4984u = aVarM10709b.f28418b;
                                    int iM850b2 = iM850b - c0495i.m850b();
                                    c0495i.m861m(iM853e);
                                    byte[] bArr2 = new byte[(iM850b2 + 7) / 8];
                                    c0495i.m856h(iM850b2, bArr2);
                                    C25739r.a aVar = new C25739r.a();
                                    aVar.f88880a = this.f4969f;
                                    aVar.f88892m = C25700A.m32069n("video/mp2t");
                                    aVar.f88893n = C25700A.m32069n(MimeTypes.AUDIO_AAC);
                                    aVar.f88889j = this.f4985v;
                                    aVar.f88864F = this.f4984u;
                                    aVar.f88865G = this.f4982s;
                                    aVar.f88896q = Collections.singletonList(bArr2);
                                    aVar.f88883d = this.f4964a;
                                    aVar.f88885f = this.f4965b;
                                    C25739r c25739r = new C25739r(aVar);
                                    if (!c25739r.equals(this.f4970g)) {
                                        this.f4970g = c25739r;
                                        this.f4983t = 1024000000 / ((long) c25739r.f88817H);
                                        this.f4968e.mo5385f(c25739r);
                                    }
                                } else {
                                    int iM855g6 = c0495i.m855g((c0495i.m855g(2) + 1) * 8);
                                    int iM850b3 = c0495i.m850b();
                                    C8187a.a aVarM10709b2 = C8187a.m10709b(c0495i, true);
                                    this.f4985v = aVarM10709b2.f28419c;
                                    this.f4982s = aVarM10709b2.f28417a;
                                    this.f4984u = aVarM10709b2.f28418b;
                                    c0495i.m863o(iM855g6 - (iM850b3 - c0495i.m850b()));
                                }
                                int iM855g7 = c0495i.m855g(3);
                                this.f4979p = iM855g7;
                                if (iM855g7 == 0) {
                                    c0495i.m863o(8);
                                } else if (iM855g7 == 1) {
                                    c0495i.m863o(9);
                                } else if (iM855g7 == 3 || iM855g7 == 4 || iM855g7 == 5) {
                                    c0495i.m863o(6);
                                } else {
                                    if (iM855g7 != 6 && iM855g7 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    c0495i.m863o(1);
                                }
                                boolean zM854f2 = c0495i.m854f();
                                this.f4980q = zM854f2;
                                this.f4981r = 0L;
                                if (zM854f2) {
                                    if (iM855g2 == 1) {
                                        this.f4981r = c0495i.m855g((c0495i.m855g(2) + 1) * 8);
                                    } else {
                                        do {
                                            zM854f = c0495i.m854f();
                                            this.f4981r = (this.f4981r << 8) + ((long) c0495i.m855g(8));
                                        } while (zM854f);
                                    }
                                }
                                if (c0495i.m854f()) {
                                    c0495i.m863o(8);
                                }
                            }
                            if (this.f4977n != 0) {
                                throw C25701B.m32071a(null, null);
                            }
                            if (this.f4978o != 0) {
                                throw C25701B.m32071a(null, null);
                            }
                            if (this.f4979p != 0) {
                                throw C25701B.m32071a(null, null);
                            }
                            int i12 = 0;
                            do {
                                iM855g = c0495i.m855g(8);
                                i12 += iM855g;
                            } while (iM855g == 255);
                            int iM853e2 = c0495i.m853e();
                            if ((iM853e2 & 7) == 0) {
                                c0497k2.m883N(iM853e2 >> 3);
                            } else {
                                c0495i.m856h(i12 * 8, c0497k2.f1631a);
                                c0497k2.m883N(0);
                            }
                            this.f4968e.mo7219b(i12, c0497k2);
                            C1255m.m2211y(this.f4975l != C16311C.TIME_UNSET);
                            this.f4968e.mo5384e(this.f4975l, 1, i12, 0, null);
                            this.f4975l += this.f4983t;
                            if (this.f4980q) {
                                c0495i.m863o((int) this.f4981r);
                            }
                            this.f4971h = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iM870A2 = c0497k.m870A();
                    if ((iM870A2 & 224) == 224) {
                        this.f4974k = iM870A2;
                        this.f4971h = 2;
                    } else if (iM870A2 != 86) {
                        this.f4971h = 0;
                    }
                }
            } else if (c0497k.m870A() == 86) {
                this.f4971h = 1;
            }
        }
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: d */
    public final void mo2623d(InterfaceC8202p interfaceC8202p, InterfaceC1515K.c cVar) {
        cVar.m2611a();
        cVar.m2612b();
        this.f4968e = interfaceC8202p.track(cVar.f4732d, 1);
        cVar.m2612b();
        this.f4969f = cVar.f4733e;
    }

    @Override // p134G4.InterfaceC1530l
    public final void packetStarted(long j10, int i10) {
        this.f4975l = j10;
    }

    @Override // p134G4.InterfaceC1530l
    public final void seek() {
        this.f4971h = 0;
        this.f4975l = C16311C.TIME_UNSET;
        this.f4976m = false;
    }

    @Override // p134G4.InterfaceC1530l
    /* JADX INFO: renamed from: c */
    public final void mo2622c(boolean z10) {
    }
}
