package p391Se;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import ke.AbstractC19926g;
import ke.C19920a;
import ne.C20838d;
import p412Te.C6447a;

/* JADX INFO: renamed from: Se.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6195b extends C19920a.a {
    @Override // ke.C19920a.a
    /* JADX INFO: renamed from: b */
    public final C19920a.f mo4729b(Context context, Looper looper, C20838d c20838d, Object obj, AbstractC19926g.a aVar, AbstractC19926g.b bVar) {
        c20838d.getClass();
        Integer num = c20838d.f67631h;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c20838d.f67624a);
        if (num != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return new C6447a(context, looper, c20838d, bundle, aVar, bVar);
    }
}
