package com.google.android.gms.common.api.internal;

import ke.a.b;
import p227ke.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<R extends p227ke.k, A extends ke.a.b> extends com.google.android.gms.common.api.internal.BasePendingResult<R> implements p245le.InterfaceC5398c<R> {
    public abstract void l(A r1) throws android.os.RemoteException;

    public final void m(com.google.android.gms.common.api.Status r3) {
            r2 = this;
            boolean r0 = r3.a0()
            r0 = r0 ^ 1
            java.lang.String r1 = "Failed result must not be success"
            p283ne.C5538m.a(r1, r0)
            ke.k r3 = r2.d(r3)
            r2.g(r3)
            return
    }
}
