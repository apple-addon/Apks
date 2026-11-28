package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W extends A3.m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f10305i = 0;

    static {
            r0 = 2143289344(0x7fc00000, float:NaN)
            int r0 = java.lang.Float.floatToIntBits(r0)
            K3.W.f10305i = r0
            return
    }

    public static void i(int r4, java.nio.ByteBuffer r5) {
            r0 = 4467570830353629184(0x3e00000000200000, double:4.656612875245797E-10)
            double r2 = (double) r4
            double r2 = r2 * r0
            float r4 = (float) r2
            int r4 = java.lang.Float.floatToIntBits(r4)
            int r0 = K3.W.f10305i
            if (r4 != r0) goto L15
            r4 = 0
            int r4 = java.lang.Float.floatToIntBits(r4)
        L15:
            r5.putInt(r4)
            return
    }

    @Override // A3.m
    public final A3.l.a d(A3.l.a r3) throws A3.l.c {
            r2 = this;
            int r2 = r3.f205c
            boolean r0 = C3.d0.H(r2)
            if (r0 != 0) goto L12
            r0 = 2
            if (r2 != r0) goto Lc
            goto L12
        Lc:
            A3.l$c r2 = new A3.l$c
            r2.<init>(r3)
            throw r2
        L12:
            r0 = 4
            if (r2 == r0) goto L1f
            A3.l$a r2 = new A3.l$a
            int r1 = r3.f203a
            int r3 = r3.f204b
            r2.<init>(r1, r3, r0)
            return r2
        L1f:
            A3.l$a r2 = A3.l.a.f202e
            return r2
    }

    @Override // A3.l
    public final void queueInput(java.nio.ByteBuffer r7) {
            r6 = this;
            int r0 = r7.position()
            int r1 = r7.limit()
            int r2 = r1 - r0
            A3.l$a r3 = r6.f209b
            int r3 = r3.f205c
            r4 = 2
            if (r3 == r4) goto Lff
            r5 = 1342177280(0x50000000, float:8.589935E9)
            if (r3 == r5) goto Ld1
            r5 = 1610612736(0x60000000, float:3.689349E19)
            if (r3 == r5) goto L9e
            r5 = 1879048192(0x70000000, float:1.5845633E29)
            if (r3 == r5) goto L8c
            r4 = 21
            if (r3 == r4) goto L5e
            r4 = 22
            if (r3 != r4) goto L58
            java.nio.ByteBuffer r6 = r6.h(r2)
        L29:
            if (r0 >= r1) goto L11f
            byte r2 = r7.get(r0)
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r0 + 1
            byte r3 = r7.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 8
            r2 = r2 | r3
            int r3 = r0 + 2
            byte r3 = r7.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 16
            r2 = r2 | r3
            int r3 = r0 + 3
            byte r3 = r7.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 24
            r2 = r2 | r3
            i(r2, r6)
            int r0 = r0 + 4
            goto L29
        L58:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>()
            throw r6
        L5e:
            int r2 = r2 / 3
            int r2 = r2 * 4
            java.nio.ByteBuffer r6 = r6.h(r2)
        L66:
            if (r0 >= r1) goto L11f
            byte r2 = r7.get(r0)
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            int r3 = r0 + 1
            byte r3 = r7.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 16
            r2 = r2 | r3
            int r3 = r0 + 2
            byte r3 = r7.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 24
            r2 = r2 | r3
            i(r2, r6)
            int r0 = r0 + 3
            goto L66
        L8c:
            int r2 = r2 / r4
            java.nio.ByteBuffer r6 = r6.h(r2)
        L91:
            if (r0 >= r1) goto L11f
            double r2 = r7.getDouble(r0)
            float r2 = (float) r2
            r6.putFloat(r2)
            int r0 = r0 + 8
            goto L91
        L9e:
            java.nio.ByteBuffer r6 = r6.h(r2)
        La2:
            if (r0 >= r1) goto L11f
            int r2 = r0 + 3
            byte r2 = r7.get(r2)
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r0 + 2
            byte r3 = r7.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 8
            r2 = r2 | r3
            int r3 = r0 + 1
            byte r3 = r7.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 16
            r2 = r2 | r3
            byte r3 = r7.get(r0)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 24
            r2 = r2 | r3
            i(r2, r6)
            int r0 = r0 + 4
            goto La2
        Ld1:
            int r2 = r2 / 3
            int r2 = r2 * 4
            java.nio.ByteBuffer r6 = r6.h(r2)
        Ld9:
            if (r0 >= r1) goto L11f
            int r2 = r0 + 2
            byte r2 = r7.get(r2)
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            int r3 = r0 + 1
            byte r3 = r7.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 16
            r2 = r2 | r3
            byte r3 = r7.get(r0)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 24
            r2 = r2 | r3
            i(r2, r6)
            int r0 = r0 + 3
            goto Ld9
        Lff:
            int r2 = r2 * r4
            java.nio.ByteBuffer r6 = r6.h(r2)
        L104:
            if (r0 >= r1) goto L11f
            byte r2 = r7.get(r0)
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 16
            int r3 = r0 + 1
            byte r3 = r7.get(r3)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 24
            r2 = r2 | r3
            i(r2, r6)
            int r0 = r0 + 2
            goto L104
        L11f:
            int r0 = r7.limit()
            r7.position(r0)
            r6.flip()
            return
    }
}
