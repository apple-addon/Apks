package com.google.android.material.snackbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SnackbarContentLayout extends android.widget.LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.widget.TextView f55072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.widget.Button f55073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.animation.TimeInterpolator f55074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f55075d;

    public SnackbarContentLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public SnackbarContentLayout(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r1.<init>(r2, r3)
            o3.b r3 = Xe.b.f26356b
            r0 = 2130969620(0x7f040414, float:1.7547927E38)
            android.animation.TimeInterpolator r2 = p404tf.k.d(r2, r0, r3)
            r1.f55074c = r2
            return
    }

    public final boolean a(int r3, int r4, int r5) {
            r2 = this;
            int r0 = r2.getOrientation()
            r1 = 1
            if (r3 == r0) goto Lc
            r2.setOrientation(r3)
            r3 = r1
            goto Ld
        Lc:
            r3 = 0
        Ld:
            android.widget.TextView r0 = r2.f55072a
            int r0 = r0.getPaddingTop()
            if (r0 != r4) goto L1f
            android.widget.TextView r0 = r2.f55072a
            int r0 = r0.getPaddingBottom()
            if (r0 == r5) goto L1e
            goto L1f
        L1e:
            return r3
        L1f:
            android.widget.TextView r2 = r2.f55072a
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            boolean r3 = r2.isPaddingRelative()
            if (r3 == 0) goto L35
            int r3 = r2.getPaddingStart()
            int r0 = r2.getPaddingEnd()
            r2.setPaddingRelative(r3, r4, r0, r5)
            return r1
        L35:
            int r3 = r2.getPaddingLeft()
            int r0 = r2.getPaddingRight()
            r2.setPadding(r3, r4, r0, r5)
            return r1
    }

    public android.widget.Button getActionView() {
            r0 = this;
            android.widget.Button r0 = r0.f55073b
            return r0
    }

    public android.widget.TextView getMessageView() {
            r0 = this;
            android.widget.TextView r0 = r0.f55072a
            return r0
    }

    @Override // android.view.View
    public final void onFinishInflate() {
            r1 = this;
            super.onFinishInflate()
            r0 = 2131364354(0x7f0a0a02, float:1.8348543E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1.f55072a = r0
            r0 = 2131364353(0x7f0a0a01, float:1.834854E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            r1.f55073b = r0
            return
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int r8, int r9) {
            r7 = this;
            super.onMeasure(r8, r9)
            int r0 = r7.getOrientation()
            r1 = 1
            if (r0 != r1) goto Lb
            goto L59
        Lb:
            android.content.res.Resources r0 = r7.getResources()
            r2 = 2131165458(0x7f070112, float:1.7945134E38)
            int r0 = r0.getDimensionPixelSize(r2)
            android.content.res.Resources r2 = r7.getResources()
            r3 = 2131165457(0x7f070111, float:1.7945132E38)
            int r2 = r2.getDimensionPixelSize(r3)
            android.widget.TextView r3 = r7.f55072a
            android.text.Layout r3 = r3.getLayout()
            r4 = 0
            if (r3 == 0) goto L32
            int r3 = r3.getLineCount()
            if (r3 <= r1) goto L32
            r3 = r1
            goto L33
        L32:
            r3 = r4
        L33:
            if (r3 == 0) goto L4c
            int r5 = r7.f55075d
            if (r5 <= 0) goto L4c
            android.widget.Button r5 = r7.f55073b
            int r5 = r5.getMeasuredWidth()
            int r6 = r7.f55075d
            if (r5 <= r6) goto L4c
            int r2 = r0 - r2
            boolean r0 = r7.a(r1, r0, r2)
            if (r0 == 0) goto L59
            goto L56
        L4c:
            if (r3 == 0) goto L4f
            goto L50
        L4f:
            r0 = r2
        L50:
            boolean r0 = r7.a(r4, r0, r0)
            if (r0 == 0) goto L59
        L56:
            super.onMeasure(r8, r9)
        L59:
            return
    }

    public void setMaxInlineActionWidth(int r1) {
            r0 = this;
            r0.f55075d = r1
            return
    }
}
