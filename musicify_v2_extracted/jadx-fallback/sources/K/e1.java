package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e1 implements K.c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K.e1 f9657a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends K.d1 {
        @Override // K.b1
        public final void b(long r6, long r8, float r10) {
                r5 = this;
                boolean r0 = java.lang.Float.isNaN(r10)
                android.widget.Magnifier r5 = r5.f9653a
                if (r0 != 0) goto Lb
                r5.setZoom(r10)
            Lb:
                r0 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
                long r0 = r0 & r8
                r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
                int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
                r2 = 32
                if (r10 == 0) goto L3f
                long r3 = r6 >> r2
                int r10 = (int) r3
                float r10 = java.lang.Float.intBitsToFloat(r10)
                long r6 = r6 & r0
                int r6 = (int) r6
                float r6 = java.lang.Float.intBitsToFloat(r6)
                long r2 = r8 >> r2
                int r7 = (int) r2
                float r7 = java.lang.Float.intBitsToFloat(r7)
                long r8 = r8 & r0
                int r8 = (int) r8
                float r8 = java.lang.Float.intBitsToFloat(r8)
                r5.show(r10, r6, r7, r8)
                return
            L3f:
                long r8 = r6 >> r2
                int r8 = (int) r8
                float r8 = java.lang.Float.intBitsToFloat(r8)
                long r6 = r6 & r0
                int r6 = (int) r6
                float r6 = java.lang.Float.intBitsToFloat(r6)
                r5.show(r8, r6)
                return
        }
    }

    static {
            K.e1 r0 = new K.e1
            r0.<init>()
            K.e1.f9657a = r0
            return
    }

    @Override // K.c1
    public final K.b1 a(android.view.View r3, boolean r4, long r5, float r7, float r8, boolean r9, O1.c r10, float r11) {
            r2 = this;
            if (r4 == 0) goto Ld
            K.e1$a r2 = new K.e1$a
            android.widget.Magnifier r4 = new android.widget.Magnifier
            r4.<init>(r3)
            r2.<init>(r4)
            return r2
        Ld:
            long r4 = r10.U1(r5)
            float r2 = r10.A1(r7)
            float r6 = r10.A1(r8)
            android.widget.Magnifier$Builder r7 = new android.widget.Magnifier$Builder
            r7.<init>(r3)
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r3 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r3 == 0) goto L46
            r3 = 32
            long r0 = r4 >> r3
            int r3 = (int) r0
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r3 = p347qi.a.b(r3)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            int r4 = p347qi.a.b(r4)
            r7.setSize(r3, r4)
        L46:
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 != 0) goto L4f
            r7.setCornerRadius(r2)
        L4f:
            boolean r2 = java.lang.Float.isNaN(r6)
            if (r2 != 0) goto L58
            r7.setElevation(r6)
        L58:
            boolean r2 = java.lang.Float.isNaN(r11)
            if (r2 != 0) goto L61
            r7.setInitialZoom(r11)
        L61:
            r7.setClippingEnabled(r9)
            android.widget.Magnifier r2 = r7.build()
            K.e1$a r3 = new K.e1$a
            r3.<init>(r2)
            return r3
    }

    @Override // K.c1
    public final boolean b() {
            r0 = this;
            r0 = 1
            return r0
    }
}
