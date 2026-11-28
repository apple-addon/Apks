package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w implements Ic.k<android.os.ParcelFileDescriptor, android.graphics.Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rc.n f17158a;

    public w(Rc.n r1) {
            r0 = this;
            r0.<init>()
            r0.f17158a = r1
            return
    }

    @Override // Ic.k
    public final boolean a(android.os.ParcelFileDescriptor r3, Ic.i r4) throws java.io.IOException {
            r2 = this;
            android.os.ParcelFileDescriptor r3 = (android.os.ParcelFileDescriptor) r3
            java.lang.String r2 = android.os.Build.MANUFACTURER
            java.lang.String r4 = "HUAWEI"
            boolean r4 = r4.equalsIgnoreCase(r2)
            if (r4 != 0) goto L14
            java.lang.String r4 = "HONOR"
            boolean r2 = r4.equalsIgnoreCase(r2)
            if (r2 == 0) goto L1f
        L14:
            long r2 = r3.getStatSize()
            r0 = 536870912(0x20000000, double:2.65249474E-315)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 > 0) goto L2b
        L1f:
            java.lang.String r2 = "robolectric"
            java.lang.String r3 = android.os.Build.FINGERPRINT
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L2b
            r2 = 1
            return r2
        L2b:
            r2 = 0
            return r2
    }

    @Override // Ic.k
    public final Kc.v<android.graphics.Bitmap> b(android.os.ParcelFileDescriptor r7, int r8, int r9, Ic.i r10) throws java.io.IOException {
            r6 = this;
            android.os.ParcelFileDescriptor r7 = (android.os.ParcelFileDescriptor) r7
            Rc.t$c r1 = new Rc.t$c
            Rc.n r0 = r6.f17158a
            java.util.ArrayList r6 = r0.f17135d
            Lc.g r2 = r0.f17134c
            r1.<init>(r7, r6, r2)
            Rc.n$a r5 = Rc.n.f17130k
            r2 = r8
            r3 = r9
            r4 = r10
            Rc.e r6 = r0.a(r1, r2, r3, r4, r5)
            return r6
    }
}
