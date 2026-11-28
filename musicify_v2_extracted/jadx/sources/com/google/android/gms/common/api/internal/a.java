package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import ke.a.b;
import p227ke.k;
import p245le.InterfaceC5398c;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<R extends k, A extends ke.a.b> extends BasePendingResult<R> implements InterfaceC5398c<R> {
    public abstract void l(A a10) throws RemoteException;

    public final void m(Status status) {
        C5538m.a("Failed result must not be success", !status.a0());
        a(d(status));
    }
}
