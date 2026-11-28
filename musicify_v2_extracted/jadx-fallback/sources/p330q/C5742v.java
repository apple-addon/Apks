package p330q;

/* JADX INFO: renamed from: q.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5742v extends p330q.r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p330q.C5741u f68873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.drawable.Drawable f68874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.content.res.ColorStateList f68875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f68876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f68877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f68878i;

    public C5742v(p330q.C5741u r2) {
            r1 = this;
            r1.<init>(r2)
            r0 = 0
            r1.f68875f = r0
            r1.f68876g = r0
            r0 = 0
            r1.f68877h = r0
            r1.f68878i = r0
            r1.f68873d = r2
            return
    }

    @Override // p330q.r
    public final void a(android.util.AttributeSet r9, int r10) {
            r8 = this;
            super.a(r9, r10)
            q.u r0 = r8.f68873d
            android.content.Context r1 = r0.getContext()
            int[] r2 = p191j.a.f59950g
            q.X r7 = p330q.X.f(r1, r9, r2, r10)
            android.content.Context r1 = r0.getContext()
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            android.content.res.TypedArray r4 = r7.f68786b
            r6 = 0
            r3 = r9
            r5 = r10
            x2.E.i.b(r0, r1, r2, r3, r4, r5, r6)
            r9 = 0
            android.graphics.drawable.Drawable r9 = r7.c(r9)
            if (r9 == 0) goto L27
            r0.setThumb(r9)
        L27:
            r9 = 1
            android.graphics.drawable.Drawable r10 = r7.b(r9)
            android.graphics.drawable.Drawable r1 = r8.f68874e
            if (r1 == 0) goto L34
            r2 = 0
            r1.setCallback(r2)
        L34:
            r8.f68874e = r10
            if (r10 == 0) goto L52
            r10.setCallback(r0)
            int r1 = r0.getLayoutDirection()
            r10.setLayoutDirection(r1)
            boolean r1 = r10.isStateful()
            if (r1 == 0) goto L4f
            int[] r1 = r0.getDrawableState()
            r10.setState(r1)
        L4f:
            r8.c()
        L52:
            r0.invalidate()
            android.content.res.TypedArray r10 = r7.f68786b
            r0 = 3
            boolean r1 = r10.hasValue(r0)
            if (r1 == 0) goto L6d
            r1 = -1
            int r0 = r10.getInt(r0, r1)
            android.graphics.PorterDuff$Mode r1 = r8.f68876g
            android.graphics.PorterDuff$Mode r0 = p330q.F.c(r0, r1)
            r8.f68876g = r0
            r8.f68878i = r9
        L6d:
            r0 = 2
            boolean r10 = r10.hasValue(r0)
            if (r10 == 0) goto L7c
            android.content.res.ColorStateList r10 = r7.a(r0)
            r8.f68875f = r10
            r8.f68877h = r9
        L7c:
            r7.g()
            r8.c()
            return
    }

    public final void c() {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f68874e
            if (r0 == 0) goto L39
            boolean r1 = r2.f68877h
            if (r1 != 0) goto Lc
            boolean r1 = r2.f68878i
            if (r1 == 0) goto L39
        Lc:
            android.graphics.drawable.Drawable r0 = r0.mutate()
            r2.f68874e = r0
            boolean r1 = r2.f68877h
            if (r1 == 0) goto L1b
            android.content.res.ColorStateList r1 = r2.f68875f
            r0.setTintList(r1)
        L1b:
            boolean r0 = r2.f68878i
            if (r0 == 0) goto L26
            android.graphics.drawable.Drawable r0 = r2.f68874e
            android.graphics.PorterDuff$Mode r1 = r2.f68876g
            r0.setTintMode(r1)
        L26:
            android.graphics.drawable.Drawable r0 = r2.f68874e
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L39
            android.graphics.drawable.Drawable r0 = r2.f68874e
            q.u r2 = r2.f68873d
            int[] r2 = r2.getDrawableState()
            r0.setState(r2)
        L39:
            return
    }

    public final void d(android.graphics.Canvas r8) {
            r7 = this;
            android.graphics.drawable.Drawable r0 = r7.f68874e
            if (r0 == 0) goto L60
            q.u r0 = r7.f68873d
            int r1 = r0.getMax()
            r2 = 1
            if (r1 <= r2) goto L60
            android.graphics.drawable.Drawable r3 = r7.f68874e
            int r3 = r3.getIntrinsicWidth()
            android.graphics.drawable.Drawable r4 = r7.f68874e
            int r4 = r4.getIntrinsicHeight()
            if (r3 < 0) goto L1e
            int r3 = r3 / 2
            goto L1f
        L1e:
            r3 = r2
        L1f:
            if (r4 < 0) goto L23
            int r2 = r4 / 2
        L23:
            android.graphics.drawable.Drawable r4 = r7.f68874e
            int r5 = -r3
            int r6 = -r2
            r4.setBounds(r5, r6, r3, r2)
            int r2 = r0.getWidth()
            int r3 = r0.getPaddingLeft()
            int r2 = r2 - r3
            int r3 = r0.getPaddingRight()
            int r2 = r2 - r3
            float r2 = (float) r2
            float r3 = (float) r1
            float r2 = r2 / r3
            int r3 = r8.save()
            int r4 = r0.getPaddingLeft()
            float r4 = (float) r4
            int r0 = r0.getHeight()
            int r0 = r0 / 2
            float r0 = (float) r0
            r8.translate(r4, r0)
            r0 = 0
        L4f:
            if (r0 > r1) goto L5d
            android.graphics.drawable.Drawable r4 = r7.f68874e
            r4.draw(r8)
            r4 = 0
            r8.translate(r2, r4)
            int r0 = r0 + 1
            goto L4f
        L5d:
            r8.restoreToCount(r3)
        L60:
            return
    }
}
