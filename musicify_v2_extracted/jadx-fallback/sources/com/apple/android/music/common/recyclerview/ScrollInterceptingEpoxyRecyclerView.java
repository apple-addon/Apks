package com.apple.android.music.common.recyclerview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;", "Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScrollInterceptingEpoxyRecyclerView extends com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView {

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public float f41721w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public float f41722x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public boolean f41723y1;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.recyclerview.widget.RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView f41724a;

        public a(com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r1) {
                r0 = this;
                r0.f41724a = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void a(androidx.recyclerview.widget.RecyclerView r1, int r2) {
                r0 = this;
                if (r2 == 0) goto L4
                r1 = 1
                goto L5
            L4:
                r1 = 0
            L5:
                com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f41724a
                r0.f41723y1 = r1
                return
        }
    }

    public ScrollInterceptingEpoxyRecyclerView(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public ScrollInterceptingEpoxyRecyclerView(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public ScrollInterceptingEpoxyRecyclerView(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView$a r2 = new com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView$a
            r2.<init>(r1)
            r1.j(r2)
            return
    }

    public /* synthetic */ ScrollInterceptingEpoxyRecyclerView(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
            r4 = this;
            androidx.recyclerview.widget.RecyclerView$n r0 = r4.getLayoutManager()
            if (r0 != 0) goto Lb
            boolean r4 = super.onInterceptTouchEvent(r5)
            return r4
        Lb:
            if (r5 == 0) goto L16
            int r1 = r5.getActionMasked()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L17
        L16:
            r1 = 0
        L17:
            r2 = 1
            if (r1 != 0) goto L1b
            goto L3d
        L1b:
            int r3 = r1.intValue()
            if (r3 != 0) goto L3d
            float r0 = r5.getX()
            r4.f41721w1 = r0
            float r0 = r5.getY()
            r4.f41722x1 = r0
            boolean r0 = r4.f41723y1
            if (r0 == 0) goto L6c
            android.view.MotionEvent r5 = android.view.MotionEvent.obtain(r5)
            r5.setAction(r2)
            boolean r4 = super.onInterceptTouchEvent(r5)
            return r4
        L3d:
            if (r1 != 0) goto L40
            goto L6c
        L40:
            int r1 = r1.intValue()
            r3 = 2
            if (r1 != r3) goto L6c
            float r1 = r5.getX()
            float r2 = r5.getY()
            float r3 = r4.f41721w1
            float r1 = r1 - r3
            float r1 = java.lang.Math.abs(r1)
            float r3 = r4.f41722x1
            float r2 = r2 - r3
            float r2 = java.lang.Math.abs(r2)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 <= 0) goto L67
            boolean r0 = r0.s()
        L65:
            r2 = r0
            goto L6c
        L67:
            boolean r0 = r0.r()
            goto L65
        L6c:
            if (r2 != 0) goto L70
            r4 = 0
            return r4
        L70:
            boolean r4 = super.onInterceptTouchEvent(r5)
            return r4
    }
}
