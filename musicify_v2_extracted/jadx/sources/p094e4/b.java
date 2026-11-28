package p094e4;

import C2.f;
import C3.I;
import C3.K;
import C3.d0;
import J3.C1365w;
import Z3.B;
import Z3.C2802j;
import Z3.E;
import Z3.F;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.M;
import Z3.P;
import Z3.s;
import Z3.t;
import Z3.u;
import Z3.v;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import p237l4.a;
import p274n4.g;
import p509z3.A;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC2806n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC2808p f57104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public M f57105f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public z f57107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v f57108i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f57109j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f57110k;
    public a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f57111m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f57112n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f57100a = new byte[42];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f57101b = new K(new byte[32768], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f57102c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s.a f57103d = new s.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57106g = 0;

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f57104e = interfaceC2808p;
        this.f57105f = interfaceC2808p.track(0, 1);
        interfaceC2808p.endTracks();
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws Throwable {
        C2802j c2802j = (C2802j) interfaceC2807o;
        z zVarA = new B().a(c2802j, g.f65703c, 0);
        if (zVarA != null) {
            int length = zVarA.f87227a.length;
        }
        K k10 = new K(4);
        c2802j.peekFully(k10.f1638a, 0, 4, false);
        return k10.C() == 1716281667;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws Throwable {
        v vVar;
        F bVar;
        long j10;
        boolean z10;
        long j11;
        boolean zA;
        boolean z11 = true;
        int i10 = this.f57106g;
        z zVar = null;
        int i11 = 0;
        if (i10 == 0) {
            ((C2802j) interfaceC2807o).f28094f = 0;
            C2802j c2802j = (C2802j) interfaceC2807o;
            long peekPosition = c2802j.getPeekPosition();
            z zVarA = new B().a(c2802j, !this.f57102c ? null : g.f65703c, 0);
            if (zVarA != null && zVarA.f87227a.length != 0) {
                zVar = zVarA;
            }
            c2802j.h((int) (c2802j.getPeekPosition() - peekPosition), false);
            this.f57107h = zVar;
            this.f57106g = 1;
            return 0;
        }
        byte[] bArr = this.f57100a;
        if (i10 == 1) {
            ((C2802j) interfaceC2807o).peekFully(bArr, 0, bArr.length, false);
            ((C2802j) interfaceC2807o).f28094f = 0;
            this.f57106g = 2;
            return 0;
        }
        int i12 = 3;
        if (i10 == 2) {
            K k10 = new K(4);
            ((C2802j) interfaceC2807o).readFully(k10.f1638a, 0, 4, false);
            if (k10.C() != 1716281667) {
                throw p509z3.B.a(null, "Failed to read FLAC stream marker.");
            }
            this.f57106g = 3;
            return 0;
        }
        int i13 = 7;
        if (i10 == 3) {
            ?? r10 = 0;
            v vVar2 = this.f57108i;
            boolean z12 = false;
            while (!z12) {
                ((C2802j) interfaceC2807o).f28094f = r10;
                byte[] bArr2 = new byte[4];
                I i14 = new I(bArr2, 4);
                C2802j c2802j2 = (C2802j) interfaceC2807o;
                c2802j2.peekFully(bArr2, r10, 4, r10);
                boolean zF = i14.f();
                int iG = i14.g(i13);
                int iG2 = i14.g(24) + 4;
                if (iG == 0) {
                    byte[] bArr3 = new byte[38];
                    c2802j2.readFully(bArr3, r10, 38, r10);
                    vVar2 = new v(bArr3, 4);
                } else {
                    if (vVar2 == null) {
                        throw new IllegalArgumentException();
                    }
                    if (iG == i12) {
                        K k11 = new K(iG2);
                        c2802j2.readFully(k11.f1638a, 0, iG2, false);
                        vVar2 = new v(vVar2.f28124a, vVar2.f28125b, vVar2.f28126c, vVar2.f28127d, vVar2.f28128e, vVar2.f28130g, vVar2.f28131h, vVar2.f28133j, t.a(k11), vVar2.l);
                    } else {
                        z zVar2 = vVar2.l;
                        if (iG == 4) {
                            K k12 = new K(iG2);
                            c2802j2.readFully(k12.f1638a, 0, iG2, false);
                            k12.O(4);
                            z zVarB = P.b(Arrays.asList(P.c(k12, false, false).f28010a));
                            if (zVar2 != null) {
                                zVarB = zVar2.b(zVarB);
                            }
                            vVar = new v(vVar2.f28124a, vVar2.f28125b, vVar2.f28126c, vVar2.f28127d, vVar2.f28128e, vVar2.f28130g, vVar2.f28131h, vVar2.f28133j, vVar2.f28134k, zVarB);
                        } else if (iG == 6) {
                            K k13 = new K(iG2);
                            c2802j2.readFully(k13.f1638a, 0, iG2, false);
                            k13.O(4);
                            z zVar3 = new z(Uf.E.E(a.b(k13)));
                            if (zVar2 != null) {
                                zVar3 = zVar2.b(zVar3);
                            }
                            vVar = new v(vVar2.f28124a, vVar2.f28125b, vVar2.f28126c, vVar2.f28127d, vVar2.f28128e, vVar2.f28130g, vVar2.f28131h, vVar2.f28133j, vVar2.f28134k, zVar3);
                        } else {
                            c2802j2.h(iG2, false);
                        }
                        vVar2 = vVar;
                    }
                }
                int i15 = d0.f1720a;
                this.f57108i = vVar2;
                z12 = zF;
                r10 = 0;
                i12 = 3;
                i13 = 7;
            }
            this.f57108i.getClass();
            this.f57109j = Math.max(this.f57108i.f28126c, 6);
            r rVarC = this.f57108i.c(bArr, this.f57107h);
            M m10 = this.f57105f;
            r.a aVarA = rVarC.a();
            aVarA.f86958m = A.n(MimeTypes.AUDIO_FLAC);
            C1365w.a(aVarA, m10);
            this.f57105f.g(this.f57108i.b());
            this.f57106g = 4;
            return 0;
        }
        long j12 = 0;
        if (i10 == 4) {
            ((C2802j) interfaceC2807o).f28094f = 0;
            K k14 = new K(2);
            C2802j c2802j3 = (C2802j) interfaceC2807o;
            c2802j3.peekFully(k14.f1638a, 0, 2, false);
            int iH = k14.H();
            if ((iH >> 2) != 16382) {
                c2802j3.f28094f = 0;
                throw p509z3.B.a(null, "First frame does not start with sync code.");
            }
            c2802j3.f28094f = 0;
            this.f57110k = iH;
            InterfaceC2808p interfaceC2808p = this.f57104e;
            int i16 = d0.f1720a;
            long j13 = c2802j3.f28092d;
            this.f57108i.getClass();
            v vVar3 = this.f57108i;
            v.a aVar = vVar3.f28134k;
            if (aVar == null || aVar.f28135a.length <= 0) {
                long j14 = c2802j3.f28091c;
                if (j14 == -1 || vVar3.f28133j <= 0) {
                    i11 = 0;
                    bVar = new F.b(vVar3.b());
                } else {
                    int i17 = this.f57110k;
                    f fVar = new f(vVar3);
                    a.C0668a c0668a = new a.C0668a(vVar3, i17);
                    long jB = vVar3.b();
                    int i18 = vVar3.f28126c;
                    int i19 = vVar3.f28127d;
                    if (i19 > 0) {
                        j10 = ((((long) i19) + ((long) i18)) / 2) + 1;
                    } else {
                        int i20 = vVar3.f28125b;
                        int i21 = vVar3.f28124a;
                        j10 = 64 + (((((i21 != i20 || i21 <= 0) ? 4096L : i21) * ((long) vVar3.f28130g)) * ((long) vVar3.f28131h)) / 8);
                    }
                    a aVar2 = new a(fVar, c0668a, jB, vVar3.f28133j, j13, j14, j10, Math.max(6, i18));
                    this.l = aVar2;
                    bVar = aVar2.f28052a;
                }
            } else {
                bVar = new u(vVar3, j13);
                i11 = 0;
            }
            interfaceC2808p.b(bVar);
            this.f57106g = 5;
            return i11;
        }
        if (i10 != 5) {
            throw new IllegalStateException();
        }
        this.f57105f.getClass();
        this.f57108i.getClass();
        a aVar3 = this.l;
        if (aVar3 != null && aVar3.f28054c != null) {
            return aVar3.a((C2802j) interfaceC2807o, e10);
        }
        if (this.f57112n == -1) {
            v vVar4 = this.f57108i;
            ((C2802j) interfaceC2807o).f28094f = 0;
            C2802j c2802j4 = (C2802j) interfaceC2807o;
            c2802j4.c(1, false);
            byte[] bArr4 = new byte[1];
            c2802j4.peekFully(bArr4, 0, 1, false);
            boolean z13 = (bArr4[0] & 1) == 1;
            c2802j4.c(2, false);
            i13 = z13 ? 7 : 6;
            K k15 = new K(i13);
            byte[] bArr5 = k15.f1638a;
            int i22 = 0;
            while (i22 < i13) {
                int iE = c2802j4.e(bArr5, i22, i13 - i22);
                if (iE == -1) {
                    break;
                }
                i22 += iE;
            }
            k15.M(i22);
            c2802j4.f28094f = 0;
            try {
                long jI = k15.I();
                if (!z13) {
                    jI *= (long) vVar4.f28125b;
                }
                long j15 = vVar4.f28133j;
                if (j15 == 0 || jI <= j15) {
                    j12 = jI;
                } else {
                    z11 = false;
                }
            } catch (NumberFormatException unused) {
            }
            if (!z11) {
                throw p509z3.B.a(null, null);
            }
            this.f57112n = j12;
        } else {
            K k16 = this.f57101b;
            int i23 = k16.f1640c;
            if (i23 < 32768) {
                int i24 = ((C2802j) interfaceC2807o).read(k16.f1638a, i23, 32768 - i23);
                z10 = i24 == -1;
                if (!z10) {
                    k16.M(i23 + i24);
                } else if (k16.a() == 0) {
                    long j16 = this.f57112n * 1000000;
                    v vVar5 = this.f57108i;
                    int i25 = d0.f1720a;
                    this.f57105f.e(j16 / ((long) vVar5.f28128e), 1, this.f57111m, 0, null);
                    return -1;
                }
            } else {
                z10 = false;
            }
            int i26 = k16.f1639b;
            int i27 = this.f57111m;
            int i28 = this.f57109j;
            if (i27 < i28) {
                k16.O(Math.min(i28 - i27, k16.a()));
            }
            this.f57108i.getClass();
            int i29 = k16.f1639b;
            while (true) {
                int i30 = k16.f1640c - 16;
                s.a aVar4 = this.f57103d;
                if (i29 > i30) {
                    if (z10) {
                        while (true) {
                            int i31 = k16.f1640c;
                            if (i29 <= i31 - this.f57109j) {
                                k16.N(i29);
                                try {
                                    zA = s.a(k16, this.f57108i, this.f57110k, aVar4);
                                } catch (IndexOutOfBoundsException unused2) {
                                    zA = false;
                                }
                                if (k16.f1639b > k16.f1640c) {
                                    zA = false;
                                }
                                if (zA) {
                                    k16.N(i29);
                                    j11 = aVar4.f28121a;
                                    break;
                                }
                                i29++;
                            } else {
                                k16.N(i31);
                            }
                        }
                    } else {
                        k16.N(i29);
                    }
                    j11 = -1;
                    break;
                }
                k16.N(i29);
                if (s.a(k16, this.f57108i, this.f57110k, aVar4)) {
                    k16.N(i29);
                    j11 = aVar4.f28121a;
                    break;
                }
                i29++;
            }
            int i32 = k16.f1639b - i26;
            k16.N(i26);
            this.f57105f.b(i32, k16);
            int i33 = this.f57111m + i32;
            this.f57111m = i33;
            if (j11 != -1) {
                long j17 = this.f57112n * 1000000;
                v vVar6 = this.f57108i;
                int i34 = d0.f1720a;
                this.f57105f.e(j17 / ((long) vVar6.f28128e), 1, i33, 0, null);
                this.f57111m = 0;
                this.f57112n = j11;
            }
            int length = k16.f1638a.length - k16.f1640c;
            if (k16.a() < 16 && length < 16) {
                int iA = k16.a();
                byte[] bArr6 = k16.f1638a;
                System.arraycopy(bArr6, k16.f1639b, bArr6, 0, iA);
                k16.N(0);
                k16.M(iA);
            }
        }
        return 0;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f57106g = 0;
        } else {
            a aVar = this.l;
            if (aVar != null) {
                aVar.c(j11);
            }
        }
        this.f57112n = j11 != 0 ? -1L : 0L;
        this.f57111m = 0;
        this.f57101b.K(0);
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
