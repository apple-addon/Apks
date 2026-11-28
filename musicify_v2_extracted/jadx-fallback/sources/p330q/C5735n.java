package p330q;

/* JADX INFO: renamed from: q.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5735n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.widget.ImageView f68858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p330q.V f68859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68860c;

    public C5735n(android.widget.ImageView r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f68860c = r0
            r1.f68858a = r2
            return
    }

    public final void a() {
            r2 = this;
            android.widget.ImageView r0 = r2.f68858a
            android.graphics.drawable.Drawable r1 = r0.getDrawable()
            if (r1 == 0) goto Lb
            p330q.F.a(r1)
        Lb:
            if (r1 == 0) goto L18
            q.V r2 = r2.f68859b
            if (r2 == 0) goto L18
            int[] r0 = r0.getDrawableState()
            p330q.C5731j.e(r1, r2, r0)
        L18:
            return
    }

    public final void b(android.util.AttributeSet r8, int r9) {
            r7 = this;
            android.widget.ImageView r0 = r7.f68858a
            android.content.Context r7 = r0.getContext()
            int[] r2 = p191j.a.f59949f
            q.X r7 = p330q.X.f(r7, r8, r2, r9)
            android.content.Context r1 = r0.getContext()
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            android.content.res.TypedArray r4 = r7.f68786b
            r6 = 0
            r3 = r8
            r5 = r9
            x2.E.i.b(r0, r1, r2, r3, r4, r5, r6)
            android.graphics.drawable.Drawable r8 = r0.getDrawable()     // Catch: java.lang.Throwable -> L38
            r9 = -1
            android.content.res.TypedArray r1 = r7.f68786b
            if (r8 != 0) goto L3b
            r2 = 1
            int r2 = r1.getResourceId(r2, r9)     // Catch: java.lang.Throwable -> L38
            if (r2 == r9) goto L3b
            android.content.Context r8 = r0.getContext()     // Catch: java.lang.Throwable -> L38
            android.graphics.drawable.Drawable r8 = Bj.a.f(r8, r2)     // Catch: java.lang.Throwable -> L38
            if (r8 == 0) goto L3b
            r0.setImageDrawable(r8)     // Catch: java.lang.Throwable -> L38
            goto L3b
        L38:
            r0 = move-exception
            r8 = r0
            goto L65
        L3b:
            if (r8 == 0) goto L40
            p330q.F.a(r8)     // Catch: java.lang.Throwable -> L38
        L40:
            r8 = 2
            boolean r2 = r1.hasValue(r8)     // Catch: java.lang.Throwable -> L38
            if (r2 == 0) goto L4e
            android.content.res.ColorStateList r8 = r7.a(r8)     // Catch: java.lang.Throwable -> L38
            r0.setImageTintList(r8)     // Catch: java.lang.Throwable -> L38
        L4e:
            r8 = 3
            boolean r2 = r1.hasValue(r8)     // Catch: java.lang.Throwable -> L38
            if (r2 == 0) goto L61
            int r8 = r1.getInt(r8, r9)     // Catch: java.lang.Throwable -> L38
            r9 = 0
            android.graphics.PorterDuff$Mode r8 = p330q.F.c(r8, r9)     // Catch: java.lang.Throwable -> L38
            r0.setImageTintMode(r8)     // Catch: java.lang.Throwable -> L38
        L61:
            r7.g()
            return
        L65:
            r7.g()
            throw r8
    }

    public final void c(int r3) {
            r2 = this;
            android.widget.ImageView r0 = r2.f68858a
            if (r3 == 0) goto L15
            android.content.Context r1 = r0.getContext()
            android.graphics.drawable.Drawable r3 = Bj.a.f(r1, r3)
            if (r3 == 0) goto L11
            p330q.F.a(r3)
        L11:
            r0.setImageDrawable(r3)
            goto L19
        L15:
            r3 = 0
            r0.setImageDrawable(r3)
        L19:
            r2.a()
            return
    }
}
