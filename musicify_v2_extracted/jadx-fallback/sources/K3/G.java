package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends A3.m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f10182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f10183j;

    @Override // A3.m
    public final A3.l.a d(A3.l.a r8) throws A3.l.c {
            r7 = this;
            int[] r7 = r7.f10182i
            if (r7 != 0) goto L7
            A3.l$a r7 = A3.l.a.f202e
            return r7
        L7:
            int r0 = r8.f205c
            boolean r1 = C3.d0.I(r0)
            if (r1 == 0) goto L55
            int r1 = r7.length
            r2 = 1
            r3 = 0
            int r4 = r8.f204b
            if (r4 == r1) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r3
        L19:
            r5 = r3
        L1a:
            int r6 = r7.length
            if (r5 >= r6) goto L47
            r6 = r7[r5]
            if (r6 >= r4) goto L2a
            if (r6 == r5) goto L25
            r6 = r2
            goto L26
        L25:
            r6 = r3
        L26:
            r1 = r1 | r6
            int r5 = r5 + 1
            goto L1a
        L2a:
            A3.l$c r0 = new A3.l$c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Channel map ("
            r1.<init>(r2)
            java.lang.String r7 = java.util.Arrays.toString(r7)
            r1.append(r7)
            java.lang.String r7 = ") trying to access non-existent input channel."
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7, r8)
            throw r0
        L47:
            if (r1 == 0) goto L52
            A3.l$a r1 = new A3.l$a
            int r7 = r7.length
            int r8 = r8.f203a
            r1.<init>(r8, r7, r0)
            return r1
        L52:
            A3.l$a r7 = A3.l.a.f202e
            return r7
        L55:
            A3.l$c r7 = new A3.l$c
            r7.<init>(r8)
            throw r7
    }

    @Override // A3.m
    public final void e() {
            r1 = this;
            int[] r0 = r1.f10182i
            r1.f10183j = r0
            return
    }

    @Override // A3.m
    public final void g() {
            r1 = this;
            r0 = 0
            r1.f10183j = r0
            r1.f10182i = r0
            return
    }

    @Override // A3.l
    public final void queueInput(java.nio.ByteBuffer r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            int[] r2 = r0.f10183j
            r2.getClass()
            int r3 = r1.position()
            int r4 = r1.limit()
            int r5 = r4 - r3
            A3.l$a r6 = r0.f209b
            int r6 = r6.f206d
            int r5 = r5 / r6
            A3.l$a r6 = r0.f210c
            int r6 = r6.f206d
            int r5 = r5 * r6
            java.nio.ByteBuffer r5 = r0.h(r5)
        L21:
            if (r3 >= r4) goto L12d
            int r6 = r2.length
            r8 = 0
        L25:
            if (r8 >= r6) goto L126
            r9 = r2[r8]
            A3.l$a r10 = r0.f209b
            int r10 = r10.f205c
            int r10 = C3.d0.s(r10)
            int r10 = r10 * r9
            int r10 = r10 + r3
            A3.l$a r9 = r0.f209b
            int r9 = r9.f205c
            r11 = 2
            if (r9 == r11) goto L11b
            r11 = 3
            if (r9 == r11) goto L113
            r12 = 4
            if (r9 == r12) goto L10b
            r12 = 21
            if (r9 == r12) goto L82
            r12 = 22
            if (r9 == r12) goto L79
            r12 = 268435456(0x10000000, float:2.524355E-29)
            if (r9 == r12) goto L11b
            r12 = 1342177280(0x50000000, float:8.589935E9)
            if (r9 == r12) goto L82
            r11 = 1610612736(0x60000000, float:3.689349E19)
            if (r9 == r11) goto L79
            r11 = 1879048192(0x70000000, float:1.5845633E29)
            if (r9 != r11) goto L61
            double r9 = r1.getDouble(r10)
            r5.putDouble(r9)
            goto L122
        L61:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unexpected encoding: "
            r2.<init>(r3)
            A3.l$a r0 = r0.f209b
            int r0 = r0.f205c
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L79:
            int r9 = r1.getInt(r10)
            r5.putInt(r9)
            goto L122
        L82:
            java.nio.ByteOrder r9 = r1.order()
            java.nio.ByteOrder r12 = java.nio.ByteOrder.BIG_ENDIAN
            if (r9 != r12) goto L8c
            r9 = r10
            goto L8e
        L8c:
            int r9 = r10 + 2
        L8e:
            byte r9 = r1.get(r9)
            int r13 = r10 + 1
            byte r13 = r1.get(r13)
            java.nio.ByteOrder r14 = r1.order()
            if (r14 != r12) goto La0
            int r10 = r10 + 2
        La0:
            byte r10 = r1.get(r10)
            int r9 = r9 << 24
            r14 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r9 = r9 & r14
            int r13 = r13 << 16
            r15 = 16711680(0xff0000, float:2.3418052E-38)
            r13 = r13 & r15
            r9 = r9 | r13
            int r10 = r10 << 8
            r13 = 65280(0xff00, float:9.1477E-41)
            r10 = r10 & r13
            r9 = r9 | r10
            int r9 = r9 >> 8
            r10 = r9 & r14
            r14 = 1
            if (r10 == 0) goto Lc6
            r10 = -8388608(0xffffffffff800000, float:-Infinity)
            r7 = r9 & r10
            if (r7 != r10) goto Lc4
            goto Lc6
        Lc4:
            r7 = 0
            goto Lc7
        Lc6:
            r7 = r14
        Lc7:
            java.lang.String r10 = "Value out of range of 24-bit integer: %s"
            r16 = r13
            java.lang.String r13 = java.lang.Integer.toHexString(r9)
            F3.m.q(r7, r10, r13)
            int r7 = r5.remaining()
            if (r7 < r11) goto Ld9
            goto Lda
        Ld9:
            r14 = 0
        Lda:
            F3.m.n(r14)
            java.nio.ByteOrder r7 = r5.order()
            if (r7 != r12) goto Le9
            r7 = r9 & r15
            int r7 = r7 >> 16
        Le7:
            byte r7 = (byte) r7
            goto Lec
        Le9:
            r7 = r9 & 255(0xff, float:3.57E-43)
            goto Le7
        Lec:
            r10 = r9 & r16
            int r10 = r10 >> 8
            byte r10 = (byte) r10
            java.nio.ByteOrder r11 = r5.order()
            if (r11 != r12) goto Lfb
            r9 = r9 & 255(0xff, float:3.57E-43)
        Lf9:
            byte r9 = (byte) r9
            goto Lff
        Lfb:
            r9 = r9 & r15
            int r9 = r9 >> 16
            goto Lf9
        Lff:
            java.nio.ByteBuffer r7 = r5.put(r7)
            java.nio.ByteBuffer r7 = r7.put(r10)
            r7.put(r9)
            goto L122
        L10b:
            float r7 = r1.getFloat(r10)
            r5.putFloat(r7)
            goto L122
        L113:
            byte r7 = r1.get(r10)
            r5.put(r7)
            goto L122
        L11b:
            short r7 = r1.getShort(r10)
            r5.putShort(r7)
        L122:
            int r8 = r8 + 1
            goto L25
        L126:
            A3.l$a r6 = r0.f209b
            int r6 = r6.f206d
            int r3 = r3 + r6
            goto L21
        L12d:
            r1.position(r4)
            r5.flip()
            return
    }
}
