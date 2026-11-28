package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f53663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f53664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f53665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0 f53666h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(C0 c10, String str, String str2, Bundle bundle) {
        super(true);
        this.f53663e = str;
        this.f53664f = str2;
        this.f53665g = bundle;
        this.f53666h = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        long j10 = this.f53404a;
        InterfaceC4630k0 interfaceC4630k0 = this.f53666h.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.logEvent(this.f53663e, this.f53664f, this.f53665g, true, true, j10);
    }
}
