package androidx.appcompat.view.menu;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f implements p313p2.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f29428y = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f29429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.res.Resources f29430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.appcompat.view.menu.f.a f29433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList<androidx.appcompat.view.menu.h> f29434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList<androidx.appcompat.view.menu.h> f29435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.ArrayList<androidx.appcompat.view.menu.h> f29437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.ArrayList<androidx.appcompat.view.menu.h> f29438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29439k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public java.lang.CharSequence f29440m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public android.graphics.drawable.Drawable f29441n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public android.view.View f29442o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f29443p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f29444q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f29445r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f29446s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final java.util.ArrayList<androidx.appcompat.view.menu.h> f29447t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.j>> f29448u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.appcompat.view.menu.h f29449v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f29450x;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean a(androidx.appcompat.view.menu.f r1, android.view.MenuItem r2);

        void b(androidx.appcompat.view.menu.f r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        boolean d(androidx.appcompat.view.menu.h r1);
    }

    static {
            r0 = 6
            int[] r0 = new int[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [1, 4, 5, 3, 2, 0} // fill-array
            androidx.appcompat.view.menu.f.f29428y = r0
            return
    }

    public f(android.content.Context r5) {
            r4 = this;
            r4.<init>()
            r0 = 0
            r4.l = r0
            r4.f29443p = r0
            r4.f29444q = r0
            r4.f29445r = r0
            r4.f29446s = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.f29447t = r1
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r4.f29448u = r1
            r4.w = r0
            r4.f29429a = r5
            android.content.res.Resources r1 = r5.getResources()
            r4.f29430b = r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r4.f29434f = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r4.f29435g = r2
            r2 = 1
            r4.f29436h = r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4.f29437i = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4.f29438j = r3
            r4.f29439k = r2
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.keyboard
            if (r1 == r2) goto L5a
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.shouldShowMenuShortcutsWhenKeyboardPresent()
            if (r5 == 0) goto L5a
            r0 = r2
        L5a:
            r4.f29432d = r0
            return
    }

    public androidx.appcompat.view.menu.h a(int r11, int r12, int r13, java.lang.CharSequence r14) {
            r10 = this;
            r0 = -65536(0xffffffffffff0000, float:NaN)
            r0 = r0 & r13
            int r0 = r0 >> 16
            if (r0 < 0) goto L43
            r1 = 6
            if (r0 >= r1) goto L43
            int[] r1 = androidx.appcompat.view.menu.f.f29428y
            r0 = r1[r0]
            int r0 = r0 << 16
            r1 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r13
            r7 = r0 | r1
            int r9 = r10.l
            androidx.appcompat.view.menu.h r2 = new androidx.appcompat.view.menu.h
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r8 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            java.util.ArrayList<androidx.appcompat.view.menu.h> r10 = r3.f29434f
            int r11 = r10.size()
            r12 = 1
            int r11 = r11 - r12
        L2a:
            if (r11 < 0) goto L3b
            java.lang.Object r13 = r10.get(r11)
            androidx.appcompat.view.menu.h r13 = (androidx.appcompat.view.menu.h) r13
            int r13 = r13.f29460d
            if (r13 > r7) goto L38
            int r11 = r11 + r12
            goto L3c
        L38:
            int r11 = r11 + (-1)
            goto L2a
        L3b:
            r11 = 0
        L3c:
            r10.add(r11, r2)
            r3.p(r12)
            return r2
        L43:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "order does not contain a valid category."
            r10.<init>(r11)
            throw r10
    }

    @Override // android.view.Menu
    public final android.view.MenuItem add(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.f29430b
            java.lang.String r2 = r0.getString(r2)
            r0 = 0
            androidx.appcompat.view.menu.h r1 = r1.a(r0, r0, r0, r2)
            return r1
    }

    @Override // android.view.Menu
    public final android.view.MenuItem add(int r2, int r3, int r4, int r5) {
            r1 = this;
            android.content.res.Resources r0 = r1.f29430b
            java.lang.String r5 = r0.getString(r5)
            androidx.appcompat.view.menu.h r1 = r1.a(r2, r3, r4, r5)
            return r1
    }

    @Override // android.view.Menu
    public final android.view.MenuItem add(int r1, int r2, int r3, java.lang.CharSequence r4) {
            r0 = this;
            androidx.appcompat.view.menu.h r0 = r0.a(r1, r2, r3, r4)
            return r0
    }

    @Override // android.view.Menu
    public final android.view.MenuItem add(java.lang.CharSequence r2) {
            r1 = this;
            r0 = 0
            androidx.appcompat.view.menu.h r1 = r1.a(r0, r0, r0, r2)
            return r1
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int r8, int r9, int r10, android.content.ComponentName r11, android.content.Intent[] r12, android.content.Intent r13, int r14, android.view.MenuItem[] r15) {
            r7 = this;
            android.content.Context r0 = r7.f29429a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            r1 = 0
            java.util.List r11 = r0.queryIntentActivityOptions(r11, r12, r13, r1)
            if (r11 == 0) goto L12
            int r2 = r11.size()
            goto L13
        L12:
            r2 = r1
        L13:
            r14 = r14 & 1
            if (r14 != 0) goto L1a
            r7.removeGroup(r8)
        L1a:
            if (r1 >= r2) goto L5b
            java.lang.Object r14 = r11.get(r1)
            android.content.pm.ResolveInfo r14 = (android.content.pm.ResolveInfo) r14
            android.content.Intent r3 = new android.content.Intent
            int r4 = r14.specificIndex
            if (r4 >= 0) goto L2a
            r4 = r13
            goto L2c
        L2a:
            r4 = r12[r4]
        L2c:
            r3.<init>(r4)
            android.content.ComponentName r4 = new android.content.ComponentName
            android.content.pm.ActivityInfo r5 = r14.activityInfo
            android.content.pm.ApplicationInfo r6 = r5.applicationInfo
            java.lang.String r6 = r6.packageName
            java.lang.String r5 = r5.name
            r4.<init>(r6, r5)
            r3.setComponent(r4)
            java.lang.CharSequence r4 = r14.loadLabel(r0)
            androidx.appcompat.view.menu.h r4 = r7.a(r8, r9, r10, r4)
            android.graphics.drawable.Drawable r5 = r14.loadIcon(r0)
            r4.setIcon(r5)
            r4.f29463g = r3
            if (r15 == 0) goto L58
            int r14 = r14.specificIndex
            if (r14 < 0) goto L58
            r15[r14] = r4
        L58:
            int r1 = r1 + 1
            goto L1a
        L5b:
            return r2
    }

    @Override // android.view.Menu
    public final android.view.SubMenu addSubMenu(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.f29430b
            java.lang.String r2 = r0.getString(r2)
            r0 = 0
            android.view.SubMenu r1 = r1.addSubMenu(r0, r0, r0, r2)
            return r1
    }

    @Override // android.view.Menu
    public final android.view.SubMenu addSubMenu(int r2, int r3, int r4, int r5) {
            r1 = this;
            android.content.res.Resources r0 = r1.f29430b
            java.lang.String r5 = r0.getString(r5)
            android.view.SubMenu r1 = r1.addSubMenu(r2, r3, r4, r5)
            return r1
    }

    @Override // android.view.Menu
    public android.view.SubMenu addSubMenu(int r1, int r2, int r3, java.lang.CharSequence r4) {
            r0 = this;
            androidx.appcompat.view.menu.h r1 = r0.a(r1, r2, r3, r4)
            androidx.appcompat.view.menu.m r2 = new androidx.appcompat.view.menu.m
            android.content.Context r3 = r0.f29429a
            r2.<init>(r3, r0, r1)
            r1.f29470o = r2
            java.lang.CharSequence r0 = r1.f29461e
            r2.setHeaderTitle(r0)
            return r2
    }

    @Override // android.view.Menu
    public final android.view.SubMenu addSubMenu(java.lang.CharSequence r2) {
            r1 = this;
            r0 = 0
            android.view.SubMenu r1 = r1.addSubMenu(r0, r0, r0, r2)
            return r1
    }

    public final void b(androidx.appcompat.view.menu.j r3, android.content.Context r4) {
            r2 = this;
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.j>> r0 = r2.f29448u
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r3)
            r0.add(r1)
            r3.l(r4, r2)
            r3 = 1
            r2.f29439k = r3
            return
    }

    public final void c(boolean r5) {
            r4 = this;
            boolean r0 = r4.f29446s
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.f29446s = r0
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.j>> r0 = r4.f29448u
            java.util.Iterator r1 = r0.iterator()
        Le:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r1.next()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r3 = r2.get()
            androidx.appcompat.view.menu.j r3 = (androidx.appcompat.view.menu.j) r3
            if (r3 != 0) goto L26
            r0.remove(r2)
            goto Le
        L26:
            r3.c(r4, r5)
            goto Le
        L2a:
            r5 = 0
            r4.f29446s = r5
            return
    }

    @Override // android.view.Menu
    public final void clear() {
            r1 = this;
            androidx.appcompat.view.menu.h r0 = r1.f29449v
            if (r0 == 0) goto L7
            r1.d(r0)
        L7:
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r1.f29434f
            r0.clear()
            r0 = 1
            r1.p(r0)
            return
    }

    public final void clearHeader() {
            r1 = this;
            r0 = 0
            r1.f29441n = r0
            r1.f29440m = r0
            r1.f29442o = r0
            r0 = 0
            r1.p(r0)
            return
    }

    @Override // android.view.Menu
    public final void close() {
            r1 = this;
            r0 = 1
            r1.c(r0)
            return
    }

    public boolean d(androidx.appcompat.view.menu.h r6) {
            r5 = this;
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.j>> r0 = r5.f29448u
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 != 0) goto L3b
            androidx.appcompat.view.menu.h r1 = r5.f29449v
            if (r1 == r6) goto Le
            goto L3b
        Le:
            r5.y()
            java.util.Iterator r1 = r0.iterator()
        L15:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L33
            java.lang.Object r3 = r1.next()
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            java.lang.Object r4 = r3.get()
            androidx.appcompat.view.menu.j r4 = (androidx.appcompat.view.menu.j) r4
            if (r4 != 0) goto L2d
            r0.remove(r3)
            goto L15
        L2d:
            boolean r2 = r4.e(r6)
            if (r2 == 0) goto L15
        L33:
            r5.x()
            if (r2 == 0) goto L3b
            r6 = 0
            r5.f29449v = r6
        L3b:
            return r2
    }

    public boolean e(androidx.appcompat.view.menu.f r1, android.view.MenuItem r2) {
            r0 = this;
            androidx.appcompat.view.menu.f$a r0 = r0.f29433e
            if (r0 == 0) goto Lc
            boolean r0 = r0.a(r1, r2)
            if (r0 == 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public boolean f(androidx.appcompat.view.menu.h r6) {
            r5 = this;
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.j>> r0 = r5.f29448u
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            r5.y()
            java.util.Iterator r1 = r0.iterator()
        L11:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L2f
            java.lang.Object r3 = r1.next()
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            java.lang.Object r4 = r3.get()
            androidx.appcompat.view.menu.j r4 = (androidx.appcompat.view.menu.j) r4
            if (r4 != 0) goto L29
            r0.remove(r3)
            goto L11
        L29:
            boolean r2 = r4.i(r6)
            if (r2 == 0) goto L11
        L2f:
            r5.x()
            if (r2 == 0) goto L36
            r5.f29449v = r6
        L36:
            return r2
    }

    @Override // android.view.Menu
    public final android.view.MenuItem findItem(int r5) {
            r4 = this;
            java.util.ArrayList<androidx.appcompat.view.menu.h> r4 = r4.f29434f
            int r0 = r4.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L26
            java.lang.Object r2 = r4.get(r1)
            androidx.appcompat.view.menu.h r2 = (androidx.appcompat.view.menu.h) r2
            int r3 = r2.f29457a
            if (r3 != r5) goto L14
            return r2
        L14:
            boolean r3 = r2.hasSubMenu()
            if (r3 == 0) goto L23
            androidx.appcompat.view.menu.m r2 = r2.f29470o
            android.view.MenuItem r2 = r2.findItem(r5)
            if (r2 == 0) goto L23
            return r2
        L23:
            int r1 = r1 + 1
            goto L7
        L26:
            r4 = 0
            return r4
    }

    public final androidx.appcompat.view.menu.h g(int r10, android.view.KeyEvent r11) {
            r9 = this;
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r9.f29447t
            r0.clear()
            r9.h(r0, r10, r11)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lf
            goto L5f
        Lf:
            int r1 = r11.getMetaState()
            android.view.KeyCharacterMap$KeyData r2 = new android.view.KeyCharacterMap$KeyData
            r2.<init>()
            r11.getKeyData(r2)
            int r11 = r0.size()
            r3 = 1
            r4 = 0
            if (r11 != r3) goto L2a
            java.lang.Object r9 = r0.get(r4)
            androidx.appcompat.view.menu.h r9 = (androidx.appcompat.view.menu.h) r9
            return r9
        L2a:
            boolean r9 = r9.n()
            r3 = r4
        L2f:
            if (r3 >= r11) goto L5f
            java.lang.Object r5 = r0.get(r3)
            androidx.appcompat.view.menu.h r5 = (androidx.appcompat.view.menu.h) r5
            if (r9 == 0) goto L3c
            char r6 = r5.f29466j
            goto L3e
        L3c:
            char r6 = r5.f29464h
        L3e:
            char[] r7 = r2.meta
            char r8 = r7[r4]
            if (r6 != r8) goto L48
            r8 = r1 & 2
            if (r8 == 0) goto L5b
        L48:
            r8 = 2
            char r7 = r7[r8]
            if (r6 != r7) goto L51
            r7 = r1 & 2
            if (r7 != 0) goto L5b
        L51:
            if (r9 == 0) goto L5c
            r7 = 8
            if (r6 != r7) goto L5c
            r6 = 67
            if (r10 != r6) goto L5c
        L5b:
            return r5
        L5c:
            int r3 = r3 + 1
            goto L2f
        L5f:
            r9 = 0
            return r9
    }

    @Override // android.view.Menu
    public final android.view.MenuItem getItem(int r1) {
            r0 = this;
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r0.f29434f
            java.lang.Object r0 = r0.get(r1)
            android.view.MenuItem r0 = (android.view.MenuItem) r0
            return r0
    }

    public final void h(java.util.ArrayList r13, int r14, android.view.KeyEvent r15) {
            r12 = this;
            boolean r0 = r12.n()
            int r1 = r15.getModifiers()
            android.view.KeyCharacterMap$KeyData r2 = new android.view.KeyCharacterMap$KeyData
            r2.<init>()
            boolean r3 = r15.getKeyData(r2)
            r4 = 67
            if (r3 != 0) goto L18
            if (r14 == r4) goto L18
            goto L6a
        L18:
            java.util.ArrayList<androidx.appcompat.view.menu.h> r12 = r12.f29434f
            int r3 = r12.size()
            r5 = 0
            r6 = r5
        L20:
            if (r6 >= r3) goto L6a
            java.lang.Object r7 = r12.get(r6)
            androidx.appcompat.view.menu.h r7 = (androidx.appcompat.view.menu.h) r7
            boolean r8 = r7.hasSubMenu()
            if (r8 == 0) goto L33
            androidx.appcompat.view.menu.m r8 = r7.f29470o
            r8.h(r13, r14, r15)
        L33:
            if (r0 == 0) goto L38
            char r8 = r7.f29466j
            goto L3a
        L38:
            char r8 = r7.f29464h
        L3a:
            if (r0 == 0) goto L3f
            int r9 = r7.f29467k
            goto L41
        L3f:
            int r9 = r7.f29465i
        L41:
            r10 = 69647(0x1100f, float:9.7596E-41)
            r11 = r1 & r10
            r9 = r9 & r10
            if (r11 != r9) goto L67
            if (r8 == 0) goto L67
            char[] r9 = r2.meta
            char r10 = r9[r5]
            if (r8 == r10) goto L5e
            r10 = 2
            char r9 = r9[r10]
            if (r8 == r9) goto L5e
            if (r0 == 0) goto L67
            r9 = 8
            if (r8 != r9) goto L67
            if (r14 != r4) goto L67
        L5e:
            boolean r8 = r7.isEnabled()
            if (r8 == 0) goto L67
            r13.add(r7)
        L67:
            int r6 = r6 + 1
            goto L20
        L6a:
            return
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
            r4 = this;
            boolean r0 = r4.f29450x
            if (r0 == 0) goto L5
            goto L1b
        L5:
            java.util.ArrayList<androidx.appcompat.view.menu.h> r4 = r4.f29434f
            int r0 = r4.size()
            r1 = 0
            r2 = r1
        Ld:
            if (r2 >= r0) goto L20
            java.lang.Object r3 = r4.get(r2)
            androidx.appcompat.view.menu.h r3 = (androidx.appcompat.view.menu.h) r3
            boolean r3 = r3.isVisible()
            if (r3 == 0) goto L1d
        L1b:
            r4 = 1
            return r4
        L1d:
            int r2 = r2 + 1
            goto Ld
        L20:
            return r1
    }

    public final void i() {
            r9 = this;
            java.util.ArrayList r0 = r9.l()
            boolean r1 = r9.f29439k
            if (r1 != 0) goto L9
            return
        L9:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.j>> r1 = r9.f29448u
            java.util.Iterator r2 = r1.iterator()
            r3 = 0
            r4 = r3
        L11:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L2f
            java.lang.Object r5 = r2.next()
            java.lang.ref.WeakReference r5 = (java.lang.ref.WeakReference) r5
            java.lang.Object r6 = r5.get()
            androidx.appcompat.view.menu.j r6 = (androidx.appcompat.view.menu.j) r6
            if (r6 != 0) goto L29
            r1.remove(r5)
            goto L11
        L29:
            boolean r5 = r6.k()
            r4 = r4 | r5
            goto L11
        L2f:
            java.util.ArrayList<androidx.appcompat.view.menu.h> r1 = r9.f29437i
            java.util.ArrayList<androidx.appcompat.view.menu.h> r2 = r9.f29438j
            if (r4 == 0) goto L59
            r1.clear()
            r2.clear()
            int r4 = r0.size()
            r5 = r3
        L40:
            if (r5 >= r4) goto L66
            java.lang.Object r6 = r0.get(r5)
            androidx.appcompat.view.menu.h r6 = (androidx.appcompat.view.menu.h) r6
            int r7 = r6.f29478x
            r8 = 32
            r7 = r7 & r8
            if (r7 != r8) goto L53
            r1.add(r6)
            goto L56
        L53:
            r2.add(r6)
        L56:
            int r5 = r5 + 1
            goto L40
        L59:
            r1.clear()
            r2.clear()
            java.util.ArrayList r0 = r9.l()
            r2.addAll(r0)
        L66:
            r9.f29439k = r3
            return
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int r1, android.view.KeyEvent r2) {
            r0 = this;
            androidx.appcompat.view.menu.h r0 = r0.g(r1, r2)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public java.lang.String j() {
            r0 = this;
            java.lang.String r0 = "android:menu:actionviewstates"
            return r0
    }

    public androidx.appcompat.view.menu.f k() {
            r0 = this;
            return r0
    }

    public final java.util.ArrayList<androidx.appcompat.view.menu.h> l() {
            r7 = this;
            boolean r0 = r7.f29436h
            java.util.ArrayList<androidx.appcompat.view.menu.h> r1 = r7.f29435g
            if (r0 != 0) goto L7
            return r1
        L7:
            r1.clear()
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r7.f29434f
            int r2 = r0.size()
            r3 = 0
            r4 = r3
        L12:
            if (r4 >= r2) goto L26
            java.lang.Object r5 = r0.get(r4)
            androidx.appcompat.view.menu.h r5 = (androidx.appcompat.view.menu.h) r5
            boolean r6 = r5.isVisible()
            if (r6 == 0) goto L23
            r1.add(r5)
        L23:
            int r4 = r4 + 1
            goto L12
        L26:
            r7.f29436h = r3
            r0 = 1
            r7.f29439k = r0
            return r1
    }

    public boolean m() {
            r0 = this;
            boolean r0 = r0.w
            return r0
    }

    public boolean n() {
            r0 = this;
            boolean r0 = r0.f29431c
            return r0
    }

    public boolean o() {
            r0 = this;
            boolean r0 = r0.f29432d
            return r0
    }

    public void p(boolean r5) {
            r4 = this;
            boolean r0 = r4.f29443p
            r1 = 1
            if (r0 != 0) goto L3b
            if (r5 == 0) goto Lb
            r4.f29436h = r1
            r4.f29439k = r1
        Lb:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.j>> r0 = r4.f29448u
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L14
            goto L41
        L14:
            r4.y()
            java.util.Iterator r1 = r0.iterator()
        L1b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L37
            java.lang.Object r2 = r1.next()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r3 = r2.get()
            androidx.appcompat.view.menu.j r3 = (androidx.appcompat.view.menu.j) r3
            if (r3 != 0) goto L33
            r0.remove(r2)
            goto L1b
        L33:
            r3.j(r5)
            goto L1b
        L37:
            r4.x()
            return
        L3b:
            r4.f29444q = r1
            if (r5 == 0) goto L41
            r4.f29445r = r1
        L41:
            return
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int r2, int r3) {
            r1 = this;
            android.view.MenuItem r2 = r1.findItem(r2)
            r0 = 0
            boolean r1 = r1.q(r2, r0, r3)
            return r1
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int r1, android.view.KeyEvent r2, int r3) {
            r0 = this;
            androidx.appcompat.view.menu.h r1 = r0.g(r1, r2)
            if (r1 == 0) goto Lc
            r2 = 0
            boolean r1 = r0.q(r1, r2, r3)
            goto Ld
        Lc:
            r1 = 0
        Ld:
            r2 = r3 & 2
            if (r2 == 0) goto L15
            r2 = 1
            r0.c(r2)
        L15:
            return r1
    }

    public final boolean q(android.view.MenuItem r7, androidx.appcompat.view.menu.j r8, int r9) {
            r6 = this;
            androidx.appcompat.view.menu.h r7 = (androidx.appcompat.view.menu.h) r7
            r0 = 0
            if (r7 == 0) goto Lc4
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto Ld
            goto Lc4
        Ld:
            android.view.MenuItem$OnMenuItemClickListener r1 = r7.f29471p
            r2 = 1
            if (r1 == 0) goto L1a
            boolean r1 = r1.onMenuItemClick(r7)
            if (r1 == 0) goto L1a
        L18:
            r1 = r2
            goto L39
        L1a:
            androidx.appcompat.view.menu.f r1 = r7.f29469n
            boolean r3 = r1.e(r1, r7)
            if (r3 == 0) goto L23
            goto L18
        L23:
            android.content.Intent r3 = r7.f29463g
            if (r3 == 0) goto L2d
            android.content.Context r1 = r1.f29429a     // Catch: android.content.ActivityNotFoundException -> L2d
            r1.startActivity(r3)     // Catch: android.content.ActivityNotFoundException -> L2d
            goto L18
        L2d:
            x2.b r1 = r7.f29454A
            if (r1 == 0) goto L38
            boolean r1 = r1.onPerformDefaultAction()
            if (r1 == 0) goto L38
            goto L18
        L38:
            r1 = r0
        L39:
            x2.b r3 = r7.f29454A
            if (r3 == 0) goto L45
            boolean r4 = r3.hasSubMenu()
            if (r4 == 0) goto L45
            r4 = r2
            goto L46
        L45:
            r4 = r0
        L46:
            boolean r5 = r7.c()
            if (r5 == 0) goto L58
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto Lc3
            r6.c(r2)
            goto Lc3
        L58:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L69
            if (r4 == 0) goto L61
            goto L69
        L61:
            r7 = r9 & 1
            if (r7 != 0) goto Lc3
            r6.c(r2)
            goto Lc3
        L69:
            r9 = r9 & 4
            if (r9 != 0) goto L70
            r6.c(r0)
        L70:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L84
            androidx.appcompat.view.menu.m r9 = new androidx.appcompat.view.menu.m
            android.content.Context r5 = r6.f29429a
            r9.<init>(r5, r6, r7)
            r7.f29470o = r9
            java.lang.CharSequence r5 = r7.f29461e
            r9.setHeaderTitle(r5)
        L84:
            androidx.appcompat.view.menu.m r7 = r7.f29470o
            if (r4 == 0) goto L8b
            r3.onPrepareSubMenu(r7)
        L8b:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.j>> r9 = r6.f29448u
            boolean r3 = r9.isEmpty()
            if (r3 == 0) goto L94
            goto Lbd
        L94:
            if (r8 == 0) goto L9a
            boolean r0 = r8.g(r7)
        L9a:
            java.util.Iterator r8 = r9.iterator()
        L9e:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto Lbd
            java.lang.Object r3 = r8.next()
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            java.lang.Object r4 = r3.get()
            androidx.appcompat.view.menu.j r4 = (androidx.appcompat.view.menu.j) r4
            if (r4 != 0) goto Lb6
            r9.remove(r3)
            goto L9e
        Lb6:
            if (r0 != 0) goto L9e
            boolean r0 = r4.g(r7)
            goto L9e
        Lbd:
            r1 = r1 | r0
            if (r1 != 0) goto Lc3
            r6.c(r2)
        Lc3:
            return r1
        Lc4:
            return r0
    }

    public final void r(androidx.appcompat.view.menu.j r4) {
            r3 = this;
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.j>> r3 = r3.f29448u
            java.util.Iterator r0 = r3.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r0.next()
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            java.lang.Object r2 = r1.get()
            androidx.appcompat.view.menu.j r2 = (androidx.appcompat.view.menu.j) r2
            if (r2 == 0) goto L1c
            if (r2 != r4) goto L6
        L1c:
            r3.remove(r1)
            goto L6
        L20:
            return
    }

    @Override // android.view.Menu
    public final void removeGroup(int r7) {
            r6 = this;
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r6.f29434f
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L18
            java.lang.Object r4 = r0.get(r3)
            androidx.appcompat.view.menu.h r4 = (androidx.appcompat.view.menu.h) r4
            int r4 = r4.f29458b
            if (r4 != r7) goto L15
            goto L19
        L15:
            int r3 = r3 + 1
            goto L8
        L18:
            r3 = -1
        L19:
            if (r3 < 0) goto L42
            int r1 = r0.size()
            int r1 = r1 - r3
        L20:
            int r4 = r2 + 1
            if (r2 >= r1) goto L3e
            java.lang.Object r2 = r0.get(r3)
            androidx.appcompat.view.menu.h r2 = (androidx.appcompat.view.menu.h) r2
            int r2 = r2.f29458b
            if (r2 != r7) goto L3e
            if (r3 < 0) goto L3c
            java.util.ArrayList<androidx.appcompat.view.menu.h> r2 = r6.f29434f
            int r5 = r2.size()
            if (r3 < r5) goto L39
            goto L3c
        L39:
            r2.remove(r3)
        L3c:
            r2 = r4
            goto L20
        L3e:
            r7 = 1
            r6.p(r7)
        L42:
            return
    }

    @Override // android.view.Menu
    public final void removeItem(int r5) {
            r4 = this;
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r4.f29434f
            int r1 = r0.size()
            r2 = 0
        L7:
            if (r2 >= r1) goto L17
            java.lang.Object r3 = r0.get(r2)
            androidx.appcompat.view.menu.h r3 = (androidx.appcompat.view.menu.h) r3
            int r3 = r3.f29457a
            if (r3 != r5) goto L14
            goto L18
        L14:
            int r2 = r2 + 1
            goto L7
        L17:
            r2 = -1
        L18:
            if (r2 < 0) goto L2a
            java.util.ArrayList<androidx.appcompat.view.menu.h> r5 = r4.f29434f
            int r0 = r5.size()
            if (r2 < r0) goto L23
            goto L2a
        L23:
            r5.remove(r2)
            r5 = 1
            r4.p(r5)
        L2a:
            return
    }

    public final void s(android.os.Bundle r8) {
            r7 = this;
            if (r8 != 0) goto L3
            goto L4b
        L3:
            java.lang.String r0 = r7.j()
            android.util.SparseArray r0 = r8.getSparseParcelableArray(r0)
            java.util.ArrayList<androidx.appcompat.view.menu.h> r1 = r7.f29434f
            int r1 = r1.size()
            r2 = 0
        L12:
            if (r2 >= r1) goto L3a
            android.view.MenuItem r3 = r7.getItem(r2)
            android.view.View r4 = r3.getActionView()
            if (r4 == 0) goto L28
            int r5 = r4.getId()
            r6 = -1
            if (r5 == r6) goto L28
            r4.restoreHierarchyState(r0)
        L28:
            boolean r4 = r3.hasSubMenu()
            if (r4 == 0) goto L37
            android.view.SubMenu r3 = r3.getSubMenu()
            androidx.appcompat.view.menu.m r3 = (androidx.appcompat.view.menu.m) r3
            r3.s(r8)
        L37:
            int r2 = r2 + 1
            goto L12
        L3a:
            java.lang.String r0 = "android:menu:expandedactionview"
            int r8 = r8.getInt(r0)
            if (r8 <= 0) goto L4b
            android.view.MenuItem r7 = r7.findItem(r8)
            if (r7 == 0) goto L4b
            r7.expandActionView()
        L4b:
            return
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int r5, boolean r6, boolean r7) {
            r4 = this;
            java.util.ArrayList<androidx.appcompat.view.menu.h> r4 = r4.f29434f
            int r0 = r4.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L1c
            java.lang.Object r2 = r4.get(r1)
            androidx.appcompat.view.menu.h r2 = (androidx.appcompat.view.menu.h) r2
            int r3 = r2.f29458b
            if (r3 != r5) goto L19
            r2.d(r7)
            r2.setCheckable(r6)
        L19:
            int r1 = r1 + 1
            goto L7
        L1c:
            return
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean r1) {
            r0 = this;
            r0.w = r1
            return
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int r5, boolean r6) {
            r4 = this;
            java.util.ArrayList<androidx.appcompat.view.menu.h> r4 = r4.f29434f
            int r0 = r4.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L19
            java.lang.Object r2 = r4.get(r1)
            androidx.appcompat.view.menu.h r2 = (androidx.appcompat.view.menu.h) r2
            int r3 = r2.f29458b
            if (r3 != r5) goto L16
            r2.setEnabled(r6)
        L16:
            int r1 = r1 + 1
            goto L7
        L19:
            return
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int r11, boolean r12) {
            r10 = this;
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r10.f29434f
            int r1 = r0.size()
            r2 = 0
            r3 = r2
            r4 = r3
        L9:
            r5 = 1
            if (r3 >= r1) goto L29
            java.lang.Object r6 = r0.get(r3)
            androidx.appcompat.view.menu.h r6 = (androidx.appcompat.view.menu.h) r6
            int r7 = r6.f29458b
            if (r7 != r11) goto L26
            int r7 = r6.f29478x
            r8 = r7 & (-9)
            if (r12 == 0) goto L1e
            r9 = r2
            goto L20
        L1e:
            r9 = 8
        L20:
            r8 = r8 | r9
            r6.f29478x = r8
            if (r7 == r8) goto L26
            r4 = r5
        L26:
            int r3 = r3 + 1
            goto L9
        L29:
            if (r4 == 0) goto L2e
            r10.p(r5)
        L2e:
            return
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean r1) {
            r0 = this;
            r0.f29431c = r1
            r1 = 0
            r0.p(r1)
            return
    }

    @Override // android.view.Menu
    public final int size() {
            r0 = this;
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r0.f29434f
            int r0 = r0.size()
            return r0
    }

    public final void t(android.os.Bundle r4) {
            r3 = this;
            java.lang.String r0 = "android:menu:presenters"
            android.util.SparseArray r4 = r4.getSparseParcelableArray(r0)
            if (r4 == 0) goto L3f
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.j>> r3 = r3.f29448u
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L11
            goto L3f
        L11:
            java.util.Iterator r0 = r3.iterator()
        L15:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r0.next()
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            java.lang.Object r2 = r1.get()
            androidx.appcompat.view.menu.j r2 = (androidx.appcompat.view.menu.j) r2
            if (r2 != 0) goto L2d
            r3.remove(r1)
            goto L15
        L2d:
            int r1 = r2.getId()
            if (r1 <= 0) goto L15
            java.lang.Object r1 = r4.get(r1)
            android.os.Parcelable r1 = (android.os.Parcelable) r1
            if (r1 == 0) goto L15
            r2.f(r1)
            goto L15
        L3f:
            return
    }

    public final void u(android.os.Bundle r8) {
            r7 = this;
            java.util.ArrayList<androidx.appcompat.view.menu.h> r0 = r7.f29434f
            int r0 = r0.size()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L46
            android.view.MenuItem r3 = r7.getItem(r2)
            android.view.View r4 = r3.getActionView()
            if (r4 == 0) goto L34
            int r5 = r4.getId()
            r6 = -1
            if (r5 == r6) goto L34
            if (r1 != 0) goto L22
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
        L22:
            r4.saveHierarchyState(r1)
            boolean r4 = r3.isActionViewExpanded()
            if (r4 == 0) goto L34
            java.lang.String r4 = "android:menu:expandedactionview"
            int r5 = r3.getItemId()
            r8.putInt(r4, r5)
        L34:
            boolean r4 = r3.hasSubMenu()
            if (r4 == 0) goto L43
            android.view.SubMenu r3 = r3.getSubMenu()
            androidx.appcompat.view.menu.m r3 = (androidx.appcompat.view.menu.m) r3
            r3.u(r8)
        L43:
            int r2 = r2 + 1
            goto L8
        L46:
            if (r1 == 0) goto L4f
            java.lang.String r7 = r7.j()
            r8.putSparseParcelableArray(r7, r1)
        L4f:
            return
    }

    public final void v(android.os.Bundle r5) {
            r4 = this;
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<androidx.appcompat.view.menu.j>> r4 = r4.f29448u
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L9
            return
        L9:
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            java.util.Iterator r1 = r4.iterator()
        L12:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r1.next()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r3 = r2.get()
            androidx.appcompat.view.menu.j r3 = (androidx.appcompat.view.menu.j) r3
            if (r3 != 0) goto L2a
            r4.remove(r2)
            goto L12
        L2a:
            int r2 = r3.getId()
            if (r2 <= 0) goto L12
            android.os.Parcelable r3 = r3.h()
            if (r3 == 0) goto L12
            r0.put(r2, r3)
            goto L12
        L3a:
            java.lang.String r4 = "android:menu:presenters"
            r5.putSparseParcelableArray(r4, r0)
            return
    }

    public final void w(int r2, java.lang.CharSequence r3, int r4, android.graphics.drawable.Drawable r5, android.view.View r6) {
            r1 = this;
            r0 = 0
            if (r6 == 0) goto La
            r1.f29442o = r6
            r1.f29440m = r0
            r1.f29441n = r0
            goto L2a
        La:
            if (r2 <= 0) goto L15
            android.content.res.Resources r3 = r1.f29430b
            java.lang.CharSequence r2 = r3.getText(r2)
            r1.f29440m = r2
            goto L19
        L15:
            if (r3 == 0) goto L19
            r1.f29440m = r3
        L19:
            if (r4 <= 0) goto L24
            android.content.Context r2 = r1.f29429a
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r4)
            r1.f29441n = r2
            goto L28
        L24:
            if (r5 == 0) goto L28
            r1.f29441n = r5
        L28:
            r1.f29442o = r0
        L2a:
            r2 = 0
            r1.p(r2)
            return
    }

    public final void x() {
            r2 = this;
            r0 = 0
            r2.f29443p = r0
            boolean r1 = r2.f29444q
            if (r1 == 0) goto Le
            r2.f29444q = r0
            boolean r0 = r2.f29445r
            r2.p(r0)
        Le:
            return
    }

    public final void y() {
            r1 = this;
            boolean r0 = r1.f29443p
            if (r0 != 0) goto Lc
            r0 = 1
            r1.f29443p = r0
            r0 = 0
            r1.f29444q = r0
            r1.f29445r = r0
        Lc:
            return
    }
}
