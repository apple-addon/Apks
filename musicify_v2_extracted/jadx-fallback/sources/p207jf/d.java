package p207jf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.widget.FrameLayout f61187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.View f61188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.Paint f61189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jf.e.d f61190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.drawable.Drawable f61191e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void c(android.graphics.Canvas r1);

        boolean d();
    }

    public d(jf.d.a r3) {
            r2 = this;
            r2.<init>()
            r0 = r3
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r2.f61187a = r0
            android.view.View r3 = (android.view.View) r3
            r2.f61188b = r3
            r0 = 0
            r3.setWillNotDraw(r0)
            android.graphics.Path r3 = new android.graphics.Path
            r3.<init>()
            android.graphics.Paint r3 = new android.graphics.Paint
            r1 = 7
            r3.<init>(r1)
            android.graphics.Paint r3 = new android.graphics.Paint
            r1 = 1
            r3.<init>(r1)
            r2.f61189c = r3
            r3.setColor(r0)
            return
    }

    public final void a(android.graphics.Canvas r8) {
            r7 = this;
            jf.e$d r0 = r7.f61190d
            if (r0 == 0) goto L10
            float r0 = r0.f61198c
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto Le
            goto L10
        Le:
            r0 = 0
            goto L11
        L10:
            r0 = 1
        L11:
            android.graphics.Paint r6 = r7.f61189c
            android.widget.FrameLayout r1 = r7.f61187a
            android.view.View r2 = r7.f61188b
            if (r0 != 0) goto L39
            r1.c(r8)
            int r0 = r6.getColor()
            int r0 = android.graphics.Color.alpha(r0)
            if (r0 == 0) goto L37
            int r0 = r2.getWidth()
            float r4 = (float) r0
            int r0 = r2.getHeight()
            float r5 = (float) r0
            r2 = 0
            r3 = 0
            r1 = r8
            r1.drawRect(r2, r3, r4, r5, r6)
            goto L56
        L37:
            r1 = r8
            goto L56
        L39:
            r1.c(r8)
            int r0 = r6.getColor()
            int r0 = android.graphics.Color.alpha(r0)
            if (r0 == 0) goto L37
            int r0 = r2.getWidth()
            float r4 = (float) r0
            int r0 = r2.getHeight()
            float r5 = (float) r0
            r2 = 0
            r3 = 0
            r1 = r8
            r1.drawRect(r2, r3, r4, r5, r6)
        L56:
            android.graphics.drawable.Drawable r8 = r7.f61191e
            if (r8 == 0) goto L87
            jf.e$d r0 = r7.f61190d
            if (r0 == 0) goto L87
            android.graphics.Rect r8 = r8.getBounds()
            jf.e$d r0 = r7.f61190d
            float r0 = r0.f61196a
            int r2 = r8.width()
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r0 = r0 - r2
            jf.e$d r2 = r7.f61190d
            float r2 = r2.f61197b
            int r8 = r8.height()
            float r8 = (float) r8
            float r8 = r8 / r3
            float r2 = r2 - r8
            r1.translate(r0, r2)
            android.graphics.drawable.Drawable r7 = r7.f61191e
            r7.draw(r1)
            float r7 = -r0
            float r8 = -r2
            r1.translate(r7, r8)
        L87:
            return
    }

    public final void b(jf.e.d r6) {
            r5 = this;
            android.view.View r0 = r5.f61188b
            if (r6 != 0) goto L8
            r6 = 0
            r5.f61190d = r6
            goto L43
        L8:
            jf.e$d r1 = r5.f61190d
            if (r1 != 0) goto L14
            jf.e$d r1 = new jf.e$d
            r1.<init>(r6)
            r5.f61190d = r1
            goto L20
        L14:
            float r2 = r6.f61196a
            float r3 = r6.f61197b
            float r4 = r6.f61198c
            r1.f61196a = r2
            r1.f61197b = r3
            r1.f61198c = r4
        L20:
            float r1 = r6.f61198c
            float r2 = r6.f61196a
            float r6 = r6.f61197b
            int r3 = r0.getWidth()
            float r3 = (float) r3
            int r4 = r0.getHeight()
            float r4 = (float) r4
            float r6 = p242la.C5335f0.q(r2, r6, r3, r4)
            r2 = 953267991(0x38d1b717, float:1.0E-4)
            float r1 = r1 + r2
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 < 0) goto L43
            jf.e$d r5 = r5.f61190d
            r6 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r5.f61198c = r6
        L43:
            r0.invalidate()
            return
    }
}
