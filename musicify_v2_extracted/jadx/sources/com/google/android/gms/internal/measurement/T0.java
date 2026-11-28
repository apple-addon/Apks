package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f53600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f53601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f53602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BinderC4637l0 f53603h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0 f53604j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T0(C0 c10, String str, String str2, boolean z10, BinderC4637l0 binderC4637l0) {
        super(true);
        this.f53600e = str;
        this.f53601f = str2;
        this.f53602g = z10;
        this.f53603h = binderC4637l0;
        this.f53604j = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = this.f53604j.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.getUserProperties(this.f53600e, this.f53601f, this.f53602g, this.f53603h);
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void b() {
        this.f53603h.o(null);
    }
}
