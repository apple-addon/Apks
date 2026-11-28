package p015ad;

import p015ad.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T extends p015ad.a<T>> implements java.lang.Cloneable {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.Class<?> f28988H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f28989L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.content.res.Resources.Theme f28990M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f28991Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f28992T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f28993U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f28994V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Kc.l f28996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.g f28997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.graphics.drawable.Drawable f28998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29002h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Ic.f f29003j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29004k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Ic.i f29005x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p103ed.b f29006y;

    public a() {
            r2 = this;
            r2.<init>()
            Kc.l$e r0 = Kc.l.f10848c
            r2.f28996b = r0
            com.bumptech.glide.g r0 = com.bumptech.glide.g.NORMAL
            r2.f28997c = r0
            r0 = 1
            r2.f29000f = r0
            r1 = -1
            r2.f29001g = r1
            r2.f29002h = r1
            dd.c r1 = p081dd.c.f56743b
            r2.f29003j = r1
            r2.l = r0
            Ic.i r1 = new Ic.i
            r1.<init>()
            r2.f29005x = r1
            ed.b r1 = new ed.b
            r1.<init>()
            r2.f29006y = r1
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            r2.f28988H = r1
            r2.f28993U = r0
            return
    }

    public static boolean m(int r0, int r1) {
            r0 = r0 & r1
            if (r0 == 0) goto L5
            r0 = 1
            return r0
        L5:
            r0 = 0
            return r0
    }

    public T A(boolean r3) {
            r2 = this;
            boolean r0 = r2.f28991Q
            r1 = 1
            if (r0 == 0) goto Le
            ad.a r2 = r2.e()
            ad.a r2 = r2.A(r1)
            return r2
        Le:
            r3 = r3 ^ r1
            r2.f29000f = r3
            int r3 = r2.f28995a
            r3 = r3 | 256(0x100, float:3.59E-43)
            r2.f28995a = r3
            r2.x()
            return r2
    }

    public T B(android.content.res.Resources.Theme r3) {
            r2 = this;
            boolean r0 = r2.f28991Q
            if (r0 == 0) goto Ld
            ad.a r2 = r2.e()
            ad.a r2 = r2.B(r3)
            return r2
        Ld:
            r2.f28990M = r3
            if (r3 == 0) goto L20
            int r0 = r2.f28995a
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 | r1
            r2.f28995a = r0
            Ic.h<android.content.res.Resources$Theme> r0 = Tc.e.f21452b
            ad.a r2 = r2.y(r0, r3)
            return r2
        L20:
            int r3 = r2.f28995a
            r0 = -32769(0xffffffffffff7fff, float:NaN)
            r3 = r3 & r0
            r2.f28995a = r3
            Ic.h<android.content.res.Resources$Theme> r3 = Tc.e.f21452b
            ad.a r2 = r2.w(r3)
            return r2
    }

    public T C(int r2) {
            r1 = this;
            Ic.h<java.lang.Integer> r0 = Pc.b.f15371b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            ad.a r1 = r1.y(r0, r2)
            return r1
    }

    public T D(Ic.m<android.graphics.Bitmap> r2) {
            r1 = this;
            r0 = 1
            ad.a r1 = r1.E(r2, r0)
            return r1
    }

    public final T E(Ic.m<android.graphics.Bitmap> r3, boolean r4) {
            r2 = this;
            boolean r0 = r2.f28991Q
            if (r0 == 0) goto Ld
            ad.a r2 = r2.e()
            ad.a r2 = r2.E(r3, r4)
            return r2
        Ld:
            Rc.p r0 = new Rc.p
            r0.<init>(r3, r4)
            java.lang.Class<android.graphics.Bitmap> r1 = android.graphics.Bitmap.class
            r2.G(r1, r3, r4)
            java.lang.Class<android.graphics.drawable.Drawable> r1 = android.graphics.drawable.Drawable.class
            r2.G(r1, r0, r4)
            java.lang.Class<android.graphics.drawable.BitmapDrawable> r1 = android.graphics.drawable.BitmapDrawable.class
            r2.G(r1, r0, r4)
            Vc.e r0 = new Vc.e
            r0.<init>(r3)
            java.lang.Class<Vc.c> r3 = Vc.c.class
            r2.G(r3, r0, r4)
            r2.x()
            return r2
    }

    public final p015ad.a F(Rc.m r2, Rc.f r3) {
            r1 = this;
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto Ld
            ad.a r1 = r1.e()
            ad.a r1 = r1.F(r2, r3)
            return r1
        Ld:
            r1.h(r2)
            ad.a r1 = r1.D(r3)
            return r1
    }

    public final <Y> T G(java.lang.Class<Y> r2, Ic.m<Y> r3, boolean r4) {
            r1 = this;
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto Ld
            ad.a r1 = r1.e()
            ad.a r1 = r1.G(r2, r3, r4)
            return r1
        Ld:
            P0.o.g(r3)
            ed.b r0 = r1.f29006y
            r0.put(r2, r3)
            int r2 = r1.f28995a
            r3 = 1
            r1.l = r3
            r0 = 67584(0x10800, float:9.4705E-41)
            r0 = r0 | r2
            r1.f28995a = r0
            r0 = 0
            r1.f28993U = r0
            if (r4 == 0) goto L2d
            r4 = 198656(0x30800, float:2.78376E-40)
            r2 = r2 | r4
            r1.f28995a = r2
            r1.f29004k = r3
        L2d:
            r1.x()
            return r1
    }

    public p015ad.a H() {
            r2 = this;
            boolean r0 = r2.f28991Q
            if (r0 == 0) goto Ld
            ad.a r2 = r2.e()
            ad.a r2 = r2.H()
            return r2
        Ld:
            r0 = 1
            r2.f28994V = r0
            int r0 = r2.f28995a
            r1 = 1048576(0x100000, float:1.469368E-39)
            r0 = r0 | r1
            r2.f28995a = r0
            r2.x()
            return r2
    }

    public T a(p015ad.a<?> r4) {
            r3 = this;
            boolean r0 = r3.f28991Q
            if (r0 == 0) goto Ld
            ad.a r3 = r3.e()
            ad.a r3 = r3.a(r4)
            return r3
        Ld:
            int r0 = r4.f28995a
            int r0 = r4.f28995a
            r1 = 1048576(0x100000, float:1.469368E-39)
            boolean r0 = m(r0, r1)
            if (r0 == 0) goto L1d
            boolean r0 = r4.f28994V
            r3.f28994V = r0
        L1d:
            int r0 = r4.f28995a
            r1 = 4
            boolean r0 = m(r0, r1)
            if (r0 == 0) goto L2a
            Kc.l r0 = r4.f28996b
            r3.f28996b = r0
        L2a:
            int r0 = r4.f28995a
            r1 = 8
            boolean r0 = m(r0, r1)
            if (r0 == 0) goto L38
            com.bumptech.glide.g r0 = r4.f28997c
            r3.f28997c = r0
        L38:
            int r0 = r4.f28995a
            r1 = 16
            boolean r0 = m(r0, r1)
            r1 = 0
            if (r0 == 0) goto L4f
            android.graphics.drawable.Drawable r0 = r4.f28998d
            r3.f28998d = r0
            r3.f28999e = r1
            int r0 = r3.f28995a
            r0 = r0 & (-33)
            r3.f28995a = r0
        L4f:
            int r0 = r4.f28995a
            r2 = 32
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto L66
            int r0 = r4.f28999e
            r3.f28999e = r0
            r0 = 0
            r3.f28998d = r0
            int r0 = r3.f28995a
            r0 = r0 & (-17)
            r3.f28995a = r0
        L66:
            int r0 = r4.f28995a
            r2 = 64
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto L76
            int r0 = r3.f28995a
            r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
            r3.f28995a = r0
        L76:
            int r0 = r4.f28995a
            r2 = 128(0x80, float:1.8E-43)
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto L86
            int r0 = r3.f28995a
            r0 = r0 & (-65)
            r3.f28995a = r0
        L86:
            int r0 = r4.f28995a
            r2 = 256(0x100, float:3.59E-43)
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto L94
            boolean r0 = r4.f29000f
            r3.f29000f = r0
        L94:
            int r0 = r4.f28995a
            r2 = 512(0x200, float:7.17E-43)
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto La6
            int r0 = r4.f29002h
            r3.f29002h = r0
            int r0 = r4.f29001g
            r3.f29001g = r0
        La6:
            int r0 = r4.f28995a
            r2 = 1024(0x400, float:1.435E-42)
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto Lb4
            Ic.f r0 = r4.f29003j
            r3.f29003j = r0
        Lb4:
            int r0 = r4.f28995a
            r2 = 4096(0x1000, float:5.74E-42)
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto Lc2
            java.lang.Class<?> r0 = r4.f28988H
            r3.f28988H = r0
        Lc2:
            int r0 = r4.f28995a
            r2 = 8192(0x2000, float:1.148E-41)
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto Ld2
            int r0 = r3.f28995a
            r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
            r3.f28995a = r0
        Ld2:
            int r0 = r4.f28995a
            r2 = 16384(0x4000, float:2.2959E-41)
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto Le2
            int r0 = r3.f28995a
            r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
            r3.f28995a = r0
        Le2:
            int r0 = r4.f28995a
            r2 = 32768(0x8000, float:4.5918E-41)
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto Lf1
            android.content.res.Resources$Theme r0 = r4.f28990M
            r3.f28990M = r0
        Lf1:
            int r0 = r4.f28995a
            r2 = 65536(0x10000, float:9.1835E-41)
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto Lff
            boolean r0 = r4.l
            r3.l = r0
        Lff:
            int r0 = r4.f28995a
            r2 = 131072(0x20000, float:1.83671E-40)
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto L10d
            boolean r0 = r4.f29004k
            r3.f29004k = r0
        L10d:
            int r0 = r4.f28995a
            r2 = 2048(0x800, float:2.87E-42)
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto L122
            ed.b r0 = r3.f29006y
            ed.b r2 = r4.f29006y
            r0.putAll(r2)
            boolean r0 = r4.f28993U
            r3.f28993U = r0
        L122:
            int r0 = r4.f28995a
            r2 = 524288(0x80000, float:7.34684E-40)
            boolean r0 = m(r0, r2)
            if (r0 == 0) goto L130
            boolean r0 = r4.f28992T
            r3.f28992T = r0
        L130:
            boolean r0 = r3.l
            if (r0 != 0) goto L146
            ed.b r0 = r3.f29006y
            r0.clear()
            int r0 = r3.f28995a
            r3.f29004k = r1
            r1 = -133121(0xfffffffffffdf7ff, float:NaN)
            r0 = r0 & r1
            r3.f28995a = r0
            r0 = 1
            r3.f28993U = r0
        L146:
            int r0 = r3.f28995a
            int r1 = r4.f28995a
            r0 = r0 | r1
            r3.f28995a = r0
            Ic.i r0 = r3.f29005x
            Ic.i r4 = r4.f29005x
            ed.b r0 = r0.f7594b
            ed.b r4 = r4.f7594b
            r0.i(r4)
            r3.x()
            return r3
    }

    public T b() {
            r1 = this;
            boolean r0 = r1.f28989L
            if (r0 == 0) goto L11
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto L9
            goto L11
        L9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot auto lock an already locked options object, try clone() first"
            r1.<init>(r0)
            throw r1
        L11:
            r0 = 1
            r1.f28991Q = r0
            ad.a r1 = r1.n()
            return r1
    }

    public T c() {
            r2 = this;
            Rc.m$d r0 = Rc.m.f17120c
            Rc.i r1 = new Rc.i
            r1.<init>()
            ad.a r2 = r2.F(r0, r1)
            return r2
    }

    public /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            ad.a r0 = r0.e()
            return r0
    }

    public T e() {
            r3 = this;
            java.lang.Object r0 = super.clone()     // Catch: java.lang.CloneNotSupportedException -> L28
            ad.a r0 = (p015ad.a) r0     // Catch: java.lang.CloneNotSupportedException -> L28
            Ic.i r1 = new Ic.i     // Catch: java.lang.CloneNotSupportedException -> L28
            r1.<init>()     // Catch: java.lang.CloneNotSupportedException -> L28
            r0.f29005x = r1     // Catch: java.lang.CloneNotSupportedException -> L28
            Ic.i r2 = r3.f29005x     // Catch: java.lang.CloneNotSupportedException -> L28
            ed.b r1 = r1.f7594b     // Catch: java.lang.CloneNotSupportedException -> L28
            ed.b r2 = r2.f7594b     // Catch: java.lang.CloneNotSupportedException -> L28
            r1.i(r2)     // Catch: java.lang.CloneNotSupportedException -> L28
            ed.b r1 = new ed.b     // Catch: java.lang.CloneNotSupportedException -> L28
            r1.<init>()     // Catch: java.lang.CloneNotSupportedException -> L28
            r0.f29006y = r1     // Catch: java.lang.CloneNotSupportedException -> L28
            ed.b r3 = r3.f29006y     // Catch: java.lang.CloneNotSupportedException -> L28
            r1.putAll(r3)     // Catch: java.lang.CloneNotSupportedException -> L28
            r3 = 0
            r0.f28989L = r3     // Catch: java.lang.CloneNotSupportedException -> L28
            r0.f28991Q = r3     // Catch: java.lang.CloneNotSupportedException -> L28
            return r0
        L28:
            r3 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r3)
            throw r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p015ad.a
            if (r0 == 0) goto Lb
            ad.a r2 = (p015ad.a) r2
            boolean r1 = r1.l(r2)
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public T f(java.lang.Class<?> r2) {
            r1 = this;
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto Ld
            ad.a r1 = r1.e()
            ad.a r1 = r1.f(r2)
            return r1
        Ld:
            r1.f28988H = r2
            int r2 = r1.f28995a
            r2 = r2 | 4096(0x1000, float:5.74E-42)
            r1.f28995a = r2
            r1.x()
            return r1
    }

    public T g(Kc.l r2) {
            r1 = this;
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto Ld
            ad.a r1 = r1.e()
            ad.a r1 = r1.g(r2)
            return r1
        Ld:
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.f28996b = r2
            int r2 = r1.f28995a
            r2 = r2 | 4
            r1.f28995a = r2
            r1.x()
            return r1
    }

    public T h(Rc.m r3) {
            r2 = this;
            Ic.h<Rc.m> r0 = Rc.m.f17123f
            java.lang.String r1 = "Argument must not be null"
            P0.o.h(r3, r1)
            ad.a r2 = r2.y(r0, r3)
            return r2
    }

    public int hashCode() {
            r3 = this;
            char[] r0 = p103ed.l.f57242a
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = java.lang.Float.floatToIntBits(r0)
            r1 = 17
            int r0 = p103ed.l.g(r0, r1)
            int r1 = r3.f28999e
            int r0 = p103ed.l.g(r1, r0)
            android.graphics.drawable.Drawable r1 = r3.f28998d
            int r0 = p103ed.l.h(r0, r1)
            r1 = 0
            int r0 = p103ed.l.g(r1, r0)
            r2 = 0
            int r0 = p103ed.l.h(r0, r2)
            int r0 = p103ed.l.g(r1, r0)
            int r0 = p103ed.l.h(r0, r2)
            boolean r2 = r3.f29000f
            int r0 = p103ed.l.g(r2, r0)
            int r2 = r3.f29001g
            int r0 = p103ed.l.g(r2, r0)
            int r2 = r3.f29002h
            int r0 = p103ed.l.g(r2, r0)
            boolean r2 = r3.f29004k
            int r0 = p103ed.l.g(r2, r0)
            boolean r2 = r3.l
            int r0 = p103ed.l.g(r2, r0)
            int r0 = p103ed.l.g(r1, r0)
            boolean r1 = r3.f28992T
            int r0 = p103ed.l.g(r1, r0)
            Kc.l r1 = r3.f28996b
            int r0 = p103ed.l.h(r0, r1)
            com.bumptech.glide.g r1 = r3.f28997c
            int r0 = p103ed.l.h(r0, r1)
            Ic.i r1 = r3.f29005x
            int r0 = p103ed.l.h(r0, r1)
            ed.b r1 = r3.f29006y
            int r0 = p103ed.l.h(r0, r1)
            java.lang.Class<?> r1 = r3.f28988H
            int r0 = p103ed.l.h(r0, r1)
            Ic.f r1 = r3.f29003j
            int r0 = p103ed.l.h(r0, r1)
            android.content.res.Resources$Theme r3 = r3.f28990M
            int r3 = p103ed.l.h(r0, r3)
            return r3
    }

    public T i(int r2) {
            r1 = this;
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto Ld
            ad.a r1 = r1.e()
            ad.a r1 = r1.i(r2)
            return r1
        Ld:
            r1.f28999e = r2
            int r2 = r1.f28995a
            r2 = r2 | 32
            r0 = 0
            r1.f28998d = r0
            r2 = r2 & (-17)
            r1.f28995a = r2
            r1.x()
            return r1
    }

    public T j(android.graphics.drawable.Drawable r2) {
            r1 = this;
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto Ld
            ad.a r1 = r1.e()
            ad.a r1 = r1.j(r2)
            return r1
        Ld:
            r1.f28998d = r2
            int r2 = r1.f28995a
            r2 = r2 | 16
            r0 = 0
            r1.f28999e = r0
            r2 = r2 & (-33)
            r1.f28995a = r2
            r1.x()
            return r1
    }

    public T k(Ic.b r2) {
            r1 = this;
            P0.o.g(r2)
            Ic.h<Ic.b> r0 = Rc.n.f17125f
            ad.a r1 = r1.y(r0, r2)
            Ic.h<Ic.b> r0 = Vc.h.f24153a
            ad.a r1 = r1.y(r0, r2)
            return r1
    }

    public final boolean l(p015ad.a<?> r3) {
            r2 = this;
            r3.getClass()
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = java.lang.Float.compare(r0, r0)
            if (r0 != 0) goto L83
            int r0 = r2.f28999e
            int r1 = r3.f28999e
            if (r0 != r1) goto L83
            android.graphics.drawable.Drawable r0 = r2.f28998d
            android.graphics.drawable.Drawable r1 = r3.f28998d
            boolean r0 = p103ed.l.b(r0, r1)
            if (r0 == 0) goto L83
            boolean r0 = r2.f29000f
            boolean r1 = r3.f29000f
            if (r0 != r1) goto L83
            int r0 = r2.f29001g
            int r1 = r3.f29001g
            if (r0 != r1) goto L83
            int r0 = r2.f29002h
            int r1 = r3.f29002h
            if (r0 != r1) goto L83
            boolean r0 = r2.f29004k
            boolean r1 = r3.f29004k
            if (r0 != r1) goto L83
            boolean r0 = r2.l
            boolean r1 = r3.l
            if (r0 != r1) goto L83
            boolean r0 = r2.f28992T
            boolean r1 = r3.f28992T
            if (r0 != r1) goto L83
            Kc.l r0 = r2.f28996b
            Kc.l r1 = r3.f28996b
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L83
            com.bumptech.glide.g r0 = r2.f28997c
            com.bumptech.glide.g r1 = r3.f28997c
            if (r0 != r1) goto L83
            Ic.i r0 = r2.f29005x
            Ic.i r1 = r3.f29005x
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L83
            ed.b r0 = r2.f29006y
            ed.b r1 = r3.f29006y
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L83
            java.lang.Class<?> r0 = r2.f28988H
            java.lang.Class<?> r1 = r3.f28988H
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L83
            Ic.f r0 = r2.f29003j
            Ic.f r1 = r3.f29003j
            boolean r0 = p103ed.l.b(r0, r1)
            if (r0 == 0) goto L83
            android.content.res.Resources$Theme r2 = r2.f28990M
            android.content.res.Resources$Theme r3 = r3.f28990M
            boolean r2 = p103ed.l.b(r2, r3)
            if (r2 == 0) goto L83
            r2 = 1
            return r2
        L83:
            r2 = 0
            return r2
    }

    public T n() {
            r1 = this;
            r0 = 1
            r1.f28989L = r0
            return r1
    }

    public p015ad.a o() {
            r2 = this;
            boolean r0 = r2.f28991Q
            if (r0 == 0) goto Ld
            ad.a r2 = r2.e()
            ad.a r2 = r2.o()
            return r2
        Ld:
            r0 = 1
            r2.f28992T = r0
            int r0 = r2.f28995a
            r1 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 | r1
            r2.f28995a = r0
            r2.x()
            return r2
    }

    public T p() {
            r2 = this;
            Rc.m$d r0 = Rc.m.f17120c
            Rc.i r1 = new Rc.i
            r1.<init>()
            ad.a r2 = r2.s(r0, r1)
            return r2
    }

    public T q() {
            r2 = this;
            Rc.m$c r0 = Rc.m.f17119b
            Rc.j r1 = new Rc.j
            r1.<init>()
            ad.a r2 = r2.s(r0, r1)
            r0 = 1
            r2.f28993U = r0
            return r2
    }

    public T r() {
            r2 = this;
            Rc.m$e r0 = Rc.m.f17118a
            Rc.r r1 = new Rc.r
            r1.<init>()
            ad.a r2 = r2.s(r0, r1)
            r0 = 1
            r2.f28993U = r0
            return r2
    }

    public final p015ad.a s(Rc.m r2, Rc.f r3) {
            r1 = this;
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto Ld
            ad.a r1 = r1.e()
            ad.a r1 = r1.s(r2, r3)
            return r1
        Ld:
            r1.h(r2)
            r2 = 0
            ad.a r1 = r1.E(r3, r2)
            return r1
    }

    public T t(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto Ld
            ad.a r1 = r1.e()
            ad.a r1 = r1.t(r2, r3)
            return r1
        Ld:
            r1.f29002h = r2
            r1.f29001g = r3
            int r2 = r1.f28995a
            r2 = r2 | 512(0x200, float:7.17E-43)
            r1.f28995a = r2
            r1.x()
            return r1
    }

    public T v(com.bumptech.glide.g r2) {
            r1 = this;
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto Ld
            ad.a r1 = r1.e()
            ad.a r1 = r1.v(r2)
            return r1
        Ld:
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.f28997c = r2
            int r2 = r1.f28995a
            r2 = r2 | 8
            r1.f28995a = r2
            r1.x()
            return r1
    }

    public final T w(Ic.h<?> r2) {
            r1 = this;
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto Ld
            ad.a r1 = r1.e()
            ad.a r1 = r1.w(r2)
            return r1
        Ld:
            Ic.i r0 = r1.f29005x
            ed.b r0 = r0.f7594b
            r0.remove(r2)
            r1.x()
            return r1
    }

    public final void x() {
            r1 = this;
            boolean r1 = r1.f28989L
            if (r1 != 0) goto L5
            return
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot modify locked T, consider clone()"
            r1.<init>(r0)
            throw r1
    }

    public <Y> T y(Ic.h<Y> r2, Y r3) {
            r1 = this;
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto Ld
            ad.a r1 = r1.e()
            ad.a r1 = r1.y(r2, r3)
            return r1
        Ld:
            P0.o.g(r2)
            P0.o.g(r3)
            Ic.i r0 = r1.f29005x
            ed.b r0 = r0.f7594b
            r0.put(r2, r3)
            r1.x()
            return r1
    }

    public T z(Ic.f r2) {
            r1 = this;
            boolean r0 = r1.f28991Q
            if (r0 == 0) goto Ld
            ad.a r1 = r1.e()
            ad.a r1 = r1.z(r2)
            return r1
        Ld:
            r1.f29003j = r2
            int r2 = r1.f28995a
            r2 = r2 | 1024(0x400, float:1.435E-42)
            r1.f28995a = r2
            r1.x()
            return r1
    }
}
