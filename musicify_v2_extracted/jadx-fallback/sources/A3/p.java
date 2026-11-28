package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends A3.m {
    @Override // A3.m
    public final A3.l.a d(A3.l.a r3) throws A3.l.c {
            r2 = this;
            int r2 = r3.f205c
            r0 = 3
            r1 = 2
            if (r2 == r0) goto L2a
            if (r2 == r1) goto L2a
            r0 = 268435456(0x10000000, float:2.524355E-29)
            if (r2 == r0) goto L2a
            r0 = 21
            if (r2 == r0) goto L2a
            r0 = 1342177280(0x50000000, float:8.589935E9)
            if (r2 == r0) goto L2a
            r0 = 22
            if (r2 == r0) goto L2a
            r0 = 1610612736(0x60000000, float:3.689349E19)
            if (r2 == r0) goto L2a
            r0 = 4
            if (r2 == r0) goto L2a
            r0 = 1879048192(0x70000000, float:1.5845633E29)
            if (r2 != r0) goto L24
            goto L2a
        L24:
            A3.l$c r2 = new A3.l$c
            r2.<init>(r3)
            throw r2
        L2a:
            if (r2 == r1) goto L36
            A3.l$a r2 = new A3.l$a
            int r0 = r3.f203a
            int r3 = r3.f204b
            r2.<init>(r0, r3, r1)
            return r2
        L36:
            A3.l$a r2 = A3.l.a.f202e
            return r2
    }

    @Override // A3.l
    public final void queueInput(java.nio.ByteBuffer r13) {
            r12 = this;
            int r0 = r13.position()
            int r1 = r13.limit()
            int r2 = r1 - r0
            A3.l$a r3 = r12.f209b
            int r3 = r3.f205c
            r4 = 3
            r5 = 4
            r6 = 1879048192(0x70000000, float:1.5845633E29)
            r7 = 1610612736(0x60000000, float:3.689349E19)
            r8 = 1342177280(0x50000000, float:8.589935E9)
            r9 = 268435456(0x10000000, float:2.524355E-29)
            r10 = 22
            r11 = 21
            if (r3 == r4) goto L37
            if (r3 == r5) goto L3a
            if (r3 == r11) goto L35
            if (r3 == r10) goto L3a
            if (r3 == r9) goto L3c
            if (r3 == r8) goto L35
            if (r3 == r7) goto L3a
            if (r3 != r6) goto L2f
            int r2 = r2 / 4
            goto L3c
        L2f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>()
            throw r12
        L35:
            int r2 = r2 / 3
        L37:
            int r2 = r2 * 2
            goto L3c
        L3a:
            int r2 = r2 / 2
        L3c:
            java.nio.ByteBuffer r2 = r12.h(r2)
            A3.l$a r12 = r12.f209b
            int r12 = r12.f205c
            if (r12 == r4) goto L117
            if (r12 == r5) goto Lf2
            if (r12 == r11) goto Ldb
            if (r12 == r10) goto Lc4
            if (r12 == r9) goto Laf
            if (r12 == r8) goto L9a
            if (r12 == r7) goto L85
            if (r12 != r6) goto L7f
        L54:
            if (r0 >= r1) goto L12c
            double r3 = r13.getDouble(r0)
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = java.lang.Math.min(r3, r5)
            r5 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r3 = java.lang.Math.max(r5, r3)
            r5 = 4674736138332667904(0x40dfffc000000000, double:32767.0)
            double r3 = r3 * r5
            int r12 = (int) r3
            short r12 = (short) r12
            r3 = r12 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r2.put(r3)
            int r12 = r12 >> 8
            r12 = r12 & 255(0xff, float:3.57E-43)
            byte r12 = (byte) r12
            r2.put(r12)
            int r0 = r0 + 8
            goto L54
        L7f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>()
            throw r12
        L85:
            if (r0 >= r1) goto L12c
            int r12 = r0 + 1
            byte r12 = r13.get(r12)
            r2.put(r12)
            byte r12 = r13.get(r0)
            r2.put(r12)
            int r0 = r0 + 4
            goto L85
        L9a:
            if (r0 >= r1) goto L12c
            int r12 = r0 + 1
            byte r12 = r13.get(r12)
            r2.put(r12)
            byte r12 = r13.get(r0)
            r2.put(r12)
            int r0 = r0 + 3
            goto L9a
        Laf:
            if (r0 >= r1) goto L12c
            int r12 = r0 + 1
            byte r12 = r13.get(r12)
            r2.put(r12)
            byte r12 = r13.get(r0)
            r2.put(r12)
            int r0 = r0 + 2
            goto Laf
        Lc4:
            if (r0 >= r1) goto L12c
            int r12 = r0 + 2
            byte r12 = r13.get(r12)
            r2.put(r12)
            int r12 = r0 + 3
            byte r12 = r13.get(r12)
            r2.put(r12)
            int r0 = r0 + 4
            goto Lc4
        Ldb:
            if (r0 >= r1) goto L12c
            int r12 = r0 + 1
            byte r12 = r13.get(r12)
            r2.put(r12)
            int r12 = r0 + 2
            byte r12 = r13.get(r12)
            r2.put(r12)
            int r0 = r0 + 3
            goto Ldb
        Lf2:
            if (r0 >= r1) goto L12c
            float r12 = r13.getFloat(r0)
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r4 = 1065353216(0x3f800000, float:1.0)
            float r12 = C3.d0.i(r12, r3, r4)
            r3 = 1191181824(0x46fffe00, float:32767.0)
            float r12 = r12 * r3
            int r12 = (int) r12
            short r12 = (short) r12
            r3 = r12 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r2.put(r3)
            int r12 = r12 >> 8
            r12 = r12 & 255(0xff, float:3.57E-43)
            byte r12 = (byte) r12
            r2.put(r12)
            int r0 = r0 + 4
            goto Lf2
        L117:
            if (r0 >= r1) goto L12c
            r12 = 0
            r2.put(r12)
            byte r12 = r13.get(r0)
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 + (-128)
            byte r12 = (byte) r12
            r2.put(r12)
            int r0 = r0 + 1
            goto L117
        L12c:
            int r12 = r13.limit()
            r13.position(r12)
            r2.flip()
            return
    }
}
