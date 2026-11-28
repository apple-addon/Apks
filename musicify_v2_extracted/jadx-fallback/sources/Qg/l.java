package Qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte f15852a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte f15853b = 0;

    static {
            java.lang.String r0 = "01110000"
            r1 = 2
            byte r0 = java.lang.Byte.parseByte(r0, r1)
            Qg.l.f15852a = r0
            java.lang.String r0 = "00001111"
            byte r0 = java.lang.Byte.parseByte(r0, r1)
            Qg.l.f15853b = r0
            return
    }

    public static java.lang.String a() {
            java.util.UUID r0 = java.util.UUID.randomUUID()
            r1 = 17
            byte[] r1 = new byte[r1]
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r1)
            long r2 = r0.getMostSignificantBits()
            r1.putLong(r2)
            long r2 = r0.getLeastSignificantBits()
            r1.putLong(r2)
            byte[] r0 = r1.array()
            r1 = 0
            r2 = r0[r1]
            r3 = 16
            r0[r3] = r2
            byte r3 = Qg.l.f15853b
            r2 = r2 & r3
            byte r3 = Qg.l.f15852a
            r2 = r2 | r3
            byte r2 = (byte) r2
            r0[r1] = r2
            java.lang.String r2 = new java.lang.String
            r3 = 11
            byte[] r0 = android.util.Base64.encode(r0, r3)
            java.nio.charset.Charset r3 = java.nio.charset.Charset.defaultCharset()
            r2.<init>(r0, r3)
            r0 = 22
            java.lang.String r0 = r2.substring(r1, r0)
            return r0
    }
}
