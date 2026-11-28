package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f53446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0 f53447f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H0(C0 c10, Bundle bundle) {
        super(true);
        this.f53446e = bundle;
        this.f53447f = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = this.f53447f.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.setConditionalUserProperty(this.f53446e, this.f53404a);
    }
}
