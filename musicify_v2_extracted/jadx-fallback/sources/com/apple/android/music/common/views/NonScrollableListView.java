package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class NonScrollableListView extends android.widget.ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42410a;

    public NonScrollableListView(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public NonScrollableListView(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public NonScrollableListView(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int r2, int r3) {
            r1 = this;
            r3 = 536870911(0x1fffffff, float:1.0842021E-19)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r0)
            int r0 = r1.f42410a
            if (r0 == 0) goto L13
            r3 = 1073741824(0x40000000, float:2.0)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
        L13:
            super.onMeasure(r2, r3)
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            int r1 = r1.getMeasuredHeight()
            r2.height = r1
            return
    }

    public void setListViewHeight(int r1) {
            r0 = this;
            r0.f42410a = r1
            return
    }
}
