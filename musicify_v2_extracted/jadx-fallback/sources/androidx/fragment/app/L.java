package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public abstract class L extends p491y5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.fragment.app.G f30945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.fragment.app.C2853a f30946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.fragment.app.ComponentCallbacksC2867o f30947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30948f;

    @java.lang.Deprecated
    public L(androidx.fragment.app.G r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f30946d = r0
            r1.f30947e = r0
            r1.f30945c = r2
            return
    }

    @Override // p491y5.a
    public final void a(int r3, java.lang.Object r4) {
            r2 = this;
            androidx.fragment.app.o r4 = (androidx.fragment.app.ComponentCallbacksC2867o) r4
            androidx.fragment.app.a r3 = r2.f30946d
            if (r3 != 0) goto L12
            androidx.fragment.app.G r3 = r2.f30945c
            r3.getClass()
            androidx.fragment.app.a r0 = new androidx.fragment.app.a
            r0.<init>(r3)
            r2.f30946d = r0
        L12:
            androidx.fragment.app.a r3 = r2.f30946d
            r3.getClass()
            androidx.fragment.app.G r0 = r4.mFragmentManager
            if (r0 == 0) goto L3d
            androidx.fragment.app.G r1 = r3.f31027r
            if (r0 != r1) goto L20
            goto L3d
        L20:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Cannot detach Fragment attached to a different FragmentManager. Fragment "
            r3.<init>(r0)
            java.lang.String r4 = r4.toString()
            r3.append(r4)
            java.lang.String r4 = " is already attached to a FragmentManager."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L3d:
            androidx.fragment.app.S$a r0 = new androidx.fragment.app.S$a
            r1 = 6
            r0.<init>(r4, r1)
            r3.b(r0)
            androidx.fragment.app.o r3 = r2.f30947e
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L51
            r3 = 0
            r2.f30947e = r3
        L51:
            return
    }

    @Override // p491y5.a
    public final void b() {
            r3 = this;
            androidx.fragment.app.a r0 = r3.f30946d
            if (r0 == 0) goto L19
            boolean r1 = r3.f30948f
            if (r1 != 0) goto L16
            r1 = 1
            r2 = 0
            r3.f30948f = r1     // Catch: java.lang.Throwable -> L12
            r0.j()     // Catch: java.lang.Throwable -> L12
            r3.f30948f = r2
            goto L16
        L12:
            r0 = move-exception
            r3.f30948f = r2
            throw r0
        L16:
            r0 = 0
            r3.f30946d = r0
        L19:
            return
    }

    @Override // p491y5.a
    public final androidx.fragment.app.ComponentCallbacksC2867o f(androidx.viewpager.widget.ViewPager r8, int r9) {
            r7 = this;
            androidx.fragment.app.a r0 = r7.f30946d
            androidx.fragment.app.G r1 = r7.f30945c
            if (r0 != 0) goto L10
            r1.getClass()
            androidx.fragment.app.a r0 = new androidx.fragment.app.a
            r0.<init>(r1)
            r7.f30946d = r0
        L10:
            long r2 = (long) r9
            int r0 = r8.getId()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "android:switcher:"
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ":"
            r4.append(r0)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            androidx.fragment.app.o r1 = r1.E(r4)
            if (r1 == 0) goto L40
            androidx.fragment.app.a r8 = r7.f30946d
            r8.getClass()
            androidx.fragment.app.S$a r9 = new androidx.fragment.app.S$a
            r0 = 7
            r9.<init>(r1, r0)
            r8.b(r9)
            goto L8b
        L40:
            java.lang.String r1 = "content_type"
            if (r9 != 0) goto L58
            com.apple.android.music.library.fragments.LibraryShowsDetailFragment r9 = new com.apple.android.music.library.fragments.LibraryShowsDetailFragment
            r9.<init>()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r6 = 33
            r4.putInt(r1, r6)
            r9.setArguments(r4)
        L56:
            r1 = r9
            goto L6b
        L58:
            com.apple.android.music.library.fragments.LibraryShowsDetailFragment r9 = new com.apple.android.music.library.fragments.LibraryShowsDetailFragment
            r9.<init>()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r6 = 30
            r4.putInt(r1, r6)
            r9.setArguments(r4)
            goto L56
        L6b:
            androidx.fragment.app.a r9 = r7.f30946d
            int r4 = r8.getId()
            int r8 = r8.getId()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            r6.append(r8)
            r6.append(r0)
            r6.append(r2)
            java.lang.String r8 = r6.toString()
            r0 = 1
            r9.d(r4, r1, r8, r0)
        L8b:
            androidx.fragment.app.o r7 = r7.f30947e
            if (r1 == r7) goto L96
            r7 = 0
            r1.setMenuVisibility(r7)
            r1.setUserVisibleHint(r7)
        L96:
            return r1
    }

    @Override // p491y5.a
    public final boolean g(android.view.View r1, java.lang.Object r2) {
            r0 = this;
            androidx.fragment.app.o r2 = (androidx.fragment.app.ComponentCallbacksC2867o) r2
            android.view.View r0 = r2.getView()
            if (r0 != r1) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // p491y5.a
    public final void h(android.os.Parcelable r1, java.lang.ClassLoader r2) {
            r0 = this;
            return
    }

    @Override // p491y5.a
    public final android.os.Parcelable i() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p491y5.a
    public final void j(java.lang.Object r3) {
            r2 = this;
            androidx.fragment.app.o r3 = (androidx.fragment.app.ComponentCallbacksC2867o) r3
            androidx.fragment.app.o r0 = r2.f30947e
            if (r3 == r0) goto L1a
            if (r0 == 0) goto L11
            r1 = 0
            r0.setMenuVisibility(r1)
            androidx.fragment.app.o r0 = r2.f30947e
            r0.setUserVisibleHint(r1)
        L11:
            r0 = 1
            r3.setMenuVisibility(r0)
            r3.setUserVisibleHint(r0)
            r2.f30947e = r3
        L1a:
            return
    }

    @Override // p491y5.a
    public final void k(androidx.viewpager.widget.ViewPager r3) {
            r2 = this;
            int r3 = r3.getId()
            r0 = -1
            if (r3 == r0) goto L8
            return
        L8:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ViewPager with adapter "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = " requires a view id"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.<init>(r2)
            throw r3
    }
}
