package p562b4;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p258M5.C3624c;
import p434Uf.AbstractC6765E;
import p521Z3.C8175E;
import p521Z3.C8196j;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p924w4.C24299e;
import p924w4.C24309o;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: b4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9780b implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public final C0497K f35572a;

    /* JADX INFO: renamed from: b */
    public final b f35573b;

    /* JADX INFO: renamed from: c */
    public final boolean f35574c;

    /* JADX INFO: renamed from: d */
    public final C24299e f35575d;

    /* JADX INFO: renamed from: e */
    public int f35576e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8202p f35577f;

    /* JADX INFO: renamed from: g */
    public C9781c f35578g;

    /* JADX INFO: renamed from: h */
    public long f35579h;

    /* JADX INFO: renamed from: i */
    public C9783e[] f35580i;

    /* JADX INFO: renamed from: j */
    public long f35581j;

    /* JADX INFO: renamed from: k */
    public C9783e f35582k;

    /* JADX INFO: renamed from: l */
    public int f35583l;

    /* JADX INFO: renamed from: m */
    public long f35584m;

    /* JADX INFO: renamed from: n */
    public long f35585n;

    /* JADX INFO: renamed from: o */
    public int f35586o;

    /* JADX INFO: renamed from: p */
    public boolean f35587p;

    /* JADX INFO: renamed from: b4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC8176F {

        /* JADX INFO: renamed from: a */
        public final long f35588a;

        public a(long j10) {
            this.f35588a = j10;
        }

        @Override // p521Z3.InterfaceC8176F
        public final long getDurationUs() {
            return this.f35588a;
        }

        @Override // p521Z3.InterfaceC8176F
        public final InterfaceC8176F.a getSeekPoints(long j10) {
            C9780b c9780b = C9780b.this;
            InterfaceC8176F.a aVarM14086b = c9780b.f35580i[0].m14086b(j10);
            int i10 = 1;
            while (true) {
                C9783e[] c9783eArr = c9780b.f35580i;
                if (i10 >= c9783eArr.length) {
                    return aVarM14086b;
                }
                InterfaceC8176F.a aVarM14086b2 = c9783eArr[i10].m14086b(j10);
                if (aVarM14086b2.f28371a.f28377b < aVarM14086b.f28371a.f28377b) {
                    aVarM14086b = aVarM14086b2;
                }
                i10++;
            }
        }

        @Override // p521Z3.InterfaceC8176F
        public final boolean isSeekable() {
            return true;
        }
    }

    /* JADX INFO: renamed from: b4.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f35590a;

        /* JADX INFO: renamed from: b */
        public int f35591b;

        /* JADX INFO: renamed from: c */
        public int f35592c;
    }

    public C9780b(int i10, C24299e c24299e) {
        this.f35575d = c24299e;
        this.f35574c = (i10 & 1) == 0;
        this.f35572a = new C0497K(12);
        this.f35573b = new b();
        this.f35577f = new C3624c(4);
        this.f35580i = new C9783e[0];
        this.f35584m = -1L;
        this.f35585n = -1L;
        this.f35583l = -1;
        this.f35579h = C16311C.TIME_UNSET;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f35576e = 0;
        if (this.f35574c) {
            interfaceC8202p = new C24309o(interfaceC8202p, this.f35575d);
        }
        this.f35577f = interfaceC8202p;
        this.f35581j = -1L;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        C0497K c0497k = this.f35572a;
        ((C8196j) interfaceC8201o).peekFully(c0497k.f1631a, 0, 12, false);
        c0497k.m883N(0);
        if (c0497k.m896o() == 1179011410) {
            c0497k.m884O(4);
            if (c0497k.m896o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:177:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x010a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        boolean z10;
        C9783e c9783e;
        long j10;
        int i10;
        int i11;
        C9783e c9783e2;
        long j11 = this.f35581j;
        int i12 = 0;
        if (j11 != -1) {
            long j12 = ((C8196j) interfaceC8201o).f28489d;
            if (j11 < j12 || j11 > 262144 + j12) {
                c8175e.f28370a = j11;
                z10 = true;
            } else {
                ((C8196j) interfaceC8201o).m10730h((int) (j11 - j12), false);
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f35581j = -1L;
        if (z10) {
            return 1;
        }
        int i13 = this.f35576e;
        C9783e c9783e3 = null;
        int i14 = 4;
        b bVar = this.f35573b;
        int i15 = 2;
        C0497K c0497k = this.f35572a;
        switch (i13) {
            case 0:
                if (!mo2598b(interfaceC8201o)) {
                    throw C25701B.m32071a(null, "AVI Header List not found");
                }
                ((C8196j) interfaceC8201o).m10730h(12, false);
                this.f35576e = 1;
                return 0;
            case 1:
                ((C8196j) interfaceC8201o).readFully(c0497k.f1631a, 0, 12, false);
                c0497k.m883N(0);
                bVar.getClass();
                bVar.f35590a = c0497k.m896o();
                bVar.f35591b = c0497k.m896o();
                bVar.f35592c = 0;
                if (bVar.f35590a != 1414744396) {
                    throw C25701B.m32071a(null, "LIST expected, found: " + bVar.f35590a);
                }
                int iM896o = c0497k.m896o();
                bVar.f35592c = iM896o;
                if (iM896o == 1819436136) {
                    this.f35583l = bVar.f35591b;
                    this.f35576e = 2;
                    return 0;
                }
                throw C25701B.m32071a(null, "hdrl expected, found: " + bVar.f35592c);
            case 2:
                int i16 = this.f35583l - 4;
                C0497K c0497k2 = new C0497K(i16);
                ((C8196j) interfaceC8201o).readFully(c0497k2.f1631a, 0, i16, false);
                C9784f c9784fM14087b = C9784f.m14087b(1819436136, c0497k2);
                int i17 = c9784fM14087b.f35617b;
                if (i17 != 1819436136) {
                    throw C25701B.m32071a(null, "Unexpected header list type " + i17);
                }
                C9781c c9781c = (C9781c) c9784fM14087b.m14088a(C9781c.class);
                if (c9781c == null) {
                    throw C25701B.m32071a(null, "AviHeader not found");
                }
                this.f35578g = c9781c;
                this.f35579h = ((long) c9781c.f35595c) * ((long) c9781c.f35593a);
                ArrayList arrayList = new ArrayList();
                AbstractC6765E.b bVarListIterator = c9784fM14087b.f35616a.listIterator(0);
                int i18 = 0;
                while (bVarListIterator.hasNext()) {
                    InterfaceC9779a interfaceC9779a = (InterfaceC9779a) bVarListIterator.next();
                    if (interfaceC9779a.getType() == 1819440243) {
                        C9784f c9784f = (C9784f) interfaceC9779a;
                        int i19 = i18 + 1;
                        C9782d c9782d = (C9782d) c9784f.m14088a(C9782d.class);
                        C9785g c9785g = (C9785g) c9784f.m14088a(C9785g.class);
                        if (c9782d == null) {
                            C0550x.m1062g("Missing Stream Header");
                        } else if (c9785g == null) {
                            C0550x.m1062g("Missing Stream Format");
                        } else {
                            long j13 = c9782d.f35599d;
                            long j14 = ((long) c9782d.f35597b) * 1000000;
                            long j15 = c9782d.f35598c;
                            int i20 = C0519d0.f1713a;
                            long jM977V = C0519d0.m977V(j13, j14, j15, RoundingMode.DOWN);
                            C25739r c25739r = c9785g.f35618a;
                            C25739r.a aVarM32155a = c25739r.m32155a();
                            aVarM32155a.f88880a = Integer.toString(i18);
                            int i21 = c9782d.f35600e;
                            if (i21 != 0) {
                                aVarM32155a.f88894o = i21;
                            }
                            C9786h c9786h = (C9786h) c9784f.m14088a(C9786h.class);
                            if (c9786h != null) {
                                aVarM32155a.f88881b = c9786h.f35619a;
                            }
                            int iM32063h = C25700A.m32063h(c25739r.f88847o);
                            if (iM32063h == 1 || iM32063h == i15) {
                                InterfaceC8183M interfaceC8183MTrack = this.f35577f.track(i18, iM32063h);
                                interfaceC8183MTrack.mo5385f(new C25739r(aVarM32155a));
                                interfaceC8183MTrack.mo10697g(jM977V);
                                this.f35579h = Math.max(this.f35579h, jM977V);
                                c9783e = new C9783e(i18, c9782d, interfaceC8183MTrack);
                            }
                            if (c9783e != null) {
                                arrayList.add(c9783e);
                            }
                            i18 = i19;
                        }
                        c9783e = null;
                        if (c9783e != null) {
                            arrayList.add(c9783e);
                        }
                        i18 = i19;
                    }
                    i15 = 2;
                }
                this.f35580i = (C9783e[]) arrayList.toArray(new C9783e[0]);
                this.f35577f.endTracks();
                this.f35576e = 3;
                return 0;
            case 3:
                long j16 = this.f35584m;
                if (j16 != -1 && ((C8196j) interfaceC8201o).f28489d != j16) {
                    this.f35581j = j16;
                    return 0;
                }
                ((C8196j) interfaceC8201o).peekFully(c0497k.f1631a, 0, 12, false);
                C8196j c8196j = (C8196j) interfaceC8201o;
                c8196j.f28491f = 0;
                c0497k.m883N(0);
                bVar.getClass();
                bVar.f35590a = c0497k.m896o();
                bVar.f35591b = c0497k.m896o();
                bVar.f35592c = 0;
                int iM896o2 = c0497k.m896o();
                int i22 = bVar.f35590a;
                if (i22 == 1179011410) {
                    c8196j.m10730h(12, false);
                    return 0;
                }
                if (i22 != 1414744396 || iM896o2 != 1769369453) {
                    this.f35581j = c8196j.f28489d + ((long) bVar.f35591b) + 8;
                    return 0;
                }
                long j17 = c8196j.f28489d;
                this.f35584m = j17;
                this.f35585n = j17 + ((long) bVar.f35591b) + 8;
                if (!this.f35587p) {
                    C9781c c9781c2 = this.f35578g;
                    c9781c2.getClass();
                    if ((c9781c2.f35594b & 16) == 16) {
                        this.f35576e = 4;
                        this.f35581j = this.f35585n;
                        return 0;
                    }
                    this.f35577f.mo5365b(new InterfaceC8176F.b(this.f35579h));
                    this.f35587p = true;
                }
                this.f35581j = c8196j.f28489d + 12;
                this.f35576e = 6;
                return 0;
            case 4:
                ((C8196j) interfaceC8201o).readFully(c0497k.f1631a, 0, 8, false);
                c0497k.m883N(0);
                int iM896o3 = c0497k.m896o();
                int iM896o4 = c0497k.m896o();
                if (iM896o3 != 829973609) {
                    this.f35581j = ((C8196j) interfaceC8201o).f28489d + ((long) iM896o4);
                    return 0;
                }
                this.f35576e = 5;
                this.f35586o = iM896o4;
                return 0;
            case 5:
                C0497K c0497k3 = new C0497K(this.f35586o);
                ((C8196j) interfaceC8201o).readFully(c0497k3.f1631a, 0, this.f35586o, false);
                if (c0497k3.m885a() < 16) {
                    j10 = 0;
                } else {
                    int i23 = c0497k3.f1632b;
                    c0497k3.m884O(8);
                    long jM896o = c0497k3.m896o();
                    long j18 = this.f35584m;
                    j10 = jM896o > j18 ? 0L : j18 + 8;
                    c0497k3.m883N(i23);
                }
                while (c0497k3.m885a() >= 16) {
                    int iM896o5 = c0497k3.m896o();
                    int iM896o6 = c0497k3.m896o();
                    long jM896o2 = ((long) c0497k3.m896o()) + j10;
                    c0497k3.m884O(i14);
                    C9783e[] c9783eArr = this.f35580i;
                    int length = c9783eArr.length;
                    int i24 = i12;
                    while (true) {
                        if (i24 < length) {
                            c9783e2 = c9783eArr[i24];
                            i11 = i12;
                            if (c9783e2.f35604c != iM896o5 && c9783e2.f35605d != iM896o5) {
                                i24++;
                                i12 = i11;
                            }
                        } else {
                            i11 = i12;
                            c9783e2 = null;
                        }
                    }
                    if (c9783e2 != null) {
                        int i25 = (iM896o6 & 16) == 16 ? 1 : i11;
                        if (c9783e2.f35613l == -1) {
                            c9783e2.f35613l = jM896o2;
                        }
                        if (i25 != 0) {
                            if (c9783e2.f35612k == c9783e2.f35615n.length) {
                                long[] jArr = c9783e2.f35614m;
                                c9783e2.f35614m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                int[] iArr = c9783e2.f35615n;
                                c9783e2.f35615n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                            }
                            long[] jArr2 = c9783e2.f35614m;
                            int i26 = c9783e2.f35612k;
                            jArr2[i26] = jM896o2;
                            c9783e2.f35615n[i26] = c9783e2.f35611j;
                            c9783e2.f35612k = i26 + 1;
                        }
                        c9783e2.f35611j++;
                    }
                    i12 = i11;
                    i14 = 4;
                }
                int i27 = i12;
                C9783e[] c9783eArr2 = this.f35580i;
                int length2 = c9783eArr2.length;
                for (int i28 = i27; i28 < length2; i28++) {
                    C9783e c9783e4 = c9783eArr2[i28];
                    c9783e4.f35614m = Arrays.copyOf(c9783e4.f35614m, c9783e4.f35612k);
                    c9783e4.f35615n = Arrays.copyOf(c9783e4.f35615n, c9783e4.f35612k);
                    if ((c9783e4.f35604c & 1651965952) == 1651965952 && c9783e4.f35602a.f35601f != 0 && (i10 = c9783e4.f35612k) > 0) {
                        c9783e4.f35607f = i10;
                    }
                }
                this.f35587p = true;
                if (this.f35580i.length == 0) {
                    this.f35577f.mo5365b(new InterfaceC8176F.b(this.f35579h));
                } else {
                    this.f35577f.mo5365b(new a(this.f35579h));
                }
                this.f35576e = 6;
                this.f35581j = this.f35584m;
                return i27;
            case 6:
                if (((C8196j) interfaceC8201o).f28489d >= this.f35585n) {
                    return -1;
                }
                C9783e c9783e5 = this.f35582k;
                if (c9783e5 != null) {
                    int i29 = c9783e5.f35609h;
                    int iMo7218a = i29 - c9783e5.f35603b.mo7218a(interfaceC8201o, i29, false);
                    c9783e5.f35609h = iMo7218a;
                    boolean z11 = iMo7218a == 0;
                    if (z11) {
                        if (c9783e5.f35608g > 0) {
                            int i30 = c9783e5.f35610i;
                            c9783e5.f35603b.mo5384e((c9783e5.f35606e * ((long) i30)) / ((long) c9783e5.f35607f), Arrays.binarySearch(c9783e5.f35615n, i30) >= 0 ? 1 : 0, c9783e5.f35608g, 0, null);
                        }
                        c9783e5.f35610i++;
                    }
                    if (z11) {
                        this.f35582k = null;
                    }
                    return 0;
                }
                C8196j c8196j2 = (C8196j) interfaceC8201o;
                if ((c8196j2.f28489d & 1) == 1) {
                    c8196j2.m10730h(1, false);
                }
                c8196j2.peekFully(c0497k.f1631a, 0, 12, false);
                c0497k.m883N(0);
                int iM896o7 = c0497k.m896o();
                if (iM896o7 == 1414744396) {
                    c0497k.m883N(8);
                    c8196j2.m10730h(c0497k.m896o() == 1769369453 ? 12 : 8, false);
                    c8196j2.f28491f = 0;
                    return 0;
                }
                int iM896o8 = c0497k.m896o();
                if (iM896o7 == 1263424842) {
                    this.f35581j = c8196j2.f28489d + ((long) iM896o8) + 8;
                    return 0;
                }
                c8196j2.m10730h(8, false);
                c8196j2.f28491f = 0;
                for (C9783e c9783e6 : this.f35580i) {
                    if (c9783e6.f35604c == iM896o7 || c9783e6.f35605d == iM896o7) {
                        c9783e3 = c9783e6;
                        if (c9783e3 == null) {
                            this.f35581j = c8196j2.f28489d + ((long) iM896o8);
                            return 0;
                        }
                        c9783e3.f35608g = iM896o8;
                        c9783e3.f35609h = iM896o8;
                        this.f35582k = c9783e3;
                        return 0;
                    }
                }
                if (c9783e3 == null) {
                    this.f35581j = c8196j2.f28489d + ((long) iM896o8);
                    return 0;
                }
                c9783e3.f35608g = iM896o8;
                c9783e3.f35609h = iM896o8;
                this.f35582k = c9783e3;
                return 0;
            default:
                throw new AssertionError();
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        this.f35581j = -1L;
        this.f35582k = null;
        for (C9783e c9783e : this.f35580i) {
            if (c9783e.f35612k == 0) {
                c9783e.f35610i = 0;
            } else {
                c9783e.f35610i = c9783e.f35615n[C0519d0.m992f(c9783e.f35614m, j10, true)];
            }
        }
        if (j10 != 0) {
            this.f35576e = 6;
        } else if (this.f35580i.length == 0) {
            this.f35576e = 0;
        } else {
            this.f35576e = 3;
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
