package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f53453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f53454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BinderC4637l0 f53455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0 f53456h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(C0 c10, String str, String str2, BinderC4637l0 binderC4637l0) {
        super(true);
        this.f53453e = str;
        this.f53454f = str2;
        this.f53455g = binderC4637l0;
        this.f53456h = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = this.f53456h.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.getConditionalUserProperties(this.f53453e, this.f53454f, this.f53455g);
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void b() {
        this.f53455g.o(null);
    }
}
