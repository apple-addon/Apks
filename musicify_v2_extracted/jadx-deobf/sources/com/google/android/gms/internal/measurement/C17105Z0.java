package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17105Z0 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f55107e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f55108f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Bundle f55109g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C16945C0 f55110h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17105Z0(C16945C0 c16945c0, String str, String str2, Bundle bundle) {
        super(true);
        this.f55107e = str;
        this.f55108f = str2;
        this.f55109g = bundle;
        this.f55110h = c16945c0;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        long j10 = this.f54845a;
        InterfaceC17188k0 interfaceC17188k0 = this.f55110h.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.logEvent(this.f55107e, this.f55108f, this.f55109g, true, true, j10);
    }
}
