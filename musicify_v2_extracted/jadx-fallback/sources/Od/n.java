package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements Jd.b, com.google.android.gms.internal.measurement.L, p245le.InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f15045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f15046b;

    public /* synthetic */ n(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f15045a = r1
            r0.f15046b = r2
            r0.<init>()
            return
    }

    @Override // com.google.android.gms.internal.measurement.L
    public com.google.android.gms.internal.measurement.C4646m2 a(com.google.android.gms.internal.measurement.InterfaceC4671q r2) {
            r1 = this;
            java.lang.Object r0 = r1.f15045a
            com.google.android.gms.internal.measurement.m2 r0 = (com.google.android.gms.internal.measurement.C4646m2) r0
            com.google.android.gms.internal.measurement.m2 r0 = r0.d()
            java.lang.Object r1 = r1.f15046b
            java.lang.String r1 = (java.lang.String) r1
            r0.e(r1, r2)
            return r0
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            Ve.l r4 = (Ve.l) r4
            ge.C r3 = (p146ge.C) r3
            ge.z r0 = new ge.z
            java.lang.Object r1 = r2.f15045a
            ge.B r1 = (p146ge.B) r1
            r0.<init>(r1, r4)
            android.os.IInterface r3 = r3.z()
            ge.m r3 = (p146ge.m) r3
            ke.c r4 = com.google.android.gms.internal.cast.C4498s2.a()
            android.os.Parcel r1 = r3.s()
            com.google.android.gms.internal.cast.C4369c0.c(r1, r0)
            java.lang.Object r2 = r2.f15046b
            java.lang.String[] r2 = (java.lang.String[]) r2
            r1.writeStringArray(r2)
            com.google.android.gms.internal.cast.C4369c0.b(r1, r4)
            r2 = 7
            r3.M3(r1, r2)
            return
    }

    @Override // Zh.a
    public java.lang.Object get() {
            r6 = this;
            B3.h r1 = new B3.h
            r1.<init>()
            Qd.b r2 = new Qd.b
            r0 = 0
            r2.<init>(r0)
            Od.a r3 = Od.e.f15019a
            if (r3 == 0) goto L25
            java.lang.Object r0 = r6.f15045a
            sa.d r0 = (p381sa.d) r0
            java.lang.Object r0 = r0.get()
            r4 = r0
            Od.m r0 = new Od.m
            Od.v r4 = (Od.v) r4
            java.lang.Object r6 = r6.f15046b
            r5 = r6
            Zh.a r5 = (Zh.a) r5
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L25:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r0 = "Cannot return null from a non-@Nullable @Provides method"
            r6.<init>(r0)
            throw r6
    }
}
