package com.google.android.gms.measurement.internal;

import Re.E1;
import Re.I1;
import Re.R0;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService.b f54218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f54219b;

    public a(AppMeasurementDynamiteService appMeasurementDynamiteService, AppMeasurementDynamiteService.b bVar) {
        this.f54218a = bVar;
        this.f54219b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I1 i10 = this.f54219b.f54212f.f17574M;
        R0.e(i10);
        AppMeasurementDynamiteService.b bVar = this.f54218a;
        i10.g();
        i10.n();
        E1 e10 = i10.f17426d;
        if (bVar != e10) {
            C5538m.j("EventInterceptor already set.", e10 == null);
        }
        i10.f17426d = bVar;
    }
}
