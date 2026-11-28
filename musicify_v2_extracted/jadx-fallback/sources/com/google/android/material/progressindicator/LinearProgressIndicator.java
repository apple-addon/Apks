package com.google.android.material.progressindicator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class LinearProgressIndicator extends p442vf.b<p442vf.q> {
    public LinearProgressIndicator(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public LinearProgressIndicator(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969463(0x7f040377, float:1.7547609E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public LinearProgressIndicator(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            vf.k r3 = new vf.k
            S extends vf.c r4 = r2.f77665a
            vf.q r4 = (p442vf.q) r4
            r3.<init>()
            r3.f77705a = r4
            r5 = 1133903872(0x43960000, float:300.0)
            r3.f77714b = r5
            android.content.Context r5 = r2.getContext()
            vf.j r0 = new vf.j
            int r1 = r4.f77739h
            if (r1 != 0) goto L22
            vf.m r1 = new vf.m
            r1.<init>(r4)
            goto L27
        L22:
            vf.p r1 = new vf.p
            r1.<init>(r5, r4)
        L27:
            r0.<init>(r5, r4)
            r0.f77712x = r3
            r0.f77713y = r1
            r1.f77710a = r0
            r2.setIndeterminateDrawable(r0)
            android.content.Context r5 = r2.getContext()
            vf.d r0 = new vf.d
            r0.<init>(r5, r4, r3)
            r2.setProgressDrawable(r0)
            return
    }

    @Override // p442vf.b
    public final void a(int r2, boolean r3) {
            r1 = this;
            S extends vf.c r0 = r1.f77665a
            if (r0 == 0) goto L11
            vf.q r0 = (p442vf.q) r0
            int r0 = r0.f77739h
            if (r0 != 0) goto L11
            boolean r0 = r1.isIndeterminate()
            if (r0 == 0) goto L11
            return
        L11:
            super.a(r2, r3)
            return
    }

    public int getIndeterminateAnimationType() {
            r0 = this;
            S extends vf.c r0 = r0.f77665a
            vf.q r0 = (p442vf.q) r0
            int r0 = r0.f77739h
            return r0
    }

    public int getIndicatorDirection() {
            r0 = this;
            S extends vf.c r0 = r0.f77665a
            vf.q r0 = (p442vf.q) r0
            int r0 = r0.f77740i
            return r0
    }

    public int getTrackStopIndicatorSize() {
            r0 = this;
            S extends vf.c r0 = r0.f77665a
            vf.q r0 = (p442vf.q) r0
            int r0 = r0.f77742k
            return r0
    }

    @Override // android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            S extends vf.c r1 = r0.f77665a
            r2 = r1
            vf.q r2 = (p442vf.q) r2
            r3 = r1
            vf.q r3 = (p442vf.q) r3
            int r3 = r3.f77740i
            r4 = 1
            if (r3 == r4) goto L2f
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r3 = r0.getLayoutDirection()
            if (r3 != r4) goto L20
            r3 = r1
            vf.q r3 = (p442vf.q) r3
            int r3 = r3.f77740i
            r5 = 2
            if (r3 == r5) goto L2f
        L20:
            int r0 = r0.getLayoutDirection()
            if (r0 != 0) goto L2e
            vf.q r1 = (p442vf.q) r1
            int r0 = r1.f77740i
            r1 = 3
            if (r0 != r1) goto L2e
            goto L2f
        L2e:
            r4 = 0
        L2f:
            r2.f77741j = r4
            return
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            int r3 = r0.getPaddingLeft()
            int r4 = r0.getPaddingRight()
            int r4 = r4 + r3
            int r1 = r1 - r4
            int r3 = r0.getPaddingTop()
            int r4 = r0.getPaddingBottom()
            int r4 = r4 + r3
            int r2 = r2 - r4
            vf.j r3 = r0.getIndeterminateDrawable()
            r4 = 0
            if (r3 == 0) goto L1e
            r3.setBounds(r4, r4, r1, r2)
        L1e:
            vf.d r0 = r0.getProgressDrawable()
            if (r0 == 0) goto L27
            r0.setBounds(r4, r4, r1, r2)
        L27:
            return
    }

    public void setIndeterminateAnimationType(int r4) {
            r3 = this;
            S extends vf.c r0 = r3.f77665a
            r1 = r0
            vf.q r1 = (p442vf.q) r1
            int r1 = r1.f77739h
            if (r1 != r4) goto La
            return
        La:
            boolean r1 = r3.b()
            if (r1 == 0) goto L1f
            boolean r1 = r3.isIndeterminate()
            if (r1 != 0) goto L17
            goto L1f
        L17:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode."
            r3.<init>(r4)
            throw r3
        L1f:
            r1 = r0
            vf.q r1 = (p442vf.q) r1
            r1.f77739h = r4
            r1 = r0
            vf.q r1 = (p442vf.q) r1
            r1.a()
            if (r4 != 0) goto L3c
            vf.j r4 = r3.getIndeterminateDrawable()
            vf.m r1 = new vf.m
            vf.q r0 = (p442vf.q) r0
            r1.<init>(r0)
            r4.f77713y = r1
            r1.f77710a = r4
            goto L4f
        L3c:
            vf.j r4 = r3.getIndeterminateDrawable()
            vf.p r1 = new vf.p
            android.content.Context r2 = r3.getContext()
            vf.q r0 = (p442vf.q) r0
            r1.<init>(r2, r0)
            r4.f77713y = r1
            r1.f77710a = r4
        L4f:
            r3.invalidate()
            return
    }

    @Override // p442vf.b
    public void setIndicatorColor(int... r1) {
            r0 = this;
            super.setIndicatorColor(r1)
            S extends vf.c r0 = r0.f77665a
            vf.q r0 = (p442vf.q) r0
            r0.a()
            return
    }

    public void setIndicatorDirection(int r5) {
            r4 = this;
            S extends vf.c r0 = r4.f77665a
            r1 = r0
            vf.q r1 = (p442vf.q) r1
            r1.f77740i = r5
            r1 = r0
            vf.q r1 = (p442vf.q) r1
            r2 = 1
            if (r5 == r2) goto L27
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r3 = r4.getLayoutDirection()
            if (r3 != r2) goto L1c
            vf.q r0 = (p442vf.q) r0
            int r0 = r0.f77740i
            r3 = 2
            if (r0 == r3) goto L27
        L1c:
            int r0 = r4.getLayoutDirection()
            if (r0 != 0) goto L26
            r0 = 3
            if (r5 != r0) goto L26
            goto L27
        L26:
            r2 = 0
        L27:
            r1.f77741j = r2
            r4.invalidate()
            return
    }

    @Override // p442vf.b
    public void setTrackCornerRadius(int r1) {
            r0 = this;
            super.setTrackCornerRadius(r1)
            S extends vf.c r1 = r0.f77665a
            vf.q r1 = (p442vf.q) r1
            r1.a()
            r0.invalidate()
            return
    }

    public void setTrackStopIndicatorSize(int r4) {
            r3 = this;
            S extends vf.c r0 = r3.f77665a
            r1 = r0
            vf.q r1 = (p442vf.q) r1
            int r1 = r1.f77742k
            if (r1 == r4) goto L1f
            r1 = r0
            vf.q r1 = (p442vf.q) r1
            r2 = r0
            vf.q r2 = (p442vf.q) r2
            int r2 = r2.f77680a
            int r4 = java.lang.Math.min(r4, r2)
            r1.f77742k = r4
            vf.q r0 = (p442vf.q) r0
            r0.a()
            r3.invalidate()
        L1f:
            return
    }
}
