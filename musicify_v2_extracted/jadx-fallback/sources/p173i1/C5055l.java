package p173i1;

/* JADX INFO: renamed from: i1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5055l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f59500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.util.SparseLongArray f59501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.util.SparseBooleanArray f59502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f59503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.C1112u<p173i1.C5055l.a> f59504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f59506g;

    /* JADX INFO: renamed from: i1.l$a */
    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f59507a;

        public /* synthetic */ a(long r1) {
                r0 = this;
                r0.<init>()
                r0.f59507a = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof p173i1.C5055l.a
                if (r0 != 0) goto L5
                goto Lf
            L5:
                i1.l$a r3 = (p173i1.C5055l.a) r3
                long r0 = r3.f59507a
                long r2 = r2.f59507a
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 == 0) goto L11
            Lf:
                r2 = 0
                return r2
            L11:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r2 = this;
                long r0 = r2.f59507a
                int r2 = java.lang.Long.hashCode(r0)
                return r2
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "IndirectPointerEventData(packedValue="
                r0.<init>(r1)
                long r1 = r3.f59507a
                r0.append(r1)
                r3 = 41
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    public C5055l() {
            r2 = this;
            r2.<init>()
            android.util.SparseLongArray r0 = new android.util.SparseLongArray
            r0.<init>()
            r2.f59501b = r0
            android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
            r0.<init>()
            r2.f59502c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f59503d = r0
            F.u r0 = new F.u
            r1 = 0
            r0.<init>(r1)
            r2.f59504e = r0
            r0 = -1
            r2.f59505f = r0
            r2.f59506g = r0
            return
    }

    public final void a(android.view.MotionEvent r8) {
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 1
            android.util.SparseLongArray r3 = r7.f59501b
            if (r0 == 0) goto L26
            r4 = 5
            if (r0 == r4) goto L26
            r4 = 9
            if (r0 == r4) goto L12
            goto L49
        L12:
            r0 = 0
            int r8 = r8.getPointerId(r0)
            int r0 = r3.indexOfKey(r8)
            if (r0 >= 0) goto L49
            long r4 = r7.f59500a
            long r1 = r1 + r4
            r7.f59500a = r1
            r3.put(r8, r4)
            return
        L26:
            int r0 = r8.getActionIndex()
            int r4 = r8.getPointerId(r0)
            int r5 = r3.indexOfKey(r4)
            if (r5 >= 0) goto L49
            long r5 = r7.f59500a
            long r1 = r1 + r5
            r7.f59500a = r1
            r3.put(r4, r5)
            int r8 = r8.getToolType(r0)
            r0 = 3
            if (r8 != r0) goto L49
            android.util.SparseBooleanArray r7 = r7.f59502c
            r8 = 1
            r7.put(r4, r8)
        L49:
            return
    }

    public final void b(android.view.MotionEvent r3) {
            r2 = this;
            int r0 = r3.getPointerCount()
            r1 = 1
            if (r0 == r1) goto L8
            goto L1a
        L8:
            r0 = 0
            int r0 = r3.getToolType(r0)
            int r3 = r3.getSource()
            int r1 = r2.f59505f
            if (r0 != r1) goto L1b
            int r1 = r2.f59506g
            if (r3 == r1) goto L1a
            goto L1b
        L1a:
            return
        L1b:
            r2.f59505f = r0
            r2.f59506g = r3
            android.util.SparseBooleanArray r3 = r2.f59502c
            r3.clear()
            android.util.SparseLongArray r2 = r2.f59501b
            r2.clear()
            return
    }

    public final p173i1.z c(android.view.MotionEvent r45, androidx.compose.ui.platform.a r46) {
            r44 = this;
            r0 = r44
            r1 = r45
            r2 = r46
            int r3 = r1.getActionMasked()
            android.util.SparseBooleanArray r4 = r0.f59502c
            android.util.SparseLongArray r5 = r0.f59501b
            r6 = 3
            if (r3 == r6) goto L1e0
            r7 = 4
            if (r3 == r7) goto L1e0
            r44.b(r45)
            r44.a(r45)
            r8 = 1
            r9 = 10
            r10 = 9
            if (r3 == r10) goto L29
            r12 = 7
            if (r3 == r12) goto L29
            if (r3 != r9) goto L27
            goto L29
        L27:
            r12 = 0
            goto L2a
        L29:
            r12 = r8
        L2a:
            r13 = 8
            if (r3 != r13) goto L30
            r14 = r8
            goto L31
        L30:
            r14 = 0
        L31:
            if (r12 == 0) goto L3e
            int r15 = r1.getActionIndex()
            int r15 = r1.getPointerId(r15)
            r4.put(r15, r8)
        L3e:
            if (r3 == r8) goto L4a
            r15 = 6
            if (r3 == r15) goto L45
            r3 = -1
            goto L4b
        L45:
            int r3 = r1.getActionIndex()
            goto L4b
        L4a:
            r3 = 0
        L4b:
            java.util.ArrayList r15 = r0.f59503d
            r15.clear()
            int r11 = r1.getPointerCount()
            r10 = 0
        L55:
            if (r10 >= r11) goto L1d4
            if (r12 != 0) goto L66
            if (r10 == r3) goto L66
            if (r14 == 0) goto L63
            int r17 = r1.getButtonState()
            if (r17 == 0) goto L66
        L63:
            r27 = r8
            goto L68
        L66:
            r27 = 0
        L68:
            int r9 = r1.getPointerId(r10)
            int r13 = r5.indexOfKey(r9)
            if (r13 < 0) goto L79
            long r18 = r5.valueAt(r13)
            r36 = r14
            goto L88
        L79:
            long r7 = r0.f59500a
            r18 = 1
            r36 = r14
            long r13 = r7 + r18
            r0.f59500a = r13
            r5.put(r9, r7)
            r18 = r7
        L88:
            float r28 = r1.getPressure(r10)
            float r7 = r1.getX(r10)
            float r8 = r1.getY(r10)
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r13 = (long) r7
            int r7 = java.lang.Float.floatToRawIntBits(r8)
            long r7 = (long) r7
            r9 = 32
            long r13 = r13 << r9
            r21 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r21
            long r7 = r7 | r13
            r13 = 0
            long r34 = U0.c.a(r7, r13, r6)
            if (r10 != 0) goto Lcf
            float r7 = r1.getRawX()
            float r8 = r1.getRawY()
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            r23 = r13
            long r13 = (long) r7
            int r7 = java.lang.Float.floatToRawIntBits(r8)
            long r7 = (long) r7
            long r13 = r13 << r9
            long r7 = r7 & r21
            long r7 = r7 | r13
            long r13 = r2.M(r7)
        Lcc:
            r25 = r13
            goto Lec
        Lcf:
            r23 = r13
            float r7 = r1.getRawX(r10)
            float r8 = r1.getRawY(r10)
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r13 = (long) r7
            int r7 = java.lang.Float.floatToRawIntBits(r8)
            long r7 = (long) r7
            long r13 = r13 << r9
            long r7 = r7 & r21
            long r7 = r7 | r13
            long r13 = r2.M(r7)
            goto Lcc
        Lec:
            int r13 = r1.getToolType(r10)
            if (r13 == 0) goto L113
            r14 = 1
            if (r13 == r14) goto L10d
            r24 = r9
            r9 = 2
            if (r13 == r9) goto L109
            if (r13 == r6) goto L105
            r6 = 4
            if (r13 == r6) goto L102
        Lff:
            r29 = 0
            goto L118
        L102:
            r29 = r6
            goto L118
        L105:
            r6 = 4
            r29 = r9
            goto L118
        L109:
            r6 = 4
            r29 = 3
            goto L118
        L10d:
            r24 = r9
            r6 = 4
            r29 = r14
            goto L118
        L113:
            r24 = r9
            r6 = 4
            r14 = 1
            goto Lff
        L118:
            java.util.ArrayList r9 = new java.util.ArrayList
            int r13 = r1.getHistorySize()
            r9.<init>(r13)
            int r13 = r1.getHistorySize()
            r6 = 0
        L126:
            if (r6 >= r13) goto L173
            float r20 = r1.getHistoricalX(r10, r6)
            float r30 = r1.getHistoricalY(r10, r6)
            int r31 = java.lang.Float.floatToRawIntBits(r20)
            r32 = 2147483647(0x7fffffff, float:NaN)
            r14 = r31 & r32
            r0 = 2139095040(0x7f800000, float:Infinity)
            if (r14 >= r0) goto L169
            int r14 = java.lang.Float.floatToRawIntBits(r30)
            r14 = r14 & r32
            if (r14 >= r0) goto L169
            int r0 = java.lang.Float.floatToRawIntBits(r20)
            r14 = r3
            long r2 = (long) r0
            int r0 = java.lang.Float.floatToRawIntBits(r30)
            r30 = r2
            long r2 = (long) r0
            long r30 = r30 << r24
            long r2 = r2 & r21
            long r40 = r30 | r2
            i1.e r37 = new i1.e
            long r38 = r1.getHistoricalEventTime(r6)
            r42 = r40
            r37.<init>(r38, r40, r42)
            r0 = r37
            r9.add(r0)
            goto L16a
        L169:
            r14 = r3
        L16a:
            int r6 = r6 + 1
            r0 = r44
            r2 = r46
            r3 = r14
            r14 = 1
            goto L126
        L173:
            r14 = r3
            int r0 = r1.getActionMasked()
            r2 = 8
            if (r0 != r2) goto L19f
            r0 = 10
            float r3 = r1.getAxisValue(r0)
            r6 = 9
            float r13 = r1.getAxisValue(r6)
            float r13 = -r13
            float r13 = r13 + r23
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r2 = (long) r3
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            r16 = r7
            long r6 = (long) r13
            long r2 = r2 << r24
            long r6 = r6 & r21
            long r2 = r2 | r6
        L19c:
            r32 = r2
            goto L1a6
        L19f:
            r16 = r7
            r0 = 10
            r2 = 0
            goto L19c
        L1a6:
            int r2 = r1.getPointerId(r10)
            r3 = 0
            boolean r30 = r4.get(r2, r3)
            r19 = r18
            i1.A r18 = new i1.A
            long r21 = r1.getEventTime()
            r31 = r9
            r23 = r16
            r18.<init>(r19, r21, r23, r25, r27, r28, r29, r30, r31, r32, r34)
            r2 = r18
            r15.add(r2)
            int r10 = r10 + 1
            r6 = 3
            r7 = 4
            r8 = 1
            r13 = 8
            r2 = r46
            r9 = r0
            r3 = r14
            r14 = r36
            r0 = r44
            goto L55
        L1d4:
            r44.d(r45)
            i1.z r0 = new i1.z
            r1.getEventTime()
            r0.<init>(r15, r1)
            return r0
        L1e0:
            r5.clear()
            r4.clear()
            r0 = 0
            return r0
    }

    public final void d(android.view.MotionEvent r8) {
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 0
            android.util.SparseBooleanArray r2 = r7.f59502c
            r3 = 1
            android.util.SparseLongArray r7 = r7.f59501b
            if (r0 == r3) goto L10
            r4 = 6
            if (r0 == r4) goto L10
            goto L24
        L10:
            int r0 = r8.getActionIndex()
            int r0 = r8.getPointerId(r0)
            boolean r4 = r2.get(r0, r1)
            if (r4 != 0) goto L24
            r7.delete(r0)
            r2.delete(r0)
        L24:
            int r0 = r7.size()
            int r4 = r8.getPointerCount()
            if (r0 <= r4) goto L54
            int r0 = r7.size()
            int r0 = r0 - r3
        L33:
            r3 = -1
            if (r3 >= r0) goto L54
            int r3 = r7.keyAt(r0)
            int r4 = r8.getPointerCount()
            r5 = r1
        L3f:
            if (r5 >= r4) goto L4b
            int r6 = r8.getPointerId(r5)
            if (r6 != r3) goto L48
            goto L51
        L48:
            int r5 = r5 + 1
            goto L3f
        L4b:
            r7.removeAt(r0)
            r2.delete(r3)
        L51:
            int r0 = r0 + (-1)
            goto L33
        L54:
            return
    }
}
