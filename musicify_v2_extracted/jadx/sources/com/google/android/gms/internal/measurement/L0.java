package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f53545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0 f53546f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(C0 c10, String str) {
        super(true);
        this.f53545e = str;
        this.f53546f = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = this.f53546f.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.endAdUnitExposure(this.f53545e, this.f53405b);
    }
}
