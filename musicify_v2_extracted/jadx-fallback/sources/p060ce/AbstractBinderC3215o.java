package p060ce;

/* JADX INFO: renamed from: ce.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC3215o extends com.google.android.gms.internal.cast.I {
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int r4, android.os.Parcel r5, android.os.Parcel r6) throws android.os.RemoteException {
            r3 = this;
            r5 = 1
            if (r4 == r5) goto L66
            r0 = 2
            r1 = 0
            if (r4 == r0) goto L3f
            r2 = 3
            if (r4 == r2) goto L18
            r3 = 4
            if (r4 == r3) goto Le
            return r1
        Le:
            r6.writeNoException()
            r3 = 12451000(0xbdfcb8, float:1.7447567E-38)
            r6.writeInt(r3)
            return r5
        L18:
            com.google.android.gms.internal.cast.F r3 = (com.google.android.gms.internal.cast.F) r3
            java.lang.Object[] r4 = new java.lang.Object[r1]
            ge.b r1 = com.google.android.gms.internal.cast.F.f52896h
            java.lang.String r2 = "onAppEnteredBackground"
            r1.c(r2, r4)
            r3.f52899g = r0
            java.util.Set r3 = r3.f52898f
            java.util.Iterator r3 = r3.iterator()
        L2b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3b
            java.lang.Object r4 = r3.next()
            com.google.android.gms.internal.cast.E r4 = (com.google.android.gms.internal.cast.E) r4
            r4.b()
            goto L2b
        L3b:
            r6.writeNoException()
            return r5
        L3f:
            com.google.android.gms.internal.cast.F r3 = (com.google.android.gms.internal.cast.F) r3
            java.lang.Object[] r4 = new java.lang.Object[r1]
            ge.b r0 = com.google.android.gms.internal.cast.F.f52896h
            java.lang.String r1 = "onAppEnteredForeground"
            r0.c(r1, r4)
            r3.f52899g = r5
            java.util.Set r3 = r3.f52898f
            java.util.Iterator r3 = r3.iterator()
        L52:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L62
            java.lang.Object r4 = r3.next()
            com.google.android.gms.internal.cast.E r4 = (com.google.android.gms.internal.cast.E) r4
            r4.a()
            goto L52
        L62:
            r6.writeNoException()
            return r5
        L66:
            com.google.android.gms.internal.cast.F r3 = (com.google.android.gms.internal.cast.F) r3
            ve.b r4 = new ve.b
            r4.<init>(r3)
            r6.writeNoException()
            com.google.android.gms.internal.cast.C4369c0.c(r6, r4)
            return r5
    }
}
