package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
final class OverlayListView extends android.widget.ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f32142a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.drawable.BitmapDrawable f32143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f32144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.graphics.Rect f32145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public android.view.animation.Interpolator f32146d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f32147e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final android.graphics.Rect f32148f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f32149g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f32150h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f32151i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f32152j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f32153k;
        public androidx.mediarouter.app.f l;

        public a(android.graphics.drawable.BitmapDrawable r2, android.graphics.Rect r3) {
                r1 = this;
                r1.<init>()
                r0 = 1065353216(0x3f800000, float:1.0)
                r1.f32144b = r0
                r1.f32150h = r0
                r1.f32143a = r2
                r1.f32148f = r3
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>(r3)
                r1.f32145c = r0
                if (r2 == 0) goto L22
                float r1 = r1.f32144b
                r3 = 1132396544(0x437f0000, float:255.0)
                float r1 = r1 * r3
                int r1 = (int) r1
                r2.setAlpha(r1)
                r2.setBounds(r0)
            L22:
                return
        }
    }

    public OverlayListView(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f32142a = r1
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r10) {
            r9 = this;
            super.onDraw(r10)
            java.util.ArrayList r0 = r9.f32142a
            int r1 = r0.size()
            if (r1 <= 0) goto L9f
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L9f
            java.lang.Object r1 = r0.next()
            androidx.mediarouter.app.OverlayListView$a r1 = (androidx.mediarouter.app.OverlayListView.a) r1
            android.graphics.drawable.BitmapDrawable r2 = r1.f32143a
            if (r2 == 0) goto L22
            r2.draw(r10)
        L22:
            long r2 = r9.getDrawingTime()
            boolean r4 = r1.f32153k
            if (r4 == 0) goto L2c
            r1 = 0
            goto L98
        L2c:
            long r4 = r1.f32151i
            long r2 = r2 - r4
            float r2 = (float) r2
            long r3 = r1.f32147e
            float r3 = (float) r3
            float r2 = r2 / r3
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = java.lang.Math.min(r3, r2)
            r4 = 0
            float r2 = java.lang.Math.max(r4, r2)
            boolean r5 = r1.f32152j
            if (r5 != 0) goto L44
            goto L45
        L44:
            r4 = r2
        L45:
            android.view.animation.Interpolator r2 = r1.f32146d
            if (r2 != 0) goto L4b
            r2 = r4
            goto L4f
        L4b:
            float r2 = r2.getInterpolation(r4)
        L4f:
            int r5 = r1.f32149g
            float r5 = (float) r5
            float r5 = r5 * r2
            int r5 = (int) r5
            android.graphics.Rect r6 = r1.f32148f
            int r7 = r6.top
            int r7 = r7 + r5
            android.graphics.Rect r8 = r1.f32145c
            r8.top = r7
            int r6 = r6.bottom
            int r6 = r6 + r5
            r8.bottom = r6
            float r5 = r1.f32150h
            float r2 = I6.P.a(r5, r3, r2, r3)
            r1.f32144b = r2
            android.graphics.drawable.BitmapDrawable r5 = r1.f32143a
            if (r5 == 0) goto L78
            r6 = 1132396544(0x437f0000, float:255.0)
            float r2 = r2 * r6
            int r2 = (int) r2
            r5.setAlpha(r2)
            r5.setBounds(r8)
        L78:
            boolean r2 = r1.f32152j
            r5 = 1
            if (r2 == 0) goto L95
            int r2 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r2 < 0) goto L95
            r1.f32153k = r5
            androidx.mediarouter.app.f r2 = r1.l
            if (r2 == 0) goto L95
            androidx.mediarouter.app.i r3 = r2.f32192b
            java.util.HashSet r4 = r3.f32239l0
            N4.m$g r2 = r2.f32191a
            r4.remove(r2)
            androidx.mediarouter.app.i$m r2 = r3.f32233h0
            r2.notifyDataSetChanged()
        L95:
            boolean r1 = r1.f32153k
            r1 = r1 ^ r5
        L98:
            if (r1 != 0) goto Lf
            r0.remove()
            goto Lf
        L9f:
            return
    }
}
