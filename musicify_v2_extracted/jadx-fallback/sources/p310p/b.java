package p310p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements p506z0.InterfaceC6959c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f67473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f67474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f67475c;

    public b(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f67473a = r1
            return
    }

    public b(java.lang.Object r2) {
            r1 = this;
            r1.<init>()
            r1.f67473a = r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f67474b = r0
            r1.f67475c = r2
            return
    }

    @Override // p506z0.InterfaceC6959c
    public java.lang.Object b() {
            r0 = this;
            java.lang.Object r0 = r0.f67475c
            return r0
    }

    public void clear() {
            r1 = this;
            java.lang.Object r0 = r1.f67474b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.lang.Object r0 = r1.f67473a
            r1.f67475c = r0
            r1.o()
            return
    }

    @Override // p506z0.InterfaceC6959c
    public void j(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f67475c
            java.lang.Object r1 = r2.f67474b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            r2.f67475c = r3
            return
    }

    @Override // p506z0.InterfaceC6959c
    public void l() {
            r2 = this;
            java.lang.Object r0 = r2.f67474b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.remove(r1)
            r2.f67475c = r0
            return
    }

    public android.view.MenuItem m(android.view.MenuItem r3) {
            r2 = this;
            boolean r0 = r3 instanceof p313p2.b
            if (r0 == 0) goto L30
            p2.b r3 = (p313p2.b) r3
            java.lang.Object r0 = r2.f67474b
            F.b0 r0 = (F.b0) r0
            if (r0 != 0) goto L13
            F.b0 r0 = new F.b0
            r0.<init>()
            r2.f67474b = r0
        L13:
            java.lang.Object r0 = r2.f67474b
            F.b0 r0 = (F.b0) r0
            java.lang.Object r0 = r0.get(r3)
            android.view.MenuItem r0 = (android.view.MenuItem) r0
            if (r0 != 0) goto L2f
            p.c r0 = new p.c
            java.lang.Object r1 = r2.f67473a
            android.content.Context r1 = (android.content.Context) r1
            r0.<init>(r1, r3)
            java.lang.Object r2 = r2.f67474b
            F.b0 r2 = (F.b0) r2
            r2.put(r3, r0)
        L2f:
            return r0
        L30:
            return r3
    }

    public android.view.SubMenu n(android.view.SubMenu r3) {
            r2 = this;
            boolean r0 = r3 instanceof p313p2.c
            if (r0 == 0) goto L30
            p2.c r3 = (p313p2.c) r3
            java.lang.Object r0 = r2.f67475c
            F.b0 r0 = (F.b0) r0
            if (r0 != 0) goto L13
            F.b0 r0 = new F.b0
            r0.<init>()
            r2.f67475c = r0
        L13:
            java.lang.Object r0 = r2.f67475c
            F.b0 r0 = (F.b0) r0
            java.lang.Object r0 = r0.get(r3)
            android.view.SubMenu r0 = (android.view.SubMenu) r0
            if (r0 != 0) goto L2f
            p.g r0 = new p.g
            java.lang.Object r1 = r2.f67473a
            android.content.Context r1 = (android.content.Context) r1
            r0.<init>(r1, r3)
            java.lang.Object r2 = r2.f67475c
            F.b0 r2 = (F.b0) r2
            r2.put(r3, r0)
        L2f:
            return r0
        L30:
            return r3
    }

    public abstract void o();
}
