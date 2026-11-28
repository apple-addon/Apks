package androidx.constraintlayout.helper.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Flow extends p134g2.g {
    public p048c2.g l;

    public Flow(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public Flow(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public Flow(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // p134g2.g, androidx.constraintlayout.widget.b
    public final void h(android.util.AttributeSet r8) {
            r7 = this;
            super.h(r8)
            c2.g r0 = new c2.g
            r0.<init>()
            r7.l = r0
            if (r8 == 0) goto L192
            android.content.Context r0 = r7.getContext()
            int[] r1 = p134g2.d.f58507b
            android.content.res.TypedArray r8 = r0.obtainStyledAttributes(r8, r1)
            int r0 = r8.getIndexCount()
            r1 = 0
            r2 = r1
        L1c:
            if (r2 >= r0) goto L18f
            int r3 = r8.getIndex(r2)
            if (r3 != 0) goto L2e
            c2.g r4 = r7.l
            int r3 = r8.getInt(r3, r1)
            r4.f36512a1 = r3
            goto L18b
        L2e:
            r4 = 1
            if (r3 != r4) goto L41
            c2.g r4 = r7.l
            int r3 = r8.getDimensionPixelSize(r3, r1)
            r4.f36554x0 = r3
            r4.f36555y0 = r3
            r4.f36556z0 = r3
            r4.f36546A0 = r3
            goto L18b
        L41:
            r4 = 18
            if (r3 != r4) goto L53
            c2.g r4 = r7.l
            int r3 = r8.getDimensionPixelSize(r3, r1)
            r4.f36556z0 = r3
            r4.f36547B0 = r3
            r4.f36548C0 = r3
            goto L18b
        L53:
            r4 = 19
            if (r3 != r4) goto L61
            c2.g r4 = r7.l
            int r3 = r8.getDimensionPixelSize(r3, r1)
            r4.f36546A0 = r3
            goto L18b
        L61:
            r4 = 2
            if (r3 != r4) goto L6e
            c2.g r4 = r7.l
            int r3 = r8.getDimensionPixelSize(r3, r1)
            r4.f36547B0 = r3
            goto L18b
        L6e:
            r5 = 3
            if (r3 != r5) goto L7b
            c2.g r4 = r7.l
            int r3 = r8.getDimensionPixelSize(r3, r1)
            r4.f36554x0 = r3
            goto L18b
        L7b:
            r5 = 4
            if (r3 != r5) goto L88
            c2.g r4 = r7.l
            int r3 = r8.getDimensionPixelSize(r3, r1)
            r4.f36548C0 = r3
            goto L18b
        L88:
            r5 = 5
            if (r3 != r5) goto L95
            c2.g r4 = r7.l
            int r3 = r8.getDimensionPixelSize(r3, r1)
            r4.f36555y0 = r3
            goto L18b
        L95:
            r5 = 54
            if (r3 != r5) goto La3
            c2.g r4 = r7.l
            int r3 = r8.getInt(r3, r1)
            r4.f36510Y0 = r3
            goto L18b
        La3:
            r5 = 44
            if (r3 != r5) goto Lb1
            c2.g r4 = r7.l
            int r3 = r8.getInt(r3, r1)
            r4.f36494I0 = r3
            goto L18b
        Lb1:
            r5 = 53
            if (r3 != r5) goto Lbf
            c2.g r4 = r7.l
            int r3 = r8.getInt(r3, r1)
            r4.f36495J0 = r3
            goto L18b
        Lbf:
            r5 = 38
            if (r3 != r5) goto Lcd
            c2.g r4 = r7.l
            int r3 = r8.getInt(r3, r1)
            r4.f36496K0 = r3
            goto L18b
        Lcd:
            r5 = 46
            if (r3 != r5) goto Ldb
            c2.g r4 = r7.l
            int r3 = r8.getInt(r3, r1)
            r4.f36498M0 = r3
            goto L18b
        Ldb:
            r5 = 40
            if (r3 != r5) goto Le9
            c2.g r4 = r7.l
            int r3 = r8.getInt(r3, r1)
            r4.f36497L0 = r3
            goto L18b
        Le9:
            r5 = 48
            if (r3 != r5) goto Lf7
            c2.g r4 = r7.l
            int r3 = r8.getInt(r3, r1)
            r4.f36499N0 = r3
            goto L18b
        Lf7:
            r5 = 42
            r6 = 1056964608(0x3f000000, float:0.5)
            if (r3 != r5) goto L107
            c2.g r4 = r7.l
            float r3 = r8.getFloat(r3, r6)
            r4.f36500O0 = r3
            goto L18b
        L107:
            r5 = 37
            if (r3 != r5) goto L115
            c2.g r4 = r7.l
            float r3 = r8.getFloat(r3, r6)
            r4.f36502Q0 = r3
            goto L18b
        L115:
            r5 = 45
            if (r3 != r5) goto L123
            c2.g r4 = r7.l
            float r3 = r8.getFloat(r3, r6)
            r4.f36504S0 = r3
            goto L18b
        L123:
            r5 = 39
            if (r3 != r5) goto L130
            c2.g r4 = r7.l
            float r3 = r8.getFloat(r3, r6)
            r4.f36503R0 = r3
            goto L18b
        L130:
            r5 = 47
            if (r3 != r5) goto L13d
            c2.g r4 = r7.l
            float r3 = r8.getFloat(r3, r6)
            r4.f36505T0 = r3
            goto L18b
        L13d:
            r5 = 51
            if (r3 != r5) goto L14a
            c2.g r4 = r7.l
            float r3 = r8.getFloat(r3, r6)
            r4.f36501P0 = r3
            goto L18b
        L14a:
            r5 = 41
            if (r3 != r5) goto L157
            c2.g r5 = r7.l
            int r3 = r8.getInt(r3, r4)
            r5.f36508W0 = r3
            goto L18b
        L157:
            r5 = 50
            if (r3 != r5) goto L164
            c2.g r5 = r7.l
            int r3 = r8.getInt(r3, r4)
            r5.f36509X0 = r3
            goto L18b
        L164:
            r4 = 43
            if (r3 != r4) goto L171
            c2.g r4 = r7.l
            int r3 = r8.getDimensionPixelSize(r3, r1)
            r4.f36506U0 = r3
            goto L18b
        L171:
            r4 = 52
            if (r3 != r4) goto L17e
            c2.g r4 = r7.l
            int r3 = r8.getDimensionPixelSize(r3, r1)
            r4.f36507V0 = r3
            goto L18b
        L17e:
            r4 = 49
            if (r3 != r4) goto L18b
            c2.g r4 = r7.l
            r5 = -1
            int r3 = r8.getInt(r3, r5)
            r4.f36511Z0 = r3
        L18b:
            int r2 = r2 + 1
            goto L1c
        L18f:
            r8.recycle()
        L192:
            c2.g r8 = r7.l
            r7.f30285d = r8
            r7.k()
            return
    }

    @Override // androidx.constraintlayout.widget.b
    public final void i(androidx.constraintlayout.widget.c.a r1, p048c2.j r2, androidx.constraintlayout.widget.d.a r3, android.util.SparseArray r4) {
            r0 = this;
            super.i(r1, r2, r3, r4)
            boolean r0 = r2 instanceof p048c2.g
            if (r0 == 0) goto L10
            c2.g r2 = (p048c2.g) r2
            int r0 = r3.f30217V
            r1 = -1
            if (r0 == r1) goto L10
            r2.f36512a1 = r0
        L10:
            return
    }

    @Override // androidx.constraintlayout.widget.b
    public final void j(p048c2.e r2, boolean r3) {
            r1 = this;
            c2.g r1 = r1.l
            int r2 = r1.f36556z0
            if (r2 > 0) goto Lc
            int r0 = r1.f36546A0
            if (r0 <= 0) goto Lb
            goto Lc
        Lb:
            return
        Lc:
            if (r3 == 0) goto L15
            int r3 = r1.f36546A0
            r1.f36547B0 = r3
            r1.f36548C0 = r2
            return
        L15:
            r1.f36547B0 = r2
            int r2 = r1.f36546A0
            r1.f36548C0 = r2
            return
    }

    @Override // p134g2.g
    public final void l(p048c2.m r3, int r4, int r5) {
            r2 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r4)
            int r4 = android.view.View.MeasureSpec.getSize(r4)
            int r1 = android.view.View.MeasureSpec.getMode(r5)
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            if (r3 == 0) goto L1d
            r3.a0(r0, r4, r1, r5)
            int r4 = r3.f36550E0
            int r3 = r3.f36551F0
            r2.setMeasuredDimension(r4, r3)
            return
        L1d:
            r3 = 0
            r2.setMeasuredDimension(r3, r3)
            return
    }

    @Override // androidx.constraintlayout.widget.b, android.view.View
    @android.annotation.SuppressLint({"WrongCall"})
    public final void onMeasure(int r2, int r3) {
            r1 = this;
            c2.g r0 = r1.l
            r1.l(r0, r2, r3)
            return
    }

    public void setFirstHorizontalBias(float r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36502Q0 = r2
            r1.requestLayout()
            return
    }

    public void setFirstHorizontalStyle(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36496K0 = r2
            r1.requestLayout()
            return
    }

    public void setFirstVerticalBias(float r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36503R0 = r2
            r1.requestLayout()
            return
    }

    public void setFirstVerticalStyle(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36497L0 = r2
            r1.requestLayout()
            return
    }

    public void setHorizontalAlign(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36508W0 = r2
            r1.requestLayout()
            return
    }

    public void setHorizontalBias(float r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36500O0 = r2
            r1.requestLayout()
            return
    }

    public void setHorizontalGap(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36506U0 = r2
            r1.requestLayout()
            return
    }

    public void setHorizontalStyle(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36494I0 = r2
            r1.requestLayout()
            return
    }

    public void setLastHorizontalBias(float r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36504S0 = r2
            r1.requestLayout()
            return
    }

    public void setLastHorizontalStyle(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36498M0 = r2
            r1.requestLayout()
            return
    }

    public void setLastVerticalBias(float r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36505T0 = r2
            r1.requestLayout()
            return
    }

    public void setLastVerticalStyle(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36499N0 = r2
            r1.requestLayout()
            return
    }

    public void setMaxElementsWrap(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36511Z0 = r2
            r1.requestLayout()
            return
    }

    public void setOrientation(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36512a1 = r2
            r1.requestLayout()
            return
    }

    public void setPadding(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36554x0 = r2
            r0.f36555y0 = r2
            r0.f36556z0 = r2
            r0.f36546A0 = r2
            r1.requestLayout()
            return
    }

    public void setPaddingBottom(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36555y0 = r2
            r1.requestLayout()
            return
    }

    public void setPaddingLeft(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36547B0 = r2
            r1.requestLayout()
            return
    }

    public void setPaddingRight(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36548C0 = r2
            r1.requestLayout()
            return
    }

    public void setPaddingTop(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36554x0 = r2
            r1.requestLayout()
            return
    }

    public void setVerticalAlign(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36509X0 = r2
            r1.requestLayout()
            return
    }

    public void setVerticalBias(float r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36501P0 = r2
            r1.requestLayout()
            return
    }

    public void setVerticalGap(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36507V0 = r2
            r1.requestLayout()
            return
    }

    public void setVerticalStyle(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36495J0 = r2
            r1.requestLayout()
            return
    }

    public void setWrapMode(int r2) {
            r1 = this;
            c2.g r0 = r1.l
            r0.f36510Y0 = r2
            r1.requestLayout()
            return
    }
}
