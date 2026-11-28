package Nj;

import H.C1151a;

/* JADX INFO: renamed from: Nj.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1694d0 implements InterfaceC1712m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13613a;

    public C1694d0(boolean z10) {
        this.f13613a = z10;
    }

    @Override // Nj.InterfaceC1712m0
    public final B0 b() {
        return null;
    }

    @Override // Nj.InterfaceC1712m0
    public final boolean isActive() {
        return this.f13613a;
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("Empty{"), this.f13613a ? "Active" : "New", '}');
    }
}
