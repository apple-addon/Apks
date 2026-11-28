package p330q;

/* JADX INFO: renamed from: q.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5725d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f68809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p330q.C5731j f68810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p330q.V f68812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p330q.V f68813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p330q.V f68814f;

    public C5725d(android.view.View r2) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f68811c = r0
            r1.f68809a = r2
            q.j r2 = p330q.C5731j.a()
            r1.f68810b = r2
            return
    }

    public final void a() {
            r5 = this;
            android.view.View r0 = r5.f68809a
            android.graphics.drawable.Drawable r1 = r0.getBackground()
            if (r1 == 0) goto L61
            q.V r2 = r5.f68812d
            if (r2 == 0) goto L4a
            q.V r2 = r5.f68814f
            if (r2 != 0) goto L17
            q.V r2 = new q.V
            r2.<init>()
            r5.f68814f = r2
        L17:
            q.V r2 = r5.f68814f
            r3 = 0
            r2.f68781a = r3
            r4 = 0
            r2.f68784d = r4
            r2.f68782b = r3
            r2.f68783c = r4
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            android.content.res.ColorStateList r3 = x2.E.d.b(r0)
            r4 = 1
            if (r3 == 0) goto L30
            r2.f68784d = r4
            r2.f68781a = r3
        L30:
            android.graphics.PorterDuff$Mode r3 = x2.E.d.c(r0)
            if (r3 == 0) goto L3a
            r2.f68783c = r4
            r2.f68782b = r3
        L3a:
            boolean r3 = r2.f68784d
            if (r3 != 0) goto L42
            boolean r3 = r2.f68783c
            if (r3 == 0) goto L4a
        L42:
            int[] r5 = r0.getDrawableState()
            p330q.C5731j.e(r1, r2, r5)
            return
        L4a:
            q.V r2 = r5.f68813e
            if (r2 == 0) goto L56
            int[] r5 = r0.getDrawableState()
            p330q.C5731j.e(r1, r2, r5)
            return
        L56:
            q.V r5 = r5.f68812d
            if (r5 == 0) goto L61
            int[] r0 = r0.getDrawableState()
            p330q.C5731j.e(r1, r5, r0)
        L61:
            return
    }

    public final android.content.res.ColorStateList b() {
            r0 = this;
            q.V r0 = r0.f68813e
            if (r0 == 0) goto L7
            android.content.res.ColorStateList r0 = r0.f68781a
            return r0
        L7:
            r0 = 0
            return r0
    }

    public final android.graphics.PorterDuff.Mode c() {
            r0 = this;
            q.V r0 = r0.f68813e
            if (r0 == 0) goto L7
            android.graphics.PorterDuff$Mode r0 = r0.f68782b
            return r0
        L7:
            r0 = 0
            return r0
    }

    public final void d(android.util.AttributeSet r11, int r12) {
            r10 = this;
            android.view.View r0 = r10.f68809a
            android.content.Context r1 = r0.getContext()
            int[] r4 = p191j.a.f59942B
            q.X r1 = p330q.X.f(r1, r11, r4, r12)
            android.content.res.TypedArray r9 = r1.f68786b
            android.view.View r2 = r10.f68809a
            android.content.Context r3 = r2.getContext()
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            android.content.res.TypedArray r6 = r1.f68786b
            r8 = 0
            r5 = r11
            r7 = r12
            x2.E.i.b(r2, r3, r4, r5, r6, r7, r8)
            r11 = 0
            boolean r12 = r9.hasValue(r11)     // Catch: java.lang.Throwable -> L42
            r2 = -1
            if (r12 == 0) goto L49
            int r11 = r9.getResourceId(r11, r2)     // Catch: java.lang.Throwable -> L42
            r10.f68811c = r11     // Catch: java.lang.Throwable -> L42
            q.j r11 = r10.f68810b     // Catch: java.lang.Throwable -> L42
            android.content.Context r12 = r0.getContext()     // Catch: java.lang.Throwable -> L42
            int r3 = r10.f68811c     // Catch: java.lang.Throwable -> L42
            monitor-enter(r11)     // Catch: java.lang.Throwable -> L42
            q.N r4 = r11.f68840a     // Catch: java.lang.Throwable -> L45
            android.content.res.ColorStateList r12 = r4.f(r12, r3)     // Catch: java.lang.Throwable -> L45
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L42
            if (r12 == 0) goto L49
            r10.g(r12)     // Catch: java.lang.Throwable -> L42
            goto L49
        L42:
            r0 = move-exception
            r10 = r0
            goto L6e
        L45:
            r0 = move-exception
            r10 = r0
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L45
            throw r10     // Catch: java.lang.Throwable -> L42
        L49:
            r10 = 1
            boolean r11 = r9.hasValue(r10)     // Catch: java.lang.Throwable -> L42
            if (r11 == 0) goto L57
            android.content.res.ColorStateList r10 = r1.a(r10)     // Catch: java.lang.Throwable -> L42
            x2.E.d.i(r0, r10)     // Catch: java.lang.Throwable -> L42
        L57:
            r10 = 2
            boolean r11 = r9.hasValue(r10)     // Catch: java.lang.Throwable -> L42
            if (r11 == 0) goto L6a
            int r10 = r9.getInt(r10, r2)     // Catch: java.lang.Throwable -> L42
            r11 = 0
            android.graphics.PorterDuff$Mode r10 = p330q.F.c(r10, r11)     // Catch: java.lang.Throwable -> L42
            x2.E.d.j(r0, r10)     // Catch: java.lang.Throwable -> L42
        L6a:
            r1.g()
            return
        L6e:
            r1.g()
            throw r10
    }

    public final void e() {
            r1 = this;
            r0 = -1
            r1.f68811c = r0
            r0 = 0
            r1.g(r0)
            r1.a()
            return
    }

    public final void f(int r4) {
            r3 = this;
            r3.f68811c = r4
            q.j r0 = r3.f68810b
            if (r0 == 0) goto L18
            android.view.View r1 = r3.f68809a
            android.content.Context r1 = r1.getContext()
            monitor-enter(r0)
            q.N r2 = r0.f68840a     // Catch: java.lang.Throwable -> L15
            android.content.res.ColorStateList r4 = r2.f(r1, r4)     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)
            goto L19
        L15:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r3
        L18:
            r4 = 0
        L19:
            r3.g(r4)
            r3.a()
            return
    }

    public final void g(android.content.res.ColorStateList r2) {
            r1 = this;
            if (r2 == 0) goto L15
            q.V r0 = r1.f68812d
            if (r0 != 0) goto Ld
            q.V r0 = new q.V
            r0.<init>()
            r1.f68812d = r0
        Ld:
            q.V r0 = r1.f68812d
            r0.f68781a = r2
            r2 = 1
            r0.f68784d = r2
            goto L18
        L15:
            r2 = 0
            r1.f68812d = r2
        L18:
            r1.a()
            return
    }

    public final void h(android.content.res.ColorStateList r2) {
            r1 = this;
            q.V r0 = r1.f68813e
            if (r0 != 0) goto Lb
            q.V r0 = new q.V
            r0.<init>()
            r1.f68813e = r0
        Lb:
            q.V r0 = r1.f68813e
            r0.f68781a = r2
            r2 = 1
            r0.f68784d = r2
            r1.a()
            return
    }

    public final void i(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            q.V r0 = r1.f68813e
            if (r0 != 0) goto Lb
            q.V r0 = new q.V
            r0.<init>()
            r1.f68813e = r0
        Lb:
            q.V r0 = r1.f68813e
            r0.f68782b = r2
            r2 = 1
            r0.f68783c = r2
            r1.a()
            return
    }
}
