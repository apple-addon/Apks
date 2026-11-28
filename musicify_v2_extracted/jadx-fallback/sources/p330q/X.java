package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f68785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.res.TypedArray f68786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.util.TypedValue f68787c;

    public X(android.content.Context r1, android.content.res.TypedArray r2) {
            r0 = this;
            r0.<init>()
            r0.f68785a = r1
            r0.f68786b = r2
            return
    }

    public static p330q.X e(android.content.Context r1, android.util.AttributeSet r2, int[] r3) {
            q.X r0 = new q.X
            android.content.res.TypedArray r2 = r1.obtainStyledAttributes(r2, r3)
            r0.<init>(r1, r2)
            return r0
    }

    public static p330q.X f(android.content.Context r2, android.util.AttributeSet r3, int[] r4, int r5) {
            q.X r0 = new q.X
            r1 = 0
            android.content.res.TypedArray r3 = r2.obtainStyledAttributes(r3, r4, r5, r1)
            r0.<init>(r2, r3)
            return r0
    }

    public final android.content.res.ColorStateList a(int r3) {
            r2 = this;
            android.content.res.TypedArray r0 = r2.f68786b
            boolean r1 = r0.hasValue(r3)
            if (r1 == 0) goto L18
            r1 = 0
            int r1 = r0.getResourceId(r3, r1)
            if (r1 == 0) goto L18
            android.content.Context r2 = r2.f68785a
            android.content.res.ColorStateList r2 = p235l2.a.b(r2, r1)
            if (r2 == 0) goto L18
            return r2
        L18:
            android.content.res.ColorStateList r2 = r0.getColorStateList(r3)
            return r2
    }

    public final android.graphics.drawable.Drawable b(int r3) {
            r2 = this;
            android.content.res.TypedArray r0 = r2.f68786b
            boolean r1 = r0.hasValue(r3)
            if (r1 == 0) goto L16
            r1 = 0
            int r1 = r0.getResourceId(r3, r1)
            if (r1 == 0) goto L16
            android.content.Context r2 = r2.f68785a
            android.graphics.drawable.Drawable r2 = Bj.a.f(r2, r1)
            return r2
        L16:
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r3)
            return r2
    }

    public final android.graphics.drawable.Drawable c(int r4) {
            r3 = this;
            android.content.res.TypedArray r0 = r3.f68786b
            boolean r0 = r0.hasValue(r4)
            if (r0 == 0) goto L24
            android.content.res.TypedArray r0 = r3.f68786b
            r1 = 0
            int r4 = r0.getResourceId(r4, r1)
            if (r4 == 0) goto L24
            q.j r0 = p330q.C5731j.a()
            android.content.Context r3 = r3.f68785a
            monitor-enter(r0)
            q.N r1 = r0.f68840a     // Catch: java.lang.Throwable -> L21
            r2 = 1
            android.graphics.drawable.Drawable r3 = r1.c(r4, r3, r2)     // Catch: java.lang.Throwable -> L21
            monitor-exit(r0)
            return r3
        L21:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            throw r3
        L24:
            r3 = 0
            return r3
    }

    public final android.graphics.Typeface d(int r10, int r11, p330q.C5745y.a r12) {
            r9 = this;
            android.content.res.TypedArray r0 = r9.f68786b
            r1 = 0
            int r3 = r0.getResourceId(r10, r1)
            if (r3 != 0) goto La
            goto L21
        La:
            android.util.TypedValue r10 = r9.f68787c
            if (r10 != 0) goto L15
            android.util.TypedValue r10 = new android.util.TypedValue
            r10.<init>()
            r9.f68787c = r10
        L15:
            android.util.TypedValue r4 = r9.f68787c
            java.lang.ThreadLocal<android.util.TypedValue> r10 = p253m2.g.f65057a
            android.content.Context r2 = r9.f68785a
            boolean r9 = r2.isRestricted()
            if (r9 == 0) goto L23
        L21:
            r9 = 0
            return r9
        L23:
            r8 = 0
            r7 = 1
            r5 = r11
            r6 = r12
            android.graphics.Typeface r9 = p253m2.g.b(r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    public final void g() {
            r0 = this;
            android.content.res.TypedArray r0 = r0.f68786b
            r0.recycle()
            return
    }
}
