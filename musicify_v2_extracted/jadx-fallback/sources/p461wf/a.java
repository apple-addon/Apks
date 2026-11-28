package p461wf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends androidx.appcompat.widget.AppCompatRadioButton {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[][] f82327g = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.content.res.ColorStateList f82328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f82329f;

    static {
            r0 = 16842910(0x101009e, float:2.3694E-38)
            r1 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r2 = new int[]{r0, r1}
            r3 = -16842912(0xfffffffffefeff60, float:-1.6947495E38)
            int[] r0 = new int[]{r0, r3}
            r4 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r1 = new int[]{r4, r1}
            int[] r3 = new int[]{r4, r3}
            int[][] r0 = new int[][]{r2, r0, r1, r3}
            p461wf.a.f82327g = r0
            return
    }

    public a(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public a(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969754(0x7f04049a, float:1.7548199E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public a(android.content.Context r7, android.util.AttributeSet r8, int r9) {
            r6 = this;
            r0 = 2132084146(0x7f1505b2, float:1.9808454E38)
            android.content.Context r7 = If.a.a(r7, r8, r9, r0)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            int[] r2 = We.a.f25009E
            r7 = 0
            int[] r5 = new int[r7]
            r4 = 2132084146(0x7f1505b2, float:1.9808454E38)
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = p365rf.x.d(r0, r1, r2, r3, r4, r5)
            boolean r9 = r8.hasValue(r7)
            if (r9 == 0) goto L29
            android.content.res.ColorStateList r9 = p480xf.c.a(r0, r8, r7)
            r6.setButtonTintList(r9)
        L29:
            r9 = 1
            boolean r7 = r8.getBoolean(r9, r7)
            r6.f82329f = r7
            r8.recycle()
            return
    }

    private android.content.res.ColorStateList getMaterialThemeColorsTintList() {
            r6 = this;
            android.content.res.ColorStateList r0 = r6.f82328e
            if (r0 != 0) goto L3e
            r0 = 2130968913(0x7f040151, float:1.7546493E38)
            int r0 = F2.a.g(r6, r0)
            r1 = 2130968932(0x7f040164, float:1.7546532E38)
            int r1 = F2.a.g(r6, r1)
            r2 = 2130968955(0x7f04017b, float:1.7546578E38)
            int r2 = F2.a.g(r6, r2)
            r3 = 1065353216(0x3f800000, float:1.0)
            int r0 = F2.a.j(r3, r2, r0)
            r3 = 1057635697(0x3f0a3d71, float:0.54)
            int r3 = F2.a.j(r3, r2, r1)
            r4 = 1052938076(0x3ec28f5c, float:0.38)
            int r5 = F2.a.j(r4, r2, r1)
            int r1 = F2.a.j(r4, r2, r1)
            int[] r0 = new int[]{r0, r3, r5, r1}
            android.content.res.ColorStateList r1 = new android.content.res.ColorStateList
            int[][] r2 = p461wf.a.f82327g
            r1.<init>(r2, r0)
            r6.f82328e = r1
        L3e:
            android.content.res.ColorStateList r6 = r6.f82328e
            return r6
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            boolean r0 = r1.f82329f
            if (r0 == 0) goto L11
            android.content.res.ColorStateList r0 = r1.getButtonTintList()
            if (r0 != 0) goto L11
            r0 = 1
            r1.setUseMaterialThemeColors(r0)
        L11:
            return
    }

    public void setUseMaterialThemeColors(boolean r1) {
            r0 = this;
            r0.f82329f = r1
            if (r1 == 0) goto Lc
            android.content.res.ColorStateList r1 = r0.getMaterialThemeColorsTintList()
            r0.setButtonTintList(r1)
            return
        Lc:
            r1 = 0
            r0.setButtonTintList(r1)
            return
    }
}
