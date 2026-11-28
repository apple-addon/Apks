package G4;

import C3.C1005x;
import C3.U;
import Z3.InterfaceC2808p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1144l f4995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.I f4996b = new C3.I(new byte[10], 10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4997c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public U f4999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5005k;
    public long l;

    public x(InterfaceC1144l interfaceC1144l) {
        this.f4995a = interfaceC1144l;
    }

    @Override // G4.K
    public final void a(U u9, InterfaceC2808p interfaceC2808p, K.c cVar) {
        this.f4999e = u9;
        this.f4995a.d(interfaceC2808p, cVar);
    }

    @Override // G4.K
    public final void b(int i10, C3.K k10) throws p509z3.B {
        this.f4999e.getClass();
        int i11 = i10 & 1;
        InterfaceC1144l interfaceC1144l = this.f4995a;
        int i12 = -1;
        int i13 = 2;
        if (i11 != 0) {
            int i14 = this.f4997c;
            if (i14 != 0 && i14 != 1) {
                if (i14 == 2) {
                    C1005x.g("Unexpected start indicator reading extended header");
                } else {
                    if (i14 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f5004j != -1) {
                        C1005x.g("Unexpected start indicator: expected " + this.f5004j + " more bytes");
                    }
                    interfaceC1144l.c(k10.f1640c == 0);
                }
            }
            this.f4997c = 1;
            this.f4998d = 0;
        }
        int i15 = i10;
        while (k10.a() > 0) {
            int i16 = this.f4997c;
            if (i16 != 0) {
                C3.I i17 = this.f4996b;
                if (i16 != 1) {
                    if (i16 == i13) {
                        if (c(k10, i17.f1630a, Math.min(10, this.f5003i)) && c(k10, null, this.f5003i)) {
                            i17.m(0);
                            this.l = com.google.android.exoplayer2.C.TIME_UNSET;
                            if (this.f5000f) {
                                i17.o(4);
                                long jG = ((long) i17.g(3)) << 30;
                                i17.o(1);
                                long jG2 = ((long) (i17.g(15) << 15)) | jG;
                                i17.o(1);
                                long jG3 = jG2 | ((long) i17.g(15));
                                i17.o(1);
                                if (!this.f5002h && this.f5001g) {
                                    i17.o(4);
                                    long jG4 = ((long) i17.g(3)) << 30;
                                    i17.o(1);
                                    long jG5 = jG4 | ((long) (i17.g(15) << 15));
                                    i17.o(1);
                                    long jG6 = jG5 | ((long) i17.g(15));
                                    i17.o(1);
                                    this.f4999e.b(jG6);
                                    this.f5002h = true;
                                }
                                this.l = this.f4999e.b(jG3);
                            }
                            i15 |= this.f5005k ? 4 : 0;
                            interfaceC1144l.packetStarted(this.l, i15);
                            this.f4997c = 3;
                            this.f4998d = 0;
                        }
                    } else {
                        if (i16 != 3) {
                            throw new IllegalStateException();
                        }
                        int iA = k10.a();
                        int i18 = this.f5004j;
                        int i19 = i18 == i12 ? 0 : iA - i18;
                        if (i19 > 0) {
                            iA -= i19;
                            k10.M(k10.f1639b + iA);
                        }
                        interfaceC1144l.b(k10);
                        int i20 = this.f5004j;
                        if (i20 != i12) {
                            int i21 = i20 - iA;
                            this.f5004j = i21;
                            if (i21 == 0) {
                                interfaceC1144l.c(false);
                                this.f4997c = 1;
                                this.f4998d = 0;
                            }
                        }
                    }
                } else if (c(k10, i17.f1630a, 9)) {
                    this.f4997c = d() ? 2 : 0;
                    this.f4998d = 0;
                }
            } else {
                k10.O(k10.a());
            }
            i12 = -1;
            i13 = 2;
        }
    }

    public final boolean c(C3.K k10, byte[] bArr, int i10) {
        int iMin = Math.min(k10.a(), i10 - this.f4998d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            k10.O(iMin);
        } else {
            k10.k(bArr, this.f4998d, iMin);
        }
        int i11 = this.f4998d + iMin;
        this.f4998d = i11;
        return i11 == i10;
    }

    public final boolean d() {
        C3.I i10 = this.f4996b;
        i10.m(0);
        int iG = i10.g(24);
        if (iG != 1) {
            A3.f.f(iG, "Unexpected start code prefix: ");
            this.f5004j = -1;
            return false;
        }
        i10.o(8);
        int iG2 = i10.g(16);
        i10.o(5);
        this.f5005k = i10.f();
        i10.o(2);
        this.f5000f = i10.f();
        this.f5001g = i10.f();
        i10.o(6);
        int iG3 = i10.g(8);
        this.f5003i = iG3;
        if (iG2 == 0) {
            this.f5004j = -1;
            return true;
        }
        int i11 = (iG2 - 3) - iG3;
        this.f5004j = i11;
        if (i11 < 0) {
            C1005x.g("Found negative packet payload size: " + this.f5004j);
            this.f5004j = -1;
        }
        return true;
    }

    @Override // G4.K
    public final void seek() {
        this.f4997c = 0;
        this.f4998d = 0;
        this.f5002h = false;
        this.f4995a.seek();
    }
}
