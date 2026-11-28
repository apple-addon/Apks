package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PinnedLayoutBehavior extends androidx.coordinatorlayout.widget.CoordinatorLayout.c<android.widget.LinearLayout> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f40840b;

    public PinnedLayoutBehavior() {
            r0 = this;
            r0.<init>()
            return
    }

    public PinnedLayoutBehavior(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3) {
            r0 = this;
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            int r0 = r2.getVisibility()
            r1 = 8
            if (r0 != r1) goto Lb
            goto L1a
        Lb:
            boolean r0 = r3 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto L1a
            int r0 = r3.getId()
            r1 = 2131361940(0x7f0a0094, float:1.8343647E38)
            if (r0 != r1) goto L1a
            r0 = 1
            return r0
        L1a:
            r0 = 0
            return r0
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean i(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5) {
            r2 = this;
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            int r3 = r5.getChildCount()
            r0 = 0
            if (r3 <= 0) goto L33
            int r3 = r5.getTop()
            android.view.View r5 = r5.getChildAt(r0)
            int r5 = r5.getHeight()
            int r5 = r5 + r3
            int r3 = r4.getTop()
            r1 = 1
            if (r5 <= r3) goto L26
            float r2 = (float) r5
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            r4.setY(r2)
            return r1
        L26:
            int r2 = r2.f40839a
            if (r3 <= r2) goto L33
            if (r5 > r2) goto L33
            float r2 = (float) r5
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            r4.setY(r2)
            return r1
        L33:
            return r0
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r6, android.view.View r7, int r8) {
            r5 = this;
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            int r0 = r7.getVisibility()
            r1 = 8
            if (r0 != r1) goto Lc
            r5 = 0
            return r5
        Lc:
            r6.q(r7, r8)
            int r8 = r6.getHeight()
            int r0 = r7.getHeight()
            int r8 = r8 - r0
            r5.f40839a = r8
            float r8 = (float) r8
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r7.setY(r8)
            boolean r8 = r5.f40840b
            r0 = 1
            if (r8 != 0) goto L5c
            r8 = 2131361940(0x7f0a0094, float:1.8343647E38)
            android.view.View r8 = r6.findViewById(r8)
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            int r7 = r7.getHeight()
            android.content.Context r1 = r8.getContext()
            android.util.DisplayMetrics r2 = com.apple.android.music.utils.f1.g()
            int r2 = r2.heightPixels
            int r3 = com.apple.android.music.utils.f1.i(r1)
            int r1 = com.apple.android.music.utils.f1.d(r1)
            int r2 = r2 - r3
            int r2 = r2 - r1
            android.view.ViewTreeObserver r3 = r8.getViewTreeObserver()
            com.apple.android.music.common.actionsheet.K r4 = new com.apple.android.music.common.actionsheet.K
            r4.<init>(r8, r7, r2, r1)
            r3.addOnGlobalLayoutListener(r4)
            com.apple.android.music.common.actionsheet.L r1 = new com.apple.android.music.common.actionsheet.L
            r1.<init>(r8, r7)
            r6.postOnAnimation(r1)
            r5.f40840b = r0
        L5c:
            return r0
    }
}
