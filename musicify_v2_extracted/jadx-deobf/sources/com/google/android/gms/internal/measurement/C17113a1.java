package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17113a1 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bundle f55122e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Activity f55123f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C16945C0.c f55124g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17113a1(C16945C0.c cVar, Bundle bundle, Activity activity) {
        super(true);
        this.f55122e = bundle;
        this.f55123f = activity;
        this.f55124g = cVar;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        Bundle bundle;
        if (this.f55122e != null) {
            bundle = new Bundle();
            if (this.f55122e.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.f55122e.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        InterfaceC17188k0 interfaceC17188k0 = C16945C0.this.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.onActivityCreatedByScionActivityInfo(C16931A0.m20731a0(this.f55123f), bundle, this.f54846b);
    }
}
