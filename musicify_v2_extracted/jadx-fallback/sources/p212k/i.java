package p212k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements p468x2.InterfaceC6773q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f61654a;

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(android.view.View r17, p468x2.V r18) {
            r16 = this;
            int r0 = r18.d()
            r1 = r16
            java.lang.Object r1 = r1.f61654a
            k.h r1 = (p212k.h) r1
            r1.getClass()
            int r2 = r18.d()
            androidx.appcompat.widget.ActionBarContextView r3 = r1.f61587X
            r4 = 0
            r5 = 8
            if (r3 == 0) goto L125
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            boolean r3 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r3 == 0) goto L125
            androidx.appcompat.widget.ActionBarContextView r3 = r1.f61587X
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            androidx.appcompat.widget.ActionBarContextView r6 = r1.f61587X
            boolean r6 = r6.isShown()
            r7 = 1
            if (r6 == 0) goto L113
            android.graphics.Rect r6 = r1.f61574F0
            if (r6 != 0) goto L43
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            r1.f61574F0 = r6
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            r1.f61575G0 = r6
        L43:
            android.graphics.Rect r6 = r1.f61574F0
            android.graphics.Rect r8 = r1.f61575G0
            int r9 = r18.b()
            int r10 = r18.d()
            int r11 = r18.c()
            int r12 = r18.a()
            r6.set(r9, r10, r11, r12)
            android.view.ViewGroup r9 = r1.f61593d0
            p330q.d0.a(r9, r6, r8)
            int r8 = r6.top
            int r9 = r6.left
            int r6 = r6.right
            android.view.ViewGroup r10 = r1.f61593d0
            java.util.WeakHashMap<android.view.View, x2.Q> r11 = p468x2.E.f82782a
            x2.V r10 = x2.E.e.a(r10)
            if (r10 != 0) goto L71
            r11 = r4
            goto L75
        L71:
            int r11 = r10.b()
        L75:
            if (r10 != 0) goto L79
            r10 = r4
            goto L7d
        L79:
            int r10 = r10.c()
        L7d:
            int r12 = r3.topMargin
            if (r12 != r8) goto L8c
            int r12 = r3.leftMargin
            if (r12 != r9) goto L8c
            int r12 = r3.rightMargin
            if (r12 == r6) goto L8a
            goto L8c
        L8a:
            r6 = r4
            goto L93
        L8c:
            r3.topMargin = r8
            r3.leftMargin = r9
            r3.rightMargin = r6
            r6 = r7
        L93:
            android.content.Context r9 = r1.l
            if (r8 <= 0) goto Lbb
            android.view.View r8 = r1.f61595f0
            if (r8 != 0) goto Lbb
            android.view.View r8 = new android.view.View
            r8.<init>(r9)
            r1.f61595f0 = r8
            r8.setVisibility(r5)
            android.widget.FrameLayout$LayoutParams r8 = new android.widget.FrameLayout$LayoutParams
            int r12 = r3.topMargin
            r13 = 51
            r14 = -1
            r8.<init>(r14, r12, r13)
            r8.leftMargin = r11
            r8.rightMargin = r10
            android.view.ViewGroup r10 = r1.f61593d0
            android.view.View r11 = r1.f61595f0
            r10.addView(r11, r14, r8)
            goto Lde
        Lbb:
            android.view.View r8 = r1.f61595f0
            if (r8 == 0) goto Lde
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
            int r12 = r8.height
            int r13 = r3.topMargin
            if (r12 != r13) goto Ld3
            int r12 = r8.leftMargin
            if (r12 != r11) goto Ld3
            int r12 = r8.rightMargin
            if (r12 == r10) goto Lde
        Ld3:
            r8.height = r13
            r8.leftMargin = r11
            r8.rightMargin = r10
            android.view.View r10 = r1.f61595f0
            r10.setLayoutParams(r8)
        Lde:
            android.view.View r8 = r1.f61595f0
            if (r8 == 0) goto Le3
            goto Le4
        Le3:
            r7 = r4
        Le4:
            if (r7 == 0) goto L108
            int r8 = r8.getVisibility()
            if (r8 == 0) goto L108
            android.view.View r8 = r1.f61595f0
            int r10 = r8.getWindowSystemUiVisibility()
            r10 = r10 & 8192(0x2000, float:1.148E-41)
            if (r10 == 0) goto Lfe
            r10 = 2131099654(0x7f060006, float:1.7811667E38)
            int r9 = r9.getColor(r10)
            goto L105
        Lfe:
            r10 = 2131099653(0x7f060005, float:1.7811665E38)
            int r9 = r9.getColor(r10)
        L105:
            r8.setBackgroundColor(r9)
        L108:
            boolean r8 = r1.f61601k0
            if (r8 != 0) goto L10f
            if (r7 == 0) goto L10f
            r2 = r4
        L10f:
            r15 = r7
            r7 = r6
            r6 = r15
            goto L11d
        L113:
            int r6 = r3.topMargin
            if (r6 == 0) goto L11b
            r3.topMargin = r4
            r6 = r4
            goto L11d
        L11b:
            r6 = r4
            r7 = r6
        L11d:
            if (r7 == 0) goto L126
            androidx.appcompat.widget.ActionBarContextView r7 = r1.f61587X
            r7.setLayoutParams(r3)
            goto L126
        L125:
            r6 = r4
        L126:
            android.view.View r1 = r1.f61595f0
            if (r1 == 0) goto L131
            if (r6 == 0) goto L12d
            goto L12e
        L12d:
            r4 = r5
        L12e:
            r1.setVisibility(r4)
        L131:
            if (r0 == r2) goto L148
            int r0 = r18.b()
            int r1 = r18.c()
            int r3 = r18.a()
            r4 = r18
            x2.V r0 = r4.f(r0, r2, r1, r3)
        L145:
            r1 = r17
            goto L14c
        L148:
            r4 = r18
            r0 = r4
            goto L145
        L14c:
            x2.V r0 = p468x2.E.g(r1, r0)
            return r0
    }
}
