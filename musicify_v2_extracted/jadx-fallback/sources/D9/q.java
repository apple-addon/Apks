package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q extends D9.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2834f;

    public q() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f2831c = r0
            r1.f2832d = r0
            r0 = 1
            r1.f2833e = r0
            r0 = -1
            r1.f2834f = r0
            return
    }

    @Override // D9.e
    public void a() {
            r2 = this;
            super.a()
            boolean r2 = r2.f2833e
            if (r2 == 0) goto L16
            lh.b r2 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r0 = new com.apple.android.music.events.SnackBarEvent
            r1 = 2132019787(0x7f140a4b, float:1.9677919E38)
            r0.<init>(r1)
            r2.f(r0)
        L16:
            return
    }

    @Override // D9.e
    public void c() {
            r4 = this;
            super.c()
            int r0 = r4.n()
            if (r0 != 0) goto Lc
            r0 = 0
            r4.f2833e = r0
        Lc:
            boolean r0 = r4.f2833e
            if (r0 == 0) goto L4d
            int r0 = r4.m()
            r1 = -1
            if (r0 != r1) goto L28
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r1 = new com.apple.android.music.events.SnackBarEvent
            int r4 = r4.n()
            r1.<init>(r4)
            r0.f(r1)
            return
        L28:
            com.apple.android.music.events.SnackBarEvent r0 = new com.apple.android.music.events.SnackBarEvent
            int r1 = r4.n()
            int r2 = r4.m()
            android.view.View$OnClickListener r3 = r4.l()
            r0.<init>(r1, r2, r3)
            com.google.android.material.snackbar.Snackbar$a r4 = r4.o()
            if (r4 == 0) goto L46
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r4)
            r0.f43092g = r1
        L46:
            lh.b r4 = p248lh.b.b()
            r4.f(r0)
        L4d:
            return
    }

    public android.view.View.OnClickListener l() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int m() {
            r1 = this;
            boolean r0 = r1 instanceof D9.g
            if (r0 != 0) goto L8
            boolean r0 = r1 instanceof D9.c
            if (r0 == 0) goto L10
        L8:
            boolean r1 = r1.f2831c
            if (r1 == 0) goto L10
            r1 = 2132019809(0x7f140a61, float:1.9677963E38)
            return r1
        L10:
            r1 = -1
            return r1
    }

    public abstract int n();

    public com.google.android.material.snackbar.Snackbar.a o() {
            r0 = this;
            r0 = 0
            return r0
    }
}
