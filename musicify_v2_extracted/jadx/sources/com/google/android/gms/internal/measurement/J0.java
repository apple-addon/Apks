package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ A0 f53460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f53461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f53462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0 f53463h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(C0 c10, A0 a10, String str, String str2) {
        super(true);
        this.f53460e = a10;
        this.f53461f = str;
        this.f53462g = str2;
        this.f53463h = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = this.f53463h.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.setCurrentScreenByScionActivityInfo(this.f53460e, this.f53461f, this.f53462g, this.f53404a);
    }
}
