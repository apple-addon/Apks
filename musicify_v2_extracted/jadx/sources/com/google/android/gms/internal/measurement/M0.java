package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f53553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0 f53554f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(C0 c10, String str) {
        super(true);
        this.f53553e = str;
        this.f53554f = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = this.f53554f.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.beginAdUnitExposure(this.f53553e, this.f53405b);
    }
}
