package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import ke.C19920a;
import ke.C19920a.b;
import ke.InterfaceC19930k;
import ne.C20856m;
import p750le.InterfaceC20356c;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16481a<R extends InterfaceC19930k, A extends C19920a.b> extends BasePendingResult<R> implements InterfaceC20356c<R> {
    /* JADX INFO: renamed from: l */
    public abstract void mo11019l(A a10) throws RemoteException;

    /* JADX INFO: renamed from: m */
    public final void m20353m(Status status) {
        C20856m.m27420a("Failed result must not be success", !status.m20342a0());
        m20344a(mo11018d(status));
    }
}
