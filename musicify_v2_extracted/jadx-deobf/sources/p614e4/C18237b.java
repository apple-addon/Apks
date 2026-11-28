package p614e4;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import p046C2.C0480f;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0519d0;
import p195J3.C2531w;
import p434Uf.AbstractC6765E;
import p521Z3.C8172B;
import p521Z3.C8175E;
import p521Z3.C8186P;
import p521Z3.C8196j;
import p521Z3.C8205s;
import p521Z3.C8206t;
import p521Z3.C8207u;
import p521Z3.C8208v;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p744l4.C20126a;
import p773n4.C20742g;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: e4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18237b implements InterfaceC8200n {

    /* JADX INFO: renamed from: e */
    public InterfaceC8202p f58618e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8183M f58619f;

    /* JADX INFO: renamed from: h */
    public C25747z f58621h;

    /* JADX INFO: renamed from: i */
    public C8208v f58622i;

    /* JADX INFO: renamed from: j */
    public int f58623j;

    /* JADX INFO: renamed from: k */
    public int f58624k;

    /* JADX INFO: renamed from: l */
    public C18236a f58625l;

    /* JADX INFO: renamed from: m */
    public int f58626m;

    /* JADX INFO: renamed from: n */
    public long f58627n;

    /* JADX INFO: renamed from: a */
    public final byte[] f58614a = new byte[42];

    /* JADX INFO: renamed from: b */
    public final C0497K f58615b = new C0497K(new byte[32768], 0);

    /* JADX INFO: renamed from: c */
    public final boolean f58616c = false;

    /* JADX INFO: renamed from: d */
    public final C8205s.a f58617d = new C8205s.a();

    /* JADX INFO: renamed from: g */
    public int f58620g = 0;

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f58618e = interfaceC8202p;
        this.f58619f = interfaceC8202p.track(0, 1);
        interfaceC8202p.endTracks();
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws Throwable {
        C8196j c8196j = (C8196j) interfaceC8201o;
        C25747z c25747zM10693a = new C8172B().m10693a(c8196j, C20742g.f67359c, 0);
        if (c25747zM10693a != null) {
            int length = c25747zM10693a.f89172a.length;
        }
        C0497K c0497k = new C0497K(4);
        c8196j.peekFully(c0497k.f1631a, 0, 4, false);
        return c0497k.m872C() == 1716281667;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws Throwable {
        C8208v c8208v;
        InterfaceC8176F bVar;
        long j10;
        boolean z10;
        long j11;
        boolean zM10743a;
        boolean z11 = true;
        int i10 = this.f58620g;
        C25747z c25747z = null;
        int i11 = 0;
        if (i10 == 0) {
            ((C8196j) interfaceC8201o).f28491f = 0;
            C8196j c8196j = (C8196j) interfaceC8201o;
            long peekPosition = c8196j.getPeekPosition();
            C25747z c25747zM10693a = new C8172B().m10693a(c8196j, !this.f58616c ? null : C20742g.f67359c, 0);
            if (c25747zM10693a != null && c25747zM10693a.f89172a.length != 0) {
                c25747z = c25747zM10693a;
            }
            c8196j.m10730h((int) (c8196j.getPeekPosition() - peekPosition), false);
            this.f58621h = c25747z;
            this.f58620g = 1;
            return 0;
        }
        byte[] bArr = this.f58614a;
        if (i10 == 1) {
            ((C8196j) interfaceC8201o).peekFully(bArr, 0, bArr.length, false);
            ((C8196j) interfaceC8201o).f28491f = 0;
            this.f58620g = 2;
            return 0;
        }
        int i12 = 3;
        if (i10 == 2) {
            C0497K c0497k = new C0497K(4);
            ((C8196j) interfaceC8201o).readFully(c0497k.f1631a, 0, 4, false);
            if (c0497k.m872C() != 1716281667) {
                throw C25701B.m32071a(null, "Failed to read FLAC stream marker.");
            }
            this.f58620g = 3;
            return 0;
        }
        int i13 = 7;
        if (i10 == 3) {
            ?? r10 = 0;
            C8208v c8208v2 = this.f58622i;
            boolean z12 = false;
            while (!z12) {
                ((C8196j) interfaceC8201o).f28491f = r10;
                byte[] bArr2 = new byte[4];
                C0495I c0495i = new C0495I(bArr2, 4);
                C8196j c8196j2 = (C8196j) interfaceC8201o;
                c8196j2.peekFully(bArr2, r10, 4, r10);
                boolean zM854f = c0495i.m854f();
                int iM855g = c0495i.m855g(i13);
                int iM855g2 = c0495i.m855g(24) + 4;
                if (iM855g == 0) {
                    byte[] bArr3 = new byte[38];
                    c8196j2.readFully(bArr3, r10, 38, r10);
                    c8208v2 = new C8208v(bArr3, 4);
                } else {
                    if (c8208v2 == null) {
                        throw new IllegalArgumentException();
                    }
                    if (iM855g == i12) {
                        C0497K c0497k2 = new C0497K(iM855g2);
                        c8196j2.readFully(c0497k2.f1631a, 0, iM855g2, false);
                        c8208v2 = new C8208v(c8208v2.f28521a, c8208v2.f28522b, c8208v2.f28523c, c8208v2.f28524d, c8208v2.f28525e, c8208v2.f28527g, c8208v2.f28528h, c8208v2.f28530j, C8206t.m10745a(c0497k2), c8208v2.f28532l);
                    } else {
                        C25747z c25747z2 = c8208v2.f28532l;
                        if (iM855g == 4) {
                            C0497K c0497k3 = new C0497K(iM855g2);
                            c8196j2.readFully(c0497k3.f1631a, 0, iM855g2, false);
                            c0497k3.m884O(4);
                            C25747z c25747zM10705b = C8186P.m10705b(Arrays.asList(C8186P.m10706c(c0497k3, false, false).f28406a));
                            if (c25747z2 != null) {
                                c25747zM10705b = c25747z2.m32177b(c25747zM10705b);
                            }
                            c8208v = new C8208v(c8208v2.f28521a, c8208v2.f28522b, c8208v2.f28523c, c8208v2.f28524d, c8208v2.f28525e, c8208v2.f28527g, c8208v2.f28528h, c8208v2.f28530j, c8208v2.f28531k, c25747zM10705b);
                        } else if (iM855g == 6) {
                            C0497K c0497k4 = new C0497K(iM855g2);
                            c8196j2.readFully(c0497k4.f1631a, 0, iM855g2, false);
                            c0497k4.m884O(4);
                            C25747z c25747z3 = new C25747z(AbstractC6765E.m9119E(C20126a.m26665b(c0497k4)));
                            if (c25747z2 != null) {
                                c25747z3 = c25747z2.m32177b(c25747z3);
                            }
                            c8208v = new C8208v(c8208v2.f28521a, c8208v2.f28522b, c8208v2.f28523c, c8208v2.f28524d, c8208v2.f28525e, c8208v2.f28527g, c8208v2.f28528h, c8208v2.f28530j, c8208v2.f28531k, c25747z3);
                        } else {
                            c8196j2.m10730h(iM855g2, false);
                        }
                        c8208v2 = c8208v;
                    }
                }
                int i14 = C0519d0.f1713a;
                this.f58622i = c8208v2;
                z12 = zM854f;
                r10 = 0;
                i12 = 3;
                i13 = 7;
            }
            this.f58622i.getClass();
            this.f58623j = Math.max(this.f58622i.f28523c, 6);
            C25739r c25739rM10749c = this.f58622i.m10749c(bArr, this.f58621h);
            InterfaceC8183M interfaceC8183M = this.f58619f;
            C25739r.a aVarM32155a = c25739rM10749c.m32155a();
            aVarM32155a.f88892m = C25700A.m32069n(MimeTypes.AUDIO_FLAC);
            C2531w.m4039a(aVarM32155a, interfaceC8183M);
            this.f58619f.mo10697g(this.f58622i.m10748b());
            this.f58620g = 4;
            return 0;
        }
        long j12 = 0;
        if (i10 == 4) {
            ((C8196j) interfaceC8201o).f28491f = 0;
            C0497K c0497k5 = new C0497K(2);
            C8196j c8196j3 = (C8196j) interfaceC8201o;
            c8196j3.peekFully(c0497k5.f1631a, 0, 2, false);
            int iM877H = c0497k5.m877H();
            if ((iM877H >> 2) != 16382) {
                c8196j3.f28491f = 0;
                throw C25701B.m32071a(null, "First frame does not start with sync code.");
            }
            c8196j3.f28491f = 0;
            this.f58624k = iM877H;
            InterfaceC8202p interfaceC8202p = this.f58618e;
            int i15 = C0519d0.f1713a;
            long j13 = c8196j3.f28489d;
            this.f58622i.getClass();
            C8208v c8208v3 = this.f58622i;
            C8208v.a aVar = c8208v3.f28531k;
            if (aVar == null || aVar.f28533a.length <= 0) {
                long j14 = c8196j3.f28488c;
                if (j14 == -1 || c8208v3.f28530j <= 0) {
                    i11 = 0;
                    bVar = new InterfaceC8176F.b(c8208v3.m10748b());
                } else {
                    int i16 = this.f58624k;
                    C0480f c0480f = new C0480f(c8208v3);
                    C18236a.a aVar2 = new C18236a.a(c8208v3, i16);
                    long jM10748b = c8208v3.m10748b();
                    int i17 = c8208v3.f28523c;
                    int i18 = c8208v3.f28524d;
                    if (i18 > 0) {
                        j10 = ((((long) i18) + ((long) i17)) / 2) + 1;
                    } else {
                        int i19 = c8208v3.f28522b;
                        int i20 = c8208v3.f28521a;
                        j10 = 64 + (((((i20 != i19 || i20 <= 0) ? 4096L : i20) * ((long) c8208v3.f28527g)) * ((long) c8208v3.f28528h)) / 8);
                    }
                    C18236a c18236a = new C18236a(c0480f, aVar2, jM10748b, c8208v3.f28530j, j13, j14, j10, Math.max(6, i17));
                    this.f58625l = c18236a;
                    bVar = c18236a.f28449a;
                }
            } else {
                bVar = new C8207u(c8208v3, j13);
                i11 = 0;
            }
            interfaceC8202p.mo5365b(bVar);
            this.f58620g = 5;
            return i11;
        }
        if (i10 != 5) {
            throw new IllegalStateException();
        }
        this.f58619f.getClass();
        this.f58622i.getClass();
        C18236a c18236a2 = this.f58625l;
        if (c18236a2 != null && c18236a2.f28451c != null) {
            return c18236a2.m10718a((C8196j) interfaceC8201o, c8175e);
        }
        if (this.f58627n == -1) {
            C8208v c8208v4 = this.f58622i;
            ((C8196j) interfaceC8201o).f28491f = 0;
            C8196j c8196j4 = (C8196j) interfaceC8201o;
            c8196j4.m10725c(1, false);
            byte[] bArr4 = new byte[1];
            c8196j4.peekFully(bArr4, 0, 1, false);
            boolean z13 = (bArr4[0] & 1) == 1;
            c8196j4.m10725c(2, false);
            i13 = z13 ? 7 : 6;
            C0497K c0497k6 = new C0497K(i13);
            byte[] bArr5 = c0497k6.f1631a;
            int i21 = 0;
            while (i21 < i13) {
                int iM10727e = c8196j4.m10727e(bArr5, i21, i13 - i21);
                if (iM10727e == -1) {
                    break;
                }
                i21 += iM10727e;
            }
            c0497k6.m882M(i21);
            c8196j4.f28491f = 0;
            try {
                long jM878I = c0497k6.m878I();
                if (!z13) {
                    jM878I *= (long) c8208v4.f28522b;
                }
                long j15 = c8208v4.f28530j;
                if (j15 == 0 || jM878I <= j15) {
                    j12 = jM878I;
                } else {
                    z11 = false;
                }
            } catch (NumberFormatException unused) {
            }
            if (!z11) {
                throw C25701B.m32071a(null, null);
            }
            this.f58627n = j12;
        } else {
            C0497K c0497k7 = this.f58615b;
            int i22 = c0497k7.f1633c;
            if (i22 < 32768) {
                int i23 = ((C8196j) interfaceC8201o).read(c0497k7.f1631a, i22, 32768 - i22);
                z10 = i23 == -1;
                if (!z10) {
                    c0497k7.m882M(i22 + i23);
                } else if (c0497k7.m885a() == 0) {
                    long j16 = this.f58627n * 1000000;
                    C8208v c8208v5 = this.f58622i;
                    int i24 = C0519d0.f1713a;
                    this.f58619f.mo5384e(j16 / ((long) c8208v5.f28525e), 1, this.f58626m, 0, null);
                    return -1;
                }
            } else {
                z10 = false;
            }
            int i25 = c0497k7.f1632b;
            int i26 = this.f58626m;
            int i27 = this.f58623j;
            if (i26 < i27) {
                c0497k7.m884O(Math.min(i27 - i26, c0497k7.m885a()));
            }
            this.f58622i.getClass();
            int i28 = c0497k7.f1632b;
            while (true) {
                int i29 = c0497k7.f1633c - 16;
                C8205s.a aVar3 = this.f58617d;
                if (i28 > i29) {
                    if (z10) {
                        while (true) {
                            int i30 = c0497k7.f1633c;
                            if (i28 <= i30 - this.f58623j) {
                                c0497k7.m883N(i28);
                                try {
                                    zM10743a = C8205s.m10743a(c0497k7, this.f58622i, this.f58624k, aVar3);
                                } catch (IndexOutOfBoundsException unused2) {
                                    zM10743a = false;
                                }
                                if (c0497k7.f1632b > c0497k7.f1633c) {
                                    zM10743a = false;
                                }
                                if (zM10743a) {
                                    c0497k7.m883N(i28);
                                    j11 = aVar3.f28518a;
                                    break;
                                }
                                i28++;
                            } else {
                                c0497k7.m883N(i30);
                            }
                        }
                    } else {
                        c0497k7.m883N(i28);
                    }
                    j11 = -1;
                    break;
                }
                c0497k7.m883N(i28);
                if (C8205s.m10743a(c0497k7, this.f58622i, this.f58624k, aVar3)) {
                    c0497k7.m883N(i28);
                    j11 = aVar3.f28518a;
                    break;
                }
                i28++;
            }
            int i31 = c0497k7.f1632b - i25;
            c0497k7.m883N(i25);
            this.f58619f.mo7219b(i31, c0497k7);
            int i32 = this.f58626m + i31;
            this.f58626m = i32;
            if (j11 != -1) {
                long j17 = this.f58627n * 1000000;
                C8208v c8208v6 = this.f58622i;
                int i33 = C0519d0.f1713a;
                this.f58619f.mo5384e(j17 / ((long) c8208v6.f28525e), 1, i32, 0, null);
                this.f58626m = 0;
                this.f58627n = j11;
            }
            int length = c0497k7.f1631a.length - c0497k7.f1633c;
            if (c0497k7.m885a() < 16 && length < 16) {
                int iM885a = c0497k7.m885a();
                byte[] bArr6 = c0497k7.f1631a;
                System.arraycopy(bArr6, c0497k7.f1632b, bArr6, 0, iM885a);
                c0497k7.m883N(0);
                c0497k7.m882M(iM885a);
            }
        }
        return 0;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f58620g = 0;
        } else {
            C18236a c18236a = this.f58625l;
            if (c18236a != null) {
                c18236a.m10719c(j11);
            }
        }
        this.f58627n = j11 != 0 ? -1L : 0L;
        this.f58626m = 0;
        this.f58615b.m880K(0);
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
