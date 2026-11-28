package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Exception f53627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0 f53628f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(C0 c10, Exception exc) {
        super(false);
        this.f53627e = exc;
        this.f53628f = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = this.f53628f.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.logHealthData(5, "Error with data collection. Data lost.", new p441ve.b(this.f53627e), new p441ve.b(null), new p441ve.b(null));
    }
}
