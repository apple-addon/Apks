package V0;

/* JADX INFO: renamed from: V0.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2555v {

    /* JADX INFO: renamed from: V0.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static V0.S a(java.util.List r17, float r18, float r19, int r20) {
                r0 = r20 & 2
                r1 = 0
                if (r0 == 0) goto L7
                r0 = r1
                goto L9
            L7:
                r0 = r18
            L9:
                r2 = r20 & 4
                if (r2 == 0) goto L10
                r2 = 2139095040(0x7f800000, float:Infinity)
                goto L12
            L10:
                r2 = r19
            L12:
                int r0 = java.lang.Float.floatToRawIntBits(r0)
                long r3 = (long) r0
                int r0 = java.lang.Float.floatToRawIntBits(r1)
                long r5 = (long) r0
                r0 = 32
                long r3 = r3 << r0
                r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r5 = r5 & r7
                long r12 = r3 | r5
                int r2 = java.lang.Float.floatToRawIntBits(r2)
                long r2 = (long) r2
                int r1 = java.lang.Float.floatToRawIntBits(r1)
                long r4 = (long) r1
                long r0 = r2 << r0
                long r2 = r4 & r7
                long r14 = r0 | r2
                V0.S r9 = new V0.S
                r11 = 0
                r16 = 0
                r10 = r17
                r9.<init>(r10, r11, r12, r14, r16)
                return r9
        }

        public static V0.S b(kotlin.Pair[] r10) {
                int r0 = r10.length
                java.lang.Object[] r10 = java.util.Arrays.copyOf(r10, r0)
                r0 = r10
                kotlin.Pair[] r0 = (kotlin.Pair[]) r0
                r10 = 0
                int r1 = java.lang.Float.floatToRawIntBits(r10)
                long r1 = (long) r1
                int r3 = java.lang.Float.floatToRawIntBits(r10)
                long r3 = (long) r3
                r5 = 32
                long r1 = r1 << r5
                r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r3 = r3 & r6
                long r1 = r1 | r3
                r3 = 2139095040(0x7f800000, float:Infinity)
                int r3 = java.lang.Float.floatToRawIntBits(r3)
                long r3 = (long) r3
                int r10 = java.lang.Float.floatToRawIntBits(r10)
                long r8 = (long) r10
                long r3 = r3 << r5
                long r5 = r8 & r6
                long r3 = r3 | r5
                r5 = 0
                V0.S r10 = c(r0, r1, r3, r5)
                return r10
        }

        public static V0.S c(kotlin.Pair[] r9, long r10, long r12, int r14) {
                int r0 = r9.length
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>(r0)
                r1 = 0
                r3 = r1
            L8:
                if (r3 >= r0) goto L1f
                r4 = r9[r3]
                java.lang.Object r4 = r4.getSecond()
                V0.y r4 = (V0.C2558y) r4
                long r4 = r4.f23313a
                V0.y r6 = new V0.y
                r6.<init>(r4)
                r2.add(r6)
                int r3 = r3 + 1
                goto L8
            L1f:
                int r0 = r9.length
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>(r0)
            L25:
                if (r1 >= r0) goto L3d
                r4 = r9[r1]
                java.lang.Object r4 = r4.getFirst()
                java.lang.Number r4 = (java.lang.Number) r4
                float r4 = r4.floatValue()
                java.lang.Float r4 = java.lang.Float.valueOf(r4)
                r3.add(r4)
                int r1 = r1 + 1
                goto L25
            L3d:
                V0.S r1 = new V0.S
                r4 = r10
                r6 = r12
                r8 = r14
                r1.<init>(r2, r3, r4, r6, r8)
                return r1
        }

        public static /* synthetic */ V0.S d(kotlin.Pair[] r6, long r7, long r9, int r11) {
                r0 = r11 & 2
                if (r0 == 0) goto L6
                r7 = 0
            L6:
                r1 = r7
                r7 = r11 & 4
                if (r7 == 0) goto L10
                r9 = 9187343241974906880(0x7f8000007f800000, double:1.404448428688076E306)
            L10:
                r3 = r9
                r5 = 0
                r0 = r6
                V0.S r6 = c(r0, r1, r3, r5)
                return r6
        }

        public static V0.Z e(float r6, int r7, long r8, java.util.List r10) {
                r0 = r7 & 2
                if (r0 == 0) goto L9
                r8 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            L9:
                r2 = r8
                r7 = r7 & 4
                if (r7 == 0) goto L10
                r6 = 2139095040(0x7f800000, float:Infinity)
            L10:
                r1 = r6
                V0.Z r0 = new V0.Z
                r4 = 0
                r5 = r10
                r0.<init>(r1, r2, r4, r5)
                return r0
        }

        public static V0.Z f(kotlin.Pair[] r8, long r9, float r11, int r12) {
                r0 = r12 & 2
                if (r0 == 0) goto L9
                r9 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            L9:
                r2 = r9
                r9 = r12 & 4
                if (r9 == 0) goto L10
                r11 = 2139095040(0x7f800000, float:Infinity)
            L10:
                r1 = r11
                int r9 = r8.length
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>(r9)
                r10 = 0
                r11 = r10
            L19:
                if (r11 >= r9) goto L30
                r12 = r8[r11]
                java.lang.Object r12 = r12.getSecond()
                V0.y r12 = (V0.C2558y) r12
                long r6 = r12.f23313a
                V0.y r12 = new V0.y
                r12.<init>(r6)
                r5.add(r12)
                int r11 = r11 + 1
                goto L19
            L30:
                int r9 = r8.length
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>(r9)
            L36:
                if (r10 >= r9) goto L4e
                r11 = r8[r10]
                java.lang.Object r11 = r11.getFirst()
                java.lang.Number r11 = (java.lang.Number) r11
                float r11 = r11.floatValue()
                java.lang.Float r11 = java.lang.Float.valueOf(r11)
                r4.add(r11)
                int r10 = r10 + 1
                goto L36
            L4e:
                V0.Z r0 = new V0.Z
                r0.<init>(r1, r2, r4, r5)
                return r0
        }

        public static V0.S g(java.util.List r17, float r18, float r19, int r20) {
                r0 = r20 & 2
                r1 = 0
                if (r0 == 0) goto L7
                r0 = r1
                goto L9
            L7:
                r0 = r18
            L9:
                r2 = r20 & 4
                if (r2 == 0) goto L10
                r2 = 2139095040(0x7f800000, float:Infinity)
                goto L12
            L10:
                r2 = r19
            L12:
                int r3 = java.lang.Float.floatToRawIntBits(r1)
                long r3 = (long) r3
                int r0 = java.lang.Float.floatToRawIntBits(r0)
                long r5 = (long) r0
                r0 = 32
                long r3 = r3 << r0
                r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r5 = r5 & r7
                long r12 = r3 | r5
                int r1 = java.lang.Float.floatToRawIntBits(r1)
                long r3 = (long) r1
                int r1 = java.lang.Float.floatToRawIntBits(r2)
                long r1 = (long) r1
                long r3 = r3 << r0
                long r0 = r1 & r7
                long r14 = r3 | r0
                V0.S r9 = new V0.S
                r11 = 0
                r16 = 0
                r10 = r17
                r9.<init>(r10, r11, r12, r14, r16)
                return r9
        }

        public static V0.S h(kotlin.Pair[] r8, float r9, float r10, int r11) {
                r0 = r11 & 2
                r1 = 0
                if (r0 == 0) goto L6
                r9 = r1
            L6:
                r0 = r11 & 4
                if (r0 == 0) goto Lc
                r10 = 2139095040(0x7f800000, float:Infinity)
            Lc:
                r11 = r11 & 8
                if (r11 == 0) goto L13
                r11 = 0
            L11:
                r7 = r11
                goto L15
            L13:
                r11 = 2
                goto L11
            L15:
                int r11 = r8.length
                java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r11)
                r2 = r8
                kotlin.Pair[] r2 = (kotlin.Pair[]) r2
                int r8 = java.lang.Float.floatToRawIntBits(r1)
                long r3 = (long) r8
                int r8 = java.lang.Float.floatToRawIntBits(r9)
                long r8 = (long) r8
                r11 = 32
                long r3 = r3 << r11
                r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r8 = r8 & r5
                long r3 = r3 | r8
                int r8 = java.lang.Float.floatToRawIntBits(r1)
                long r8 = (long) r8
                int r10 = java.lang.Float.floatToRawIntBits(r10)
                long r0 = (long) r10
                long r8 = r8 << r11
                long r10 = r0 & r5
                long r5 = r8 | r10
                V0.S r8 = c(r2, r3, r5, r7)
                return r8
        }
    }

    static {
            return
    }

    public AbstractC2555v() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void a(float r1, long r2, V0.W r4);
}
