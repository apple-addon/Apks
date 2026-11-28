package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import p283ne.C5538m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4603g1 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f53750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BinderC4637l0 f53751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0.c f53752g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4603g1(C0.c cVar, Activity activity, BinderC4637l0 binderC4637l0) {
        super(true);
        this.f53750e = activity;
        this.f53751f = binderC4637l0;
        this.f53752g = cVar;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = C0.this.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.onActivitySaveInstanceStateByScionActivityInfo(A0.a0(this.f53750e), this.f53751f, this.f53405b);
    }
}
