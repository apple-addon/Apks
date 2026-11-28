package p289o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends android.content.ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static android.content.res.Configuration f66245f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.content.res.Resources.Theme f66247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.view.LayoutInflater f66248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.content.res.Configuration f66249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.content.res.Resources f66250e;

    public d() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public d(android.content.Context r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f66246a = r2
            return
    }

    public final void a(android.content.res.Configuration r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.f66250e
            if (r0 != 0) goto L18
            android.content.res.Configuration r0 = r1.f66249d
            if (r0 != 0) goto L10
            android.content.res.Configuration r0 = new android.content.res.Configuration
            r0.<init>(r2)
            r1.f66249d = r0
            return
        L10:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Override configuration has already been set"
            r1.<init>(r2)
            throw r1
        L18:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "getResources() or getAssets() has already been called"
            r1.<init>(r2)
            throw r1
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(android.content.Context r1) {
            r0 = this;
            super.attachBaseContext(r1)
            return
    }

    public final void b() {
            r2 = this;
            android.content.res.Resources$Theme r0 = r2.f66247b
            if (r0 != 0) goto L1d
            android.content.res.Resources r0 = r2.getResources()
            android.content.res.Resources$Theme r0 = r0.newTheme()
            r2.f66247b = r0
            android.content.Context r0 = r2.getBaseContext()
            android.content.res.Resources$Theme r0 = r0.getTheme()
            if (r0 == 0) goto L1d
            android.content.res.Resources$Theme r1 = r2.f66247b
            r1.setTo(r0)
        L1d:
            android.content.res.Resources$Theme r0 = r2.f66247b
            int r2 = r2.f66246a
            r1 = 1
            r0.applyStyle(r2, r1)
            return
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final android.content.res.AssetManager getAssets() {
            r0 = this;
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.AssetManager r0 = r0.getAssets()
            return r0
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final android.content.res.Resources getResources() {
            r3 = this;
            android.content.res.Resources r0 = r3.f66250e
            if (r0 != 0) goto L32
            android.content.res.Configuration r0 = r3.f66249d
            if (r0 == 0) goto L2c
            android.content.res.Configuration r1 = p289o.d.f66245f
            if (r1 != 0) goto L16
            android.content.res.Configuration r1 = new android.content.res.Configuration
            r1.<init>()
            r2 = 0
            r1.fontScale = r2
            p289o.d.f66245f = r1
        L16:
            android.content.res.Configuration r1 = p289o.d.f66245f
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1f
            goto L2c
        L1f:
            android.content.res.Configuration r0 = r3.f66249d
            android.content.Context r0 = r3.createConfigurationContext(r0)
            android.content.res.Resources r0 = r0.getResources()
            r3.f66250e = r0
            goto L32
        L2c:
            android.content.res.Resources r0 = super.getResources()
            r3.f66250e = r0
        L32:
            android.content.res.Resources r3 = r3.f66250e
            return r3
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final java.lang.Object getSystemService(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "layout_inflater"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L1d
            android.view.LayoutInflater r2 = r1.f66248c
            if (r2 != 0) goto L1a
            android.content.Context r2 = r1.getBaseContext()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            android.view.LayoutInflater r2 = r2.cloneInContext(r1)
            r1.f66248c = r2
        L1a:
            android.view.LayoutInflater r1 = r1.f66248c
            return r1
        L1d:
            android.content.Context r1 = r1.getBaseContext()
            java.lang.Object r1 = r1.getSystemService(r2)
            return r1
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final android.content.res.Resources.Theme getTheme() {
            r1 = this;
            android.content.res.Resources$Theme r0 = r1.f66247b
            if (r0 == 0) goto L5
            return r0
        L5:
            int r0 = r1.f66246a
            if (r0 != 0) goto Le
            r0 = 2132083593(0x7f150389, float:1.9807333E38)
            r1.f66246a = r0
        Le:
            r1.b()
            android.content.res.Resources$Theme r1 = r1.f66247b
            return r1
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int r2) {
            r1 = this;
            int r0 = r1.f66246a
            if (r0 == r2) goto L9
            r1.f66246a = r2
            r1.b()
        L9:
            return
    }
}
