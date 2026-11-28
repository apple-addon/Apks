package p136g4;

import J3.C1365w;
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
import java.io.IOException;
import p176i4.b;
import p394t4.g;
import p450w4.n;
import p509z3.A;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC2806n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC2808p f58598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2802j f58599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public K f58600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f58601e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f58603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f58604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f58605i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f58597a = new C3.K(16);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f58606j = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f58602f = 0;

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f58598b = interfaceC2808p;
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        return c.a((C2802j) interfaceC2807o, true);
    }

    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        while (true) {
            int i10 = this.f58602f;
            if (i10 == 0) {
                int i11 = this.f58605i;
                C3.K k10 = this.f58597a;
                if (i11 == 0) {
                    if (!((C2802j) interfaceC2807o).readFully(k10.f1638a, 0, 8, true)) {
                        InterfaceC2808p interfaceC2808p = this.f58598b;
                        interfaceC2808p.getClass();
                        interfaceC2808p.endTracks();
                        this.f58598b.b(new F.b(C.TIME_UNSET));
                        this.f58602f = 4;
                        return -1;
                    }
                    this.f58605i = 8;
                    k10.N(0);
                    this.f58604h = k10.C();
                    this.f58603g = k10.m();
                }
                if (this.f58604h == 1) {
                    ((C2802j) interfaceC2807o).readFully(k10.f1638a, 8, 8, false);
                    this.f58605i += 8;
                    this.f58604h = k10.G();
                }
                if (this.f58603g == 1836086884) {
                    long j10 = ((C2802j) interfaceC2807o).f28092d;
                    this.f58606j = j10;
                    long j11 = this.f58605i;
                    b bVar = new b(0L, j10 - j11, C.TIME_UNSET, j10, this.f58604h - j11);
                    InterfaceC2808p interfaceC2808p2 = this.f58598b;
                    interfaceC2808p2.getClass();
                    M mTrack = interfaceC2808p2.track(1024, 4);
                    r.a aVar = new r.a();
                    aVar.f86958m = A.n("image/heic");
                    aVar.f86957k = new z(bVar);
                    C1365w.a(aVar, mTrack);
                    this.f58602f = 2;
                } else {
                    this.f58602f = 1;
                }
            } else if (i10 == 1) {
                ((C2802j) interfaceC2807o).h((int) (this.f58604h - ((long) this.f58605i)), false);
                this.f58605i = 0;
                this.f58602f = 0;
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            return -1;
                        }
                        throw new IllegalStateException();
                    }
                    if (this.f58600d == null || interfaceC2807o != this.f58599c) {
                        C2802j c2802j = (C2802j) interfaceC2807o;
                        this.f58599c = c2802j;
                        this.f58600d = new K(c2802j, this.f58606j);
                    }
                    g gVar = this.f58601e;
                    gVar.getClass();
                    int iC = gVar.c(this.f58600d, e10);
                    if (iC == 1) {
                        e10.f27974a += this.f58606j;
                    }
                    return iC;
                }
                if (this.f58601e == null) {
                    this.f58601e = new g(n.a.f80233a, 8);
                }
                K k11 = new K((C2802j) interfaceC2807o, this.f58606j);
                this.f58600d = k11;
                if (this.f58601e.b(k11)) {
                    g gVar2 = this.f58601e;
                    long j12 = this.f58606j;
                    InterfaceC2808p interfaceC2808p3 = this.f58598b;
                    interfaceC2808p3.getClass();
                    gVar2.a(new L(j12, interfaceC2808p3));
                    this.f58602f = 3;
                } else {
                    InterfaceC2808p interfaceC2808p4 = this.f58598b;
                    interfaceC2808p4.getClass();
                    interfaceC2808p4.endTracks();
                    this.f58598b.b(new F.b(C.TIME_UNSET));
                    this.f58602f = 4;
                }
            }
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
        g gVar = this.f58601e;
        if (gVar != null) {
            gVar.getClass();
            this.f58601e = null;
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        if (j10 != 0) {
            if (this.f58602f == 3) {
                g gVar = this.f58601e;
                gVar.getClass();
                gVar.seek(j10, j11);
                return;
            }
            return;
        }
        this.f58602f = 0;
        this.f58605i = 0;
        this.f58606j = -1L;
        if (this.f58601e != null) {
            this.f58601e = null;
        }
    }
}
