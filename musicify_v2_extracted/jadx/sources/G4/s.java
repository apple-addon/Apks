package G4;

import Z3.InterfaceC2808p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s implements InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f4951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.D.a f4952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z3.M f4956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4958h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4959i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4961k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4962m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4963n;

    public s(String str, int i10, String str2) {
        C3.K k10 = new C3.K(4);
        this.f4951a = k10;
        k10.f1638a[0] = -1;
        this.f4952b = new Z3.D.a();
        this.f4963n = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f4953c = str;
        this.f4954d = i10;
        this.f4955e = str2;
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) {
        this.f4956f.getClass();
        while (k10.a() > 0) {
            int i10 = this.f4958h;
            C3.K k11 = this.f4951a;
            if (i10 == 0) {
                byte[] bArr = k10.f1638a;
                int i11 = k10.f1639b;
                int i12 = k10.f1640c;
                while (true) {
                    if (i11 >= i12) {
                        k10.N(i12);
                        break;
                    }
                    byte b10 = bArr[i11];
                    boolean z10 = (b10 & 255) == 255;
                    boolean z11 = this.f4961k && (b10 & 224) == 224;
                    this.f4961k = z10;
                    if (z11) {
                        k10.N(i11 + 1);
                        this.f4961k = false;
                        k11.f1638a[1] = bArr[i11];
                        this.f4959i = 2;
                        this.f4958h = 1;
                        break;
                    }
                    i11++;
                }
            } else if (i10 == 1) {
                int iMin = Math.min(k10.a(), 4 - this.f4959i);
                k10.k(k11.f1638a, this.f4959i, iMin);
                int i13 = this.f4959i + iMin;
                this.f4959i = i13;
                if (i13 >= 4) {
                    k11.N(0);
                    int iM = k11.m();
                    Z3.D.a aVar = this.f4952b;
                    if (aVar.a(iM)) {
                        this.f4962m = aVar.f27969c;
                        if (!this.f4960j) {
                            this.l = (((long) aVar.f27973g) * 1000000) / ((long) aVar.f27970d);
                            z3.r.a aVar2 = new z3.r.a();
                            aVar2.f86947a = this.f4957g;
                            aVar2.f86958m = p509z3.A.n(this.f4955e);
                            aVar2.f86959n = p509z3.A.n(aVar.f27968b);
                            aVar2.f86960o = 4096;
                            aVar2.f86931F = aVar.f27971e;
                            aVar2.f86932G = aVar.f27970d;
                            aVar2.f86950d = this.f4953c;
                            aVar2.f86952f = this.f4954d;
                            this.f4956f.f(new p509z3.r(aVar2));
                            this.f4960j = true;
                        }
                        k11.N(0);
                        this.f4956f.b(4, k11);
                        this.f4958h = 2;
                    } else {
                        this.f4959i = 0;
                        this.f4958h = 1;
                    }
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(k10.a(), this.f4962m - this.f4959i);
                this.f4956f.b(iMin2, k10);
                int i14 = this.f4959i + iMin2;
                this.f4959i = i14;
                if (i14 >= this.f4962m) {
                    F3.m.y(this.f4963n != com.google.android.exoplayer2.C.TIME_UNSET);
                    this.f4956f.e(this.f4963n, 1, this.f4962m, 0, null);
                    this.f4963n += this.l;
                    this.f4959i = 0;
                    this.f4958h = 0;
                }
            }
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        cVar.a();
        cVar.b();
        this.f4957g = cVar.f4711e;
        cVar.b();
        this.f4956f = interfaceC2808p.track(cVar.f4710d, 1);
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        this.f4963n = j10;
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        this.f4958h = 0;
        this.f4959i = 0;
        this.f4961k = false;
        this.f4963n = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
    }
}
