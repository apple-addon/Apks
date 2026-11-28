package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.I0;
import com.google.android.gms.internal.play_billing.K0;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class K0<MessageType extends K0<MessageType, BuilderType>, BuilderType extends I0<MessageType, BuilderType>> implements L1 {
    protected transient int zza = 0;

    public final byte[] b() {
        try {
            AbstractC4802p1 abstractC4802p1 = (AbstractC4802p1) this;
            int iP = abstractC4802p1.p();
            byte[] bArr = new byte[iP];
            W0 w10 = new W0(bArr, iP);
            abstractC4802p1.a(w10);
            w10.a();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(F9.j.c("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e10);
        }
    }

    public int c(T1 t9) {
        throw null;
    }
}
