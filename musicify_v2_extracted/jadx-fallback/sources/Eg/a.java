package Eg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Eg.c, com.google.android.gms.internal.measurement.L, p245le.InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f3388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f3389b;

    public /* synthetic */ a(java.io.Serializable r1, java.lang.Object r2) {
            r0 = this;
            r0.f3388a = r2
            r0.f3389b = r1
            r0.<init>()
            return
    }

    public a(Eg.c... r1) {
            r0 = this;
            r0.<init>()
            r0.f3388a = r1
            D1.c r1 = new D1.c
            r1.<init>()
            r0.f3389b = r1
            return
    }

    @Override // com.google.android.gms.internal.measurement.L
    public com.google.android.gms.internal.measurement.C4646m2 a(com.google.android.gms.internal.measurement.InterfaceC4671q r3) {
            r2 = this;
            java.lang.Object r0 = r2.f3388a
            com.google.android.gms.internal.measurement.m2 r0 = (com.google.android.gms.internal.measurement.C4646m2) r0
            com.google.android.gms.internal.measurement.m2 r0 = r0.d()
            java.lang.Object r2 = r2.f3389b
            java.lang.String r2 = (java.lang.String) r2
            r0.e(r2, r3)
            java.util.HashMap r3 = r0.f53819d
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r3.put(r2, r1)
            return r0
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            Ve.l r4 = (Ve.l) r4
            ge.C r3 = (p146ge.C) r3
            ge.y r0 = new ge.y
            java.lang.Object r1 = r2.f3388a
            ge.B r1 = (p146ge.B) r1
            r0.<init>(r1, r4)
            android.os.IInterface r3 = r3.z()
            ge.m r3 = (p146ge.m) r3
            ke.c r4 = com.google.android.gms.internal.cast.C4498s2.a()
            android.os.Parcel r1 = r3.s()
            com.google.android.gms.internal.cast.C4369c0.c(r1, r0)
            java.lang.Object r2 = r2.f3389b
            java.lang.String[] r2 = (java.lang.String[]) r2
            r1.writeStringArray(r2)
            com.google.android.gms.internal.cast.C4369c0.b(r1, r4)
            r2 = 6
            r3.M3(r1, r2)
            return
    }

    @Override // Eg.c
    public java.lang.StackTraceElement[] b(java.lang.StackTraceElement[] r7) {
            r6 = this;
            int r0 = r7.length
            r1 = 1024(0x400, float:1.435E-42)
            if (r0 > r1) goto L6
            return r7
        L6:
            java.lang.Object r0 = r6.f3388a
            Eg.c[] r0 = (Eg.c[]) r0
            r2 = 0
            r3 = r7
        Lc:
            r4 = 1
            if (r2 >= r4) goto L1c
            r4 = r0[r2]
            int r5 = r3.length
            if (r5 > r1) goto L15
            goto L1c
        L15:
            java.lang.StackTraceElement[] r3 = r4.b(r7)
            int r2 = r2 + 1
            goto Lc
        L1c:
            int r7 = r3.length
            if (r7 <= r1) goto L28
            java.lang.Object r6 = r6.f3389b
            D1.c r6 = (D1.c) r6
            java.lang.StackTraceElement[] r6 = r6.b(r3)
            return r6
        L28:
            return r3
    }
}
