package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17063T0 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f55043e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f55044f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f55045g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ BinderC17195l0 f55046h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C16945C0 f55047j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17063T0(C16945C0 c16945c0, String str, String str2, boolean z10, BinderC17195l0 binderC17195l0) {
        super(true);
        this.f55043e = str;
        this.f55044f = str2;
        this.f55045g = z10;
        this.f55046h = binderC17195l0;
        this.f55047j = c16945c0;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        InterfaceC17188k0 interfaceC17188k0 = this.f55047j.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.getUserProperties(this.f55043e, this.f55044f, this.f55045g, this.f55046h);
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: b */
    public final void mo20750b() {
        this.f55046h.mo21572o(null);
    }
}
