package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4527w extends com.google.android.gms.internal.cast.K6 implements com.google.android.gms.internal.cast.j7 {
    private static final com.google.android.gms.internal.cast.C4527w zzg = null;
    private com.google.android.gms.internal.cast.P6 zzb;
    private com.google.android.gms.internal.cast.P6 zzd;
    private com.google.android.gms.internal.cast.P6 zze;
    private com.google.android.gms.internal.cast.P6 zzf;

    static {
            com.google.android.gms.internal.cast.w r0 = new com.google.android.gms.internal.cast.w
            r0.<init>()
            com.google.android.gms.internal.cast.C4527w.zzg = r0
            java.lang.Class<com.google.android.gms.internal.cast.w> r1 = com.google.android.gms.internal.cast.C4527w.class
            com.google.android.gms.internal.cast.K6.j(r1, r0)
            return
    }

    public C4527w() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.cast.p7 r0 = com.google.android.gms.internal.cast.p7.f53245e
            r1.zzb = r0
            r1.zzd = r0
            r1.zze = r0
            r1.zzf = r0
            return
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final java.lang.Object l(int r9, com.google.android.gms.internal.cast.K6 r10) {
            r8 = this;
            int r9 = r9 + (-1)
            if (r9 == 0) goto L41
            r8 = 2
            if (r9 == r8) goto L23
            r8 = 3
            if (r9 == r8) goto L1d
            r8 = 4
            if (r9 == r8) goto L15
            r8 = 5
            if (r9 != r8) goto L13
            com.google.android.gms.internal.cast.w r8 = com.google.android.gms.internal.cast.C4527w.zzg
            return r8
        L13:
            r8 = 0
            throw r8
        L15:
            com.google.android.gms.internal.cast.v r8 = new com.google.android.gms.internal.cast.v
            com.google.android.gms.internal.cast.w r9 = com.google.android.gms.internal.cast.C4527w.zzg
            r8.<init>(r9)
            return r8
        L1d:
            com.google.android.gms.internal.cast.w r8 = new com.google.android.gms.internal.cast.w
            r8.<init>()
            return r8
        L23:
            java.lang.String r4 = "zze"
            java.lang.Class<com.google.android.gms.internal.cast.u> r5 = com.google.android.gms.internal.cast.C4511u.class
            java.lang.String r0 = "zzb"
            java.lang.Class<com.google.android.gms.internal.cast.u> r1 = com.google.android.gms.internal.cast.C4511u.class
            java.lang.String r2 = "zzd"
            java.lang.Class<com.google.android.gms.internal.cast.q> r3 = com.google.android.gms.internal.cast.C4480q.class
            java.lang.String r6 = "zzf"
            java.lang.Class<com.google.android.gms.internal.cast.q> r7 = com.google.android.gms.internal.cast.C4480q.class
            java.lang.Object[] r8 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7}
            com.google.android.gms.internal.cast.w r9 = com.google.android.gms.internal.cast.C4527w.zzg
            com.google.android.gms.internal.cast.q7 r10 = new com.google.android.gms.internal.cast.q7
            java.lang.String r0 = "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b"
            r10.<init>(r9, r0, r8)
            return r10
        L41:
            r8 = 1
            java.lang.Byte r8 = java.lang.Byte.valueOf(r8)
            return r8
    }
}
