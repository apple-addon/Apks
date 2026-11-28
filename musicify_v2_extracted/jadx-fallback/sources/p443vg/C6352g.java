package p443vg;

/* JADX INFO: renamed from: vg.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6352g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f77814b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicLong f77815c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f77816a;

    static {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            long r1 = java.lang.System.currentTimeMillis()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = p443vg.C6353h.i(r0)
            p443vg.C6352g.f77814b = r0
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r1 = 0
            r0.<init>(r1)
            p443vg.C6352g.f77815c = r0
            return
    }

    public C6352g() {
            r16 = this;
            r0 = 3
            r1 = 2
            r2 = 1
            r3 = 0
            r4 = 4
            r16.<init>()
            java.util.Date r5 = new java.util.Date
            r5.<init>()
            long r5 = r5.getTime()
            r7 = 1000(0x3e8, double:4.94E-321)
            long r9 = r5 / r7
            long r5 = r5 % r7
            java.nio.ByteBuffer r7 = java.nio.ByteBuffer.allocate(r4)
            int r8 = (int) r9
            r7.putInt(r8)
            java.nio.ByteOrder r8 = java.nio.ByteOrder.BIG_ENDIAN
            r7.order(r8)
            r7.position(r3)
            byte[] r7 = r7.array()
            r8 = r7[r3]
            r9 = r7[r2]
            r10 = r7[r1]
            r7 = r7[r0]
            byte[] r5 = a(r5)
            r6 = r5[r3]
            r5 = r5[r2]
            java.util.concurrent.atomic.AtomicLong r11 = p443vg.C6352g.f77815c
            long r11 = r11.incrementAndGet()
            byte[] r11 = a(r11)
            r12 = r11[r3]
            r11 = r11[r2]
            int r13 = android.os.Process.myPid()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            short r13 = r13.shortValue()
            long r13 = (long) r13
            byte[] r13 = a(r13)
            r14 = r13[r3]
            r13 = r13[r2]
            r15 = 10
            byte[] r15 = new byte[r15]
            r15[r3] = r8
            r15[r2] = r9
            r15[r1] = r10
            r15[r0] = r7
            r15[r4] = r6
            r0 = 5
            r15[r0] = r5
            r0 = 6
            r15[r0] = r12
            r0 = 7
            r15[r0] = r11
            r0 = 8
            r15[r0] = r14
            r0 = 9
            r15[r0] = r13
            java.lang.String r0 = p443vg.C6353h.f(r15)
            java.util.Locale r1 = java.util.Locale.US
            r2 = 12
            java.lang.String r4 = r0.substring(r3, r2)
            r5 = 16
            java.lang.String r6 = r0.substring(r2, r5)
            r7 = 20
            java.lang.CharSequence r0 = r0.subSequence(r5, r7)
            java.lang.String r5 = p443vg.C6352g.f77814b
            java.lang.String r2 = r5.substring(r3, r2)
            java.lang.Object[] r0 = new java.lang.Object[]{r4, r6, r0, r2}
            java.lang.String r2 = "%s%s%s%s"
            java.lang.String r0 = java.lang.String.format(r1, r2, r0)
            java.lang.String r0 = r0.toUpperCase(r1)
            r1 = r16
            r1.f77816a = r0
            return
    }

    public static byte[] a(long r1) {
            r0 = 2
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            int r1 = (int) r1
            short r1 = (short) r1
            r0.putShort(r1)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r0.order(r1)
            r1 = 0
            r0.position(r1)
            byte[] r1 = r0.array()
            return r1
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f77816a
            return r0
    }
}
