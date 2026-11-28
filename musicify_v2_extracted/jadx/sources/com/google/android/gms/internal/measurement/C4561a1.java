package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4561a1 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f53678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f53679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0.c f53680g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4561a1(C0.c cVar, Bundle bundle, Activity activity) {
        super(true);
        this.f53678e = bundle;
        this.f53679f = activity;
        this.f53680g = cVar;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        Bundle bundle;
        if (this.f53678e != null) {
            bundle = new Bundle();
            if (this.f53678e.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.f53678e.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        InterfaceC4630k0 interfaceC4630k0 = C0.this.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.onActivityCreatedByScionActivityInfo(A0.a0(this.f53679f), bundle, this.f53405b);
    }
}
