package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BinderC4637l0 f53582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0 f53583f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q0(C0 c10, BinderC4637l0 binderC4637l0) {
        super(true);
        this.f53582e = binderC4637l0;
        this.f53583f = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = this.f53583f.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.getGmpAppId(this.f53582e);
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void b() {
        this.f53582e.o(null);
    }
}
