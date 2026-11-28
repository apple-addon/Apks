package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B extends androidx.recyclerview.widget.RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f40771a;

    public B(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            r0 = 2131231791(0x7f08042f, float:1.8079673E38)
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r0)
            r1.f40771a = r2
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(android.graphics.Rect r1, android.view.View r2, androidx.recyclerview.widget.RecyclerView r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r0 = this;
            r3.getClass()
            int r2 = androidx.recyclerview.widget.RecyclerView.M(r2)
            if (r2 != 0) goto L11
            android.graphics.drawable.Drawable r0 = r0.f40771a
            int r0 = r0.getIntrinsicHeight()
            r1.top = r0
        L11:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void h(android.graphics.Canvas r5, androidx.recyclerview.widget.RecyclerView r6) {
            r4 = this;
            r0 = 0
            android.view.View r0 = r6.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r1 = (androidx.recyclerview.widget.RecyclerView.o) r1
            int r2 = r6.getPaddingLeft()
            int r3 = r6.getWidth()
            int r6 = r6.getPaddingRight()
            int r3 = r3 - r6
            int r6 = r0.getBottom()
            int r0 = r1.bottomMargin
            int r6 = r6 + r0
            android.graphics.drawable.Drawable r4 = r4.f40771a
            int r0 = r4.getIntrinsicHeight()
            int r0 = r0 + r6
            r4.setBounds(r2, r6, r3, r0)
            r4.draw(r5)
            return
    }
}
