package com.google.android.gms.measurement.internal;

import ne.C20856m;
import p371Re.C5155I1;
import p371Re.C5198R0;
import p371Re.InterfaceC5135E1;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC17529a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AppMeasurementDynamiteService.C17528b f55663a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f55664b;

    public RunnableC17529a(AppMeasurementDynamiteService appMeasurementDynamiteService, AppMeasurementDynamiteService.C17528b c17528b) {
        this.f55663a = c17528b;
        this.f55664b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5155I1 c5155i1 = this.f55664b.f55657f.f17802M;
        C5198R0.m7582e(c5155i1);
        AppMeasurementDynamiteService.C17528b c17528b = this.f55663a;
        c5155i1.mo7517g();
        c5155i1.m7749n();
        InterfaceC5135E1 interfaceC5135E1 = c5155i1.f17649d;
        if (c17528b != interfaceC5135E1) {
            C20856m.m27429j("EventInterceptor already set.", interfaceC5135E1 == null);
        }
        c5155i1.f17649d = c17528b;
    }
}
