package com.google.android.material.bottomnavigation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BottomNavigationView extends p424uf.j {

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public interface a extends uf.j.a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public interface b extends uf.j.b {
    }

    public BottomNavigationView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public BottomNavigationView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968728(0x7f040098, float:1.7546118E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public BottomNavigationView(android.content.Context r7, android.util.AttributeSet r8, int r9) {
            r6 = this;
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            int[] r2 = We.a.f25037f
            r7 = 0
            int[] r5 = new int[r7]
            r4 = 2132083918(0x7f1504ce, float:1.9807992E38)
            r1 = r8
            r3 = r9
            q.X r8 = p365rf.x.e(r0, r1, r2, r3, r4, r5)
            android.content.res.TypedArray r9 = r8.f68786b
            r0 = 2
            r1 = 1
            boolean r0 = r9.getBoolean(r0, r1)
            r6.setItemHorizontalTranslationEnabled(r0)
            boolean r0 = r9.hasValue(r7)
            if (r0 == 0) goto L2d
            int r7 = r9.getDimensionPixelSize(r7, r7)
            r6.setMinimumHeight(r7)
        L2d:
            r9.getBoolean(r1, r1)
            r8.g()
            cf.c r7 = new cf.c
            r7.<init>()
            p365rf.A.b(r6, r7)
            return
    }

    @Override // p424uf.j
    public int getMaxItemCount() {
            r0 = this;
            r0 = 5
            return r0
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r5, int r6) {
            r4 = this;
            int r0 = r4.getSuggestedMinimumHeight()
            int r1 = android.view.View.MeasureSpec.getMode(r6)
            r2 = 1073741824(0x40000000, float:2.0)
            if (r1 == r2) goto L24
            if (r0 <= 0) goto L24
            int r1 = r4.getPaddingTop()
            int r3 = r4.getPaddingBottom()
            int r3 = r3 + r1
            int r3 = r3 + r0
            int r6 = android.view.View.MeasureSpec.getSize(r6)
            int r6 = java.lang.Math.min(r6, r3)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r2)
        L24:
            super.onMeasure(r5, r6)
            return
    }

    public void setItemHorizontalTranslationEnabled(boolean r3) {
            r2 = this;
            androidx.appcompat.view.menu.k r0 = r2.getMenuView()
            cf.b r0 = (p061cf.b) r0
            boolean r1 = r0.f37286q0
            if (r1 == r3) goto L15
            r0.setItemHorizontalTranslationEnabled(r3)
            uf.h r2 = r2.getPresenter()
            r3 = 0
            r2.j(r3)
        L15:
            return
    }

    @java.lang.Deprecated
    public void setOnNavigationItemReselectedListener(com.google.android.material.bottomnavigation.BottomNavigationView.a r1) {
            r0 = this;
            r0.setOnItemReselectedListener(r1)
            return
    }

    @java.lang.Deprecated
    public void setOnNavigationItemSelectedListener(com.google.android.material.bottomnavigation.BottomNavigationView.b r1) {
            r0 = this;
            r0.setOnItemSelectedListener(r1)
            return
    }
}
