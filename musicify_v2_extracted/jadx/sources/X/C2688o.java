package X;

import W.InterfaceC2657p;
import com.apple.android.music.library3.N0;

/* JADX INFO: renamed from: X.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2688o implements InterfaceC2657p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2677d f25327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25328b;

    public C2688o(C2677d c2677d, int i10) {
        this.f25327a = c2677d;
        this.f25328b = i10;
    }

    @Override // W.InterfaceC2657p
    public final int a() {
        int i10;
        C2677d c2677d = this.f25327a;
        if (c2677d.n().i().size() == 0) {
            return 0;
        }
        int iG = N0.g(c2677d.n());
        int iK = c2677d.n().k() + c2677d.n().h();
        if (iK != 0 && (i10 = iG / iK) >= 1) {
            return i10;
        }
        return 1;
    }

    @Override // W.InterfaceC2657p
    public final boolean b() {
        return !this.f25327a.n().i().isEmpty();
    }

    @Override // W.InterfaceC2657p
    public final int c() {
        return Math.max(0, this.f25327a.f25236e - this.f25328b);
    }

    @Override // W.InterfaceC2657p
    public final int d() {
        C2677d c2677d = this.f25327a;
        return Math.min(c2677d.o() - 1, ((InterfaceC2686m) p042bi.v.l0(c2677d.n().i())).getIndex() + this.f25328b);
    }

    @Override // W.InterfaceC2657p
    public final int getItemCount() {
        return this.f25327a.o();
    }
}
