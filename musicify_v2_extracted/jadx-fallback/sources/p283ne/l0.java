package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l0 extends Ie.i {
    @Override // Ie.i
    public final boolean s(int r8, android.os.Parcel r9, android.os.Parcel r10) throws android.os.RemoteException {
            r7 = this;
            r0 = 0
            r1 = 1
            if (r8 == r1) goto L7e
            r2 = 2
            if (r8 == r2) goto L6a
            r2 = 3
            if (r8 == r2) goto Lc
            r7 = 0
            return r7
        Lc:
            int r8 = r9.readInt()
            android.os.IBinder r2 = r9.readStrongBinder()
            android.os.Parcelable$Creator<ne.Y> r3 = p283ne.Y.CREATOR
            android.os.Parcelable r3 = Ie.j.a(r9, r3)
            ne.Y r3 = (p283ne.Y) r3
            Ie.j.c(r9)
            ne.T r7 = (p283ne.T) r7
            ne.b r9 = r7.f65924f
            java.lang.String r4 = "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService"
            p283ne.C5538m.i(r9, r4)
            p283ne.C5538m.h(r3)
            r9.f65947Z = r3
            boolean r9 = r9.F()
            if (r9 == 0) goto L57
            ne.e r9 = r3.f65934d
            ne.n r4 = p283ne.C5539n.a()
            if (r9 != 0) goto L3d
            r9 = r0
            goto L3f
        L3d:
            ne.o r9 = r9.f65986a
        L3f:
            monitor-enter(r4)
            if (r9 != 0) goto L4a
            ne.o r9 = p283ne.C5539n.f66035c     // Catch: java.lang.Throwable -> L48
        L44:
            r4.f66036a = r9     // Catch: java.lang.Throwable -> L48
        L46:
            monitor-exit(r4)
            goto L57
        L48:
            r7 = move-exception
            goto L55
        L4a:
            ne.o r5 = r4.f66036a     // Catch: java.lang.Throwable -> L48
            if (r5 == 0) goto L44
            int r5 = r5.f66037a     // Catch: java.lang.Throwable -> L48
            int r6 = r9.f66037a     // Catch: java.lang.Throwable -> L48
            if (r5 >= r6) goto L46
            goto L44
        L55:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L48
            throw r7
        L57:
            android.os.Bundle r9 = r3.f65931a
            ne.b r3 = r7.f65924f
            java.lang.String r4 = "onPostInitComplete can be called only once per call to getRemoteService"
            p283ne.C5538m.i(r3, r4)
            ne.b r3 = r7.f65924f
            int r4 = r7.f65925g
            r3.E(r8, r2, r9, r4)
            r7.f65924f = r0
            goto La3
        L6a:
            r9.readInt()
            android.os.Parcelable$Creator r7 = android.os.Bundle.CREATOR
            android.os.Parcelable r7 = Ie.j.a(r9, r7)
            android.os.Bundle r7 = (android.os.Bundle) r7
            Ie.j.c(r9)
            java.lang.Exception r7 = new java.lang.Exception
            r7.<init>()
            goto La3
        L7e:
            int r8 = r9.readInt()
            android.os.IBinder r2 = r9.readStrongBinder()
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = Ie.j.a(r9, r3)
            android.os.Bundle r3 = (android.os.Bundle) r3
            Ie.j.c(r9)
            ne.T r7 = (p283ne.T) r7
            ne.b r9 = r7.f65924f
            java.lang.String r4 = "onPostInitComplete can be called only once per call to getRemoteService"
            p283ne.C5538m.i(r9, r4)
            ne.b r9 = r7.f65924f
            int r4 = r7.f65925g
            r9.E(r8, r2, r3, r4)
            r7.f65924f = r0
        La3:
            r10.writeNoException()
            return r1
    }
}
