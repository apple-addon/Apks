package R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.os.Parcel f16282a;

    public final void a(byte r1) {
            r0 = this;
            android.os.Parcel r0 = r0.f16282a
            r0.writeByte(r1)
            return
    }

    public final void b(float r1) {
            r0 = this;
            android.os.Parcel r0 = r0.f16282a
            r0.writeFloat(r1)
            return
    }

    public final void c(long r9) {
            r8 = this;
            long r0 = O1.p.b(r9)
            r2 = 0
            boolean r4 = O1.r.a(r0, r2)
            r5 = 0
            if (r4 == 0) goto Le
            goto L27
        Le:
            r6 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r4 = O1.r.a(r0, r6)
            if (r4 == 0) goto L1b
            r5 = 1
            goto L27
        L1b:
            r6 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r0 = O1.r.a(r0, r6)
            if (r0 == 0) goto L27
            r5 = 2
        L27:
            r8.a(r5)
            long r0 = O1.p.b(r9)
            boolean r0 = O1.r.a(r0, r2)
            if (r0 != 0) goto L3b
            float r9 = O1.p.c(r9)
            r8.b(r9)
        L3b:
            return
    }
}
