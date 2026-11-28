package G4;

import Z3.C2795c;
import Z3.InterfaceC2808p;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: renamed from: G4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1137e implements InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.I f4736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z3.M f4742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4745j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4746k;
    public p509z3.r l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4747m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4748n;

    public C1137e(String str, int i10, String str2) {
        C3.I i11 = new C3.I(new byte[16], 16);
        this.f4736a = i11;
        this.f4737b = new C3.K(i11.f1630a);
        this.f4743h = 0;
        this.f4744i = 0;
        this.f4745j = false;
        this.f4748n = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f4738c = str;
        this.f4739d = i10;
        this.f4740e = str2;
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K k10) {
        this.f4742g.getClass();
        while (k10.a() > 0) {
            int i10 = this.f4743h;
            C3.K k11 = this.f4737b;
            if (i10 == 0) {
                while (k10.a() > 0) {
                    if (this.f4745j) {
                        int iA = k10.A();
                        this.f4745j = iA == 172;
                        if (iA == 64 || iA == 65) {
                            boolean z10 = iA == 65;
                            this.f4743h = 1;
                            byte[] bArr = k11.f1638a;
                            bArr[0] = -84;
                            bArr[1] = (byte) (z10 ? 65 : 64);
                            this.f4744i = 2;
                            break;
                        }
                    } else {
                        this.f4745j = k10.A() == 172;
                    }
                }
            } else if (i10 == 1) {
                byte[] bArr2 = k11.f1638a;
                int iMin = Math.min(k10.a(), 16 - this.f4744i);
                k10.k(bArr2, this.f4744i, iMin);
                int i11 = this.f4744i + iMin;
                this.f4744i = i11;
                if (i11 == 16) {
                    C3.I i12 = this.f4736a;
                    i12.m(0);
                    C2795c.b bVarB = C2795c.b(i12);
                    p509z3.r rVar = this.l;
                    int i13 = bVarB.f28038a;
                    if (rVar == null || 2 != rVar.f86885G || i13 != rVar.f86886H || !MimeTypes.AUDIO_AC4.equals(rVar.f86915o)) {
                        z3.r.a aVar = new z3.r.a();
                        aVar.f86947a = this.f4741f;
                        aVar.f86958m = p509z3.A.n(this.f4740e);
                        aVar.f86959n = p509z3.A.n(MimeTypes.AUDIO_AC4);
                        aVar.f86931F = 2;
                        aVar.f86932G = i13;
                        aVar.f86950d = this.f4738c;
                        aVar.f86952f = this.f4739d;
                        p509z3.r rVar2 = new p509z3.r(aVar);
                        this.l = rVar2;
                        this.f4742g.f(rVar2);
                    }
                    this.f4747m = bVarB.f28039b;
                    this.f4746k = (((long) bVarB.f28040c) * 1000000) / ((long) this.l.f86886H);
                    k11.N(0);
                    this.f4742g.b(16, k11);
                    this.f4743h = 2;
                }
            } else if (i10 == 2) {
                int iMin2 = Math.min(k10.a(), this.f4747m - this.f4744i);
                this.f4742g.b(iMin2, k10);
                int i14 = this.f4744i + iMin2;
                this.f4744i = i14;
                if (i14 == this.f4747m) {
                    F3.m.y(this.f4748n != com.google.android.exoplayer2.C.TIME_UNSET);
                    this.f4742g.e(this.f4748n, 1, this.f4747m, 0, null);
                    this.f4748n += this.f4746k;
                    this.f4743h = 0;
                }
            }
        }
    }

    @Override // G4.InterfaceC1144l
    public final void d(InterfaceC2808p interfaceC2808p, K.c cVar) {
        cVar.a();
        cVar.b();
        this.f4741f = cVar.f4711e;
        cVar.b();
        this.f4742g = interfaceC2808p.track(cVar.f4710d, 1);
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long j10, int i10) {
        this.f4748n = j10;
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
        this.f4743h = 0;
        this.f4744i = 0;
        this.f4745j = false;
        this.f4748n = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean z10) {
    }
}
