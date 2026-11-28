package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.firebase.messaging.Constants;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f53426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0 f53427f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(C0 c10, String str) {
        super(true);
        this.f53426e = str;
        this.f53427f = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() throws RemoteException {
        InterfaceC4630k0 interfaceC4630k0 = this.f53427f.f53403h;
        C5538m.h(interfaceC4630k0);
        interfaceC4630k0.setUserProperty(Constants.ScionAnalytics.ORIGIN_FCM, Constants.ScionAnalytics.USER_PROPERTY_FIREBASE_LAST_NOTIFICATION, new p441ve.b(this.f53426e), true, this.f53404a);
    }
}
