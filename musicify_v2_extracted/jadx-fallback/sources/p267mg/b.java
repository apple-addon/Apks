package p267mg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p267mg.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile p267mg.b f65473c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qe.a f65474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f65475b;

    public b(Qe.a r1) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f65474a = r1
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r1.<init>()
            r0.f65475b = r1
            return
    }

    @Override // p267mg.a
    public final void a(java.lang.String r7, java.lang.String r8, android.os.Bundle r9) {
            r6 = this;
            r0 = 0
            r1 = 1
            Uf.l0 r2 = p285ng.a.f66056c
            boolean r2 = r2.contains(r7)
            if (r2 == 0) goto Lc
            goto L9c
        Lc:
            Uf.l0 r2 = p285ng.a.f66055b
            boolean r2 = r2.contains(r8)
            if (r2 == 0) goto L15
            goto L29
        L15:
            Uf.l0 r2 = p285ng.a.f66057d
            int r3 = r2.f22822d
            r4 = r0
        L1a:
            if (r4 >= r3) goto L2b
            java.lang.Object r5 = r2.get(r4)
            int r4 = r4 + r1
            java.lang.String r5 = (java.lang.String) r5
            boolean r5 = r9.containsKey(r5)
            if (r5 == 0) goto L1a
        L29:
            r2 = r0
            goto L2c
        L2b:
            r2 = r1
        L2c:
            if (r2 != 0) goto L30
            goto L9c
        L30:
            java.lang.String r2 = "_cmp"
            boolean r2 = r2.equals(r8)
            if (r2 != 0) goto L3b
        L38:
            r0 = r1
            goto L9a
        L3b:
            Uf.l0 r2 = p285ng.a.f66056c
            boolean r2 = r2.contains(r7)
            if (r2 == 0) goto L44
            goto L9a
        L44:
            Uf.l0 r2 = p285ng.a.f66057d
            int r3 = r2.f22822d
            r4 = r0
        L49:
            if (r4 >= r3) goto L59
            java.lang.Object r5 = r2.get(r4)
            int r4 = r4 + r1
            java.lang.String r5 = (java.lang.String) r5
            boolean r5 = r9.containsKey(r5)
            if (r5 == 0) goto L49
            goto L9a
        L59:
            java.lang.String r2 = "_cis"
            r3 = -1
            int r4 = r7.hashCode()
            switch(r4) {
                case 101200: goto L7a;
                case 101230: goto L6f;
                case 3142703: goto L64;
                default: goto L63;
            }
        L63:
            goto L84
        L64:
            java.lang.String r4 = "fiam"
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto L6d
            goto L84
        L6d:
            r3 = 2
            goto L84
        L6f:
            java.lang.String r4 = "fdl"
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto L78
            goto L84
        L78:
            r3 = r1
            goto L84
        L7a:
            java.lang.String r4 = "fcm"
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto L83
            goto L84
        L83:
            r3 = r0
        L84:
            switch(r3) {
                case 0: goto L94;
                case 1: goto L8e;
                case 2: goto L88;
                default: goto L87;
            }
        L87:
            goto L9a
        L88:
            java.lang.String r0 = "fiam_integration"
            r9.putString(r2, r0)
            goto L38
        L8e:
            java.lang.String r0 = "fdl_integration"
            r9.putString(r2, r0)
            goto L38
        L94:
            java.lang.String r0 = "fcm_integration"
            r9.putString(r2, r0)
            goto L38
        L9a:
            if (r0 != 0) goto L9d
        L9c:
            return
        L9d:
            java.lang.String r0 = "clx"
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto Lb4
            java.lang.String r0 = "_ae"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto Lb4
            java.lang.String r0 = "_r"
            r1 = 1
            r9.putLong(r0, r1)
        Lb4:
            Qe.a r6 = r6.f65474a
            com.google.android.gms.internal.measurement.C0 r6 = r6.f15822a
            r6.getClass()
            com.google.android.gms.internal.measurement.Z0 r0 = new com.google.android.gms.internal.measurement.Z0
            r0.<init>(r6, r7, r8, r9)
            r6.b(r0)
            return
    }

    @Override // p267mg.a
    public final G4.L b(java.lang.String r4, B1.e r5) {
            r3 = this;
            Uf.l0 r0 = p285ng.a.f66056c
            boolean r0 = r0.contains(r4)
            r1 = 0
            if (r0 == 0) goto La
            goto L64
        La:
            boolean r0 = r4.isEmpty()
            java.util.concurrent.ConcurrentHashMap r2 = r3.f65475b
            if (r0 != 0) goto L1f
            boolean r0 = r2.containsKey(r4)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r2.get(r4)
            if (r0 == 0) goto L1f
            goto L64
        L1f:
            java.lang.String r0 = "fiam"
            boolean r0 = r0.equals(r4)
            Qe.a r3 = r3.f65474a
            if (r0 == 0) goto L40
            ng.c r0 = new ng.c
            r0.<init>()
            r0.f66060b = r5
            ng.b r5 = new ng.b
            r5.<init>(r0)
            r3.a(r5)
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            r0.f66059a = r3
            goto L59
        L40:
            java.lang.String r0 = "clx"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L58
            ng.e r0 = new ng.e
            r0.<init>()
            r0.f66062a = r5
            ng.d r5 = new ng.d
            r5.<init>(r0)
            r3.a(r5)
            goto L59
        L58:
            r0 = r1
        L59:
            if (r0 == 0) goto L64
            r2.put(r4, r0)
            G4.L r3 = new G4.L
            r3.<init>()
            return r3
        L64:
            return r1
    }

    @Override // p267mg.a
    public final void c(java.lang.String r3) {
            r2 = this;
            Uf.l0 r0 = p285ng.a.f66056c
            java.lang.String r1 = "fcm"
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto Lb
            return
        Lb:
            Qe.a r2 = r2.f65474a
            com.google.android.gms.internal.measurement.C0 r2 = r2.f15822a
            r2.getClass()
            com.google.android.gms.internal.measurement.E0 r0 = new com.google.android.gms.internal.measurement.E0
            r0.<init>(r2, r3)
            r2.b(r0)
            return
    }
}
