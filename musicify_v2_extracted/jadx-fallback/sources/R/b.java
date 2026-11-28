package R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Parcel f16281a;

    public b(java.lang.String r3) {
            r2 = this;
            r2.<init>()
            android.os.Parcel r0 = android.os.Parcel.obtain()
            r2.f16281a = r0
            r2 = 0
            byte[] r3 = android.util.Base64.decode(r3, r2)
            int r1 = r3.length
            r0.unmarshall(r3, r2, r1)
            r0.setDataPosition(r2)
            return
    }

    public final long a() {
            r6 = this;
            int r0 = V0.C2558y.f23312j
            android.os.Parcel r6 = r6.f16281a
            long r0 = r6.readLong()
            r2 = 63
            long r2 = r2 & r0
            r4 = 16
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto L12
            return r0
        L12:
            r4 = -64
            long r0 = r0 & r4
            r4 = 1
            long r2 = r2 + r4
            long r0 = r0 | r2
            return r0
    }

    public final long b() {
            r4 = this;
            android.os.Parcel r4 = r4.f16281a
            byte r0 = r4.readByte()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L11
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            goto L1b
        L11:
            r1 = 2
            if (r0 != r1) goto L1a
            r0 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L1b
        L1a:
            r0 = r2
        L1b:
            boolean r2 = O1.r.a(r0, r2)
            if (r2 == 0) goto L24
            long r0 = O1.p.f14409c
            return r0
        L24:
            float r4 = r4.readFloat()
            long r0 = O1.q.p(r0, r4)
            return r0
    }
}
