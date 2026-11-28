package p378s7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class x implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75450a;

    public /* synthetic */ x(int r1) {
            r0 = this;
            r0.f75450a = r1
            r0.<init>()
            return
    }

    public static final Tj.b b(Nj.O r2) {
            Tj.b r0 = new Tj.b
            r0.<init>(r2)
            Tj.c r1 = new Tj.c
            r1.<init>(r0, r2)
            r2.G(r1)
            return r0
    }

    public static final void c(long r2, O.D0 r4) {
            O.D0 r0 = O.D0.Vertical
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r0) goto L14
            int r2 = O1.a.g(r2)
            if (r2 == r1) goto Le
            goto L1a
        Le:
            java.lang.String r2 = "Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container."
            R.d.c(r2)
            return
        L14:
            int r2 = O1.a.h(r2)
            if (r2 == r1) goto L1b
        L1a:
            return
        L1b:
            java.lang.String r2 = "Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container."
            R.d.c(r2)
            return
    }

    public static final int d(android.text.Layout r2, int r3, boolean r4) {
            if (r3 > 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.CharSequence r0 = r2.getText()
            int r0 = r0.length()
            if (r3 < r0) goto L15
            int r2 = r2.getLineCount()
            int r2 = r2 + (-1)
            return r2
        L15:
            int r0 = r2.getLineForOffset(r3)
            int r1 = r2.getLineStart(r0)
            int r2 = r2.getLineEnd(r0)
            if (r1 == r3) goto L26
            if (r2 == r3) goto L26
            goto L2f
        L26:
            if (r1 != r3) goto L2d
            if (r4 == 0) goto L2f
            int r0 = r0 + (-1)
            return r0
        L2d:
            if (r4 == 0) goto L30
        L2f:
            return r0
        L30:
            int r0 = r0 + 1
            return r0
    }

    public static final float e(float r3, float r4, float r5, float r6, float r7, float r8) {
            float r0 = r4 * r4
            r1 = 2
            float r1 = (float) r1
            float r2 = r1 * r4
            float r1 = r1 * r7
            float r1 = r1 + r8
            float r1 = r1 * r2
            float r1 = r7 - r1
            r2 = 3
            float r2 = (float) r2
            float r7 = r7 + r8
            float r7 = r7 * r2
            float r7 = r7 * r0
            float r7 = r7 + r1
            float r7 = r7 * r3
            r3 = 6
            float r3 = (float) r3
            float r4 = r4 - r0
            float r4 = r4 * r3
            float r5 = r5 - r6
            float r5 = r5 * r4
            float r7 = r7 - r5
            return r7
    }

    public static final java.lang.String f(java.lang.Object r2) {
            java.lang.Class r0 = r2.getClass()
            boolean r0 = r0.isAnonymousClass()
            if (r0 == 0) goto L13
            java.lang.Class r0 = r2.getClass()
            java.lang.String r0 = r0.getName()
            goto L1b
        L13:
            java.lang.Class r0 = r2.getClass()
            java.lang.String r0 = r0.getSimpleName()
        L1b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r0 = 64
            r1.append(r0)
            int r2 = java.lang.System.identityHashCode(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r0 = 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)
            java.lang.String r0 = "%07x"
            java.lang.String r2 = java.lang.String.format(r0, r2)
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
    }

    public static boolean g(byte r1) {
            r0 = -65
            if (r1 <= r0) goto L6
            r1 = 1
            return r1
        L6:
            r1 = 0
            return r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f75450a
            switch(r2) {
                case 4: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.x()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.t5 r2 = com.google.android.gms.internal.measurement.C4697t5.f53887b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.w5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4718w5) r2
            boolean r2 = r2.d()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
