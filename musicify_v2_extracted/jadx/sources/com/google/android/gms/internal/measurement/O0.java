package com.google.android.gms.internal.measurement;

import Re.RunnableC1989u3;
import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RunnableC1989u3 f53573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0 f53574f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(C0 c10, RunnableC1989u3 runnableC1989u3) {
        super(true);
        this.f53573e = runnableC1989u3;
        this.f53574f = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = this.f53574f.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.retrieveAndUploadBatches(new N0(this.f53573e));
    }
}
