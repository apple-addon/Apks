package androidx.media3.ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioFrameLayout extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f32062d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.ui.AspectRatioFrameLayout.b f32063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f32064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32065c;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f32066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.ui.AspectRatioFrameLayout f32067b;

        public b(androidx.media3.ui.AspectRatioFrameLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f32067b = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                r0 = 0
                r1.f32066a = r0
                int r0 = androidx.media3.ui.AspectRatioFrameLayout.f32062d
                androidx.media3.ui.AspectRatioFrameLayout r1 = r1.f32067b
                r1.getClass()
                return
        }
    }

    public AspectRatioFrameLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public AspectRatioFrameLayout(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            r2.<init>(r3, r4)
            r0 = 0
            r2.f32065c = r0
            if (r4 == 0) goto L21
            android.content.res.Resources$Theme r3 = r3.getTheme()
            int[] r1 = L4.i.f11579a
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r1, r0, r0)
            int r4 = r3.getInt(r0, r0)     // Catch: java.lang.Throwable -> L1c
            r2.f32065c = r4     // Catch: java.lang.Throwable -> L1c
            r3.recycle()
            goto L21
        L1c:
            r2 = move-exception
            r3.recycle()
            throw r2
        L21:
            androidx.media3.ui.AspectRatioFrameLayout$b r3 = new androidx.media3.ui.AspectRatioFrameLayout$b
            r3.<init>(r2)
            r2.f32063a = r3
            return
    }

    public int getResizeMode() {
            r0 = this;
            int r0 = r0.f32065c
            return r0
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r9, int r10) {
            r8 = this;
            super.onMeasure(r9, r10)
            float r9 = r8.f32064b
            r10 = 0
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 > 0) goto Lb
            goto L36
        Lb:
            int r9 = r8.getMeasuredWidth()
            int r0 = r8.getMeasuredHeight()
            float r1 = (float) r9
            float r2 = (float) r0
            float r3 = r1 / r2
            float r4 = r8.f32064b
            float r4 = r4 / r3
            r3 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 - r3
            float r3 = java.lang.Math.abs(r4)
            r5 = 1008981770(0x3c23d70a, float:0.01)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r5 = 1
            androidx.media3.ui.AspectRatioFrameLayout$b r6 = r8.f32063a
            if (r3 > 0) goto L37
            boolean r8 = r6.f32066a
            if (r8 != 0) goto L36
            r6.f32066a = r5
            androidx.media3.ui.AspectRatioFrameLayout r8 = r6.f32067b
            r8.post(r6)
        L36:
            return
        L37:
            int r3 = r8.f32065c
            if (r3 == 0) goto L58
            if (r3 == r5) goto L55
            r7 = 2
            if (r3 == r7) goto L52
            r7 = 4
            if (r3 == r7) goto L44
            goto L62
        L44:
            int r10 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r10 <= 0) goto L4d
            float r9 = r8.f32064b
        L4a:
            float r2 = r2 * r9
            int r9 = (int) r2
            goto L62
        L4d:
            float r10 = r8.f32064b
        L4f:
            float r1 = r1 / r10
            int r0 = (int) r1
            goto L62
        L52:
            float r9 = r8.f32064b
            goto L4a
        L55:
            float r10 = r8.f32064b
            goto L4f
        L58:
            int r10 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r10 <= 0) goto L5f
            float r10 = r8.f32064b
            goto L4f
        L5f:
            float r9 = r8.f32064b
            goto L4a
        L62:
            boolean r10 = r6.f32066a
            if (r10 != 0) goto L6d
            r6.f32066a = r5
            androidx.media3.ui.AspectRatioFrameLayout r10 = r6.f32067b
            r10.post(r6)
        L6d:
            r10 = 1073741824(0x40000000, float:2.0)
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r10)
            int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r10)
            super.onMeasure(r9, r10)
            return
    }

    public void setAspectRatio(float r2) {
            r1 = this;
            float r0 = r1.f32064b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb
            r1.f32064b = r2
            r1.requestLayout()
        Lb:
            return
    }

    public void setAspectRatioListener(androidx.media3.ui.AspectRatioFrameLayout.a r1) {
            r0 = this;
            return
    }

    public void setResizeMode(int r2) {
            r1 = this;
            int r0 = r1.f32065c
            if (r0 == r2) goto L9
            r1.f32065c = r2
            r1.requestLayout()
        L9:
            return
    }
}
