package Ff;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.android.material.tabs.a {
    @Override // com.google.android.material.tabs.a
    public final void b(com.google.android.material.tabs.TabLayout r2, android.view.View r3, android.view.View r4, float r5, android.graphics.drawable.Drawable r6) {
            r1 = this;
            r1 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto L7
            goto L8
        L7:
            r3 = r4
        L8:
            android.graphics.RectF r2 = com.google.android.material.tabs.a.a(r2, r3)
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r0 >= 0) goto L16
            float r1 = Xe.b.b(r4, r3, r3, r1, r5)
            goto L1a
        L16:
            float r1 = Xe.b.b(r3, r4, r1, r4, r5)
        L1a:
            float r3 = r2.left
            int r3 = (int) r3
            android.graphics.Rect r4 = r6.getBounds()
            int r4 = r4.top
            float r2 = r2.right
            int r2 = (int) r2
            android.graphics.Rect r5 = r6.getBounds()
            int r5 = r5.bottom
            r6.setBounds(r3, r4, r2, r5)
            r2 = 1132396544(0x437f0000, float:255.0)
            float r1 = r1 * r2
            int r1 = (int) r1
            r6.setAlpha(r1)
            return
    }
}
