package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import ne.C20856m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16973G0 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f54880e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f54881f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Bundle f54882g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C16945C0 f54883h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16973G0(C16945C0 c16945c0, String str, String str2, Bundle bundle) {
        super(true);
        this.f54880e = str;
        this.f54881f = str2;
        this.f54882g = bundle;
        this.f54883h = c16945c0;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        InterfaceC17188k0 interfaceC17188k0 = this.f54883h.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.clearConditionalUserProperty(this.f54880e, this.f54881f, this.f54882g);
    }
}
