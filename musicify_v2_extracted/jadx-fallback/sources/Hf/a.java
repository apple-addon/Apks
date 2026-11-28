package Hf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends p330q.A {
    public a(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public a(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 16842884(0x1010084, float:2.3693928E-38)
            r1.<init>(r2, r3, r0)
            return
    }

    public a(android.content.Context r11, android.util.AttributeSet r12, int r13) {
            r10 = this;
            r0 = 0
            android.content.Context r11 = If.a.a(r11, r12, r13, r0)
            r10.<init>(r11, r12, r13)
            android.content.Context r11 = r10.getContext()
            r1 = 2130970009(0x7f040599, float:1.7548716E38)
            r2 = 1
            boolean r1 = p480xf.b.b(r1, r11, r2)
            if (r1 == 0) goto L6c
            android.content.res.Resources$Theme r1 = r11.getTheme()
            int[] r3 = We.a.f25012H
            android.content.res.TypedArray r4 = r1.obtainStyledAttributes(r12, r3, r13, r0)
            r5 = 2
            int[] r6 = new int[]{r2, r5}
            r7 = -1
            r8 = r0
            r9 = r7
        L28:
            if (r8 >= r5) goto L35
            if (r9 >= 0) goto L35
            r9 = r6[r8]
            int r9 = p480xf.c.c(r11, r4, r9, r7)
            int r8 = r8 + 1
            goto L28
        L35:
            r4.recycle()
            if (r9 == r7) goto L3b
            goto L6c
        L3b:
            android.content.res.TypedArray r11 = r1.obtainStyledAttributes(r12, r3, r13, r0)
            int r12 = r11.getResourceId(r0, r7)
            r11.recycle()
            if (r12 == r7) goto L6c
            int[] r11 = We.a.f25011G
            android.content.res.TypedArray r11 = r1.obtainStyledAttributes(r12, r11)
            android.content.Context r12 = r10.getContext()
            int[] r13 = new int[]{r2, r5}
            r1 = r7
        L57:
            if (r0 >= r5) goto L64
            if (r1 >= 0) goto L64
            r1 = r13[r0]
            int r1 = p480xf.c.c(r12, r11, r1, r7)
            int r0 = r0 + 1
            goto L57
        L64:
            r11.recycle()
            if (r1 < 0) goto L6c
            r10.setLineHeight(r1)
        L6c:
            return
    }

    @Override // p330q.A, android.widget.TextView
    public final void setTextAppearance(android.content.Context r6, int r7) {
            r5 = this;
            super.setTextAppearance(r6, r7)
            r0 = 2130970009(0x7f040599, float:1.7548716E38)
            r1 = 1
            boolean r0 = p480xf.b.b(r0, r6, r1)
            if (r0 == 0) goto L38
            android.content.res.Resources$Theme r6 = r6.getTheme()
            int[] r0 = We.a.f25011G
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7, r0)
            android.content.Context r7 = r5.getContext()
            r0 = 2
            int[] r1 = new int[]{r1, r0}
            r2 = -1
            r3 = 0
            r4 = r2
        L23:
            if (r3 >= r0) goto L30
            if (r4 >= 0) goto L30
            r4 = r1[r3]
            int r4 = p480xf.c.c(r7, r6, r4, r2)
            int r3 = r3 + 1
            goto L23
        L30:
            r6.recycle()
            if (r4 < 0) goto L38
            r5.setLineHeight(r4)
        L38:
            return
    }
}
