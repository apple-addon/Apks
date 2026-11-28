package p292Nj;

import p150H.C1787a;

/* JADX INFO: renamed from: Nj.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4096d0 implements InterfaceC4114m0 {

    /* JADX INFO: renamed from: a */
    public final boolean f13787a;

    public C4096d0(boolean z10) {
        this.f13787a = z10;
    }

    @Override // p292Nj.InterfaceC4114m0
    /* JADX INFO: renamed from: b */
    public final C4043B0 mo6122b() {
        return null;
    }

    @Override // p292Nj.InterfaceC4114m0
    public final boolean isActive() {
        return this.f13787a;
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("Empty{"), this.f13787a ? "Active" : "New", '}');
    }
}
