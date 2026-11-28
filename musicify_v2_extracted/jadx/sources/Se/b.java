package Se;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import p227ke.g;
import p283ne.C5529d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p227ke.a.AbstractC0741a {
    @Override // p227ke.a.AbstractC0741a
    public final ke.a.f b(Context context, Looper looper, C5529d c5529d, Object obj, g.a aVar, g.b bVar) {
        c5529d.getClass();
        Integer num = c5529d.f65974h;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c5529d.f65967a);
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
        return new Te.a(context, looper, c5529d, bundle, aVar, bVar);
    }
}
