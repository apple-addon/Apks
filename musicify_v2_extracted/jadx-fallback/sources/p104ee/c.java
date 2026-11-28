package p104ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends com.google.android.gms.internal.cast.I {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p104ee.d f57251f;

    public c(p104ee.d r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f57251f = r1
            java.lang.String r1 = "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher"
            r0.<init>(r1)
            return
    }

    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int r6, android.os.Parcel r7, android.os.Parcel r8) throws android.os.RemoteException {
            r5 = this;
            r0 = 1
            if (r6 == r0) goto L12
            r5 = 2
            if (r6 == r5) goto L8
            r5 = 0
            return r5
        L8:
            r8.writeNoException()
            r5 = 12451000(0xbdfcb8, float:1.7447567E-38)
            r8.writeInt(r5)
            return r0
        L12:
            long r1 = r7.readLong()
            long r3 = r7.readLong()
            com.google.android.gms.internal.cast.C4369c0.d(r7)
            java.lang.Long r6 = java.lang.Long.valueOf(r1)
            java.lang.Long r7 = java.lang.Long.valueOf(r3)
            java.lang.Long[] r6 = new java.lang.Long[]{r6, r7}
            ee.d r5 = r5.f57251f
            p104ee.d.a(r5, r6)
            r8.writeNoException()
            return r0
    }
}
