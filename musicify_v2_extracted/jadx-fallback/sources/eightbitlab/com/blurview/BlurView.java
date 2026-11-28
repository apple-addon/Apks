package eightbitlab.com.blurview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BlurView extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p286nh.a f57346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f57348c;

    public BlurView(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            H1.a r2 = new H1.a
            r0 = 8
            r2.<init>(r0)
            r1.f57346a = r2
            r2 = 1
            r1.f57348c = r2
            r2 = 0
            r0 = 0
            r1.a(r2, r0)
            return
    }

    public BlurView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r1.<init>(r2, r3)
            H1.a r2 = new H1.a
            r0 = 8
            r2.<init>(r0)
            r1.f57346a = r2
            r2 = 1
            r1.f57348c = r2
            r2 = 0
            r1.a(r3, r2)
            return
    }

    public BlurView(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r1.<init>(r2, r3, r4)
            H1.a r2 = new H1.a
            r0 = 8
            r2.<init>(r0)
            r1.f57346a = r2
            r2 = 1
            r1.f57348c = r2
            r1.a(r3, r4)
            return
    }

    public final void a(android.util.AttributeSet r4, int r5) {
            r3 = this;
            android.content.Context r0 = r3.getContext()
            int[] r1 = p145gd.a.f58722a
            r2 = 0
            android.content.res.TypedArray r4 = r0.obtainStyledAttributes(r4, r1, r5, r2)
            int r5 = r4.getColor(r2, r2)
            r3.f57347b = r5
            r4.recycle()
            return
    }

    public final p286nh.a b(eightbitlab.com.blurview.BlurTarget r4) {
            r3 = this;
            boolean r0 = eightbitlab.com.blurview.BlurTarget.f57344b
            if (r0 == 0) goto L6
            r1 = 0
            goto Lf
        L6:
            nh.g r1 = new nh.g
            android.content.Context r2 = r3.getContext()
            r1.<init>(r2)
        Lf:
            nh.a r2 = r3.f57346a
            r2.destroy()
            if (r0 == 0) goto L20
            nh.f r0 = new nh.f
            int r1 = r3.f57347b
            r0.<init>(r3, r4, r1)
            r3.f57346a = r0
            goto L29
        L20:
            nh.d r0 = new nh.d
            int r2 = r3.f57347b
            r0.<init>(r3, r4, r2, r1)
            r3.f57346a = r0
        L29:
            nh.a r3 = r3.f57346a
            return r3
    }

    @Override // android.view.View
    public final void draw(android.graphics.Canvas r2) {
            r1 = this;
            nh.a r0 = r1.f57346a
            boolean r0 = r0.f(r2)
            if (r0 == 0) goto Lb
            super.draw(r2)
        Lb:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            boolean r0 = r1.isHardwareAccelerated()
            if (r0 != 0) goto La
            return
        La:
            nh.a r0 = r1.f57346a
            boolean r1 = r1.f57348c
            r0.b(r1)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            nh.a r1 = r1.f57346a
            r0 = 0
            r1.b(r0)
            return
    }

    @Override // android.view.View
    public final void onSizeChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.onSizeChanged(r1, r2, r3, r4)
            nh.a r0 = r0.f57346a
            r0.e()
            return
    }

    @Override // android.view.View
    public void setRotation(float r2) {
            r1 = this;
            super.setRotation(r2)
            nh.a r1 = r1.f57346a
            boolean r0 = r1 instanceof p286nh.f
            if (r0 == 0) goto L11
            nh.f r1 = (p286nh.f) r1
            android.graphics.RenderNode r1 = r1.f66081e
            float r2 = -r2
            r1.setRotationZ(r2)
        L11:
            return
    }
}
