package p161ha;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends p433v5.p {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final java.lang.String[] f59114g0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ha.d.a f59115e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final ha.d.b f59116f0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.util.Property<android.view.View, android.graphics.Matrix> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ android.graphics.Matrix get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r1, android.graphics.Matrix r2) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                android.graphics.Matrix r2 = (android.graphics.Matrix) r2
                boolean r0 = r1 instanceof android.view.TextureView
                if (r0 == 0) goto Ld
                android.view.TextureView r1 = (android.view.TextureView) r1
                r1.setTransform(r2)
            Ld:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.animation.TypeEvaluator<android.graphics.Matrix> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.animation.FloatEvaluator f59117a;

        @Override // android.animation.TypeEvaluator
        public final android.graphics.Matrix evaluate(float r25, android.graphics.Matrix r26, android.graphics.Matrix r27) {
                r24 = this;
                r0 = r25
                r5 = 4
                r6 = 3
                r7 = 2
                r8 = 1
                r9 = 0
                r10 = 9
                r11 = r26
                android.graphics.Matrix r11 = (android.graphics.Matrix) r11
                r12 = r27
                android.graphics.Matrix r12 = (android.graphics.Matrix) r12
                float[] r13 = new float[r10]
                r11.getValues(r13)
                float[] r11 = new float[r10]
                r12.getValues(r11)
                r12 = r24
                android.animation.FloatEvaluator r12 = r12.f59117a
                r14 = r13[r9]
                java.lang.Float r14 = java.lang.Float.valueOf(r14)
                r15 = r11[r9]
                java.lang.Float r15 = java.lang.Float.valueOf(r15)
                java.lang.Float r14 = r12.evaluate(r0, r14, r15)
                float r14 = r14.floatValue()
                r15 = r13[r8]
                java.lang.Float r15 = java.lang.Float.valueOf(r15)
                r16 = r11[r8]
                r17 = 8
                java.lang.Float r1 = java.lang.Float.valueOf(r16)
                java.lang.Float r1 = r12.evaluate(r0, r15, r1)
                float r1 = r1.floatValue()
                r15 = r13[r7]
                java.lang.Float r15 = java.lang.Float.valueOf(r15)
                r16 = r11[r7]
                r18 = 7
                java.lang.Float r2 = java.lang.Float.valueOf(r16)
                java.lang.Float r2 = r12.evaluate(r0, r15, r2)
                float r2 = r2.floatValue()
                r15 = r13[r6]
                java.lang.Float r15 = java.lang.Float.valueOf(r15)
                r16 = r11[r6]
                r19 = 6
                java.lang.Float r3 = java.lang.Float.valueOf(r16)
                java.lang.Float r3 = r12.evaluate(r0, r15, r3)
                float r3 = r3.floatValue()
                r15 = r13[r5]
                java.lang.Float r15 = java.lang.Float.valueOf(r15)
                r16 = r11[r5]
                r20 = 5
                java.lang.Float r4 = java.lang.Float.valueOf(r16)
                java.lang.Float r4 = r12.evaluate(r0, r15, r4)
                float r4 = r4.floatValue()
                r15 = r13[r20]
                java.lang.Float r15 = java.lang.Float.valueOf(r15)
                r16 = r11[r20]
                r21 = r5
                java.lang.Float r5 = java.lang.Float.valueOf(r16)
                java.lang.Float r5 = r12.evaluate(r0, r15, r5)
                float r5 = r5.floatValue()
                r15 = r13[r19]
                java.lang.Float r15 = java.lang.Float.valueOf(r15)
                r16 = r11[r19]
                r22 = r6
                java.lang.Float r6 = java.lang.Float.valueOf(r16)
                java.lang.Float r6 = r12.evaluate(r0, r15, r6)
                float r6 = r6.floatValue()
                r15 = r13[r18]
                java.lang.Float r15 = java.lang.Float.valueOf(r15)
                r16 = r11[r18]
                r23 = r7
                java.lang.Float r7 = java.lang.Float.valueOf(r16)
                java.lang.Float r7 = r12.evaluate(r0, r15, r7)
                float r7 = r7.floatValue()
                r13 = r13[r17]
                java.lang.Float r13 = java.lang.Float.valueOf(r13)
                r11 = r11[r17]
                java.lang.Float r11 = java.lang.Float.valueOf(r11)
                java.lang.Float r0 = r12.evaluate(r0, r13, r11)
                float r0 = r0.floatValue()
                float[] r10 = new float[r10]
                r10[r9] = r14
                r10[r8] = r1
                r10[r23] = r2
                r10[r22] = r3
                r10[r21] = r4
                r10[r20] = r5
                r10[r19] = r6
                r10[r18] = r7
                r10[r17] = r0
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                r0.setValues(r10)
                return r0
        }
    }

    static {
            java.lang.String r0 = "ChangeTextureViewTransform:matrix"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            p161ha.d.f59114g0 = r0
            return
    }

    public d() {
            r3 = this;
            r3.<init>()
            ha.d$a r0 = new ha.d$a
            java.lang.Class<android.graphics.Matrix> r1 = android.graphics.Matrix.class
            java.lang.String r2 = "transform"
            r0.<init>(r1, r2)
            r3.f59115e0 = r0
            ha.d$b r0 = new ha.d$b
            r0.<init>()
            android.animation.FloatEvaluator r1 = new android.animation.FloatEvaluator
            r1.<init>()
            r0.f59117a = r1
            r3.f59116f0 = r0
            return
    }

    @Override // p433v5.p
    public final void e(p433v5.v r2) {
            r1 = this;
            android.view.View r1 = r2.f77386b
            boolean r0 = r1 instanceof android.view.TextureView
            if (r0 == 0) goto L14
            android.view.TextureView r1 = (android.view.TextureView) r1
            r0 = 0
            android.graphics.Matrix r1 = r1.getTransform(r0)
            java.util.HashMap r2 = r2.f77385a
            java.lang.String r0 = "ChangeTextureViewTransform:matrix"
            r2.put(r0, r1)
        L14:
            return
    }

    @Override // p433v5.p
    public final void h(p433v5.v r2) {
            r1 = this;
            android.view.View r1 = r2.f77386b
            boolean r0 = r1 instanceof android.view.TextureView
            if (r0 == 0) goto L14
            android.view.TextureView r1 = (android.view.TextureView) r1
            r0 = 0
            android.graphics.Matrix r1 = r1.getTransform(r0)
            java.util.HashMap r2 = r2.f77385a
            java.lang.String r0 = "ChangeTextureViewTransform:matrix"
            r2.put(r0, r1)
        L14:
            return
    }

    @Override // p433v5.p
    public final android.animation.Animator l(android.view.ViewGroup r3, p433v5.v r4, p433v5.v r5) {
            r2 = this;
            if (r4 == 0) goto L32
            if (r5 == 0) goto L32
            java.util.HashMap r3 = r4.f77385a
            java.lang.String r4 = "ChangeTextureViewTransform:matrix"
            boolean r0 = r3.containsKey(r4)
            if (r0 == 0) goto L32
            java.util.HashMap r0 = r5.f77385a
            boolean r1 = r0.containsKey(r4)
            if (r1 != 0) goto L17
            goto L32
        L17:
            java.lang.Object r3 = r3.get(r4)
            android.graphics.Matrix r3 = (android.graphics.Matrix) r3
            java.lang.Object r4 = r0.get(r4)
            android.graphics.Matrix r4 = (android.graphics.Matrix) r4
            ha.d$a r0 = r2.f59115e0
            ha.d$b r2 = r2.f59116f0
            android.graphics.Matrix[] r3 = new android.graphics.Matrix[]{r3, r4}
            android.view.View r4 = r5.f77386b
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofObject(r4, r0, r2, r3)
            return r2
        L32:
            r2 = 0
            return r2
    }

    @Override // p433v5.p
    public final java.lang.String[] r() {
            r0 = this;
            java.lang.String[] r0 = p161ha.d.f59114g0
            return r0
    }
}
