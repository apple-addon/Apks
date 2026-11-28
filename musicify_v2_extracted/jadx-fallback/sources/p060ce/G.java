package p060ce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class G extends com.google.android.gms.internal.cast.I {
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int r4, android.os.Parcel r5, android.os.Parcel r6) throws android.os.RemoteException {
            r3 = this;
            r0 = 1
            r1 = 0
            switch(r4) {
                case 1: goto L1bd;
                case 2: goto L191;
                case 3: goto L161;
                case 4: goto L131;
                case 5: goto L105;
                case 6: goto Ld5;
                case 7: goto La5;
                case 8: goto L70;
                case 9: goto L40;
                case 10: goto L10;
                case 11: goto L6;
                default: goto L5;
            }
        L5:
            return r1
        L6:
            r6.writeNoException()
            r3 = 12451000(0xbdfcb8, float:1.7447567E-38)
            r6.writeInt(r3)
            return r0
        L10:
            android.os.IBinder r4 = r5.readStrongBinder()
            ve.a r4 = p441ve.a.AbstractBinderC0855a.A(r4)
            int r1 = r5.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r5)
            ce.K r3 = (p060ce.K) r3
            java.lang.Object r4 = p441ve.b.j1(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            java.lang.Class r5 = r3.f37205g
            boolean r2 = r5.isInstance(r4)
            if (r2 == 0) goto L3c
            ce.k r3 = r3.f37204f
            if (r3 == 0) goto L3c
            java.lang.Object r4 = r5.cast(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            r3.onSessionSuspended(r4, r1)
        L3c:
            r6.writeNoException()
            return r0
        L40:
            android.os.IBinder r4 = r5.readStrongBinder()
            ve.a r4 = p441ve.a.AbstractBinderC0855a.A(r4)
            int r1 = r5.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r5)
            ce.K r3 = (p060ce.K) r3
            java.lang.Object r4 = p441ve.b.j1(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            java.lang.Class r5 = r3.f37205g
            boolean r2 = r5.isInstance(r4)
            if (r2 == 0) goto L6c
            ce.k r3 = r3.f37204f
            if (r3 == 0) goto L6c
            java.lang.Object r4 = r5.cast(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            r3.onSessionResumeFailed(r4, r1)
        L6c:
            r6.writeNoException()
            return r0
        L70:
            android.os.IBinder r4 = r5.readStrongBinder()
            ve.a r4 = p441ve.a.AbstractBinderC0855a.A(r4)
            int r2 = com.google.android.gms.internal.cast.C4369c0.f53090a
            int r2 = r5.readInt()
            if (r2 == 0) goto L81
            r1 = r0
        L81:
            com.google.android.gms.internal.cast.C4369c0.d(r5)
            ce.K r3 = (p060ce.K) r3
            java.lang.Object r4 = p441ve.b.j1(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            java.lang.Class r5 = r3.f37205g
            boolean r2 = r5.isInstance(r4)
            if (r2 == 0) goto La1
            ce.k r3 = r3.f37204f
            if (r3 == 0) goto La1
            java.lang.Object r4 = r5.cast(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            r3.onSessionResumed(r4, r1)
        La1:
            r6.writeNoException()
            return r0
        La5:
            android.os.IBinder r4 = r5.readStrongBinder()
            ve.a r4 = p441ve.a.AbstractBinderC0855a.A(r4)
            java.lang.String r1 = r5.readString()
            com.google.android.gms.internal.cast.C4369c0.d(r5)
            ce.K r3 = (p060ce.K) r3
            java.lang.Object r4 = p441ve.b.j1(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            java.lang.Class r5 = r3.f37205g
            boolean r2 = r5.isInstance(r4)
            if (r2 == 0) goto Ld1
            ce.k r3 = r3.f37204f
            if (r3 == 0) goto Ld1
            java.lang.Object r4 = r5.cast(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            r3.onSessionResuming(r4, r1)
        Ld1:
            r6.writeNoException()
            return r0
        Ld5:
            android.os.IBinder r4 = r5.readStrongBinder()
            ve.a r4 = p441ve.a.AbstractBinderC0855a.A(r4)
            int r1 = r5.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r5)
            ce.K r3 = (p060ce.K) r3
            java.lang.Object r4 = p441ve.b.j1(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            java.lang.Class r5 = r3.f37205g
            boolean r2 = r5.isInstance(r4)
            if (r2 == 0) goto L101
            ce.k r3 = r3.f37204f
            if (r3 == 0) goto L101
            java.lang.Object r4 = r5.cast(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            r3.onSessionEnded(r4, r1)
        L101:
            r6.writeNoException()
            return r0
        L105:
            android.os.IBinder r4 = r5.readStrongBinder()
            ve.a r4 = p441ve.a.AbstractBinderC0855a.A(r4)
            com.google.android.gms.internal.cast.C4369c0.d(r5)
            ce.K r3 = (p060ce.K) r3
            java.lang.Object r4 = p441ve.b.j1(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            java.lang.Class r5 = r3.f37205g
            boolean r1 = r5.isInstance(r4)
            if (r1 == 0) goto L12d
            ce.k r3 = r3.f37204f
            if (r3 == 0) goto L12d
            java.lang.Object r4 = r5.cast(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            r3.onSessionEnding(r4)
        L12d:
            r6.writeNoException()
            return r0
        L131:
            android.os.IBinder r4 = r5.readStrongBinder()
            ve.a r4 = p441ve.a.AbstractBinderC0855a.A(r4)
            int r1 = r5.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r5)
            ce.K r3 = (p060ce.K) r3
            java.lang.Object r4 = p441ve.b.j1(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            java.lang.Class r5 = r3.f37205g
            boolean r2 = r5.isInstance(r4)
            if (r2 == 0) goto L15d
            ce.k r3 = r3.f37204f
            if (r3 == 0) goto L15d
            java.lang.Object r4 = r5.cast(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            r3.onSessionStartFailed(r4, r1)
        L15d:
            r6.writeNoException()
            return r0
        L161:
            android.os.IBinder r4 = r5.readStrongBinder()
            ve.a r4 = p441ve.a.AbstractBinderC0855a.A(r4)
            java.lang.String r1 = r5.readString()
            com.google.android.gms.internal.cast.C4369c0.d(r5)
            ce.K r3 = (p060ce.K) r3
            java.lang.Object r4 = p441ve.b.j1(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            java.lang.Class r5 = r3.f37205g
            boolean r2 = r5.isInstance(r4)
            if (r2 == 0) goto L18d
            ce.k r3 = r3.f37204f
            if (r3 == 0) goto L18d
            java.lang.Object r4 = r5.cast(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            r3.onSessionStarted(r4, r1)
        L18d:
            r6.writeNoException()
            return r0
        L191:
            android.os.IBinder r4 = r5.readStrongBinder()
            ve.a r4 = p441ve.a.AbstractBinderC0855a.A(r4)
            com.google.android.gms.internal.cast.C4369c0.d(r5)
            ce.K r3 = (p060ce.K) r3
            java.lang.Object r4 = p441ve.b.j1(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            java.lang.Class r5 = r3.f37205g
            boolean r1 = r5.isInstance(r4)
            if (r1 == 0) goto L1b9
            ce.k r3 = r3.f37204f
            if (r3 == 0) goto L1b9
            java.lang.Object r4 = r5.cast(r4)
            ce.i r4 = (p060ce.AbstractC3209i) r4
            r3.onSessionStarting(r4)
        L1b9:
            r6.writeNoException()
            return r0
        L1bd:
            ce.K r3 = (p060ce.K) r3
            ve.b r4 = new ve.b
            ce.k r3 = r3.f37204f
            r4.<init>(r3)
            r6.writeNoException()
            com.google.android.gms.internal.cast.C4369c0.c(r6, r4)
            return r0
    }
}
