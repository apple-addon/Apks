package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.firebase.messaging.Constants;
import ne.C20856m;
import ve.BinderC23744b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16959E0 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f54867e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16945C0 f54868f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16959E0(C16945C0 c16945c0, String str) {
        super(true);
        this.f54867e = str;
        this.f54868f = c16945c0;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() throws RemoteException {
        InterfaceC17188k0 interfaceC17188k0 = this.f54868f.f54844h;
        C20856m.m27427h(interfaceC17188k0);
        interfaceC17188k0.setUserProperty(Constants.ScionAnalytics.ORIGIN_FCM, Constants.ScionAnalytics.USER_PROPERTY_FIREBASE_LAST_NOTIFICATION, new BinderC23744b(this.f54867e), true, this.f54845a);
    }
}
