package p038be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C implements p245le.InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f35900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f35901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f35902c;

    public C(int r2) {
            r1 = this;
            r1.<init>()
            r0 = 1
            if (r2 == r0) goto Lc
            F.w r0 = new F.w
            r0.<init>(r2)
            goto Ld
        Lc:
            r0 = 0
        Ld:
            r1.f35900a = r0
            return
    }

    public /* synthetic */ C(p038be.Q r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f35900a = r1
            r0.f35901b = r2
            r0.f35902c = r3
            return
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            Ve.l r8 = (Ve.l) r8
            java.lang.Object r0 = r6.f35901b
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r6.f35902c
            java.lang.String r1 = (java.lang.String) r1
            ge.K r7 = (p146ge.K) r7
            java.lang.Object r6 = r6.f35900a
            be.Q r6 = (p038be.Q) r6
            java.util.HashMap r2 = r6.f35934C
            java.util.concurrent.atomic.AtomicLong r3 = r6.f35944r
            long r3 = r3.incrementAndGet()
            r6.i()
            java.lang.Long r6 = java.lang.Long.valueOf(r3)     // Catch: android.os.RemoteException -> L44
            r2.put(r6, r8)     // Catch: android.os.RemoteException -> L44
            android.content.Context r6 = r7.f65951c     // Catch: android.os.RemoteException -> L44
            ke.c r6 = com.google.android.gms.internal.cast.C4498s2.a()     // Catch: android.os.RemoteException -> L44
            android.os.IInterface r7 = r7.z()     // Catch: android.os.RemoteException -> L44
            ge.j r7 = (p146ge.C5001j) r7     // Catch: android.os.RemoteException -> L44
            android.os.Parcel r5 = r7.s()     // Catch: android.os.RemoteException -> L44
            r5.writeString(r0)     // Catch: android.os.RemoteException -> L44
            r5.writeString(r1)     // Catch: android.os.RemoteException -> L44
            r5.writeLong(r3)     // Catch: android.os.RemoteException -> L44
            com.google.android.gms.internal.cast.C4369c0.b(r5, r6)     // Catch: android.os.RemoteException -> L44
            r6 = 9
            r7.M3(r5, r6)     // Catch: android.os.RemoteException -> L44
            return
        L44:
            r6 = move-exception
            java.lang.Long r7 = java.lang.Long.valueOf(r3)
            r2.remove(r7)
            r8.a(r6)
            return
    }
}
