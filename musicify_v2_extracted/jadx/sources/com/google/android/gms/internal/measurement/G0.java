package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f53439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f53440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f53441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0 f53442h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(C0 c10, String str, String str2, Bundle bundle) {
        super(true);
        this.f53439e = str;
        this.f53440f = str2;
        this.f53441g = bundle;
        this.f53442h = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = this.f53442h.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.clearConditionalUserProperty(this.f53439e, this.f53440f, this.f53441g);
    }
}
