package p652g4;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import p047C3.C0497K;
import p195J3.C2531w;
import p521Z3.C8175E;
import p521Z3.C8181K;
import p521Z3.C8182L;
import p521Z3.C8196j;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p686i4.C19091b;
import p877t4.C23272g;
import p924w4.InterfaceC24308n;
import p987z3.C25700A;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: g4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18667a implements InterfaceC8200n {

    /* JADX INFO: renamed from: b */
    public InterfaceC8202p f60153b;

    /* JADX INFO: renamed from: c */
    public C8196j f60154c;

    /* JADX INFO: renamed from: d */
    public C8181K f60155d;

    /* JADX INFO: renamed from: e */
    public C23272g f60156e;

    /* JADX INFO: renamed from: g */
    public int f60158g;

    /* JADX INFO: renamed from: h */
    public long f60159h;

    /* JADX INFO: renamed from: i */
    public int f60160i;

    /* JADX INFO: renamed from: a */
    public final C0497K f60152a = new C0497K(16);

    /* JADX INFO: renamed from: j */
    public long f60161j = -1;

    /* JADX INFO: renamed from: f */
    public int f60157f = 0;

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f60153b = interfaceC8202p;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        return C18669c.m24792a((C8196j) interfaceC8201o, true);
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        while (true) {
            int i10 = this.f60157f;
            if (i10 == 0) {
                int i11 = this.f60160i;
                C0497K c0497k = this.f60152a;
                if (i11 == 0) {
                    if (!((C8196j) interfaceC8201o).readFully(c0497k.f1631a, 0, 8, true)) {
                        InterfaceC8202p interfaceC8202p = this.f60153b;
                        interfaceC8202p.getClass();
                        interfaceC8202p.endTracks();
                        this.f60153b.mo5365b(new InterfaceC8176F.b(C16311C.TIME_UNSET));
                        this.f60157f = 4;
                        return -1;
                    }
                    this.f60160i = 8;
                    c0497k.m883N(0);
                    this.f60159h = c0497k.m872C();
                    this.f60158g = c0497k.m894m();
                }
                if (this.f60159h == 1) {
                    ((C8196j) interfaceC8201o).readFully(c0497k.f1631a, 8, 8, false);
                    this.f60160i += 8;
                    this.f60159h = c0497k.m876G();
                }
                if (this.f60158g == 1836086884) {
                    long j10 = ((C8196j) interfaceC8201o).f28489d;
                    this.f60161j = j10;
                    long j11 = this.f60160i;
                    C19091b c19091b = new C19091b(0L, j10 - j11, C16311C.TIME_UNSET, j10, this.f60159h - j11);
                    InterfaceC8202p interfaceC8202p2 = this.f60153b;
                    interfaceC8202p2.getClass();
                    InterfaceC8183M interfaceC8183MTrack = interfaceC8202p2.track(1024, 4);
                    C25739r.a aVar = new C25739r.a();
                    aVar.f88892m = C25700A.m32069n("image/heic");
                    aVar.f88890k = new C25747z(c19091b);
                    C2531w.m4039a(aVar, interfaceC8183MTrack);
                    this.f60157f = 2;
                } else {
                    this.f60157f = 1;
                }
            } else if (i10 == 1) {
                ((C8196j) interfaceC8201o).m10730h((int) (this.f60159h - ((long) this.f60160i)), false);
                this.f60160i = 0;
                this.f60157f = 0;
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            return -1;
                        }
                        throw new IllegalStateException();
                    }
                    if (this.f60155d == null || interfaceC8201o != this.f60154c) {
                        C8196j c8196j = (C8196j) interfaceC8201o;
                        this.f60154c = c8196j;
                        this.f60155d = new C8181K(c8196j, this.f60161j);
                    }
                    C23272g c23272g = this.f60156e;
                    c23272g.getClass();
                    int iMo2599c = c23272g.mo2599c(this.f60155d, c8175e);
                    if (iMo2599c == 1) {
                        c8175e.f28370a += this.f60161j;
                    }
                    return iMo2599c;
                }
                if (this.f60156e == null) {
                    this.f60156e = new C23272g(InterfaceC24308n.a.f82060a, 8);
                }
                C8181K c8181k = new C8181K((C8196j) interfaceC8201o, this.f60161j);
                this.f60155d = c8181k;
                if (this.f60156e.mo2598b(c8181k)) {
                    C23272g c23272g2 = this.f60156e;
                    long j12 = this.f60161j;
                    InterfaceC8202p interfaceC8202p3 = this.f60153b;
                    interfaceC8202p3.getClass();
                    c23272g2.mo2597a(new C8182L(j12, interfaceC8202p3));
                    this.f60157f = 3;
                } else {
                    InterfaceC8202p interfaceC8202p4 = this.f60153b;
                    interfaceC8202p4.getClass();
                    interfaceC8202p4.endTracks();
                    this.f60153b.mo5365b(new InterfaceC8176F.b(C16311C.TIME_UNSET));
                    this.f60157f = 4;
                }
            }
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
        C23272g c23272g = this.f60156e;
        if (c23272g != null) {
            c23272g.getClass();
            this.f60156e = null;
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        if (j10 != 0) {
            if (this.f60157f == 3) {
                C23272g c23272g = this.f60156e;
                c23272g.getClass();
                c23272g.seek(j10, j11);
                return;
            }
            return;
        }
        this.f60157f = 0;
        this.f60160i = 0;
        this.f60161j = -1L;
        if (this.f60156e != null) {
            this.f60156e = null;
        }
    }
}
