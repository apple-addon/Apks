package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qk.e f74523a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wk.C6719i f74524b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String[] f74525c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String[] f74526d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String[] f74527e = null;

    static {
            r0 = 8
            r1 = 1
            qk.e r2 = new qk.e
            r2.<init>()
            qk.e.f74523a = r2
            wk.i r2 = wk.C6719i.f82416d
            java.lang.String r2 = "PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n"
            wk.i r2 = wk.C6719i.a.c(r2)
            qk.e.f74524b = r2
            java.lang.String r9 = "PING"
            java.lang.String r10 = "GOAWAY"
            java.lang.String r3 = "DATA"
            java.lang.String r4 = "HEADERS"
            java.lang.String r5 = "PRIORITY"
            java.lang.String r6 = "RST_STREAM"
            java.lang.String r7 = "SETTINGS"
            java.lang.String r8 = "PUSH_PROMISE"
            java.lang.String r11 = "WINDOW_UPDATE"
            java.lang.String r12 = "CONTINUATION"
            java.lang.String[] r2 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
            qk.e.f74525c = r2
            r2 = 64
            java.lang.String[] r2 = new java.lang.String[r2]
            qk.e.f74526d = r2
            r2 = 256(0x100, float:3.59E-43)
            java.lang.String[] r3 = new java.lang.String[r2]
            r4 = 0
            r5 = r4
        L3a:
            r6 = 32
            if (r5 >= r2) goto L5b
            java.lang.String r7 = java.lang.Integer.toBinaryString(r5)
            java.lang.String r8 = "toBinaryString(it)"
            kotlin.jvm.internal.l.f(r7, r8)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "%8s"
            java.lang.String r7 = kk.b.i(r8, r7)
            r8 = 48
            java.lang.String r6 = Gj.w.C(r7, r6, r8)
            r3[r5] = r6
            int r5 = r5 + r1
            goto L3a
        L5b:
            qk.e.f74527e = r3
            java.lang.String[] r2 = qk.e.f74526d
            java.lang.String r3 = ""
            r2[r4] = r3
            java.lang.String r3 = "END_STREAM"
            r2[r1] = r3
            int[] r3 = new int[]{r1}
            java.lang.String r5 = "PADDED"
            r2[r0] = r5
            r5 = r3[r4]
            r7 = r5 | 8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r5 = r2[r5]
            java.lang.String r9 = "|PADDED"
            java.lang.String r5 = J3.B.a(r8, r5, r9)
            r2[r7] = r5
            r5 = 4
            java.lang.String r7 = "END_HEADERS"
            r2[r5] = r7
            java.lang.String r7 = "PRIORITY"
            r2[r6] = r7
            r7 = 36
            java.lang.String r8 = "END_HEADERS|PRIORITY"
            r2[r7] = r8
            int[] r2 = new int[]{r5, r6, r7}
            r5 = r4
        L96:
            r6 = 3
            if (r5 >= r6) goto Ld3
            r6 = r2[r5]
            r7 = r3[r4]
            java.lang.String[] r8 = qk.e.f74526d
            r10 = r7 | r6
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r12 = r8[r7]
            r11.append(r12)
            r12 = 124(0x7c, float:1.74E-43)
            r11.append(r12)
            r13 = r8[r6]
            r11.append(r13)
            java.lang.String r11 = r11.toString()
            r8[r10] = r11
            r10 = r10 | r0
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r7 = r8[r7]
            r11.append(r7)
            r11.append(r12)
            r6 = r8[r6]
            java.lang.String r6 = J3.B.a(r11, r6, r9)
            r8[r10] = r6
            int r5 = r5 + r1
            goto L96
        Ld3:
            java.lang.String[] r0 = qk.e.f74526d
            int r0 = r0.length
        Ld6:
            if (r4 >= r0) goto Le6
            java.lang.String[] r2 = qk.e.f74526d
            r3 = r2[r4]
            if (r3 != 0) goto Le4
            java.lang.String[] r3 = qk.e.f74527e
            r3 = r3[r4]
            r2[r4] = r3
        Le4:
            int r4 = r4 + r1
            goto Ld6
        Le6:
            return
    }

    public e() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String a(boolean r4, int r5, int r6, int r7, int r8) {
            java.lang.String[] r0 = qk.e.f74525c
            int r1 = r0.length
            if (r7 >= r1) goto L8
            r0 = r0[r7]
            goto L16
        L8:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "0x%02x"
            java.lang.String r0 = kk.b.i(r1, r0)
        L16:
            if (r8 != 0) goto L1b
            java.lang.String r7 = ""
            goto L69
        L1b:
            r1 = 2
            java.lang.String[] r2 = qk.e.f74527e
            if (r7 == r1) goto L67
            r1 = 3
            if (r7 == r1) goto L67
            r1 = 4
            if (r7 == r1) goto L5e
            r1 = 6
            if (r7 == r1) goto L5e
            r1 = 7
            if (r7 == r1) goto L67
            r1 = 8
            if (r7 == r1) goto L67
            java.lang.String[] r1 = qk.e.f74526d
            int r3 = r1.length
            if (r8 >= r3) goto L3b
            r1 = r1[r8]
            kotlin.jvm.internal.l.d(r1)
            goto L3d
        L3b:
            r1 = r2[r8]
        L3d:
            r2 = 5
            if (r7 != r2) goto L4d
            r2 = r8 & 4
            if (r2 == 0) goto L4d
            java.lang.String r7 = "HEADERS"
            java.lang.String r8 = "PUSH_PROMISE"
            java.lang.String r7 = Gj.w.B(r1, r7, r8)
            goto L69
        L4d:
            if (r7 != 0) goto L5c
            r7 = r8 & 32
            if (r7 == 0) goto L5c
            java.lang.String r7 = "PRIORITY"
            java.lang.String r8 = "COMPRESSED"
            java.lang.String r7 = Gj.w.B(r1, r7, r8)
            goto L69
        L5c:
            r7 = r1
            goto L69
        L5e:
            r7 = 1
            if (r8 != r7) goto L64
            java.lang.String r7 = "ACK"
            goto L69
        L64:
            r7 = r2[r8]
            goto L69
        L67:
            r7 = r2[r8]
        L69:
            if (r4 == 0) goto L6e
            java.lang.String r4 = "<<"
            goto L70
        L6e:
            java.lang.String r4 = ">>"
        L70:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5, r6, r0, r7}
            java.lang.String r5 = "%s 0x%08x %5d %-13s %s"
            java.lang.String r4 = kk.b.i(r5, r4)
            return r4
    }
}
