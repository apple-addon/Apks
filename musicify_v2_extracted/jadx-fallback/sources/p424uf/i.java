package p424uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements androidx.appcompat.view.menu.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomnavigation.BottomNavigationView f76963a;

    public i(com.google.android.material.bottomnavigation.BottomNavigationView r1) {
            r0 = this;
            r0.<init>()
            r0.f76963a = r1
            return
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(androidx.appcompat.view.menu.f r3, android.view.MenuItem r4) {
            r2 = this;
            com.google.android.material.bottomnavigation.BottomNavigationView r2 = r2.f76963a
            uf.j$a r3 = r2.f76969f
            r0 = 1
            if (r3 == 0) goto L17
            int r3 = r4.getItemId()
            int r1 = r2.getSelectedItemId()
            if (r3 != r1) goto L17
            uf.j$a r2 = r2.f76969f
            r2.a(r4)
            return r0
        L17:
            uf.j$b r2 = r2.f76968e
            if (r2 == 0) goto L22
            boolean r2 = r2.a(r4)
            if (r2 != 0) goto L22
            return r0
        L22:
            r2 = 0
            return r2
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(androidx.appcompat.view.menu.f r1) {
            r0 = this;
            return
    }
}
