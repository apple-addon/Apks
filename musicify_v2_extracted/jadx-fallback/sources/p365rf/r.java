package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class r extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.graphics.drawable.Drawable f75096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.graphics.Rect f75097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.Rect f75098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f75099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f75100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f75101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f75102g;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p468x2.InterfaceC6773q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p365rf.r f75103a;

        public a(p365rf.r r1) {
                r0 = this;
                r0.<init>()
                r0.f75103a = r1
                return
        }

        @Override // p468x2.InterfaceC6773q
        public final p468x2.V f(android.view.View r5, p468x2.V r6) {
                r4 = this;
                rf.r r4 = r4.f75103a
                android.graphics.Rect r5 = r4.f75097b
                if (r5 != 0) goto Ld
                android.graphics.Rect r5 = new android.graphics.Rect
                r5.<init>()
                r4.f75097b = r5
            Ld:
                android.graphics.Rect r5 = r4.f75097b
                int r0 = r6.b()
                int r1 = r6.d()
                int r2 = r6.c()
                int r3 = r6.a()
                r5.set(r0, r1, r2, r3)
                r4.e(r6)
                x2.V$k r5 = r6.f82818a
                n2.b r6 = r5.l()
                n2.b r0 = p272n2.b.f65669e
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L3a
                android.graphics.drawable.Drawable r6 = r4.f75096a
                if (r6 != 0) goto L38
                goto L3a
            L38:
                r6 = 0
                goto L3b
            L3a:
                r6 = 1
            L3b:
                r4.setWillNotDraw(r6)
                java.util.WeakHashMap<android.view.View, x2.Q> r6 = p468x2.E.f82782a
                r4.postInvalidateOnAnimation()
                x2.V r4 = r5.c()
                return r4
        }
    }

    public r(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public r(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public r(android.content.Context r9, android.util.AttributeSet r10, int r11) {
            r8 = this;
            r8.<init>(r9, r10, r11)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r8.f75098c = r0
            r0 = 1
            r8.f75099d = r0
            r8.f75100e = r0
            r8.f75101f = r0
            r8.f75102g = r0
            int[] r3 = We.a.f25018N
            r7 = 0
            int[] r6 = new int[r7]
            r5 = 2132083923(0x7f1504d3, float:1.9808002E38)
            r1 = r9
            r2 = r10
            r4 = r11
            android.content.res.TypedArray r9 = p365rf.x.d(r1, r2, r3, r4, r5, r6)
            android.graphics.drawable.Drawable r10 = r9.getDrawable(r7)
            r8.f75096a = r10
            r9.recycle()
            r8.setWillNotDraw(r0)
            rf.r$a r9 = new rf.r$a
            r9.<init>(r8)
            java.util.WeakHashMap<android.view.View, x2.Q> r10 = p468x2.E.f82782a
            x2.E.d.m(r8, r9)
            return
    }

    @Override // android.view.View
    public final void draw(android.graphics.Canvas r9) {
            r8 = this;
            super.draw(r9)
            int r0 = r8.getWidth()
            int r1 = r8.getHeight()
            android.graphics.Rect r2 = r8.f75097b
            if (r2 == 0) goto L8d
            android.graphics.drawable.Drawable r2 = r8.f75096a
            if (r2 == 0) goto L8d
            int r2 = r9.save()
            int r3 = r8.getScrollX()
            float r3 = (float) r3
            int r4 = r8.getScrollY()
            float r4 = (float) r4
            r9.translate(r3, r4)
            boolean r3 = r8.f75099d
            r4 = 0
            android.graphics.Rect r5 = r8.f75098c
            if (r3 == 0) goto L3c
            android.graphics.Rect r3 = r8.f75097b
            int r3 = r3.top
            r5.set(r4, r4, r0, r3)
            android.graphics.drawable.Drawable r3 = r8.f75096a
            r3.setBounds(r5)
            android.graphics.drawable.Drawable r3 = r8.f75096a
            r3.draw(r9)
        L3c:
            boolean r3 = r8.f75100e
            if (r3 == 0) goto L53
            android.graphics.Rect r3 = r8.f75097b
            int r3 = r3.bottom
            int r3 = r1 - r3
            r5.set(r4, r3, r0, r1)
            android.graphics.drawable.Drawable r3 = r8.f75096a
            r3.setBounds(r5)
            android.graphics.drawable.Drawable r3 = r8.f75096a
            r3.draw(r9)
        L53:
            boolean r3 = r8.f75101f
            if (r3 == 0) goto L6e
            android.graphics.Rect r3 = r8.f75097b
            int r6 = r3.top
            int r7 = r3.left
            int r3 = r3.bottom
            int r3 = r1 - r3
            r5.set(r4, r6, r7, r3)
            android.graphics.drawable.Drawable r3 = r8.f75096a
            r3.setBounds(r5)
            android.graphics.drawable.Drawable r3 = r8.f75096a
            r3.draw(r9)
        L6e:
            boolean r3 = r8.f75102g
            if (r3 == 0) goto L8a
            android.graphics.Rect r3 = r8.f75097b
            int r4 = r3.right
            int r4 = r0 - r4
            int r6 = r3.top
            int r3 = r3.bottom
            int r1 = r1 - r3
            r5.set(r4, r6, r0, r1)
            android.graphics.drawable.Drawable r0 = r8.f75096a
            r0.setBounds(r5)
            android.graphics.drawable.Drawable r8 = r8.f75096a
            r8.draw(r9)
        L8a:
            r9.restoreToCount(r2)
        L8d:
            return
    }

    public void e(p468x2.V r1) {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            android.graphics.drawable.Drawable r0 = r1.f75096a
            if (r0 == 0) goto La
            r0.setCallback(r1)
        La:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            android.graphics.drawable.Drawable r1 = r1.f75096a
            if (r1 == 0) goto Lb
            r0 = 0
            r1.setCallback(r0)
        Lb:
            return
    }

    public void setDrawBottomInsetForeground(boolean r1) {
            r0 = this;
            r0.f75100e = r1
            return
    }

    public void setDrawLeftInsetForeground(boolean r1) {
            r0 = this;
            r0.f75101f = r1
            return
    }

    public void setDrawRightInsetForeground(boolean r1) {
            r0 = this;
            r0.f75102g = r1
            return
    }

    public void setDrawTopInsetForeground(boolean r1) {
            r0 = this;
            r0.f75099d = r1
            return
    }

    public void setScrimInsetForeground(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.f75096a = r1
            return
    }
}
