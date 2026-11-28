package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17091X0 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f55092e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ BinderC17195l0 f55093f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C16945C0 f55094g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17091X0(C16945C0 c16945c0, String str, BinderC17195l0 binderC17195l0) {
        super(true);
        this.f55092e = str;
        this.f55093f = binderC17195l0;
        this.f55094g = c16945c0;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        InterfaceC17188k0 interfaceC17188k0 = this.f55094g.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.getMaxUserProperties(this.f55092e, this.f55093f);
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: b */
    public final void mo20750b() {
        this.f55093f.mo21572o(null);
    }
}
