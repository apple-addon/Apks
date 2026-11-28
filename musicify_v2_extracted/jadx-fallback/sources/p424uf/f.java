package p424uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends androidx.appcompat.view.menu.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f76923A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final java.lang.Class<?> f76924z;

    public f(android.content.Context r1, java.lang.Class<?> r2, int r3) {
            r0 = this;
            r0.<init>(r1)
            r0.f76924z = r2
            r0.f76923A = r3
            return
    }

    @Override // androidx.appcompat.view.menu.f
    public final androidx.appcompat.view.menu.h a(int r4, int r5, int r6, java.lang.CharSequence r7) {
            r3 = this;
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r3.f29434f
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 + r1
            int r2 = r3.f76923A
            if (r0 > r2) goto L1a
            r3.y()
            androidx.appcompat.view.menu.h r4 = super.a(r4, r5, r6, r7)
            r4.d(r1)
            r3.x()
            return r4
        L1a:
            java.lang.Class<?> r3 = r3.f76924z
            java.lang.String r3 = r3.getSimpleName()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Maximum number of items supported by "
            java.lang.String r6 = " is "
            java.lang.String r7 = ". Limit can be checked with "
            java.lang.StringBuilder r5 = J3.G.c(r5, r2, r3, r6, r7)
            java.lang.String r6 = "#getMaxItemCount()"
            java.lang.String r3 = J3.B.a(r5, r3, r6)
            r4.<init>(r3)
            throw r4
    }

    @Override // androidx.appcompat.view.menu.f, android.view.Menu
    public final android.view.SubMenu addSubMenu(int r1, int r2, int r3, java.lang.CharSequence r4) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.Class<?> r0 = r0.f76924z
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r2 = " does not support submenus"
            java.lang.String r0 = r0.concat(r2)
            r1.<init>(r0)
            throw r1
    }
}
