package com.google.android.gms.internal.cast;

import com.google.android.gms.internal.cast.AbstractC4423i6;
import com.google.android.gms.internal.cast.AbstractC4431j6;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.j6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4431j6<MessageType extends com.google.android.gms.internal.cast.AbstractC4431j6<MessageType, BuilderType>, BuilderType extends com.google.android.gms.internal.cast.AbstractC4423i6<MessageType, BuilderType>> implements com.google.android.gms.internal.cast.i7 {
    protected int zza;

    public AbstractC4431j6() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.zza = r0
            return
    }

    public static void e(java.util.ArrayList r7, java.util.List r8) {
            r0 = 1
            java.nio.charset.Charset r1 = com.google.android.gms.internal.cast.Q6.f52973a
            int r1 = r7.size()
            boolean r2 = r8 instanceof java.util.ArrayList
            if (r2 == 0) goto L17
            r2 = r8
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r3 = r8.size()
            int r3 = r3 + r1
            r2.ensureCapacity(r3)
            goto L48
        L17:
            boolean r2 = r8 instanceof com.google.android.gms.internal.cast.p7
            if (r2 == 0) goto L48
            r2 = r8
            com.google.android.gms.internal.cast.p7 r2 = (com.google.android.gms.internal.cast.p7) r2
            r3 = r8
            com.google.android.gms.internal.cast.p7 r3 = (com.google.android.gms.internal.cast.p7) r3
            int r3 = r3.f53247c
            int r3 = r3 + r1
            java.lang.Object[] r1 = r2.f53246b
            int r1 = r1.length
            if (r3 > r1) goto L2a
            goto L48
        L2a:
            r4 = 10
            if (r1 == 0) goto L40
        L2e:
            if (r1 >= r3) goto L37
            r5 = 3
            r6 = 2
            int r1 = J3.C1346k.a(r1, r5, r6, r0, r4)
            goto L2e
        L37:
            java.lang.Object[] r3 = r2.f53246b
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r3, r1)
            r2.f53246b = r1
            goto L48
        L40:
            int r1 = java.lang.Math.max(r3, r4)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2.f53246b = r1
        L48:
            int r1 = r8.size()
            int r2 = r7.size()
            r3 = 0
        L51:
            if (r3 >= r2) goto L95
            java.lang.Object r4 = r7.get(r3)
            if (r4 != 0) goto L90
            int r7 = r8.size()
            int r7 = r7 - r1
            java.lang.String r0 = java.lang.String.valueOf(r7)
            int r0 = r0.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r0 = r0 + 26
            r2.<init>(r0)
            java.lang.String r0 = "Element at index "
            r2.append(r0)
            r2.append(r7)
            java.lang.String r7 = " is null."
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            int r0 = r8.size()
        L82:
            int r0 = r0 + (-1)
            if (r0 < r1) goto L8a
            r8.remove(r0)
            goto L82
        L8a:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            r8.<init>(r7)
            throw r8
        L90:
            r8.add(r4)
            int r3 = r3 + r0
            goto L51
        L95:
            return
    }

    @Override // com.google.android.gms.internal.cast.i7
    public final com.google.android.gms.internal.cast.C4494r6 c() {
            r5 = this;
            r0 = r5
            com.google.android.gms.internal.cast.K6 r0 = (com.google.android.gms.internal.cast.K6) r0     // Catch: java.io.IOException -> L20
            int r1 = r0.a()     // Catch: java.io.IOException -> L20
            com.google.android.gms.internal.cast.r6 r2 = com.google.android.gms.internal.cast.AbstractC4502s6.f53286b     // Catch: java.io.IOException -> L20
            byte[] r2 = new byte[r1]     // Catch: java.io.IOException -> L20
            java.util.logging.Logger r3 = com.google.android.gms.internal.cast.AbstractC4526v6.f53347d     // Catch: java.io.IOException -> L20
            com.google.android.gms.internal.cast.t6 r3 = new com.google.android.gms.internal.cast.t6     // Catch: java.io.IOException -> L20
            r3.<init>(r2, r1)     // Catch: java.io.IOException -> L20
            r0.h(r3)     // Catch: java.io.IOException -> L20
            int r0 = r3.f53322h     // Catch: java.io.IOException -> L20
            int r1 = r1 - r0
            if (r1 != 0) goto L22
            com.google.android.gms.internal.cast.r6 r0 = new com.google.android.gms.internal.cast.r6     // Catch: java.io.IOException -> L20
            r0.<init>(r2)     // Catch: java.io.IOException -> L20
            return r0
        L20:
            r0 = move-exception
            goto L2a
        L22:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> L20
            java.lang.String r1 = "Did not write as much data as expected."
            r0.<init>(r1)     // Catch: java.io.IOException -> L20
            throw r0     // Catch: java.io.IOException -> L20
        L2a:
            java.lang.Class r5 = r5.getClass()
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r5 = r5.getName()
            int r2 = r5.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = r2 + 72
            r3.<init>(r2)
            java.lang.String r2 = "Serializing "
            java.lang.String r4 = " to a ByteString threw an IOException (should never happen)."
            java.lang.String r5 = F9.k.c(r3, r2, r5, r4)
            r1.<init>(r5, r0)
            throw r1
    }

    public int d(com.google.android.gms.internal.cast.r7 r1) {
            r0 = this;
            r0 = 0
            throw r0
    }
}
