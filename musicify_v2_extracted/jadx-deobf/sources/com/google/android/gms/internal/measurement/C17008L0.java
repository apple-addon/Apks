package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17008L0 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f54988e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16945C0 f54989f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17008L0(C16945C0 c16945c0, String str) {
        super(true);
        this.f54988e = str;
        this.f54989f = c16945c0;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        InterfaceC17188k0 interfaceC17188k0 = this.f54989f.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.endAdUnitExposure(this.f54988e, this.f54846b);
    }
}
