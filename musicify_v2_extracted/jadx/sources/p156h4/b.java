package p156h4;

import C3.C1005x;
import J3.C1365w;
import Uf.l0;
import Z3.C2802j;
import Z3.E;
import Z3.F;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.K;
import Z3.L;
import Z3.M;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;
import p394t4.g;
import p450w4.n;
import p509z3.A;
import p509z3.B;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC2806n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC2808p f59038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f59041e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p176i4.b f59043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C2802j f59044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public K f59045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f59046j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f59037a = new C3.K(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f59042f = -1;

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f59038b = interfaceC2808p;
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        String strV;
        C2802j c2802j = (C2802j) interfaceC2807o;
        C3.K k10 = this.f59037a;
        k10.K(2);
        c2802j.peekFully(k10.f1638a, 0, 2, false);
        if (k10.H() == 65496) {
            while (true) {
                k10.K(2);
                c2802j.peekFully(k10.f1638a, 0, 2, false);
                int iH = k10.H();
                this.f59040d = iH;
                if (iH == 65498) {
                    break;
                }
                k10.K(2);
                c2802j.peekFully(k10.f1638a, 0, 2, false);
                int iH2 = k10.H() - 2;
                if (iH2 < 0) {
                    break;
                }
                if (this.f59040d != 65505) {
                    c2802j.c(iH2, false);
                } else {
                    k10.K(iH2);
                    c2802j.peekFully(k10.f1638a, 0, iH2, false);
                    if (Objects.equals(k10.v(), "http://ns.adobe.com/xap/1.0/") && (strV = k10.v()) != null) {
                        String[] strArr = d.f59052a;
                        for (int i10 = 0; i10 < 4; i10++) {
                            if (strV.contains(strArr[i10] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        String strV;
        c cVarA;
        l0 l0Var;
        int i10;
        p176i4.b bVar;
        long j10;
        byte b10 = -1;
        int i11 = this.f59039c;
        C3.K k10 = this.f59037a;
        if (i11 == 0) {
            k10.K(2);
            ((C2802j) interfaceC2807o).readFully(k10.f1638a, 0, 2, false);
            int iH = k10.H();
            this.f59040d = iH;
            if (iH == 65498) {
                if (this.f59042f != -1) {
                    this.f59039c = 4;
                    return 0;
                }
                f();
                return 0;
            }
            if ((iH < 65488 || iH > 65497) && iH != 65281) {
                this.f59039c = 1;
            }
        } else {
            if (i11 == 1) {
                C2802j c2802j = (C2802j) interfaceC2807o;
                k10.K(2);
                c2802j.peekFully(k10.f1638a, 0, 2, false);
                this.f59041e = k10.H() - 2;
                c2802j.h(2, false);
                this.f59039c = 2;
                return 0;
            }
            if (i11 != 2) {
                if (i11 != 4) {
                    if (i11 != 5) {
                        if (i11 == 6) {
                            return -1;
                        }
                        throw new IllegalStateException();
                    }
                    if (this.f59045i == null || interfaceC2807o != this.f59044h) {
                        C2802j c2802j2 = (C2802j) interfaceC2807o;
                        this.f59044h = c2802j2;
                        this.f59045i = new K(c2802j2, this.f59042f);
                    }
                    g gVar = this.f59046j;
                    gVar.getClass();
                    int iC = gVar.c(this.f59045i, e10);
                    if (iC == 1) {
                        e10.f27974a += this.f59042f;
                    }
                    return iC;
                }
                long j11 = ((C2802j) interfaceC2807o).f28092d;
                long j12 = this.f59042f;
                if (j11 != j12) {
                    e10.f27974a = j12;
                    return 1;
                }
                C2802j c2802j3 = (C2802j) interfaceC2807o;
                if (!c2802j3.peekFully(k10.f1638a, 0, 1, true)) {
                    f();
                    return 0;
                }
                c2802j3.f28094f = 0;
                if (this.f59046j == null) {
                    this.f59046j = new g(n.a.f80233a, 8);
                }
                K k11 = new K(c2802j3, this.f59042f);
                this.f59045i = k11;
                if (!this.f59046j.b(k11)) {
                    f();
                    return 0;
                }
                g gVar2 = this.f59046j;
                long j13 = this.f59042f;
                InterfaceC2808p interfaceC2808p = this.f59038b;
                interfaceC2808p.getClass();
                gVar2.a(new L(j13, interfaceC2808p));
                p176i4.b bVar2 = this.f59043g;
                bVar2.getClass();
                InterfaceC2808p interfaceC2808p2 = this.f59038b;
                interfaceC2808p2.getClass();
                M mTrack = interfaceC2808p2.track(1024, 4);
                r.a aVar = new r.a();
                aVar.f86958m = A.n("image/jpeg");
                aVar.f86957k = new z(bVar2);
                C1365w.a(aVar, mTrack);
                this.f59039c = 5;
                return 0;
            }
            if (this.f59040d == 65505) {
                C3.K k12 = new C3.K(this.f59041e);
                ((C2802j) interfaceC2807o).readFully(k12.f1638a, 0, this.f59041e, false);
                if (this.f59043g == null && "http://ns.adobe.com/xap/1.0/".equals(k12.v()) && (strV = k12.v()) != null) {
                    long j14 = ((C2802j) interfaceC2807o).f28091c;
                    if (j14 == -1) {
                        bVar = null;
                    } else {
                        try {
                            cVarA = d.a(strV);
                        } catch (NumberFormatException | XmlPullParserException | B unused) {
                            C1005x.g("Ignoring unexpected XMP metadata");
                            cVarA = null;
                        }
                        if (cVarA != null && (i10 = (l0Var = cVarA.f59048b).f22822d) >= 2) {
                            int i12 = i10 - 1;
                            long j15 = -1;
                            long j16 = -1;
                            long j17 = -1;
                            long j18 = -1;
                            while (i12 >= 0) {
                                c.a aVar2 = (c.a) l0Var.get(i12);
                                String str = aVar2.f59049a;
                                byte b11 = b10;
                                boolean z10 = str.equals(MimeTypes.VIDEO_MP4) || str.equals("video/quicktime");
                                if (i12 == 0) {
                                    j14 -= aVar2.f59051c;
                                    j10 = 0;
                                } else {
                                    j10 = j14 - aVar2.f59050b;
                                }
                                long j19 = j14;
                                j14 = j10;
                                if (z10 && j14 != j19) {
                                    j18 = j19 - j14;
                                    j17 = j14;
                                }
                                if (i12 == 0) {
                                    j16 = j19;
                                    j15 = j14;
                                }
                                i12--;
                                b10 = b11;
                            }
                            if (j17 == -1 || j18 == -1 || j15 == -1 || j16 == -1) {
                                bVar = null;
                            } else {
                                bVar = new p176i4.b(j15, j16, cVarA.f59047a, j17, j18);
                            }
                        } else {
                            bVar = null;
                        }
                    }
                    this.f59043g = bVar;
                    if (bVar != null) {
                        this.f59042f = bVar.f66838d;
                    }
                }
            } else {
                ((C2802j) interfaceC2807o).h(this.f59041e, false);
            }
            this.f59039c = 0;
        }
        return 0;
    }

    public final void f() {
        InterfaceC2808p interfaceC2808p = this.f59038b;
        interfaceC2808p.getClass();
        interfaceC2808p.endTracks();
        this.f59038b.b(new F.b(C.TIME_UNSET));
        this.f59039c = 6;
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
        g gVar = this.f59046j;
        if (gVar != null) {
            gVar.getClass();
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f59039c = 0;
            this.f59046j = null;
        } else if (this.f59039c == 5) {
            g gVar = this.f59046j;
            gVar.getClass();
            gVar.seek(j10, j11);
        }
    }
}
