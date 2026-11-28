package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class NonSwipeableViewPager extends androidx.viewpager.widget.ViewPager {
    public NonSwipeableViewPager(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public NonSwipeableViewPager(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int r2) {
            r1 = this;
            r0 = 0
            super.w(r2, r0)
            return
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void w(int r1, boolean r2) {
            r0 = this;
            r2 = 0
            super.w(r1, r2)
            return
    }
}
