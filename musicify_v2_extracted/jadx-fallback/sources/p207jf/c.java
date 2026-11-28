package p207jf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c extends android.widget.FrameLayout implements p207jf.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p207jf.d f61186a;

    public c(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public c(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            jf.d r1 = new jf.d
            r1.<init>(r0)
            r0.f61186a = r1
            return
    }

    @Override // p207jf.e
    public final void a() {
            r0 = this;
            jf.d r0 = r0.f61186a
            r0.getClass()
            return
    }

    @Override // p207jf.e
    public final void b() {
            r0 = this;
            jf.d r0 = r0.f61186a
            r0.getClass()
            return
    }

    @Override // jf.d.a
    public final void c(android.graphics.Canvas r1) {
            r0 = this;
            super.draw(r1)
            return
    }

    @Override // jf.d.a
    public final boolean d() {
            r0 = this;
            boolean r0 = super.isOpaque()
            return r0
    }

    @Override // android.view.View
    @android.annotation.SuppressLint({"MissingSuperCall"})
    public final void draw(android.graphics.Canvas r2) {
            r1 = this;
            jf.d r0 = r1.f61186a
            if (r0 == 0) goto L8
            r0.a(r2)
            return
        L8:
            super.draw(r2)
            return
    }

    public android.graphics.drawable.Drawable getCircularRevealOverlayDrawable() {
            r0 = this;
            jf.d r0 = r0.f61186a
            android.graphics.drawable.Drawable r0 = r0.f61191e
            return r0
    }

    @Override // p207jf.e
    public int getCircularRevealScrimColor() {
            r0 = this;
            jf.d r0 = r0.f61186a
            android.graphics.Paint r0 = r0.f61189c
            int r0 = r0.getColor()
            return r0
    }

    @Override // p207jf.e
    public jf.e.d getRevealInfo() {
            r4 = this;
            jf.d r4 = r4.f61186a
            jf.e$d r0 = r4.f61190d
            if (r0 != 0) goto L8
            r4 = 0
            return r4
        L8:
            jf.e$d r1 = new jf.e$d
            r1.<init>(r0)
            float r0 = r1.f61198c
            r2 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2c
            float r0 = r1.f61196a
            float r2 = r1.f61197b
            android.view.View r4 = r4.f61188b
            int r3 = r4.getWidth()
            float r3 = (float) r3
            int r4 = r4.getHeight()
            float r4 = (float) r4
            float r4 = p242la.C5335f0.q(r0, r2, r3, r4)
            r1.f61198c = r4
        L2c:
            return r1
    }

    @Override // android.view.View
    public final boolean isOpaque() {
            r1 = this;
            jf.d r0 = r1.f61186a
            if (r0 == 0) goto L1d
            android.widget.FrameLayout r1 = r0.f61187a
            boolean r1 = r1.d()
            if (r1 == 0) goto L1b
            jf.e$d r1 = r0.f61190d
            if (r1 == 0) goto L19
            float r1 = r1.f61198c
            r0 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 != 0) goto L1b
        L19:
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
        L1d:
            boolean r1 = super.isOpaque()
            return r1
    }

    @Override // p207jf.e
    public void setCircularRevealOverlayDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            jf.d r0 = r0.f61186a
            r0.f61191e = r1
            android.view.View r0 = r0.f61188b
            r0.invalidate()
            return
    }

    @Override // p207jf.e
    public void setCircularRevealScrimColor(int r2) {
            r1 = this;
            jf.d r1 = r1.f61186a
            android.graphics.Paint r0 = r1.f61189c
            r0.setColor(r2)
            android.view.View r1 = r1.f61188b
            r1.invalidate()
            return
    }

    @Override // p207jf.e
    public void setRevealInfo(jf.e.d r1) {
            r0 = this;
            jf.d r0 = r0.f61186a
            r0.b(r1)
            return
    }
}
