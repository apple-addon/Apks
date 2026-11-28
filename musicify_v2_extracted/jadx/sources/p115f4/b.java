package p115f4;

import C3.I;
import C3.K;
import F9.c;
import J3.C1365w;
import Z3.C2793a;
import Z3.C2796d;
import Z3.C2802j;
import Z3.C2804l;
import Z3.E;
import Z3.F;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.M;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p509z3.A;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f57876a = new K(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f57877b = new K(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K f57878c = new K(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K f57879d = new K();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f57880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC2808p f57881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f57883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f57884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f57885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f57886k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f57887m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f57888n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f57889o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e f57890p;

    public b() {
        c cVar = new c(new C2804l());
        cVar.f57891b = C.TIME_UNSET;
        cVar.f57892c = new long[0];
        cVar.f57893d = new long[0];
        this.f57880e = cVar;
        this.f57882g = 1;
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f57881f = interfaceC2808p;
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        K k10 = this.f57876a;
        C2802j c2802j = (C2802j) interfaceC2807o;
        c2802j.peekFully(k10.f1638a, 0, 3, false);
        k10.N(0);
        if (k10.D() == 4607062) {
            c2802j.peekFully(k10.f1638a, 0, 2, false);
            k10.N(0);
            if ((k10.H() & BR.isSeeAllInvisible) == 0) {
                c2802j.peekFully(k10.f1638a, 0, 4, false);
                k10.N(0);
                int iM = k10.m();
                c2802j.f28094f = 0;
                c2802j.c(iM, false);
                c2802j.peekFully(k10.f1638a, 0, 4, false);
                k10.N(0);
                if (k10.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x029f  */
    /* JADX WARN: Code duplicated, block: B:102:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:145:0x039f  */
    /* JADX WARN: Code duplicated, block: B:146:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:184:0x03ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0170  */
    /* JADX WARN: Code duplicated, block: B:95:0x028a  */
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        long j10;
        long j11;
        int i10;
        long j12;
        boolean z10;
        boolean z11;
        long j13;
        this.f57881f.getClass();
        while (true) {
            int i11 = this.f57882g;
            if (i11 == 1) {
                K k10 = this.f57877b;
                if (!((C2802j) interfaceC2807o).readFully(k10.f1638a, 0, 9, true)) {
                    return -1;
                }
                k10.N(0);
                k10.O(4);
                int iA = k10.A();
                boolean z12 = (iA & 4) != 0;
                boolean z13 = (iA & 1) != 0;
                if (z12 && this.f57889o == null) {
                    this.f57889o = new a(this.f57881f.track(8, 1));
                }
                if (z13 && this.f57890p == null) {
                    this.f57890p = new e(this.f57881f.track(9, 2));
                }
                this.f57881f.endTracks();
                this.f57885j = k10.m() - 5;
                this.f57882g = 2;
            } else if (i11 == 2) {
                ((C2802j) interfaceC2807o).h(this.f57885j, false);
                this.f57885j = 0;
                this.f57882g = 3;
            } else if (i11 == 3) {
                K k11 = this.f57878c;
                if (!((C2802j) interfaceC2807o).readFully(k11.f1638a, 0, 11, true)) {
                    return -1;
                }
                k11.N(0);
                this.f57886k = k11.A();
                this.l = k11.D();
                this.f57887m = k11.D();
                this.f57887m = (((long) (k11.A() << 24)) | this.f57887m) * 1000;
                k11.O(3);
                this.f57882g = 4;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException();
                }
                boolean z14 = this.f57883h;
                c cVar = this.f57880e;
                if (z14) {
                    j10 = this.f57884i + this.f57887m;
                } else {
                    if (cVar.f57891b == C.TIME_UNSET) {
                        j11 = 0;
                    } else {
                        j10 = this.f57887m;
                    }
                    i10 = this.f57886k;
                    if (i10 == 8 || this.f57889o == null) {
                        if (i10 == 9 || this.f57890p == null) {
                            j12 = -9223372036854775807L;
                            if (i10 == 18 || this.f57888n) {
                                ((C2802j) interfaceC2807o).h(this.l, false);
                                z10 = false;
                                z11 = false;
                            } else {
                                K kF = f((C2802j) interfaceC2807o);
                                cVar.getClass();
                                cVar.getClass();
                                if (kF.A() == 2 && "onMetaData".equals(c.c(kF)) && kF.a() != 0 && kF.A() == 8) {
                                    HashMap<String, Object> mapB = c.b(kF);
                                    Object obj = mapB.get("duration");
                                    double d10 = 1000000.0d;
                                    if (obj instanceof Double) {
                                        double dDoubleValue = ((Double) obj).doubleValue();
                                        if (dDoubleValue > 0.0d) {
                                            cVar.f57891b = (long) (dDoubleValue * 1000000.0d);
                                        }
                                    }
                                    Object obj2 = mapB.get("keyframes");
                                    if (obj2 instanceof Map) {
                                        Map map = (Map) obj2;
                                        Object obj3 = map.get("filepositions");
                                        Object obj4 = map.get("times");
                                        if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                            List list = (List) obj3;
                                            List list2 = (List) obj4;
                                            int size = list2.size();
                                            cVar.f57892c = new long[size];
                                            cVar.f57893d = new long[size];
                                            int i12 = 0;
                                            while (i12 < size) {
                                                Object obj5 = list.get(i12);
                                                Object obj6 = list2.get(i12);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    cVar.f57892c = new long[0];
                                                    cVar.f57893d = new long[0];
                                                    break;
                                                }
                                                double d11 = d10;
                                                cVar.f57892c[i12] = (long) (((Double) obj6).doubleValue() * d11);
                                                cVar.f57893d[i12] = ((Double) obj5).longValue();
                                                i12++;
                                                d10 = d11;
                                            }
                                        }
                                    }
                                }
                                long j14 = cVar.f57891b;
                                if (j14 != C.TIME_UNSET) {
                                    this.f57881f.b(new Z3.C(j14, cVar.f57893d, cVar.f57892c));
                                    this.f57888n = true;
                                }
                            }
                        } else {
                            if (!this.f57888n) {
                                this.f57881f.b(new F.b(C.TIME_UNSET));
                                this.f57888n = true;
                            }
                            e eVar = this.f57890p;
                            K kF2 = f((C2802j) interfaceC2807o);
                            eVar.getClass();
                            int iA2 = kF2.A();
                            int i13 = (iA2 >> 4) & 15;
                            int i14 = iA2 & 15;
                            if (i14 != 7) {
                                throw new d.a(c.a(i14, "Video format not supported: "));
                            }
                            eVar.f57900g = i13;
                            if (i13 != 5) {
                                int iA3 = kF2.A();
                                kF2.f(3);
                                byte[] bArr = kF2.f1638a;
                                int i15 = kF2.f1639b;
                                int i16 = i15 + 1;
                                kF2.f1639b = i16;
                                int i17 = ((bArr[i15] & 255) << 24) >> 8;
                                j12 = -9223372036854775807L;
                                int i18 = i15 + 2;
                                kF2.f1639b = i18;
                                int i19 = ((bArr[i16] & 255) << 8) | i17;
                                kF2.f1639b = i15 + 3;
                                long j15 = (((long) ((bArr[i18] & 255) | i19)) * 1000) + j11;
                                boolean z15 = true;
                                M m10 = eVar.f57894a;
                                if (iA3 != 0 || eVar.f57898e) {
                                    if (iA3 == 1 && eVar.f57898e) {
                                        int i20 = eVar.f57900g == 1 ? 1 : 0;
                                        if (eVar.f57899f || i20 != 0) {
                                            K k12 = eVar.f57896c;
                                            byte[] bArr2 = k12.f1638a;
                                            bArr2[0] = 0;
                                            bArr2[1] = 0;
                                            bArr2[2] = 0;
                                            int i21 = 4 - eVar.f57897d;
                                            int i22 = 0;
                                            while (kF2.a() > 0) {
                                                kF2.k(k12.f1638a, i21, eVar.f57897d);
                                                k12.N(0);
                                                int iE = k12.E();
                                                K k13 = eVar.f57895b;
                                                k13.N(0);
                                                m10.b(4, k13);
                                                m10.b(iE, kF2);
                                                i22 = i22 + 4 + iE;
                                            }
                                            eVar.f57894a.e(j15, i20, i22, 0, null);
                                            eVar.f57899f = true;
                                        }
                                    }
                                    if (z15) {
                                        z11 = true;
                                    }
                                    z10 = true;
                                } else {
                                    byte[] bArr3 = new byte[kF2.a()];
                                    K k14 = new K(bArr3);
                                    kF2.k(bArr3, 0, kF2.a());
                                    C2796d c2796dA = C2796d.a(k14);
                                    eVar.f57897d = c2796dA.f28042b;
                                    r.a aVar = new r.a();
                                    aVar.f86958m = A.n("video/x-flv");
                                    aVar.f86959n = A.n(MimeTypes.VIDEO_H264);
                                    aVar.f86956j = c2796dA.l;
                                    aVar.f86966u = c2796dA.f28043c;
                                    aVar.f86967v = c2796dA.f28044d;
                                    aVar.f86926A = c2796dA.f28051k;
                                    aVar.f86962q = c2796dA.f28041a;
                                    C1365w.a(aVar, m10);
                                    eVar.f57898e = true;
                                }
                                z15 = false;
                                if (z15) {
                                    z11 = true;
                                }
                                z10 = true;
                            } else {
                                j12 = -9223372036854775807L;
                            }
                        }
                        z11 = false;
                        z10 = true;
                    } else {
                        if (!this.f57888n) {
                            this.f57881f.b(new F.b(C.TIME_UNSET));
                            this.f57888n = true;
                        }
                        a aVar2 = this.f57889o;
                        K kF3 = f((C2802j) interfaceC2807o);
                        if (aVar2.f57873b) {
                            kF3.O(1);
                        } else {
                            int iA4 = kF3.A();
                            int i23 = (iA4 >> 4) & 15;
                            aVar2.f57875d = i23;
                            M m11 = aVar2.f57894a;
                            if (i23 == 2) {
                                int i24 = a.f57872e[(iA4 >> 2) & 3];
                                r.a aVar3 = new r.a();
                                aVar3.f86958m = A.n("video/x-flv");
                                aVar3.f86959n = A.n(MimeTypes.AUDIO_MPEG);
                                aVar3.f86931F = 1;
                                aVar3.f86932G = i24;
                                C1365w.a(aVar3, m11);
                                aVar2.f57874c = true;
                            } else if (i23 == 7 || i23 == 8) {
                                String str = i23 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW;
                                r.a aVar4 = new r.a();
                                aVar4.f86958m = A.n("video/x-flv");
                                aVar4.f86959n = A.n(str);
                                aVar4.f86931F = 1;
                                aVar4.f86932G = 8000;
                                C1365w.a(aVar4, m11);
                                aVar2.f57874c = true;
                            } else if (i23 != 10) {
                                throw new d.a("Audio format not supported: " + aVar2.f57875d);
                            }
                            aVar2.f57873b = true;
                        }
                        int i25 = aVar2.f57875d;
                        M m12 = aVar2.f57894a;
                        z11 = true;
                        if (i25 == 2) {
                            int iA5 = kF3.a();
                            m12.b(iA5, kF3);
                            aVar2.f57894a.e(j11, 1, iA5, 0, null);
                        } else {
                            int iA6 = kF3.A();
                            if (iA6 == 0 && !aVar2.f57874c) {
                                int iA7 = kF3.a();
                                byte[] bArr4 = new byte[iA7];
                                kF3.k(bArr4, 0, iA7);
                                C2793a.C0310a c0310aB = C2793a.b(new I(bArr4, iA7), false);
                                r.a aVar5 = new r.a();
                                aVar5.f86958m = A.n("video/x-flv");
                                aVar5.f86959n = A.n(MimeTypes.AUDIO_AAC);
                                aVar5.f86956j = c0310aB.f28023c;
                                aVar5.f86931F = c0310aB.f28022b;
                                aVar5.f86932G = c0310aB.f28021a;
                                aVar5.f86962q = Collections.singletonList(bArr4);
                                C1365w.a(aVar5, m12);
                                aVar2.f57874c = true;
                            } else if (aVar2.f57875d != 10 || iA6 == 1) {
                                int iA8 = kF3.a();
                                m12.b(iA8, kF3);
                                aVar2.f57894a.e(j11, 1, iA8, 0, null);
                            }
                            z11 = false;
                        }
                        z10 = true;
                        j12 = -9223372036854775807L;
                    }
                    if (!this.f57883h && z11) {
                        this.f57883h = true;
                        if (cVar.f57891b == j12) {
                            j13 = -this.f57887m;
                        } else {
                            j13 = 0;
                        }
                        this.f57884i = j13;
                    }
                    this.f57885j = 4;
                    this.f57882g = 2;
                    if (z10) {
                        return 0;
                    }
                }
                j11 = j10;
                i10 = this.f57886k;
                if (i10 == 8) {
                    if (i10 == 9) {
                        j12 = -9223372036854775807L;
                        if (i10 == 18) {
                        }
                        ((C2802j) interfaceC2807o).h(this.l, false);
                        z10 = false;
                        z11 = false;
                    } else {
                        j12 = -9223372036854775807L;
                        if (i10 == 18) {
                        }
                        ((C2802j) interfaceC2807o).h(this.l, false);
                        z10 = false;
                        z11 = false;
                    }
                } else if (i10 == 9) {
                    j12 = -9223372036854775807L;
                    if (i10 == 18) {
                    }
                    ((C2802j) interfaceC2807o).h(this.l, false);
                    z10 = false;
                    z11 = false;
                } else {
                    j12 = -9223372036854775807L;
                    if (i10 == 18) {
                    }
                    ((C2802j) interfaceC2807o).h(this.l, false);
                    z10 = false;
                    z11 = false;
                }
                if (!this.f57883h) {
                    this.f57883h = true;
                    if (cVar.f57891b == j12) {
                        j13 = -this.f57887m;
                    } else {
                        j13 = 0;
                    }
                    this.f57884i = j13;
                }
                this.f57885j = 4;
                this.f57882g = 2;
                if (z10) {
                    return 0;
                }
            }
        }
    }

    public final K f(C2802j c2802j) throws IOException {
        int i10 = this.l;
        K k10 = this.f57879d;
        byte[] bArr = k10.f1638a;
        if (i10 > bArr.length) {
            k10.L(new byte[Math.max(bArr.length * 2, i10)], 0);
        } else {
            k10.N(0);
        }
        k10.M(this.l);
        c2802j.readFully(k10.f1638a, 0, this.l, false);
        return k10;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f57882g = 1;
            this.f57883h = false;
        } else {
            this.f57882g = 3;
        }
        this.f57885j = 0;
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
