package p028b4;

import C3.C1005x;
import C3.K;
import C3.d0;
import M5.C1643c;
import Z3.C2802j;
import Z3.E;
import Z3.F;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.M;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import p450w4.e;
import p450w4.o;
import p509z3.A;
import p509z3.B;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f35028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0417b f35029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f35031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC2808p f35033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f35034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f35035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e[] f35036i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f35037j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f35038k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f35039m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f35040n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f35041o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f35042p;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f35043a;

        public a(long j10) {
            this.f35043a = j10;
        }

        @Override // Z3.F
        public final long getDurationUs() {
            return this.f35043a;
        }

        @Override // Z3.F
        public final F.a getSeekPoints(long j10) {
            b bVar = b.this;
            F.a aVarB = bVar.f35036i[0].b(j10);
            int i10 = 1;
            while (true) {
                e[] eVarArr = bVar.f35036i;
                if (i10 >= eVarArr.length) {
                    return aVarB;
                }
                F.a aVarB2 = eVarArr[i10].b(j10);
                if (aVarB2.f27975a.f27981b < aVarB.f27975a.f27981b) {
                    aVarB = aVarB2;
                }
                i10++;
            }
        }

        @Override // Z3.F
        public final boolean isSeekable() {
            return true;
        }
    }

    /* JADX INFO: renamed from: b4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0417b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f35045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f35046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f35047c;
    }

    public b(int i10, e eVar) {
        this.f35031d = eVar;
        this.f35030c = (i10 & 1) == 0;
        this.f35028a = new K(12);
        this.f35029b = new C0417b();
        this.f35033f = new C1643c(4);
        this.f35036i = new e[0];
        this.f35039m = -1L;
        this.f35040n = -1L;
        this.l = -1;
        this.f35035h = C.TIME_UNSET;
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f35032e = 0;
        if (this.f35030c) {
            interfaceC2808p = new o(interfaceC2808p, this.f35031d);
        }
        this.f35033f = interfaceC2808p;
        this.f35037j = -1L;
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        K k10 = this.f35028a;
        ((C2802j) interfaceC2807o).peekFully(k10.f1638a, 0, 12, false);
        k10.N(0);
        if (k10.o() == 1179011410) {
            k10.O(4);
            if (k10.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:177:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x010a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        boolean z10;
        e eVar;
        long j10;
        int i10;
        int i11;
        e eVar2;
        long j11 = this.f35037j;
        int i12 = 0;
        if (j11 != -1) {
            long j12 = ((C2802j) interfaceC2807o).f28092d;
            if (j11 < j12 || j11 > 262144 + j12) {
                e10.f27974a = j11;
                z10 = true;
            } else {
                ((C2802j) interfaceC2807o).h((int) (j11 - j12), false);
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f35037j = -1L;
        if (z10) {
            return 1;
        }
        int i13 = this.f35032e;
        e eVar3 = null;
        int i14 = 4;
        C0417b c0417b = this.f35029b;
        int i15 = 2;
        K k10 = this.f35028a;
        switch (i13) {
            case 0:
                if (!b(interfaceC2807o)) {
                    throw B.a(null, "AVI Header List not found");
                }
                ((C2802j) interfaceC2807o).h(12, false);
                this.f35032e = 1;
                return 0;
            case 1:
                ((C2802j) interfaceC2807o).readFully(k10.f1638a, 0, 12, false);
                k10.N(0);
                c0417b.getClass();
                c0417b.f35045a = k10.o();
                c0417b.f35046b = k10.o();
                c0417b.f35047c = 0;
                if (c0417b.f35045a != 1414744396) {
                    throw B.a(null, "LIST expected, found: " + c0417b.f35045a);
                }
                int iO = k10.o();
                c0417b.f35047c = iO;
                if (iO == 1819436136) {
                    this.l = c0417b.f35046b;
                    this.f35032e = 2;
                    return 0;
                }
                throw B.a(null, "hdrl expected, found: " + c0417b.f35047c);
            case 2:
                int i16 = this.l - 4;
                K k11 = new K(i16);
                ((C2802j) interfaceC2807o).readFully(k11.f1638a, 0, i16, false);
                f fVarB = f.b(1819436136, k11);
                int i17 = fVarB.f35071b;
                if (i17 != 1819436136) {
                    throw B.a(null, "Unexpected header list type " + i17);
                }
                c cVar = (c) fVarB.a(c.class);
                if (cVar == null) {
                    throw B.a(null, "AviHeader not found");
                }
                this.f35034g = cVar;
                this.f35035h = ((long) cVar.f35050c) * ((long) cVar.f35048a);
                ArrayList arrayList = new ArrayList();
                Uf.E.b bVarListIterator = fVarB.f35070a.listIterator(0);
                int i18 = 0;
                while (bVarListIterator.hasNext()) {
                    p028b4.a aVar = (p028b4.a) bVarListIterator.next();
                    if (aVar.getType() == 1819440243) {
                        f fVar = (f) aVar;
                        int i19 = i18 + 1;
                        d dVar = (d) fVar.a(d.class);
                        g gVar = (g) fVar.a(g.class);
                        if (dVar == null) {
                            C1005x.g("Missing Stream Header");
                        } else if (gVar == null) {
                            C1005x.g("Missing Stream Format");
                        } else {
                            long j13 = dVar.f35054d;
                            long j14 = ((long) dVar.f35052b) * 1000000;
                            long j15 = dVar.f35053c;
                            int i20 = d0.f1720a;
                            long jV = d0.V(j13, j14, j15, RoundingMode.DOWN);
                            r rVar = gVar.f35072a;
                            r.a aVarA = rVar.a();
                            aVarA.f86947a = Integer.toString(i18);
                            int i21 = dVar.f35055e;
                            if (i21 != 0) {
                                aVarA.f86960o = i21;
                            }
                            h hVar = (h) fVar.a(h.class);
                            if (hVar != null) {
                                aVarA.f86948b = hVar.f35073a;
                            }
                            int iH = A.h(rVar.f86915o);
                            if (iH == 1 || iH == i15) {
                                M mTrack = this.f35033f.track(i18, iH);
                                mTrack.f(new r(aVarA));
                                mTrack.g(jV);
                                this.f35035h = Math.max(this.f35035h, jV);
                                eVar = new e(i18, dVar, mTrack);
                            }
                            if (eVar != null) {
                                arrayList.add(eVar);
                            }
                            i18 = i19;
                        }
                        eVar = null;
                        if (eVar != null) {
                            arrayList.add(eVar);
                        }
                        i18 = i19;
                    }
                    i15 = 2;
                }
                this.f35036i = (e[]) arrayList.toArray(new e[0]);
                this.f35033f.endTracks();
                this.f35032e = 3;
                return 0;
            case 3:
                long j16 = this.f35039m;
                if (j16 != -1 && ((C2802j) interfaceC2807o).f28092d != j16) {
                    this.f35037j = j16;
                    return 0;
                }
                ((C2802j) interfaceC2807o).peekFully(k10.f1638a, 0, 12, false);
                C2802j c2802j = (C2802j) interfaceC2807o;
                c2802j.f28094f = 0;
                k10.N(0);
                c0417b.getClass();
                c0417b.f35045a = k10.o();
                c0417b.f35046b = k10.o();
                c0417b.f35047c = 0;
                int iO2 = k10.o();
                int i22 = c0417b.f35045a;
                if (i22 == 1179011410) {
                    c2802j.h(12, false);
                    return 0;
                }
                if (i22 != 1414744396 || iO2 != 1769369453) {
                    this.f35037j = c2802j.f28092d + ((long) c0417b.f35046b) + 8;
                    return 0;
                }
                long j17 = c2802j.f28092d;
                this.f35039m = j17;
                this.f35040n = j17 + ((long) c0417b.f35046b) + 8;
                if (!this.f35042p) {
                    c cVar2 = this.f35034g;
                    cVar2.getClass();
                    if ((cVar2.f35049b & 16) == 16) {
                        this.f35032e = 4;
                        this.f35037j = this.f35040n;
                        return 0;
                    }
                    this.f35033f.b(new F.b(this.f35035h));
                    this.f35042p = true;
                }
                this.f35037j = c2802j.f28092d + 12;
                this.f35032e = 6;
                return 0;
            case 4:
                ((C2802j) interfaceC2807o).readFully(k10.f1638a, 0, 8, false);
                k10.N(0);
                int iO3 = k10.o();
                int iO4 = k10.o();
                if (iO3 != 829973609) {
                    this.f35037j = ((C2802j) interfaceC2807o).f28092d + ((long) iO4);
                    return 0;
                }
                this.f35032e = 5;
                this.f35041o = iO4;
                return 0;
            case 5:
                K k12 = new K(this.f35041o);
                ((C2802j) interfaceC2807o).readFully(k12.f1638a, 0, this.f35041o, false);
                if (k12.a() < 16) {
                    j10 = 0;
                } else {
                    int i23 = k12.f1639b;
                    k12.O(8);
                    long jO = k12.o();
                    long j18 = this.f35039m;
                    j10 = jO > j18 ? 0L : j18 + 8;
                    k12.N(i23);
                }
                while (k12.a() >= 16) {
                    int iO5 = k12.o();
                    int iO6 = k12.o();
                    long jO2 = ((long) k12.o()) + j10;
                    k12.O(i14);
                    e[] eVarArr = this.f35036i;
                    int length = eVarArr.length;
                    int i24 = i12;
                    while (true) {
                        if (i24 < length) {
                            eVar2 = eVarArr[i24];
                            i11 = i12;
                            if (eVar2.f35059c != iO5 && eVar2.f35060d != iO5) {
                                i24++;
                                i12 = i11;
                            }
                        } else {
                            i11 = i12;
                            eVar2 = null;
                        }
                    }
                    if (eVar2 != null) {
                        int i25 = (iO6 & 16) == 16 ? 1 : i11;
                        if (eVar2.l == -1) {
                            eVar2.l = jO2;
                        }
                        if (i25 != 0) {
                            if (eVar2.f35067k == eVar2.f35069n.length) {
                                long[] jArr = eVar2.f35068m;
                                eVar2.f35068m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                int[] iArr = eVar2.f35069n;
                                eVar2.f35069n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                            }
                            long[] jArr2 = eVar2.f35068m;
                            int i26 = eVar2.f35067k;
                            jArr2[i26] = jO2;
                            eVar2.f35069n[i26] = eVar2.f35066j;
                            eVar2.f35067k = i26 + 1;
                        }
                        eVar2.f35066j++;
                    }
                    i12 = i11;
                    i14 = 4;
                }
                int i27 = i12;
                e[] eVarArr2 = this.f35036i;
                int length2 = eVarArr2.length;
                for (int i28 = i27; i28 < length2; i28++) {
                    e eVar4 = eVarArr2[i28];
                    eVar4.f35068m = Arrays.copyOf(eVar4.f35068m, eVar4.f35067k);
                    eVar4.f35069n = Arrays.copyOf(eVar4.f35069n, eVar4.f35067k);
                    if ((eVar4.f35059c & 1651965952) == 1651965952 && eVar4.f35057a.f35056f != 0 && (i10 = eVar4.f35067k) > 0) {
                        eVar4.f35062f = i10;
                    }
                }
                this.f35042p = true;
                if (this.f35036i.length == 0) {
                    this.f35033f.b(new F.b(this.f35035h));
                } else {
                    this.f35033f.b(new a(this.f35035h));
                }
                this.f35032e = 6;
                this.f35037j = this.f35039m;
                return i27;
            case 6:
                if (((C2802j) interfaceC2807o).f28092d >= this.f35040n) {
                    return -1;
                }
                e eVar5 = this.f35038k;
                if (eVar5 != null) {
                    int i29 = eVar5.f35064h;
                    int iA = i29 - eVar5.f35058b.a(interfaceC2807o, i29, false);
                    eVar5.f35064h = iA;
                    boolean z11 = iA == 0;
                    if (z11) {
                        if (eVar5.f35063g > 0) {
                            int i30 = eVar5.f35065i;
                            eVar5.f35058b.e((eVar5.f35061e * ((long) i30)) / ((long) eVar5.f35062f), Arrays.binarySearch(eVar5.f35069n, i30) >= 0 ? 1 : 0, eVar5.f35063g, 0, null);
                        }
                        eVar5.f35065i++;
                    }
                    if (z11) {
                        this.f35038k = null;
                    }
                    return 0;
                }
                C2802j c2802j2 = (C2802j) interfaceC2807o;
                if ((c2802j2.f28092d & 1) == 1) {
                    c2802j2.h(1, false);
                }
                c2802j2.peekFully(k10.f1638a, 0, 12, false);
                k10.N(0);
                int iO7 = k10.o();
                if (iO7 == 1414744396) {
                    k10.N(8);
                    c2802j2.h(k10.o() == 1769369453 ? 12 : 8, false);
                    c2802j2.f28094f = 0;
                    return 0;
                }
                int iO8 = k10.o();
                if (iO7 == 1263424842) {
                    this.f35037j = c2802j2.f28092d + ((long) iO8) + 8;
                    return 0;
                }
                c2802j2.h(8, false);
                c2802j2.f28094f = 0;
                for (e eVar6 : this.f35036i) {
                    if (eVar6.f35059c == iO7 || eVar6.f35060d == iO7) {
                        eVar3 = eVar6;
                        if (eVar3 == null) {
                            this.f35037j = c2802j2.f28092d + ((long) iO8);
                            return 0;
                        }
                        eVar3.f35063g = iO8;
                        eVar3.f35064h = iO8;
                        this.f35038k = eVar3;
                        return 0;
                    }
                }
                if (eVar3 == null) {
                    this.f35037j = c2802j2.f28092d + ((long) iO8);
                    return 0;
                }
                eVar3.f35063g = iO8;
                eVar3.f35064h = iO8;
                this.f35038k = eVar3;
                return 0;
            default:
                throw new AssertionError();
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        this.f35037j = -1L;
        this.f35038k = null;
        for (e eVar : this.f35036i) {
            if (eVar.f35067k == 0) {
                eVar.f35065i = 0;
            } else {
                eVar.f35065i = eVar.f35069n[d0.f(eVar.f35068m, j10, true)];
            }
        }
        if (j10 != 0) {
            this.f35032e = 6;
        } else if (this.f35036i.length == 0) {
            this.f35032e = 0;
        } else {
            this.f35032e = 3;
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
