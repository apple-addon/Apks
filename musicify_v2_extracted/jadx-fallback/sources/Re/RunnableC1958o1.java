package Re;

/* JADX INFO: renamed from: Re.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1958o1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.G f18033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f18034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.V0 f18035c;

    public RunnableC1958o1(Re.V0 r1, Re.G r2, Re.k4 r3) {
            r0 = this;
            r0.<init>()
            r0.f18033a = r2
            r0.f18034b = r3
            r0.f18035c = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r12 = this;
            Re.V0 r0 = r12.f18035c
            r0.getClass()
            Re.G r1 = r12.f18033a
            java.lang.String r2 = r1.f17259a
            java.lang.String r3 = "_cmp"
            boolean r2 = r3.equals(r2)
            Re.c4 r3 = r0.f17654f
            if (r2 == 0) goto L53
            Re.F r2 = r1.f17260b
            if (r2 == 0) goto L53
            android.os.Bundle r2 = r2.f17241a
            int r4 = r2.size()
            if (r4 != 0) goto L20
            goto L53
        L20:
            java.lang.String r4 = "_cis"
            java.lang.String r2 = r2.getString(r4)
            java.lang.String r4 = "referrer broadcast"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L36
            java.lang.String r4 = "referrer API"
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L53
        L36:
            Re.m0 r2 = r3.j()
            java.lang.String r4 = r1.toString()
            Re.o0 r2 = r2.f17996x
            java.lang.String r5 = "Event has been filtered "
            r2.a(r4, r5)
            Re.G r6 = new Re.G
            java.lang.String r9 = r1.f17261c
            long r10 = r1.f17262d
            java.lang.String r7 = "_cmpx"
            Re.F r8 = r1.f17260b
            r6.<init>(r7, r8, r9, r10)
            r1 = r6
        L53:
            java.lang.String r2 = r1.f17259a
            Re.G0 r4 = r3.f17756a
            Re.j4 r5 = r3.f17768g
            Re.c4.t(r4)
            Re.k4 r12 = r12.f18034b
            java.lang.String r6 = r12.f17942a
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 == 0) goto L68
            goto L14f
        L68:
            F.a r4 = r4.f17268h
            java.lang.Object r4 = r4.get(r6)
            com.google.android.gms.internal.measurement.t1 r4 = (com.google.android.gms.internal.measurement.C4693t1) r4
            if (r4 != 0) goto L74
            goto L14f
        L74:
            int r4 = r4.t()
            if (r4 == 0) goto L14f
            Re.m0 r4 = r3.j()
            Re.o0 r4 = r4.f17987H
            java.lang.String r6 = "EES config found for"
            java.lang.String r7 = r12.f17942a
            r4.a(r7, r6)
            Re.G0 r4 = r3.f17756a
            Re.c4.t(r4)
            boolean r6 = android.text.TextUtils.isEmpty(r7)
            if (r6 == 0) goto L94
            r4 = 0
            goto L9c
        L94:
            Re.J0 r4 = r4.f17270k
            java.lang.Object r4 = r4.c(r7)
            com.google.android.gms.internal.measurement.A r4 = (com.google.android.gms.internal.measurement.A) r4
        L9c:
            if (r4 != 0) goto Lad
            Re.m0 r2 = r3.j()
            java.lang.String r3 = "EES not loaded for"
            Re.o0 r2 = r2.f17987H
            r2.a(r7, r3)
            r0.O3(r1, r12)
            return
        Lad:
            Re.c4.t(r5)     // Catch: com.google.android.gms.internal.measurement.Y -> Ld2
            Re.F r6 = r1.f17260b     // Catch: com.google.android.gms.internal.measurement.Y -> Ld2
            android.os.Bundle r6 = r6.b0()     // Catch: com.google.android.gms.internal.measurement.Y -> Ld2
            r7 = 1
            java.util.HashMap r6 = Re.j4.C(r6, r7)     // Catch: com.google.android.gms.internal.measurement.Y -> Ld2
            java.lang.String[] r7 = Re.D1.f17222d     // Catch: com.google.android.gms.internal.measurement.Y -> Ld2
            java.lang.String[] r8 = Re.D1.f17220b     // Catch: com.google.android.gms.internal.measurement.Y -> Ld2
            java.lang.String r7 = P0.o.q(r2, r7, r8)     // Catch: com.google.android.gms.internal.measurement.Y -> Ld2
            if (r7 != 0) goto Lc6
            r7 = r2
        Lc6:
            com.google.android.gms.internal.measurement.e r8 = new com.google.android.gms.internal.measurement.e     // Catch: com.google.android.gms.internal.measurement.Y -> Ld2
            long r9 = r1.f17262d     // Catch: com.google.android.gms.internal.measurement.Y -> Ld2
            r8.<init>(r7, r9, r6)     // Catch: com.google.android.gms.internal.measurement.Y -> Ld2
            boolean r6 = r4.b(r8)     // Catch: com.google.android.gms.internal.measurement.Y -> Ld2
            goto Le0
        Ld2:
            Re.m0 r6 = r3.j()
            java.lang.String r7 = "EES error. appId, eventName"
            java.lang.String r8 = r12.f17944b
            Re.o0 r6 = r6.f17991f
            r6.c(r7, r8, r2)
            r6 = 0
        Le0:
            if (r6 != 0) goto Lf1
            Re.m0 r3 = r3.j()
            Re.o0 r3 = r3.f17987H
            java.lang.String r4 = "EES was not applied to event"
            r3.a(r2, r4)
            r0.O3(r1, r12)
            goto L14e
        Lf1:
            com.google.android.gms.internal.measurement.d r6 = r4.f53381c
            com.google.android.gms.internal.measurement.e r7 = r6.f53708b
            com.google.android.gms.internal.measurement.e r6 = r6.f53707a
            boolean r6 = r7.equals(r6)
            com.google.android.gms.internal.measurement.d r7 = r4.f53381c
            if (r6 != 0) goto L117
            Re.m0 r1 = r3.j()
            java.lang.String r6 = "EES edited event"
            Re.o0 r1 = r1.f17987H
            r1.a(r2, r6)
            Re.c4.t(r5)
            com.google.android.gms.internal.measurement.e r1 = r7.f53708b
            Re.G r1 = Re.j4.r(r1)
            r0.O3(r1, r12)
            goto L11a
        L117:
            r0.O3(r1, r12)
        L11a:
            com.google.android.gms.internal.measurement.d r1 = r4.f53381c
            java.util.ArrayList r1 = r1.f53709c
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L14e
            java.util.ArrayList r1 = r7.f53709c
            java.util.Iterator r1 = r1.iterator()
        L12a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L14e
            java.lang.Object r2 = r1.next()
            com.google.android.gms.internal.measurement.e r2 = (com.google.android.gms.internal.measurement.C4587e) r2
            Re.m0 r4 = r3.j()
            java.lang.String r6 = r2.f53717a
            Re.o0 r4 = r4.f17987H
            java.lang.String r7 = "EES logging created event"
            r4.a(r6, r7)
            Re.c4.t(r5)
            Re.G r2 = Re.j4.r(r2)
            r0.O3(r2, r12)
            goto L12a
        L14e:
            return
        L14f:
            r0.O3(r1, r12)
            return
    }
}
