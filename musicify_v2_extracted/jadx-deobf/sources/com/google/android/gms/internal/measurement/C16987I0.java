package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16987I0 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f54894e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f54895f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ BinderC17195l0 f54896g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C16945C0 f54897h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16987I0(C16945C0 c16945c0, String str, String str2, BinderC17195l0 binderC17195l0) {
        super(true);
        this.f54894e = str;
        this.f54895f = str2;
        this.f54896g = binderC17195l0;
        this.f54897h = c16945c0;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        InterfaceC17188k0 interfaceC17188k0 = this.f54897h.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.getConditionalUserProperties(this.f54894e, this.f54895f, this.f54896g);
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: b */
    public final void mo20750b() {
        this.f54896g.mo21572o(null);
    }
}
