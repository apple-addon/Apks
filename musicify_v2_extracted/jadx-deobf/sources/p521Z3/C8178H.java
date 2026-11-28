package p521Z3;

import java.io.IOException;
import p047C3.C0497K;
import p112F3.C1255m;
import p195J3.C2531w;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: Z3.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8178H implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public final int f28378a;

    /* JADX INFO: renamed from: b */
    public final int f28379b;

    /* JADX INFO: renamed from: c */
    public final String f28380c;

    /* JADX INFO: renamed from: d */
    public int f28381d;

    /* JADX INFO: renamed from: e */
    public int f28382e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8202p f28383f;

    /* JADX INFO: renamed from: g */
    public InterfaceC8183M f28384g;

    public C8178H(int i10, int i11, String str) {
        this.f28378a = i10;
        this.f28379b = i11;
        this.f28380c = str;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f28383f = interfaceC8202p;
        InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(1024, 4);
        this.f28384g = interfaceC8183MTrack;
        C25739r.a aVar = new C25739r.a();
        String str = this.f28380c;
        aVar.f88892m = C25700A.m32069n(str);
        aVar.f88893n = C25700A.m32069n(str);
        C2531w.m4039a(aVar, interfaceC8183MTrack);
        this.f28383f.endTracks();
        this.f28383f.mo5365b(new C8179I());
        this.f28382e = 1;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        int i10 = this.f28379b;
        int i11 = this.f28378a;
        C1255m.m2211y((i11 == -1 || i10 == -1) ? false : true);
        C0497K c0497k = new C0497K(i10);
        ((C8196j) interfaceC8201o).peekFully(c0497k.f1631a, 0, i10, false);
        return c0497k.m877H() == i11;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        int i10 = this.f28382e;
        if (i10 != 1) {
            if (i10 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        InterfaceC8183M interfaceC8183M = this.f28384g;
        interfaceC8183M.getClass();
        int iMo7218a = interfaceC8183M.mo7218a(interfaceC8201o, 1024, true);
        if (iMo7218a != -1) {
            this.f28381d += iMo7218a;
            return 0;
        }
        this.f28382e = 2;
        this.f28384g.mo5384e(0L, 1, this.f28381d, 0, null);
        this.f28381d = 0;
        return 0;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        if (j10 == 0 || this.f28382e == 1) {
            this.f28382e = 1;
            this.f28381d = 0;
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
