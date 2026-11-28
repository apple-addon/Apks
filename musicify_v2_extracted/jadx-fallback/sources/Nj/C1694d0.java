package Nj;

/* JADX INFO: renamed from: Nj.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1694d0 implements Nj.InterfaceC1712m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13613a;

    public C1694d0(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f13613a = r1
            return
    }

    @Override // Nj.InterfaceC1712m0
    public final Nj.B0 b() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Nj.InterfaceC1712m0
    public final boolean isActive() {
            r0 = this;
            boolean r0 = r0.f13613a
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Empty{"
            r0.<init>(r1)
            boolean r2 = r2.f13613a
            if (r2 == 0) goto Le
            java.lang.String r2 = "Active"
            goto L10
        Le:
            java.lang.String r2 = "New"
        L10:
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
