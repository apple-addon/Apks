package p146ge;

/* JADX INFO: renamed from: ge.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4999h extends com.google.android.gms.internal.cast.I implements p146ge.InterfaceC5000i {
    public AbstractBinderC4999h() {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.cast.internal.IBundleCallback"
            r1.<init>(r0)
            return
    }

    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int r2, android.os.Parcel r3, android.os.Parcel r4) throws android.os.RemoteException {
            r1 = this;
            r4 = 1
            if (r2 != r4) goto L1a
            android.os.Parcelable$Creator r2 = android.os.Bundle.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.cast.C4369c0.a(r3, r2)
            android.os.Bundle r2 = (android.os.Bundle) r2
            android.os.Parcelable$Creator<ke.c> r0 = p227ke.c.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.cast.C4369c0.a(r3, r0)
            ke.c r0 = (p227ke.c) r0
            com.google.android.gms.internal.cast.C4369c0.d(r3)
            r1.j3(r2)
            return r4
        L1a:
            r1 = 0
            return r1
    }
}
