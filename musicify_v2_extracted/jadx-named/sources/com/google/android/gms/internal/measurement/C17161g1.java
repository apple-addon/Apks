package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17161g1 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Activity f55194e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ BinderC17195l0 f55195f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C16945C0.c f55196g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17161g1(C16945C0.c cVar, Activity activity, BinderC17195l0 binderC17195l0) {
        super(true);
        this.f55194e = activity;
        this.f55195f = binderC17195l0;
        this.f55196g = cVar;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        InterfaceC17188k0 interfaceC17188k0 = C16945C0.this.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.onActivitySaveInstanceStateByScionActivityInfo(C16931A0.m20731a0(this.f55194e), this.f55195f, this.f54846b);
    }
}
