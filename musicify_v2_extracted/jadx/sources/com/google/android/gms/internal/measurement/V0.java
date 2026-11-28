package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BinderC4637l0 f53619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0 f53620f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V0(C0 c10, BinderC4637l0 binderC4637l0) {
        super(true);
        this.f53619e = binderC4637l0;
        this.f53620f = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = this.f53620f.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.getCurrentScreenClass(this.f53619e);
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void b() {
        this.f53619e.o(null);
    }
}
