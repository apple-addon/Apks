package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class MediaRouteVolumeSlider extends p330q.C5741u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f32137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.graphics.drawable.Drawable f32139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32141f;

    public MediaRouteVolumeSlider(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969809(0x7f0404d1, float:1.754831E38)
            r1.<init>(r2, r3, r0)
            float r2 = androidx.mediarouter.app.s.c(r2)
            r1.f32137b = r2
            return
    }

    public final void a(int r3, int r4) {
            r2 = this;
            int r0 = r2.f32140e
            r1 = 255(0xff, float:3.57E-43)
            if (r0 == r3) goto L11
            int r0 = android.graphics.Color.alpha(r3)
            if (r0 == r1) goto Lf
            java.lang.Integer.toHexString(r3)
        Lf:
            r2.f32140e = r3
        L11:
            int r3 = r2.f32141f
            if (r3 == r4) goto L20
            int r3 = android.graphics.Color.alpha(r4)
            if (r3 == r1) goto L1e
            java.lang.Integer.toHexString(r4)
        L1e:
            r2.f32141f = r4
        L20:
            return
    }

    public final void b(boolean r2) {
            r1 = this;
            boolean r0 = r1.f32138c
            if (r0 != r2) goto L5
            return
        L5:
            r1.f32138c = r2
            if (r2 == 0) goto Lb
            r2 = 0
            goto Ld
        Lb:
            android.graphics.drawable.Drawable r2 = r1.f32139d
        Ld:
            super.setThumb(r2)
            return
    }

    @Override // p330q.C5741u, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
            r5 = this;
            super.drawableStateChanged()
            boolean r0 = r5.isEnabled()
            if (r0 == 0) goto Lc
            r0 = 255(0xff, float:3.57E-43)
            goto L12
        Lc:
            r0 = 1132396544(0x437f0000, float:255.0)
            float r1 = r5.f32137b
            float r1 = r1 * r0
            int r0 = (int) r1
        L12:
            android.graphics.drawable.Drawable r1 = r5.f32139d
            int r2 = r5.f32140e
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.SRC_IN
            r1.setColorFilter(r2, r3)
            android.graphics.drawable.Drawable r1 = r5.f32139d
            r1.setAlpha(r0)
            android.graphics.drawable.Drawable r1 = r5.getProgressDrawable()
            boolean r2 = r1 instanceof android.graphics.drawable.LayerDrawable
            if (r2 == 0) goto L41
            android.graphics.drawable.Drawable r1 = r5.getProgressDrawable()
            android.graphics.drawable.LayerDrawable r1 = (android.graphics.drawable.LayerDrawable) r1
            r2 = 16908301(0x102000d, float:2.3877265E-38)
            android.graphics.drawable.Drawable r2 = r1.findDrawableByLayerId(r2)
            r4 = 16908288(0x1020000, float:2.387723E-38)
            android.graphics.drawable.Drawable r1 = r1.findDrawableByLayerId(r4)
            int r4 = r5.f32141f
            r1.setColorFilter(r4, r3)
            r1 = r2
        L41:
            int r5 = r5.f32140e
            r1.setColorFilter(r5, r3)
            r1.setAlpha(r0)
            return
    }

    @Override // android.widget.AbsSeekBar
    public final void setThumb(android.graphics.drawable.Drawable r2) {
            r1 = this;
            r1.f32139d = r2
            boolean r0 = r1.f32138c
            if (r0 == 0) goto L7
            r2 = 0
        L7:
            super.setThumb(r2)
            return
    }
}
