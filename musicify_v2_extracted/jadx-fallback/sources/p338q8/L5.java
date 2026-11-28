package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L5 implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f70420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.View f70421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f70422c;

    public L5(android.view.View r1, android.view.View r2, java.lang.Integer r3) {
            r0 = this;
            r0.<init>()
            r0.f70420a = r1
            r0.f70421b = r2
            r0.f70422c = r3
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16) {
            r7 = this;
            r8.removeOnLayoutChangeListener(r7)
            android.view.View r8 = r7.f70420a
            int r9 = r8.getWidth()
            float r9 = (float) r9
            r10 = 1073741824(0x40000000, float:2.0)
            float r3 = r9 / r10
            int r9 = r8.getWidth()
            float r9 = (float) r9
            float r1 = r9 / r10
            int r9 = r8.getHeight()
            float r9 = (float) r9
            float r2 = r9 / r10
            int r9 = r8.getWidth()
            android.view.View r11 = r7.f70421b
            int r11 = r11.getHeight()
            int r9 = r9 - r11
            int r9 = -r9
            float r9 = (float) r9
            float r9 = r9 / r10
            r8.setTranslationY(r9)
            r8.setScaleX(r10)
            r8.setScaleY(r10)
            android.graphics.RadialGradient r0 = new android.graphics.RadialGradient
            java.lang.Integer r7 = r7.f70422c
            int r7 = r7.intValue()
            r9 = 0
            int[] r4 = new int[]{r7, r9}
            r7 = 2
            float[] r5 = new float[r7]
            r5 = {x0054: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.graphics.Shader$TileMode r6 = android.graphics.Shader.TileMode.CLAMP
            r0.<init>(r1, r2, r3, r4, r5, r6)
            q8.K5 r7 = new q8.K5
            r7.<init>(r0)
            r8.setBackground(r7)
            return
    }
}
