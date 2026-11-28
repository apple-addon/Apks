package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.I0;
import com.google.android.gms.internal.play_billing.K0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class K0<MessageType extends com.google.android.gms.internal.play_billing.K0<MessageType, BuilderType>, BuilderType extends com.google.android.gms.internal.play_billing.I0<MessageType, BuilderType>> implements com.google.android.gms.internal.play_billing.L1 {
    protected transient int zza;

    public K0() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.zza = r0
            return
    }

    public final byte[] b() {
            r4 = this;
            r0 = r4
            com.google.android.gms.internal.play_billing.p1 r0 = (com.google.android.gms.internal.play_billing.AbstractC4802p1) r0     // Catch: java.io.IOException -> L15
            int r1 = r0.p()     // Catch: java.io.IOException -> L15
            byte[] r2 = new byte[r1]     // Catch: java.io.IOException -> L15
            com.google.android.gms.internal.play_billing.W0 r3 = new com.google.android.gms.internal.play_billing.W0     // Catch: java.io.IOException -> L15
            r3.<init>(r2, r1)     // Catch: java.io.IOException -> L15
            r0.a(r3)     // Catch: java.io.IOException -> L15
            r3.a()     // Catch: java.io.IOException -> L15
            return r2
        L15:
            r0 = move-exception
            java.lang.Class r4 = r4.getClass()
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r4 = r4.getName()
            java.lang.String r2 = "Serializing "
            java.lang.String r3 = " to a byte array threw an IOException (should never happen)."
            java.lang.String r4 = F9.j.c(r2, r4, r3)
            r1.<init>(r4, r0)
            throw r1
    }

    public int c(com.google.android.gms.internal.play_billing.T1 r1) {
            r0 = this;
            r0 = 0
            throw r0
    }
}
