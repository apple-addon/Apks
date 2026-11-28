package Z3;

import J3.C1365w;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC2808p f27987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M f27988g;

    public H(int i10, int i11, String str) {
        this.f27982a = i10;
        this.f27983b = i11;
        this.f27984c = str;
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f27987f = interfaceC2808p;
        M mTrack = interfaceC2808p.track(1024, 4);
        this.f27988g = mTrack;
        z3.r.a aVar = new z3.r.a();
        String str = this.f27984c;
        aVar.f86958m = p509z3.A.n(str);
        aVar.f86959n = p509z3.A.n(str);
        C1365w.a(aVar, mTrack);
        this.f27987f.endTracks();
        this.f27987f.b(new I());
        this.f27986e = 1;
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        int i10 = this.f27983b;
        int i11 = this.f27982a;
        F3.m.y((i11 == -1 || i10 == -1) ? false : true);
        C3.K k10 = new C3.K(i10);
        ((C2802j) interfaceC2807o).peekFully(k10.f1638a, 0, i10, false);
        return k10.H() == i11;
    }

    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        int i10 = this.f27986e;
        if (i10 != 1) {
            if (i10 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        M m10 = this.f27988g;
        m10.getClass();
        int iA = m10.a(interfaceC2807o, 1024, true);
        if (iA != -1) {
            this.f27985d += iA;
            return 0;
        }
        this.f27986e = 2;
        this.f27988g.e(0L, 1, this.f27985d, 0, null);
        this.f27985d = 0;
        return 0;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        if (j10 == 0 || this.f27986e == 1) {
            this.f27986e = 1;
            this.f27985d = 0;
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
