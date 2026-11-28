package com.google.android.material.datepicker;

/* JADX INFO: renamed from: com.google.android.material.datepicker.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4844b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Rect f54646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.res.ColorStateList f54647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.res.ColorStateList f54648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.content.res.ColorStateList f54649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f54650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bf.j f54651f;

    public C4844b(android.content.res.ColorStateList r2, android.content.res.ColorStateList r3, android.content.res.ColorStateList r4, int r5, Bf.j r6, android.graphics.Rect r7) {
            r1 = this;
            r1.<init>()
            int r0 = r7.left
            p133g1.c.e(r0)
            int r0 = r7.top
            p133g1.c.e(r0)
            int r0 = r7.right
            p133g1.c.e(r0)
            int r0 = r7.bottom
            p133g1.c.e(r0)
            r1.f54646a = r7
            r1.f54647b = r3
            r1.f54648c = r2
            r1.f54649d = r4
            r1.f54650e = r5
            r1.f54651f = r6
            return
    }

    public static com.google.android.material.datepicker.C4844b a(android.content.Context r12, int r13) {
            r0 = 1
            r1 = 0
            if (r13 == 0) goto L6
            r2 = r0
            goto L7
        L6:
            r2 = r1
        L7:
            java.lang.String r3 = "Cannot create a CalendarItemStyle with a styleResId of 0"
            p133g1.c.d(r3, r2)
            int[] r2 = We.a.f25006B
            android.content.res.TypedArray r13 = r12.obtainStyledAttributes(r13, r2)
            int r2 = r13.getDimensionPixelOffset(r1, r1)
            r3 = 2
            int r3 = r13.getDimensionPixelOffset(r3, r1)
            int r0 = r13.getDimensionPixelOffset(r0, r1)
            r4 = 3
            int r4 = r13.getDimensionPixelOffset(r4, r1)
            android.graphics.Rect r11 = new android.graphics.Rect
            r11.<init>(r2, r3, r0, r4)
            r0 = 4
            android.content.res.ColorStateList r6 = p480xf.c.a(r12, r13, r0)
            r0 = 9
            android.content.res.ColorStateList r7 = p480xf.c.a(r12, r13, r0)
            r0 = 7
            android.content.res.ColorStateList r8 = p480xf.c.a(r12, r13, r0)
            r0 = 8
            int r9 = r13.getDimensionPixelSize(r0, r1)
            r0 = 5
            int r0 = r13.getResourceId(r0, r1)
            r2 = 6
            int r1 = r13.getResourceId(r2, r1)
            Bf.j$a r12 = Bf.j.a(r12, r0, r1)
            Bf.j r10 = r12.a()
            r13.recycle()
            com.google.android.material.datepicker.b r5 = new com.google.android.material.datepicker.b
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r5
    }

    public final void b(android.widget.TextView r10) {
            r9 = this;
            Bf.g r0 = new Bf.g
            r0.<init>()
            Bf.g r1 = new Bf.g
            r1.<init>()
            Bf.j r2 = r9.f54651f
            r0.setShapeAppearanceModel(r2)
            r1.setShapeAppearanceModel(r2)
            android.content.res.ColorStateList r2 = r9.f54648c
            r0.m(r2)
            int r2 = r9.f54650e
            float r2 = (float) r2
            Bf.g$b r3 = r0.f1316a
            r3.f1338j = r2
            r0.invalidateSelf()
            android.content.res.ColorStateList r2 = r9.f54649d
            r0.r(r2)
            android.content.res.ColorStateList r2 = r9.f54647b
            r10.setTextColor(r2)
            android.graphics.drawable.RippleDrawable r4 = new android.graphics.drawable.RippleDrawable
            r3 = 30
            android.content.res.ColorStateList r2 = r2.withAlpha(r3)
            r4.<init>(r2, r0, r1)
            android.graphics.drawable.InsetDrawable r3 = new android.graphics.drawable.InsetDrawable
            android.graphics.Rect r9 = r9.f54646a
            int r5 = r9.left
            int r6 = r9.top
            int r7 = r9.right
            int r8 = r9.bottom
            r3.<init>(r4, r5, r6, r7, r8)
            java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
            r10.setBackground(r3)
            return
    }
}
