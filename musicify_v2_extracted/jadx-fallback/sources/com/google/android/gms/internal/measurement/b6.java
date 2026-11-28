package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b6 extends com.google.android.gms.internal.measurement.AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f53694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.Z5 f53695e;

    public b6(com.google.android.gms.internal.measurement.Z5 r1, boolean r2, boolean r3) {
            r0 = this;
            r0.f53695e = r1
            java.lang.String r1 = "log"
            r0.<init>(r1)
            r0.f53693c = r2
            r0.f53694d = r3
            return
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(com.google.android.gms.internal.measurement.C4646m2 r13, java.util.List<com.google.android.gms.internal.measurement.InterfaceC4671q> r14) {
            r12 = this;
            java.lang.String r0 = "log"
            r1 = 1
            com.google.android.gms.internal.measurement.C4735z1.j(r1, r0, r14)
            int r0 = r14.size()
            com.google.android.gms.internal.measurement.x r2 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            r3 = 0
            com.google.android.gms.internal.measurement.Z5 r4 = r12.f53695e
            if (r0 != r1) goto L2f
            Ji.d r5 = r4.f53673c
            com.google.android.gms.internal.measurement.a6 r6 = com.google.android.gms.internal.measurement.a6.zzc
            java.lang.Object r14 = r14.get(r3)
            com.google.android.gms.internal.measurement.q r14 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r14
            com.google.android.gms.internal.measurement.C r0 = r13.f53817b
            com.google.android.gms.internal.measurement.q r13 = r0.a(r13, r14)
            java.lang.String r7 = r13.e()
            java.util.List r8 = java.util.Collections.EMPTY_LIST
            boolean r9 = r12.f53693c
            boolean r10 = r12.f53694d
            r5.e(r6, r7, r8, r9, r10)
            return r2
        L2f:
            java.lang.Object r0 = r14.get(r3)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r3 = r13.f53817b
            com.google.android.gms.internal.measurement.q r0 = r3.a(r13, r0)
            java.lang.Double r0 = r0.d()
            double r5 = r0.doubleValue()
            int r0 = com.google.android.gms.internal.measurement.C4735z1.i(r5)
            r3 = 5
            r5 = 2
            if (r0 == r5) goto L60
            r6 = 3
            if (r0 == r6) goto L5d
            if (r0 == r3) goto L5a
            r6 = 6
            if (r0 == r6) goto L57
            com.google.android.gms.internal.measurement.a6 r0 = com.google.android.gms.internal.measurement.a6.zzc
        L55:
            r7 = r0
            goto L63
        L57:
            com.google.android.gms.internal.measurement.a6 r0 = com.google.android.gms.internal.measurement.a6.zzb
            goto L55
        L5a:
            com.google.android.gms.internal.measurement.a6 r0 = com.google.android.gms.internal.measurement.a6.zze
            goto L55
        L5d:
            com.google.android.gms.internal.measurement.a6 r0 = com.google.android.gms.internal.measurement.a6.zza
            goto L55
        L60:
            com.google.android.gms.internal.measurement.a6 r0 = com.google.android.gms.internal.measurement.a6.zzd
            goto L55
        L63:
            java.lang.Object r0 = r14.get(r1)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r13.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r13, r0)
            java.lang.String r8 = r0.e()
            int r0 = r14.size()
            if (r0 != r5) goto L85
            Ji.d r6 = r4.f53673c
            java.util.List r9 = java.util.Collections.EMPTY_LIST
            boolean r10 = r12.f53693c
            boolean r11 = r12.f53694d
            r6.e(r7, r8, r9, r10, r11)
            return r2
        L85:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L8a:
            int r0 = r14.size()
            int r0 = java.lang.Math.min(r0, r3)
            if (r5 >= r0) goto Laa
            java.lang.Object r0 = r14.get(r5)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r13.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r13, r0)
            java.lang.String r0 = r0.e()
            r9.add(r0)
            int r5 = r5 + 1
            goto L8a
        Laa:
            Ji.d r6 = r4.f53673c
            boolean r10 = r12.f53693c
            boolean r11 = r12.f53694d
            r6.e(r7, r8, r9, r10, r11)
            return r2
    }
}
