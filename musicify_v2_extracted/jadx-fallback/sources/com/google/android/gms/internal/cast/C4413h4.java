package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4413h4 extends com.google.android.gms.internal.cast.K6 implements com.google.android.gms.internal.cast.j7 {
    private static final com.google.android.gms.internal.cast.C4413h4 zzh = null;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg;

    static {
            com.google.android.gms.internal.cast.h4 r0 = new com.google.android.gms.internal.cast.h4
            r0.<init>()
            com.google.android.gms.internal.cast.C4413h4.zzh = r0
            java.lang.Class<com.google.android.gms.internal.cast.h4> r1 = com.google.android.gms.internal.cast.C4413h4.class
            com.google.android.gms.internal.cast.K6.j(r1, r0)
            return
    }

    public C4413h4() {
            r1 = this;
            r1.<init>()
            r0 = 2
            r1.zzg = r0
            return
    }

    @Override // com.google.android.gms.internal.cast.K6
    public final java.lang.Object l(int r7, com.google.android.gms.internal.cast.K6 r8) {
            r6 = this;
            int r7 = r7 + (-1)
            if (r7 == 0) goto L44
            r0 = 2
            if (r7 == r0) goto L2a
            r0 = 3
            if (r7 == r0) goto L24
            r0 = 4
            if (r7 == r0) goto L1c
            r0 = 5
            if (r7 == r0) goto L19
            if (r8 != 0) goto L14
            r7 = 0
            goto L15
        L14:
            r7 = 1
        L15:
            r6.zzg = r7
            r6 = 0
            return r6
        L19:
            com.google.android.gms.internal.cast.h4 r6 = com.google.android.gms.internal.cast.C4413h4.zzh
            return r6
        L1c:
            com.google.android.gms.internal.cast.g4 r6 = new com.google.android.gms.internal.cast.g4
            com.google.android.gms.internal.cast.h4 r7 = com.google.android.gms.internal.cast.C4413h4.zzh
            r6.<init>(r7)
            return r6
        L24:
            com.google.android.gms.internal.cast.h4 r6 = new com.google.android.gms.internal.cast.h4
            r6.<init>()
            return r6
        L2a:
            com.google.android.gms.internal.cast.d2 r2 = com.google.android.gms.internal.cast.C4379d2.f53113a
            com.google.android.gms.internal.cast.O2 r5 = com.google.android.gms.internal.cast.O2.f52962a
            java.lang.String r3 = "zze"
            java.lang.String r4 = "zzf"
            java.lang.String r0 = "zzb"
            java.lang.String r1 = "zzd"
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5}
            com.google.android.gms.internal.cast.h4 r7 = com.google.android.gms.internal.cast.C4413h4.zzh
            com.google.android.gms.internal.cast.q7 r8 = new com.google.android.gms.internal.cast.q7
            java.lang.String r0 = "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002"
            r8.<init>(r7, r0, r6)
            return r8
        L44:
            byte r6 = r6.zzg
            java.lang.Byte r6 = java.lang.Byte.valueOf(r6)
            return r6
    }
}
