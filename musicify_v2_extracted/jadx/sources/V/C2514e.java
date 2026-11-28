package V;

import O.D0;
import W.InterfaceC2657p;
import com.apple.android.music.library3.X0;

/* JADX INFO: renamed from: V.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2514e implements InterfaceC2657p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f23122a;

    public C2514e(Z z10) {
        this.f23122a = z10;
    }

    @Override // W.InterfaceC2657p
    public final int a() {
        int i10;
        Z z10 = this.f23122a;
        if (z10.i().h().isEmpty()) {
            return 0;
        }
        E eI = z10.i();
        int iC = (int) (eI.a() == D0.Vertical ? eI.c() & 4294967295L : eI.c() >> 32);
        int i11 = X0.i(z10.i());
        if (i11 != 0 && (i10 = iC / i11) >= 1) {
            return i10;
        }
        return 1;
    }

    @Override // W.InterfaceC2657p
    public final boolean b() {
        return !this.f23122a.i().h().isEmpty();
    }

    @Override // W.InterfaceC2657p
    public final int c() {
        return this.f23122a.g();
    }

    @Override // W.InterfaceC2657p
    public final int d() {
        return ((InterfaceC2523n) p042bi.v.l0(this.f23122a.i().h())).getIndex();
    }

    @Override // W.InterfaceC2657p
    public final int getItemCount() {
        return this.f23122a.i().k();
    }
}
