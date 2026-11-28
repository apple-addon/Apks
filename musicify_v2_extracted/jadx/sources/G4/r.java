package G4;

import Z3.C2793a;
import Z3.InterfaceC2808p;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f4932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.I f4933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Z3.M f4934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p509z3.r f4936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4940k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4941m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4942n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4943o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4944p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4945q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f4946r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4947s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f4948t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4949u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f4950v;

    public r(String str, int i10) {
        this.f4930a = str;
        this.f4931b = i10;
        C3.K k10 = new C3.K(1024);
        this.f4932c = k10;
        byte[] bArr = k10.f1638a;
        this.f4933d = new C3.I(bArr, bArr.length);
        this.l = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) throws p509z3.B {
        int iG;
        boolean zF;
        this.f4934e.getClass();
        while (k10.a() > 0) {
            int i10 = this.f4937h;
            if (i10 != 0) {
                if (i10 != 1) {
                    C3.K k11 = this.f4932c;
                    C3.I i11 = this.f4933d;
                    if (i10 == 2) {
                        int iA = ((this.f4940k & (-225)) << 8) | k10.A();
                        this.f4939j = iA;
                        if (iA > k11.f1638a.length) {
                            k11.K(iA);
                            byte[] bArr = k11.f1638a;
                            i11.getClass();
                            i11.l(bArr, bArr.length);
                        }
                        this.f4938i = 0;
                        this.f4937h = 3;
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException();
                        }
                        int iMin = Math.min(k10.a(), this.f4939j - this.f4938i);
                        k10.k(i11.f1630a, this.f4938i, iMin);
                        int i12 = this.f4938i + iMin;
                        this.f4938i = i12;
                        if (i12 == this.f4939j) {
                            i11.m(0);
                            if (i11.f()) {
                                if (this.f4941m) {
                                }
                                this.f4937h = 0;
                            } else {
                                this.f4941m = true;
                                int iG2 = i11.g(1);
                                int iG3 = iG2 == 1 ? i11.g(1) : 0;
                                this.f4942n = iG3;
                                if (iG3 != 0) {
                                    throw p509z3.B.a(null, null);
                                }
                                if (iG2 == 1) {
                                    i11.g((i11.g(2) + 1) * 8);
                                }
                                if (!i11.f()) {
                                    throw p509z3.B.a(null, null);
                                }
                                this.f4943o = i11.g(6);
                                int iG4 = i11.g(4);
                                int iG5 = i11.g(3);
                                if (iG4 != 0 || iG5 != 0) {
                                    throw p509z3.B.a(null, null);
                                }
                                if (iG2 == 0) {
                                    int iE = i11.e();
                                    int iB = i11.b();
                                    C2793a.C0310a c0310aB = C2793a.b(i11, true);
                                    this.f4950v = c0310aB.f28023c;
                                    this.f4947s = c0310aB.f28021a;
                                    this.f4949u = c0310aB.f28022b;
                                    int iB2 = iB - i11.b();
                                    i11.m(iE);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    i11.h(iB2, bArr2);
                                    z3.r.a aVar = new z3.r.a();
                                    aVar.f86947a = this.f4935f;
                                    aVar.f86958m = p509z3.A.n("video/mp2t");
                                    aVar.f86959n = p509z3.A.n(MimeTypes.AUDIO_AAC);
                                    aVar.f86956j = this.f4950v;
                                    aVar.f86931F = this.f4949u;
                                    aVar.f86932G = this.f4947s;
                                    aVar.f86962q = Collections.singletonList(bArr2);
                                    aVar.f86950d = this.f4930a;
                                    aVar.f86952f = this.f4931b;
                                    p509z3.r rVar = new p509z3.r(aVar);
                                    if (!rVar.equals(this.f4936g)) {
                                        this.f4936g = rVar;
                                        this.f4948t = 1024000000 / ((long) rVar.f86886H);
                                        this.f4934e.f(rVar);
                                    }
                                } else {
                                    int iG6 = i11.g((i11.g(2) + 1) * 8);
                                    int iB3 = i11.b();
                                    C2793a.C0310a c0310aB2 = C2793a.b(i11, true);
                                    this.f4950v = c0310aB2.f28023c;
                                    this.f4947s = c0310aB2.f28021a;
                                    this.f4949u = c0310aB2.f28022b;
                                    i11.o(iG6 - (iB3 - i11.b()));
                                }
                                int iG7 = i11.g(3);
                                this.f4944p = iG7;
                                if (iG7 == 0) {
                                    i11.o(8);
                                } else if (iG7 == 1) {
                                    i11.o(9);
                                } else if (iG7 == 3 || iG7 == 4 || iG7 == 5) {
                                    i11.o(6);
                                } else {
                                    if (iG7 != 6 && iG7 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    i11.o(1);
                                }
                                boolean zF2 = i11.f();
                                this.f4945q = zF2;
                                this.f4946r = 0L;
                                if (zF2) {
                                    if (iG2 == 1) {
                                        this.f4946r = i11.g((i11.g(2) + 1) * 8);
                                    } else {
                                        do {
                                            zF = i11.f();
                                            this.f4946r = (this.f4946r << 8) + ((long) i11.g(8));
                                        } while (zF);
                                    }
                                }
                                if (i11.f()) {
                                    i11.o(8);
                                }
                            }
                            if (this.f4942n != 0) {
                                throw p509z3.B.a(null, null);
                            }
                            if (this.f4943o != 0) {
                                throw p509z3.B.a(null, null);
                            }
                            if (this.f4944p != 0) {
                                throw p509z3.B.a(null, null);
                            }
                            int i13 = 0;
                            do {
                                iG = i11.g(8);
                                i13 += iG;
                            } while (iG == 255);
                            int iE2 = i11.e();
                            if ((iE2 & 7) == 0) {
                                k11.N(iE2 >> 3);
                            } else {
                                i11.h(i13 * 8, k11.f1638a);
                                k11.N(0);
                            }
                            this.f4934e.b(i13, k11);
                            F3.m.y(this.l != com.google.android.exoplayer2.C.TIME_UNSET);
                            this.f4934e.e(this.l, 1, i13, 0, null);
                            this.l += this.f4948t;
                            if (this.f4945q) {
                                i11.o((int) this.f4946r);
                            }
                            this.f4937h = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iA2 = k10.A();
                    if ((iA2 & 224) == 224) {
                        this.f4940k = iA2;
                        this.f4937h = 2;
                    } else if (iA2 != 86) {
                        this.f4937h = 0;
                    }
                }
            } else if (k10.A() == 86) {
                this.f4937h = 1;
            }
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        cVar.a();
        cVar.b();
        this.f4934e = interfaceC2808p.track(cVar.f4710d, 1);
        cVar.b();
        this.f4935f = cVar.f4711e;
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        this.l = j10;
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        this.f4937h = 0;
        this.l = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f4941m = false;
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
    }
}
