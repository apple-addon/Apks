package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 extends com.google.android.gms.internal.play_billing.AbstractC4802p1 implements com.google.android.gms.internal.play_billing.M1 {
    private static final com.google.android.gms.internal.play_billing.A0 zzb = null;
    private com.google.android.gms.internal.play_billing.InterfaceC4821u1 zzd;

    static {
            com.google.android.gms.internal.play_billing.A0 r0 = new com.google.android.gms.internal.play_billing.A0
            r0.<init>()
            com.google.android.gms.internal.play_billing.A0.zzb = r0
            java.lang.Class<com.google.android.gms.internal.play_billing.A0> r1 = com.google.android.gms.internal.play_billing.A0.class
            com.google.android.gms.internal.play_billing.AbstractC4802p1.e(r1, r0)
            return
    }

    public A0() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.play_billing.R1 r0 = com.google.android.gms.internal.play_billing.R1.f54024e
            r1.zzd = r0
            return
    }

    public static com.google.android.gms.internal.play_billing.C4840z0 t() {
            com.google.android.gms.internal.play_billing.A0 r0 = com.google.android.gms.internal.play_billing.A0.zzb
            com.google.android.gms.internal.play_billing.l1 r0 = r0.j()
            com.google.android.gms.internal.play_billing.z0 r0 = (com.google.android.gms.internal.play_billing.C4840z0) r0
            return r0
    }

    public static void u(com.google.android.gms.internal.play_billing.A0 r7, java.util.ArrayList r8) {
            com.google.android.gms.internal.play_billing.u1 r0 = r7.zzd
            boolean r1 = r0.c()
            if (r1 != 0) goto L13
            int r1 = r0.size()
            int r1 = r1 + r1
            com.google.android.gms.internal.play_billing.u1 r0 = r0.p(r1)
            r7.zzd = r0
        L13:
            com.google.android.gms.internal.play_billing.u1 r7 = r7.zzd
            int r0 = r8.size()
            boolean r1 = r7 instanceof java.util.ArrayList
            if (r1 == 0) goto L29
            r1 = r7
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r2 = r7.size()
            int r2 = r2 + r0
            r1.ensureCapacity(r2)
            goto L5b
        L29:
            boolean r1 = r7 instanceof com.google.android.gms.internal.play_billing.R1
            if (r1 == 0) goto L5b
            r1 = r7
            com.google.android.gms.internal.play_billing.R1 r1 = (com.google.android.gms.internal.play_billing.R1) r1
            r2 = r7
            com.google.android.gms.internal.play_billing.R1 r2 = (com.google.android.gms.internal.play_billing.R1) r2
            int r2 = r2.f54026c
            int r2 = r2 + r0
            java.lang.Object[] r0 = r1.f54025b
            int r0 = r0.length
            if (r2 > r0) goto L3c
            goto L5b
        L3c:
            r3 = 10
            if (r0 == 0) goto L53
        L40:
            if (r0 >= r2) goto L4a
            r4 = 3
            r5 = 2
            r6 = 1
            int r0 = J3.C1346k.a(r0, r4, r5, r6, r3)
            goto L40
        L4a:
            java.lang.Object[] r2 = r1.f54025b
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r2, r0)
            r1.f54025b = r0
            goto L5b
        L53:
            int r0 = java.lang.Math.max(r2, r3)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1.f54025b = r0
        L5b:
            int r0 = r7.size()
            int r1 = r8.size()
            r2 = 0
        L64:
            if (r2 >= r1) goto L91
            java.lang.Object r3 = r8.get(r2)
            if (r3 != 0) goto L8b
            int r8 = r7.size()
            int r8 = r8 - r0
            java.lang.String r1 = "Element at index "
            java.lang.String r2 = " is null."
            java.lang.String r8 = J3.C1358q.d(r8, r1, r2)
            int r1 = r7.size()
        L7d:
            int r1 = r1 + (-1)
            if (r1 < r0) goto L85
            r7.remove(r1)
            goto L7d
        L85:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            r7.<init>(r8)
            throw r7
        L8b:
            r7.add(r3)
            int r2 = r2 + 1
            goto L64
        L91:
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final java.lang.Object i(int r3) {
            r2 = this;
            int r3 = r3 + (-1)
            if (r3 == 0) goto L35
            r2 = 2
            if (r3 == r2) goto L23
            r2 = 3
            if (r3 == r2) goto L1d
            r2 = 4
            if (r3 == r2) goto L15
            r2 = 5
            if (r3 != r2) goto L13
            com.google.android.gms.internal.play_billing.A0 r2 = com.google.android.gms.internal.play_billing.A0.zzb
            return r2
        L13:
            r2 = 0
            throw r2
        L15:
            com.google.android.gms.internal.play_billing.z0 r2 = new com.google.android.gms.internal.play_billing.z0
            com.google.android.gms.internal.play_billing.A0 r3 = com.google.android.gms.internal.play_billing.A0.zzb
            r2.<init>(r3)
            return r2
        L1d:
            com.google.android.gms.internal.play_billing.A0 r2 = new com.google.android.gms.internal.play_billing.A0
            r2.<init>()
            return r2
        L23:
            java.lang.String r2 = "zzd"
            java.lang.Class<com.google.android.gms.internal.play_billing.y0> r3 = com.google.android.gms.internal.play_billing.C4836y0.class
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            com.google.android.gms.internal.play_billing.A0 r3 = com.google.android.gms.internal.play_billing.A0.zzb
            com.google.android.gms.internal.play_billing.S1 r0 = new com.google.android.gms.internal.play_billing.S1
            java.lang.String r1 = "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b"
            r0.<init>(r3, r1, r2)
            return r0
        L35:
            r2 = 1
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
    }
}
