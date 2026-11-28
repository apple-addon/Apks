package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4787l2 {
    public static int a(java.lang.String r8) {
            int r0 = r8.length()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L13
            char r3 = r8.charAt(r2)
            r4 = 128(0x80, float:1.8E-43)
            if (r3 >= r4) goto L13
            int r2 = r2 + 1
            goto L6
        L13:
            r3 = r0
        L14:
            if (r2 >= r0) goto L7a
            char r4 = r8.charAt(r2)
            r5 = 2048(0x800, float:2.87E-42)
            if (r4 >= r5) goto L26
            int r4 = 127 - r4
            int r4 = r4 >>> 31
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L14
        L26:
            int r4 = com.google.android.gms.internal.play_billing.C4799o2.f54154a     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
            int r4 = r8.length()     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
        L2c:
            if (r2 >= r4) goto L70
            char r6 = r8.charAt(r2)     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
            if (r6 >= r5) goto L3a
            int r6 = 127 - r6
            int r6 = r6 >>> 31
            int r1 = r1 + r6
            goto L6d
        L3a:
            int r1 = r1 + 2
            r7 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r7) goto L6d
            r7 = 57343(0xdfff, float:8.0355E-41)
            if (r6 > r7) goto L6d
            int r6 = java.lang.Character.codePointAt(r8, r2)     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
            r7 = 65536(0x10000, float:9.1835E-41)
            if (r6 < r7) goto L51
            int r2 = r2 + 1
            goto L6d
        L51:
            com.google.android.gms.internal.play_billing.n2 r0 = new com.google.android.gms.internal.play_billing.n2     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
            java.lang.String r3 = "Unpaired surrogate at index "
            r1.<init>(r3)     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
            r1.append(r2)     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
            java.lang.String r2 = " of "
            r1.append(r2)     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
            r1.append(r4)     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
            java.lang.String r1 = r1.toString()     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
            r0.<init>(r1)     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
            throw r0     // Catch: com.google.android.gms.internal.play_billing.C4795n2 -> L72
        L6d:
            int r2 = r2 + 1
            goto L2c
        L70:
            int r3 = r3 + r1
            goto L7a
        L72:
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r8 = r8.getBytes(r0)
            int r8 = r8.length
            return r8
        L7a:
            if (r3 < r0) goto L7d
            return r3
        L7d:
            long r0 = (long) r3
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "UTF-8 length does not fit in int: "
            r2.<init>(r3)
            r3 = 4294967296(0x100000000, double:2.121995791E-314)
            long r0 = r0 + r3
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r8.<init>(r0)
            throw r8
    }
}
