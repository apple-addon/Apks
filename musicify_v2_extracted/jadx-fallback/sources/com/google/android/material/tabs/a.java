package com.google.android.material.tabs;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static android.graphics.RectF a(com.google.android.material.tabs.TabLayout r3, android.view.View r4) {
            if (r4 != 0) goto L8
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>()
            return r3
        L8:
            boolean r3 = r3.f55120j0
            if (r3 != 0) goto L54
            boolean r3 = r4 instanceof com.google.android.material.tabs.TabLayout.i
            if (r3 == 0) goto L54
            com.google.android.material.tabs.TabLayout$i r4 = (com.google.android.material.tabs.TabLayout.i) r4
            int r3 = r4.getContentWidth()
            int r0 = r4.getContentHeight()
            android.content.Context r1 = r4.getContext()
            r2 = 24
            float r1 = p365rf.A.c(r1, r2)
            int r1 = (int) r1
            if (r3 >= r1) goto L28
            r3 = r1
        L28:
            int r1 = r4.getLeft()
            int r2 = r4.getRight()
            int r2 = r2 + r1
            int r2 = r2 / 2
            int r1 = r4.getTop()
            int r4 = r4.getBottom()
            int r4 = r4 + r1
            int r4 = r4 / 2
            int r3 = r3 / 2
            int r1 = r2 - r3
            int r0 = r0 / 2
            int r0 = r4 - r0
            int r3 = r3 + r2
            int r2 = r2 / 2
            int r2 = r2 + r4
            android.graphics.RectF r4 = new android.graphics.RectF
            float r1 = (float) r1
            float r0 = (float) r0
            float r3 = (float) r3
            float r2 = (float) r2
            r4.<init>(r1, r0, r3, r2)
            return r4
        L54:
            android.graphics.RectF r3 = new android.graphics.RectF
            int r0 = r4.getLeft()
            float r0 = (float) r0
            int r1 = r4.getTop()
            float r1 = (float) r1
            int r2 = r4.getRight()
            float r2 = (float) r2
            int r4 = r4.getBottom()
            float r4 = (float) r4
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    public void b(com.google.android.material.tabs.TabLayout r1, android.view.View r2, android.view.View r3, float r4, android.graphics.drawable.Drawable r5) {
            r0 = this;
            android.graphics.RectF r0 = a(r1, r2)
            android.graphics.RectF r1 = a(r1, r3)
            float r2 = r0.left
            int r2 = (int) r2
            float r3 = r1.left
            int r3 = (int) r3
            int r2 = Xe.b.c(r4, r2, r3)
            android.graphics.Rect r3 = r5.getBounds()
            int r3 = r3.top
            float r0 = r0.right
            int r0 = (int) r0
            float r1 = r1.right
            int r1 = (int) r1
            int r0 = Xe.b.c(r4, r0, r1)
            android.graphics.Rect r1 = r5.getBounds()
            int r1 = r1.bottom
            r5.setBounds(r2, r3, r0, r1)
            return
    }
}
