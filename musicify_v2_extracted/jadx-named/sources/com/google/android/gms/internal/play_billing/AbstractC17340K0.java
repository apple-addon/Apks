package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.AbstractC17332I0;
import com.google.android.gms.internal.play_billing.AbstractC17340K0;
import java.io.IOException;
import p118F9.C1364j;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17340K0<MessageType extends AbstractC17340K0<MessageType, BuilderType>, BuilderType extends AbstractC17332I0<MessageType, BuilderType>> implements InterfaceC17345L1 {
    protected transient int zza = 0;

    /* JADX INFO: renamed from: b */
    public final byte[] m21833b() {
        try {
            AbstractC17479p1 abstractC17479p1 = (AbstractC17479p1) this;
            int iMo21849p = abstractC17479p1.mo21849p();
            byte[] bArr = new byte[iMo21849p];
            C17387W0 c17387w0 = new C17387W0(bArr, iMo21849p);
            abstractC17479p1.mo21847a(c17387w0);
            c17387w0.m21967a();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(C1364j.m2297c("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public int mo21834c(InterfaceC17376T1 interfaceC17376T1) {
        throw null;
    }
}
