package V;

import F.C1102j;
import W.C2641g;
import W.z0;
import com.apple.android.music.playback.BR;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements InterfaceC2524o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f23155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2522m f23156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z0 f23157c;

    public r(Z z10, C2522m c2522m, z0 z0Var) {
        this.f23155a = z10;
        this.f23156b = c2522m;
        this.f23157c = z0Var;
    }

    @Override // V.InterfaceC2524o
    public final W.N a() {
        return this.f23157c;
    }

    @Override // W.L
    public final int b(Object obj) {
        return this.f23157c.b(obj);
    }

    @Override // V.InterfaceC2524o
    public final F.A c() {
        this.f23156b.getClass();
        return C1102j.f3638a;
    }

    @Override // W.L
    public final Object d(int i10) {
        C2641g c2641gB = this.f23156b.i().b(i10);
        return c2641gB.f24505c.getType().invoke(Integer.valueOf(i10 - c2641gB.f24503a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        return kotlin.jvm.internal.l.c(this.f23156b, ((r) obj).f23156b);
    }

    @Override // W.L
    public final Object f(int i10) {
        Object objA = this.f23157c.a(i10);
        return objA == null ? this.f23156b.j(i10) : objA;
    }

    @Override // V.InterfaceC2524o
    public final S g() {
        return this.f23156b.f23145a;
    }

    @Override // W.L
    public final int getItemCount() {
        return this.f23156b.i().f24646b;
    }

    @Override // W.L
    public final void h(int i10, Object obj, InterfaceC6988n interfaceC6988n, int i11) {
        C6994q c6994qI = interfaceC6988n.i(1493551140);
        int i12 = (c6994qI.e(i10) ? 4 : 2) | i11 | (c6994qI.C(obj) ? 32 : 16) | (c6994qI.O(this) ? 256 : 128);
        if (c6994qI.s(i12 & 1, (i12 & BR.forceLyricsButtonEnabled) != 146)) {
            E0.x.g(obj, i10, this.f23155a.f23095q, H0.i.c(726189336, true, new C2525p(i10, 0, this), c6994qI), c6994qI, ((i12 >> 3) & 14) | 3072 | ((i12 << 3) & 112));
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2526q(this, i10, obj, i11, 0);
        }
    }

    public final int hashCode() {
        return this.f23156b.hashCode();
    }
}
