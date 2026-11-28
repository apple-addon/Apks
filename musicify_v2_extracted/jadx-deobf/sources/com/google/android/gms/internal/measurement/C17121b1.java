package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17121b1 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Activity f55132e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16945C0.c f55133f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17121b1(C16945C0.c cVar, Activity activity) {
        super(true);
        this.f55132e = activity;
        this.f55133f = cVar;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        InterfaceC17188k0 interfaceC17188k0 = C16945C0.this.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.onActivityResumedByScionActivityInfo(C16931A0.m20731a0(this.f55132e), this.f54846b);
    }
}
