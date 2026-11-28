package Ff;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.material.tabs.a {
    @Override // com.google.android.material.tabs.a
    public final void b(com.google.android.material.tabs.TabLayout r7, android.view.View r8, android.view.View r9, float r10, android.graphics.drawable.Drawable r11) {
            r6 = this;
            android.graphics.RectF r6 = com.google.android.material.tabs.a.a(r7, r8)
            android.graphics.RectF r7 = com.google.android.material.tabs.a.a(r7, r9)
            float r8 = r6.left
            float r9 = r7.left
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r2 = 4611686018427387904(0x4000000000000000, double:2.0)
            r4 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            if (r8 >= 0) goto L28
            double r8 = (double) r10
            double r8 = r8 * r4
            double r8 = r8 / r2
            double r2 = java.lang.Math.cos(r8)
            double r0 = r0 - r2
            float r10 = (float) r0
            double r8 = java.lang.Math.sin(r8)
            float r8 = (float) r8
            goto L36
        L28:
            double r8 = (double) r10
            double r8 = r8 * r4
            double r8 = r8 / r2
            double r2 = java.lang.Math.sin(r8)
            float r10 = (float) r2
            double r8 = java.lang.Math.cos(r8)
            double r0 = r0 - r8
            float r8 = (float) r0
        L36:
            float r9 = r6.left
            int r9 = (int) r9
            float r0 = r7.left
            int r0 = (int) r0
            int r9 = Xe.b.c(r10, r9, r0)
            android.graphics.Rect r10 = r11.getBounds()
            int r10 = r10.top
            float r6 = r6.right
            int r6 = (int) r6
            float r7 = r7.right
            int r7 = (int) r7
            int r6 = Xe.b.c(r8, r6, r7)
            android.graphics.Rect r7 = r11.getBounds()
            int r7 = r7.bottom
            r11.setBounds(r9, r10, r6, r7)
            return
    }
}
