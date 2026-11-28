package com.apple.android.music.commerce;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9159b0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.model.TpTokenResponse;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.android.exoplayer2.C16311C;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p199J7.C2850b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\n \u001b*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0014\u0010!\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0014\u0010\"\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u0014\u0010#\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u0014\u0010$\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010\u001dR\u0014\u0010&\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010\u001dR\u0014\u0010'\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010\u001dR\u0014\u0010(\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010\u001dR\u0014\u0010)\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010\u001dR\u0014\u0010*\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010\u001dR\u0018\u0010+\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R$\u0010-\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001d\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u001dR\u0018\u00103\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u001dR\u0018\u00104\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010\u001dR\u0018\u00105\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010\u001d¨\u00066"}, m26487d2 = {"Lcom/apple/android/music/commerce/SonosViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "parseArguments", "(Landroid/os/Bundle;)V", "", "isSuccess", "", "url", "Landroid/content/Intent;", "getSonosResponseIntent", "(ZLjava/lang/String;)Landroid/content/Intent;", "errorMessage", "getErrorIntent", "(Ljava/lang/String;)Landroid/content/Intent;", "Landroid/net/Uri;", "uri", "getSuccessIntent", "(Landroid/net/Uri;)Landroid/content/Intent;", MVPDLinkQueryParameters.TOKEN, "Lcom/apple/android/music/commerce/model/TpTokenResponse;", "getTpToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "PARAM_CALLBACK_ACTION", "PARAM_CALLBACK_URL", "PARAM_ENCRYPTED_HOUSEHOLD_ID", "PARAM_AUTH_TOKEN", "PARAM_URL_DECRYPT", "PARAM_STATE", "PARAM_HOUSEHOLD_ID", "EXTRA_CALLBACK_PATH", "EXTRA_AUTHTOKEN", "EXTRA_DECRYPT", "EXTRA_KEY", "EXTRA_NICKNAME", "EXTRA_ERROR_MESSAGE", "intent", "Landroid/content/Intent;", "callbackURL", "getCallbackURL", "()Ljava/lang/String;", "setCallbackURL", "(Ljava/lang/String;)V", "householdId", "encryptedHouseholdId", "state", "appUrlDecrypt", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SonosViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private String appUrlDecrypt;
    private String callbackURL;
    private String encryptedHouseholdId;
    private String householdId;
    private Intent intent;
    private String state;
    private final String TAG = "SonosViewModel";
    private final String PARAM_CALLBACK_ACTION = "action";
    private final String PARAM_CALLBACK_URL = "callbackUrl";
    private final String PARAM_ENCRYPTED_HOUSEHOLD_ID = "encryptedHouseholdId";
    private final String PARAM_AUTH_TOKEN = "authToken";
    private final String PARAM_URL_DECRYPT = "appUrlDecrypt";
    private final String PARAM_STATE = "state";
    private final String PARAM_HOUSEHOLD_ID = "householdId";
    private final String EXTRA_CALLBACK_PATH = "com.sonos.MusicServicesWizard.extras.callbackPath";
    private final String EXTRA_AUTHTOKEN = "com.sonos.MusicServicesWizard.extras.authToken";
    private final String EXTRA_DECRYPT = "com.sonos.MusicServicesWizard.extras.appUrlDecrypt";
    private final String EXTRA_KEY = "com.sonos.MusicServicesWizard.extras.key";
    private final String EXTRA_NICKNAME = "com.sonos.MusicServicesWizard.extras.nickname";
    private final String EXTRA_ERROR_MESSAGE = "com.sonos.MusicServicesWizard.extras.errorMessage";

    public final String getCallbackURL() {
        return this.callbackURL;
    }

    public final Intent getErrorIntent(String errorMessage) {
        C19981l.m26525g(errorMessage, "errorMessage");
        Intent intent = new Intent();
        intent.putExtra(this.EXTRA_CALLBACK_PATH, this.callbackURL);
        intent.putExtra(this.EXTRA_ERROR_MESSAGE, errorMessage);
        intent.putExtra(this.EXTRA_AUTHTOKEN, "");
        return intent;
    }

    public final Intent getSonosResponseIntent(boolean isSuccess, String url) {
        C19981l.m26525g(url, "url");
        if (!isSuccess) {
            return getErrorIntent("Sonos Error - error message was null");
        }
        Uri uri = Uri.parse(url);
        try {
            Objects.toString(uri.getQueryParameterNames());
            if (uri.getQueryParameter(this.PARAM_AUTH_TOKEN) == null) {
                return getErrorIntent("");
            }
            this.state = Uri.encode(uri.getQueryParameter(this.PARAM_STATE));
            return getSuccessIntent(uri);
        } catch (UnsupportedEncodingException unused) {
            return getErrorIntent("");
        }
    }

    public final Intent getSuccessIntent(Uri uri) throws UnsupportedEncodingException {
        C19981l.m26525g(uri, "uri");
        Intent intent = new Intent();
        intent.putExtra(this.EXTRA_CALLBACK_PATH, this.callbackURL);
        intent.putExtra(this.EXTRA_AUTHTOKEN, URLDecoder.decode(uri.getQueryParameter(this.PARAM_AUTH_TOKEN), C16311C.UTF8_NAME));
        String queryParameter = uri.getQueryParameter(this.PARAM_URL_DECRYPT);
        String str = this.EXTRA_DECRYPT;
        if (queryParameter == null) {
            queryParameter = "1";
        }
        intent.putExtra(str, queryParameter);
        intent.putExtra(this.EXTRA_NICKNAME, AccountStoreInterface.DefaultImpls.userName$default(C0767v.m1394e().m26791a(), null, 1, null));
        return intent;
    }

    public final Object getTpToken(Continuation<? super TpTokenResponse> continuation) {
        if (this.householdId == null || this.encryptedHouseholdId == null) {
            return null;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        C2850b.f9349c = C15564i.m19439v(AppleMusicApplication.C10541a.m15193a());
        synchronized (C19965G.f64588a.mo26494b(C2850b.class)) {
            try {
                if (C2850b.f9350d == null) {
                    C2850b.f9350d = new C2850b(contextM15193a);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C2850b c2850b = C2850b.f9350d;
        if (c2850b == null) {
            C19981l.m26531m("INSTANCE");
            throw null;
        }
        String str = this.householdId;
        C19981l.m26522d(str);
        String str2 = this.encryptedHouseholdId;
        C19981l.m26522d(str2);
        return c2850b.getTpToken(str, str2, continuation);
    }

    public final void parseArguments(Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        Serializable serializable = bundle.getSerializable("request_params");
        HashMap map = serializable instanceof HashMap ? (HashMap) serializable : null;
        if (map != null) {
            this.callbackURL = (String) map.get(this.PARAM_CALLBACK_URL);
            this.householdId = (String) map.get(this.PARAM_HOUSEHOLD_ID);
            this.encryptedHouseholdId = (String) map.get(this.PARAM_ENCRYPTED_HOUSEHOLD_ID);
        }
    }

    public final void setCallbackURL(String str) {
        this.callbackURL = str;
    }

    public final Intent getSuccessIntent(String token) {
        C19981l.m26525g(token, "token");
        Intent intent = this.intent;
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra(this.EXTRA_CALLBACK_PATH, this.callbackURL);
        intent.putExtra(this.EXTRA_AUTHTOKEN, token);
        String str = this.EXTRA_DECRYPT;
        String str2 = this.appUrlDecrypt;
        if (str2 == null) {
            str2 = "1";
        }
        intent.putExtra(str, str2);
        intent.putExtra(this.EXTRA_NICKNAME, AccountStoreInterface.DefaultImpls.userName$default(C0767v.m1394e().m26791a(), null, 1, null));
        return intent;
    }
}
