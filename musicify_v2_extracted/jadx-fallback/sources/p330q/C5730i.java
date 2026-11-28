package p330q;

/* JADX INFO: renamed from: q.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5730i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.widget.CompoundButton f68832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.content.res.ColorStateList f68833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f68834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f68836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f68837f;

    public C5730i(android.widget.CompoundButton r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f68833b = r0
            r1.f68834c = r0
            r0 = 0
            r1.f68835d = r0
            r1.f68836e = r0
            r1.f68832a = r2
            return
    }

    public final void a() {
            r3 = this;
            android.widget.CompoundButton r0 = r3.f68832a
            android.graphics.drawable.Drawable r1 = r0.getButtonDrawable()
            if (r1 == 0) goto L36
            boolean r2 = r3.f68835d
            if (r2 != 0) goto L10
            boolean r2 = r3.f68836e
            if (r2 == 0) goto L36
        L10:
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r2 = r3.f68835d
            if (r2 == 0) goto L1d
            android.content.res.ColorStateList r2 = r3.f68833b
            r1.setTintList(r2)
        L1d:
            boolean r2 = r3.f68836e
            if (r2 == 0) goto L26
            android.graphics.PorterDuff$Mode r3 = r3.f68834c
            r1.setTintMode(r3)
        L26:
            boolean r3 = r1.isStateful()
            if (r3 == 0) goto L33
            int[] r3 = r0.getDrawableState()
            r1.setState(r3)
        L33:
            r0.setButtonDrawable(r1)
        L36:
            return
    }

    public final void b(android.util.AttributeSet r9, int r10) {
            r8 = this;
            android.widget.CompoundButton r0 = r8.f68832a
            android.content.Context r8 = r0.getContext()
            int[] r2 = p191j.a.f59955m
            q.X r8 = p330q.X.f(r8, r9, r2, r10)
            android.content.res.TypedArray r7 = r8.f68786b
            android.content.Context r1 = r0.getContext()
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            android.content.res.TypedArray r4 = r8.f68786b
            r6 = 0
            r3 = r9
            r5 = r10
            x2.E.i.b(r0, r1, r2, r3, r4, r5, r6)
            r9 = 1
            boolean r10 = r7.hasValue(r9)     // Catch: java.lang.Throwable -> L36
            r1 = 0
            if (r10 == 0) goto L39
            int r9 = r7.getResourceId(r9, r1)     // Catch: java.lang.Throwable -> L36
            if (r9 == 0) goto L39
            android.content.Context r10 = r0.getContext()     // Catch: java.lang.Throwable -> L36 android.content.res.Resources.NotFoundException -> L39
            android.graphics.drawable.Drawable r9 = Bj.a.f(r10, r9)     // Catch: java.lang.Throwable -> L36 android.content.res.Resources.NotFoundException -> L39
            r0.setButtonDrawable(r9)     // Catch: java.lang.Throwable -> L36 android.content.res.Resources.NotFoundException -> L39
            goto L50
        L36:
            r0 = move-exception
            r9 = r0
            goto L76
        L39:
            boolean r9 = r7.hasValue(r1)     // Catch: java.lang.Throwable -> L36
            if (r9 == 0) goto L50
            int r9 = r7.getResourceId(r1, r1)     // Catch: java.lang.Throwable -> L36
            if (r9 == 0) goto L50
            android.content.Context r10 = r0.getContext()     // Catch: java.lang.Throwable -> L36
            android.graphics.drawable.Drawable r9 = Bj.a.f(r10, r9)     // Catch: java.lang.Throwable -> L36
            r0.setButtonDrawable(r9)     // Catch: java.lang.Throwable -> L36
        L50:
            r9 = 2
            boolean r10 = r7.hasValue(r9)     // Catch: java.lang.Throwable -> L36
            if (r10 == 0) goto L5e
            android.content.res.ColorStateList r9 = r8.a(r9)     // Catch: java.lang.Throwable -> L36
            r0.setButtonTintList(r9)     // Catch: java.lang.Throwable -> L36
        L5e:
            r9 = 3
            boolean r10 = r7.hasValue(r9)     // Catch: java.lang.Throwable -> L36
            if (r10 == 0) goto L72
            r10 = -1
            int r9 = r7.getInt(r9, r10)     // Catch: java.lang.Throwable -> L36
            r10 = 0
            android.graphics.PorterDuff$Mode r9 = p330q.F.c(r9, r10)     // Catch: java.lang.Throwable -> L36
            r0.setButtonTintMode(r9)     // Catch: java.lang.Throwable -> L36
        L72:
            r8.g()
            return
        L76:
            r8.g()
            throw r9
    }
}
