package p060ce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L extends com.google.android.gms.internal.cast.I {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p060ce.AbstractC3212l f37206f;

    public L(p060ce.AbstractC3212l r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f37206f = r1
            java.lang.String r1 = "com.google.android.gms.cast.framework.ISessionProvider"
            r0.<init>(r1)
            return
    }

    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int r3, android.os.Parcel r4, android.os.Parcel r5) throws android.os.RemoteException {
            r2 = this;
            r0 = 1
            ce.l r2 = r2.f37206f
            if (r3 == r0) goto L30
            r4 = 2
            if (r3 == r4) goto L23
            r4 = 3
            if (r3 == r4) goto L1a
            r2 = 4
            if (r3 == r2) goto L10
            r2 = 0
            return r2
        L10:
            r5.writeNoException()
            r2 = 12451000(0xbdfcb8, float:1.7447567E-38)
            r5.writeInt(r2)
            return r0
        L1a:
            java.lang.String r2 = r2.f37275b
            r5.writeNoException()
            r5.writeString(r2)
            return r0
        L23:
            boolean r2 = r2.b()
            r5.writeNoException()
            int r3 = com.google.android.gms.internal.cast.C4369c0.f53090a
            r5.writeInt(r2)
            return r0
        L30:
            java.lang.String r3 = r4.readString()
            com.google.android.gms.internal.cast.C4369c0.d(r4)
            ce.e r2 = r2.a(r3)
            r3 = 0
            ce.D r2 = r2.f37270a
            if (r2 == 0) goto L58
            ve.a r3 = r2.e()     // Catch: android.os.RemoteException -> L45
            goto L58
        L45:
            java.lang.Class<ce.D> r2 = p060ce.D.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r4 = "getWrappedObject"
            java.lang.Object[] r2 = new java.lang.Object[]{r4, r2}
            java.lang.String r4 = "Unable to call %s on %s."
            ge.b r1 = p060ce.AbstractC3209i.f37269b
            r1.b(r4, r2)
        L58:
            r5.writeNoException()
            com.google.android.gms.internal.cast.C4369c0.c(r5, r3)
            return r0
    }
}
