package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends p312p1.AbstractC5643a implements S1.I, p468x2.InterfaceC6773q {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f18975H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f18976L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final android.view.Window f18977k;
    public final p506z0.C0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f18978x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f18979y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends x2.U.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ S1.G f18980b;

        public a(S1.G r1) {
                r0 = this;
                r0.f18980b = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // x2.U.b
        public final p468x2.V c(p468x2.V r6, java.util.List<p468x2.U> r7) {
                r5 = this;
                S1.G r5 = r5.f18980b
                boolean r7 = r5.f18979y
                if (r7 == 0) goto L7
                goto L3e
            L7:
                r7 = 0
                android.view.View r0 = r5.getChildAt(r7)
                int r1 = r0.getLeft()
                int r1 = java.lang.Math.max(r7, r1)
                int r2 = r0.getTop()
                int r2 = java.lang.Math.max(r7, r2)
                int r3 = r5.getWidth()
                int r4 = r0.getRight()
                int r3 = r3 - r4
                int r3 = java.lang.Math.max(r7, r3)
                int r5 = r5.getHeight()
                int r0 = r0.getBottom()
                int r5 = r5 - r0
                int r5 = java.lang.Math.max(r7, r5)
                if (r1 != 0) goto L3f
                if (r2 != 0) goto L3f
                if (r3 != 0) goto L3f
                if (r5 != 0) goto L3f
            L3e:
                return r6
            L3f:
                x2.V$k r6 = r6.f82818a
                x2.V r5 = r6.n(r1, r2, r3, r5)
                return r5
        }

        @Override // x2.U.b
        public final x2.U.a d(p468x2.U r6, x2.U.a r7) {
                r5 = this;
                S1.G r5 = r5.f18980b
                boolean r6 = r5.f18979y
                if (r6 == 0) goto L7
                goto L3e
            L7:
                r6 = 0
                android.view.View r0 = r5.getChildAt(r6)
                int r1 = r0.getLeft()
                int r1 = java.lang.Math.max(r6, r1)
                int r2 = r0.getTop()
                int r2 = java.lang.Math.max(r6, r2)
                int r3 = r5.getWidth()
                int r4 = r0.getRight()
                int r3 = r3 - r4
                int r3 = java.lang.Math.max(r6, r3)
                int r5 = r5.getHeight()
                int r0 = r0.getBottom()
                int r5 = r5 - r0
                int r5 = java.lang.Math.max(r6, r5)
                if (r1 != 0) goto L3f
                if (r2 != 0) goto L3f
                if (r3 != 0) goto L3f
                if (r5 != 0) goto L3f
            L3e:
                return r7
            L3f:
                n2.b r5 = p272n2.b.a(r1, r2, r3, r5)
                x2.U$a r6 = new x2.U$a
                n2.b r0 = r7.f82809a
                int r1 = r5.f65670a
                int r2 = r5.f65671b
                int r3 = r5.f65672c
                int r5 = r5.f65673d
                n2.b r0 = p468x2.V.e(r0, r1, r2, r3, r5)
                n2.b r7 = r7.f82810b
                n2.b r5 = p468x2.V.e(r7, r1, r2, r3, r5)
                r6.<init>(r0, r5)
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ S1.G f18981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f18982b;

        public b(S1.G r1, int r2) {
                r0 = this;
                r0.f18981a = r1
                r0.f18982b = r2
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                r2.intValue()
                int r2 = r0.f18982b
                r2 = r2 | 1
                int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
                S1.G r0 = r0.f18981a
                r0.a(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public G(android.content.Context r4, android.view.Window r5) {
            r3 = this;
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            r3.f18977k = r5
            H0.h r4 = S1.E.f18971a
            z0.C0 r4 = C4.f.h(r4)
            r3.l = r4
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            x2.E.d.m(r3, r3)
            S1.G$a r4 = new S1.G$a
            r4.<init>(r3)
            p468x2.E.m(r3, r4)
            return
    }

    @Override // p312p1.AbstractC5643a
    public final void a(p506z0.InterfaceC6988n r6, int r7) {
            r5 = this;
            r0 = 1735448596(0x6770d814, float:1.1373539E24)
            z0.q r6 = r6.i(r0)
            boolean r0 = r6.C(r5)
            r1 = 2
            if (r0 == 0) goto L10
            r0 = 4
            goto L11
        L10:
            r0 = r1
        L11:
            r0 = r0 | r7
            r2 = r0 & 3
            r3 = 0
            r4 = 1
            if (r2 == r1) goto L1a
            r1 = r4
            goto L1b
        L1a:
            r1 = r3
        L1b:
            r0 = r0 & r4
            boolean r0 = r6.s(r0, r1)
            if (r0 == 0) goto L32
            z0.C0 r0 = r5.l
            java.lang.Object r0 = r0.getValue()
            oi.p r0 = (p308oi.p) r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0.invoke(r6, r1)
            goto L35
        L32:
            r6.I()
        L35:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L42
            S1.G$b r0 = new S1.G$b
            r0.<init>(r5, r7)
            r6.f85921d = r0
        L42:
            return
    }

    @Override // p468x2.InterfaceC6773q
    public final p468x2.V f(android.view.View r6, p468x2.V r7) {
            r5 = this;
            boolean r6 = r5.f18979y
            if (r6 == 0) goto L5
            goto L3c
        L5:
            r6 = 0
            android.view.View r0 = r5.getChildAt(r6)
            int r1 = r0.getLeft()
            int r1 = java.lang.Math.max(r6, r1)
            int r2 = r0.getTop()
            int r2 = java.lang.Math.max(r6, r2)
            int r3 = r5.getWidth()
            int r4 = r0.getRight()
            int r3 = r3 - r4
            int r3 = java.lang.Math.max(r6, r3)
            int r5 = r5.getHeight()
            int r0 = r0.getBottom()
            int r5 = r5 - r0
            int r5 = java.lang.Math.max(r6, r5)
            if (r1 != 0) goto L3d
            if (r2 != 0) goto L3d
            if (r3 != 0) goto L3d
            if (r5 != 0) goto L3d
        L3c:
            return r7
        L3d:
            x2.V$k r6 = r7.f82818a
            x2.V r5 = r6.n(r1, r2, r3, r5)
            return r5
    }

    @Override // p312p1.AbstractC5643a
    public final void g(boolean r4, int r5, int r6, int r7, int r8) {
            r3 = this;
            r4 = 0
            android.view.View r4 = r3.getChildAt(r4)
            if (r4 != 0) goto L8
            return
        L8:
            int r0 = r3.getPaddingLeft()
            int r1 = r3.getPaddingRight()
            int r1 = r1 + r0
            int r0 = r3.getPaddingTop()
            int r2 = r3.getPaddingBottom()
            int r2 = r2 + r0
            int r7 = r7 - r5
            int r8 = r8 - r6
            int r5 = r4.getMeasuredWidth()
            int r6 = r4.getMeasuredHeight()
            int r7 = r7 - r5
            int r7 = r7 - r1
            int r8 = r8 - r6
            int r8 = r8 - r2
            int r0 = r3.getPaddingLeft()
            int r7 = r7 / 2
            int r7 = r7 + r0
            int r3 = r3.getPaddingTop()
            int r8 = r8 / 2
            int r8 = r8 + r3
            int r5 = r5 + r7
            int r6 = r6 + r8
            r4.layout(r7, r8, r5, r6)
            return
    }

    @Override // p312p1.AbstractC5643a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
            r0 = this;
            boolean r0 = r0.f18976L
            return r0
    }

    @Override // S1.I
    public final android.view.Window getWindow() {
            r0 = this;
            android.view.Window r0 = r0.f18977k
            return r0
    }

    @Override // p312p1.AbstractC5643a
    public final void h(int r13, int r14) {
            r12 = this;
            r0 = 0
            android.view.View r1 = r12.getChildAt(r0)
            if (r1 != 0) goto Lb
            super.h(r13, r14)
            return
        Lb:
            int r2 = android.view.View.MeasureSpec.getSize(r13)
            int r3 = android.view.View.MeasureSpec.getSize(r14)
            int r4 = android.view.View.MeasureSpec.getMode(r14)
            r5 = -2
            android.view.Window r6 = r12.f18977k
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 != r7) goto L3e
            boolean r8 = r12.f18978x
            if (r8 != 0) goto L3e
            android.view.WindowManager$LayoutParams r8 = r6.getAttributes()
            int r8 = r8.height
            if (r8 != r5) goto L3e
            boolean r8 = r12.f18979y
            if (r8 == 0) goto L3b
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 32
            if (r8 >= r9) goto L3e
            S1.B r8 = S1.B.f18969a
            int r8 = r8.a(r6)
            goto L3f
        L3b:
            int r8 = r3 + 1
            goto L3f
        L3e:
            r8 = r3
        L3f:
            int r9 = r12.getPaddingLeft()
            int r10 = r12.getPaddingRight()
            int r10 = r10 + r9
            int r9 = r12.getPaddingTop()
            int r11 = r12.getPaddingBottom()
            int r11 = r11 + r9
            int r9 = r2 - r10
            if (r9 >= 0) goto L56
            r9 = r0
        L56:
            int r8 = r8 - r11
            if (r8 >= 0) goto L5a
            goto L5b
        L5a:
            r0 = r8
        L5b:
            int r8 = android.view.View.MeasureSpec.getMode(r13)
            if (r8 != 0) goto L62
            goto L66
        L62:
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r7)
        L66:
            if (r4 != 0) goto L69
            goto L6d
        L69:
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r7)
        L6d:
            r1.measure(r13, r14)
            r13 = 1073741824(0x40000000, float:2.0)
            if (r8 == r7) goto L7d
            if (r8 == r13) goto L86
            int r14 = r1.getMeasuredWidth()
            int r2 = r14 + r10
            goto L86
        L7d:
            int r14 = r1.getMeasuredWidth()
            int r14 = r14 + r10
            int r2 = java.lang.Math.min(r2, r14)
        L86:
            if (r4 == r7) goto L92
            if (r4 == r13) goto L90
            int r13 = r1.getMeasuredHeight()
            int r13 = r13 + r11
            goto L9b
        L90:
            r13 = r3
            goto L9b
        L92:
            int r13 = r1.getMeasuredHeight()
            int r13 = r13 + r11
            int r13 = java.lang.Math.min(r3, r13)
        L9b:
            r12.setMeasuredDimension(r2, r13)
            boolean r13 = r12.f18979y
            if (r13 != 0) goto Lbc
            int r13 = r1.getMeasuredHeight()
            int r13 = r13 + r11
            if (r13 <= r3) goto Lbc
            android.view.WindowManager$LayoutParams r13 = r6.getAttributes()
            int r13 = r13.height
            if (r13 != r5) goto Lbc
            r6.addFlags(r7)
            boolean r12 = r12.f18978x
            if (r12 != 0) goto Lbc
            r12 = -1
            r6.setLayout(r12, r12)
        Lbc:
            return
    }
}
