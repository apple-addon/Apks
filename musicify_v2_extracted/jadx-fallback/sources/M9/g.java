package M9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements androidx.fragment.app.G.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.H f12335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomnavigation.BottomNavigationView f12336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M9.h f12337c;

    public g(M9.h r1, androidx.fragment.app.H r2, com.apple.android.music.common.MainContentActivity r3, java.util.ArrayList r4, com.google.android.material.bottomnavigation.BottomNavigationView r5) {
            r0 = this;
            r0.<init>()
            r0.f12337c = r1
            r0.f12335a = r2
            r0.f12336b = r5
            return
    }

    @Override // androidx.fragment.app.G.p
    public final void c() {
            r5 = this;
            androidx.fragment.app.H r0 = r5.f12335a
            int r1 = r0.H()
            M9.h r2 = r5.f12337c
            r3 = 1
            if (r1 != 0) goto L12
            java.lang.String r1 = r2.f12341c
            androidx.fragment.app.o r0 = r0.E(r1)
            goto L27
        L12:
            int r1 = r0.H()
            int r1 = r1 - r3
            java.util.ArrayList<androidx.fragment.app.a> r4 = r0.f30884d
            java.lang.Object r1 = r4.get(r1)
            androidx.fragment.app.G$k r1 = (androidx.fragment.app.G.k) r1
            java.lang.String r1 = r1.getName()
            androidx.fragment.app.o r0 = r0.E(r1)
        L27:
            if (r0 == 0) goto L53
            boolean r1 = r0 instanceof androidx.navigation.fragment.NavHostFragment
            if (r1 != 0) goto L2e
            goto L53
        L2e:
            androidx.navigation.fragment.NavHostFragment r0 = (androidx.navigation.fragment.NavHostFragment) r0
            java.lang.String r1 = r0.getTag()
            r2.f12339a = r1
            O4.J r0 = r0.d1()
            R4.m r0 = r0.f14735b
            O4.H r0 = r0.g()
            R4.q r0 = r0.f14644g
            int r0 = r0.f16926c
            com.google.android.material.bottomnavigation.BottomNavigationView r5 = r5.f12336b
            android.view.Menu r5 = r5.getMenu()
            android.view.MenuItem r5 = r5.findItem(r0)
            if (r5 == 0) goto L53
            r5.setChecked(r3)
        L53:
            return
    }
}
