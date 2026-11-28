package ne;

import android.app.PendingIntent;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import je.C19512b;
import p118F9.C1361g;

/* JADX INFO: renamed from: ne.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20822P {

    /* JADX INFO: renamed from: a */
    public static final Uri f67575a = new Uri.Builder().scheme(GetTracksResponseConstants.RESPONSE_KEY_CONTENT).authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a */
    public static Intent m27393a(Context context, C20837c0 c20837c0) throws C20820N {
        Bundle bundleCall;
        String str = c20837c0.f67621a;
        Intent intent = null;
        if (str == null) {
            return new Intent().setComponent(null);
        }
        if (c20837c0.f67623c) {
            Bundle bundleM2291d = C1361g.m2291d("serviceActionBundleKey", str);
            try {
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f67575a);
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    throw new RemoteException("Failed to acquire ContentProviderClient");
                }
                try {
                    bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call("serviceIntentCall", null, bundleM2291d);
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    if (bundleCall != null) {
                        Intent intent2 = (Intent) bundleCall.getParcelable("serviceResponseIntentKey");
                        if (intent2 != null) {
                            intent = intent2;
                        } else {
                            PendingIntent pendingIntent = (PendingIntent) bundleCall.getParcelable("serviceMissingResolutionIntentKey");
                            if (pendingIntent != null) {
                                new StringBuilder(str.length() + 72);
                                throw new C20820N(new C19512b(25, pendingIntent, null));
                            }
                        }
                    }
                    if (intent == null) {
                        "Dynamic lookup for intent failed for action: ".concat(str);
                    }
                } catch (Throwable th2) {
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    throw th2;
                }
            } catch (RemoteException | IllegalArgumentException e10) {
                "Dynamic intent resolution failed: ".concat(e10.toString());
                bundleCall = null;
            }
        }
        return intent == null ? new Intent(str).setPackage(c20837c0.f67622b) : intent;
    }
}
