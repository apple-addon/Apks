package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16994J0 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C16931A0 f54901e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f54902f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f54903g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C16945C0 f54904h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16994J0(C16945C0 c16945c0, C16931A0 c16931a0, String str, String str2) {
        super(true);
        this.f54901e = c16931a0;
        this.f54902f = str;
        this.f54903g = str2;
        this.f54904h = c16945c0;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        InterfaceC17188k0 interfaceC17188k0 = this.f54904h.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.setCurrentScreenByScionActivityInfo(this.f54901e, this.f54902f, this.f54903g, this.f54845a);
    }
}
