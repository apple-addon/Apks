package Lf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends Me.b {
    @Override // Me.b
    public final boolean s(android.os.Parcel r11, int r12) throws android.os.RemoteException {
            r10 = this;
            r0 = 0
            r1 = 1
            if (r12 == r1) goto L3a
            r2 = 3
            if (r12 == r2) goto L8
            return r0
        L8:
            android.os.Parcelable$Creator r12 = android.os.Bundle.CREATOR
            android.os.Parcelable r12 = Me.c.a(r11)
            android.os.Bundle r12 = (android.os.Bundle) r12
            Me.c.b(r11)
            Kf.o r10 = (Kf.o) r10
            Kf.p r11 = r10.f10997h
            Me.n r11 = r11.f11001c
            Ve.l r0 = r10.f10996g
            r11.c(r0)
            java.lang.String r11 = "error.code"
            int r11 = r12.getInt(r11)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            Me.d r10 = r10.f10995f
            r10.a(r12)
            Kf.c r10 = new Kf.c
            r10.<init>(r11)
            r0.c(r10)
            return r1
        L3a:
            android.os.Parcelable$Creator r12 = android.os.Bundle.CREATOR
            android.os.Parcelable r12 = Me.c.a(r11)
            android.os.Bundle r12 = (android.os.Bundle) r12
            Me.c.b(r11)
            Kf.o r10 = (Kf.o) r10
            Kf.p r11 = r10.f10997h
            Me.n r11 = r11.f11001c
            Ve.l r2 = r10.f10996g
            r11.c(r2)
            java.lang.Object[] r11 = new java.lang.Object[r0]
            Me.d r10 = r10.f10995f
            java.lang.String r0 = "onCompleteCheckAgeSignals"
            r10.c(r0, r11)
            java.lang.String r10 = "age.range.source"
            java.lang.Integer r4 = Kf.g.g(r10, r12)
            java.lang.String r10 = "age.range.lower"
            java.lang.Integer r5 = Kf.g.g(r10, r12)
            java.lang.String r10 = "age.range.upper"
            java.lang.Integer r6 = Kf.g.g(r10, r12)
            java.lang.String r10 = "significant.change.approval.date"
            boolean r11 = r12.containsKey(r10)
            r0 = 0
            if (r11 == 0) goto L7f
            java.util.Date r11 = new java.util.Date
            long r7 = r12.getLong(r10)
            r11.<init>(r7)
            r7 = r11
            goto L80
        L7f:
            r7 = r0
        L80:
            java.lang.String r10 = "significant.change.status"
            java.lang.Integer r8 = Kf.g.g(r10, r12)
            java.lang.String r10 = "install.id"
            boolean r11 = r12.containsKey(r10)
            if (r11 == 0) goto L92
            java.lang.String r0 = r12.getString(r10)
        L92:
            r9 = r0
            Kf.s r3 = new Kf.s
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r2.d(r3)
            return r1
    }
}
