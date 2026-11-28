package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum O2 extends java.lang.Enum<com.google.android.gms.internal.measurement.O2> implements com.google.android.gms.internal.measurement.InterfaceC4730y3 {
    public static final com.google.android.gms.internal.measurement.O2 zza = null;
    public static final com.google.android.gms.internal.measurement.O2 zzb = null;
    public static final com.google.android.gms.internal.measurement.O2 zzc = null;
    public static final com.google.android.gms.internal.measurement.O2 zzd = null;
    private static final com.google.android.gms.internal.measurement.O2 zze = null;
    private static final /* synthetic */ com.google.android.gms.internal.measurement.O2[] zzf = null;
    private final int zzg;

    static {
            com.google.android.gms.internal.measurement.O2 r0 = new com.google.android.gms.internal.measurement.O2
            java.lang.String r1 = "PURPOSE_RESTRICTION_NOT_ALLOWED"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.google.android.gms.internal.measurement.O2.zza = r0
            com.google.android.gms.internal.measurement.O2 r1 = new com.google.android.gms.internal.measurement.O2
            java.lang.String r2 = "PURPOSE_RESTRICTION_REQUIRE_CONSENT"
            r3 = 1
            r1.<init>(r2, r3, r3)
            com.google.android.gms.internal.measurement.O2.zzb = r1
            com.google.android.gms.internal.measurement.O2 r2 = new com.google.android.gms.internal.measurement.O2
            java.lang.String r3 = "PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST"
            r4 = 2
            r2.<init>(r3, r4, r4)
            com.google.android.gms.internal.measurement.O2.zzc = r2
            com.google.android.gms.internal.measurement.O2 r3 = new com.google.android.gms.internal.measurement.O2
            java.lang.String r4 = "PURPOSE_RESTRICTION_UNDEFINED"
            r5 = 3
            r3.<init>(r4, r5, r5)
            com.google.android.gms.internal.measurement.O2.zzd = r3
            com.google.android.gms.internal.measurement.O2 r4 = new com.google.android.gms.internal.measurement.O2
            r5 = -1
            java.lang.String r6 = "UNRECOGNIZED"
            r7 = 4
            r4.<init>(r6, r7, r5)
            com.google.android.gms.internal.measurement.O2.zze = r4
            com.google.android.gms.internal.measurement.O2[] r0 = new com.google.android.gms.internal.measurement.O2[]{r0, r1, r2, r3, r4}
            com.google.android.gms.internal.measurement.O2.zzf = r0
            return
    }

    public O2(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.zzg = r3
            return
    }

    public static com.google.android.gms.internal.measurement.O2[] values() {
            com.google.android.gms.internal.measurement.O2[] r0 = com.google.android.gms.internal.measurement.O2.zzf
            java.lang.Object r0 = r0.clone()
            com.google.android.gms.internal.measurement.O2[] r0 = (com.google.android.gms.internal.measurement.O2[]) r0
            return r0
    }

    public final int a() {
            r1 = this;
            com.google.android.gms.internal.measurement.O2 r0 = com.google.android.gms.internal.measurement.O2.zze
            if (r1 == r0) goto L7
            int r1 = r1.zzg
            return r1
        L7:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Can't get the number of an unknown enum value."
            r1.<init>(r0)
            throw r1
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "<"
            r0.<init>(r1)
            java.lang.Class<com.google.android.gms.internal.measurement.O2> r1 = com.google.android.gms.internal.measurement.O2.class
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r2)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            com.google.android.gms.internal.measurement.O2 r1 = com.google.android.gms.internal.measurement.O2.zze
            if (r2 == r1) goto L30
            java.lang.String r1 = " number="
            r0.append(r1)
            int r1 = r2.a()
            r0.append(r1)
        L30:
            java.lang.String r1 = " name="
            r0.append(r1)
            java.lang.String r2 = r2.name()
            r0.append(r2)
            r2 = 62
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
