package com.apple.android.music.commerce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\n \u001b*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0014\u0010!\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0014\u0010\"\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u0014\u0010#\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u0014\u0010$\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010\u001dR\u0014\u0010&\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010\u001dR\u0014\u0010'\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010\u001dR\u0014\u0010(\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010\u001dR\u0014\u0010)\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010\u001dR\u0014\u0010*\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010\u001dR\u0018\u0010+\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R$\u0010-\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001d\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u001dR\u0018\u00103\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u001dR\u0018\u00104\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010\u001dR\u0018\u00105\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010\u001d¨\u00066"}, d2 = {"Lcom/apple/android/music/commerce/SonosViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "parseArguments", "(Landroid/os/Bundle;)V", "", "isSuccess", "", "url", "Landroid/content/Intent;", "getSonosResponseIntent", "(ZLjava/lang/String;)Landroid/content/Intent;", "errorMessage", "getErrorIntent", "(Ljava/lang/String;)Landroid/content/Intent;", "Landroid/net/Uri;", "uri", "getSuccessIntent", "(Landroid/net/Uri;)Landroid/content/Intent;", "token", "Lcom/apple/android/music/commerce/model/TpTokenResponse;", "getTpToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "PARAM_CALLBACK_ACTION", "PARAM_CALLBACK_URL", "PARAM_ENCRYPTED_HOUSEHOLD_ID", "PARAM_AUTH_TOKEN", "PARAM_URL_DECRYPT", "PARAM_STATE", "PARAM_HOUSEHOLD_ID", "EXTRA_CALLBACK_PATH", "EXTRA_AUTHTOKEN", "EXTRA_DECRYPT", "EXTRA_KEY", "EXTRA_NICKNAME", "EXTRA_ERROR_MESSAGE", "intent", "Landroid/content/Intent;", "callbackURL", "getCallbackURL", "()Ljava/lang/String;", "setCallbackURL", "(Ljava/lang/String;)V", "householdId", "encryptedHouseholdId", "state", "appUrlDecrypt", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SonosViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final java.lang.String EXTRA_AUTHTOKEN;
    private final java.lang.String EXTRA_CALLBACK_PATH;
    private final java.lang.String EXTRA_DECRYPT;
    private final java.lang.String EXTRA_ERROR_MESSAGE;
    private final java.lang.String EXTRA_KEY;
    private final java.lang.String EXTRA_NICKNAME;
    private final java.lang.String PARAM_AUTH_TOKEN;
    private final java.lang.String PARAM_CALLBACK_ACTION;
    private final java.lang.String PARAM_CALLBACK_URL;
    private final java.lang.String PARAM_ENCRYPTED_HOUSEHOLD_ID;
    private final java.lang.String PARAM_HOUSEHOLD_ID;
    private final java.lang.String PARAM_STATE;
    private final java.lang.String PARAM_URL_DECRYPT;
    private final java.lang.String TAG;
    private java.lang.String appUrlDecrypt;
    private java.lang.String callbackURL;
    private java.lang.String encryptedHouseholdId;
    private java.lang.String householdId;
    private android.content.Intent intent;
    private java.lang.String state;

    public SonosViewModel() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "SonosViewModel"
            r1.TAG = r0
            java.lang.String r0 = "action"
            r1.PARAM_CALLBACK_ACTION = r0
            java.lang.String r0 = "callbackUrl"
            r1.PARAM_CALLBACK_URL = r0
            java.lang.String r0 = "encryptedHouseholdId"
            r1.PARAM_ENCRYPTED_HOUSEHOLD_ID = r0
            java.lang.String r0 = "authToken"
            r1.PARAM_AUTH_TOKEN = r0
            java.lang.String r0 = "appUrlDecrypt"
            r1.PARAM_URL_DECRYPT = r0
            java.lang.String r0 = "state"
            r1.PARAM_STATE = r0
            java.lang.String r0 = "householdId"
            r1.PARAM_HOUSEHOLD_ID = r0
            java.lang.String r0 = "com.sonos.MusicServicesWizard.extras.callbackPath"
            r1.EXTRA_CALLBACK_PATH = r0
            java.lang.String r0 = "com.sonos.MusicServicesWizard.extras.authToken"
            r1.EXTRA_AUTHTOKEN = r0
            java.lang.String r0 = "com.sonos.MusicServicesWizard.extras.appUrlDecrypt"
            r1.EXTRA_DECRYPT = r0
            java.lang.String r0 = "com.sonos.MusicServicesWizard.extras.key"
            r1.EXTRA_KEY = r0
            java.lang.String r0 = "com.sonos.MusicServicesWizard.extras.nickname"
            r1.EXTRA_NICKNAME = r0
            java.lang.String r0 = "com.sonos.MusicServicesWizard.extras.errorMessage"
            r1.EXTRA_ERROR_MESSAGE = r0
            return
    }

    public final java.lang.String getCallbackURL() {
            r0 = this;
            java.lang.String r0 = r0.callbackURL
            return r0
    }

    public final android.content.Intent getErrorIntent(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r4, r0)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = r3.EXTRA_CALLBACK_PATH
            java.lang.String r2 = r3.callbackURL
            r0.putExtra(r1, r2)
            java.lang.String r1 = r3.EXTRA_ERROR_MESSAGE
            r0.putExtra(r1, r4)
            java.lang.String r3 = r3.EXTRA_AUTHTOKEN
            java.lang.String r4 = ""
            r0.putExtra(r3, r4)
            return r0
    }

    public final android.content.Intent getSonosResponseIntent(boolean r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "url"
            kotlin.jvm.internal.l.g(r4, r1)
            if (r3 == 0) goto L37
            android.net.Uri r3 = android.net.Uri.parse(r4)
            java.util.Set r4 = r3.getQueryParameterNames()     // Catch: java.io.UnsupportedEncodingException -> L32
            java.util.Objects.toString(r4)     // Catch: java.io.UnsupportedEncodingException -> L32
            java.lang.String r4 = r2.PARAM_AUTH_TOKEN     // Catch: java.io.UnsupportedEncodingException -> L32
            java.lang.String r4 = r3.getQueryParameter(r4)     // Catch: java.io.UnsupportedEncodingException -> L32
            if (r4 == 0) goto L2d
            java.lang.String r4 = r2.PARAM_STATE     // Catch: java.io.UnsupportedEncodingException -> L32
            java.lang.String r4 = r3.getQueryParameter(r4)     // Catch: java.io.UnsupportedEncodingException -> L32
            java.lang.String r4 = android.net.Uri.encode(r4)     // Catch: java.io.UnsupportedEncodingException -> L32
            r2.state = r4     // Catch: java.io.UnsupportedEncodingException -> L32
            android.content.Intent r2 = r2.getSuccessIntent(r3)     // Catch: java.io.UnsupportedEncodingException -> L32
            return r2
        L2d:
            android.content.Intent r2 = r2.getErrorIntent(r0)     // Catch: java.io.UnsupportedEncodingException -> L32
            return r2
        L32:
            android.content.Intent r2 = r2.getErrorIntent(r0)
            return r2
        L37:
            java.lang.String r3 = "Sonos Error - error message was null"
            android.content.Intent r2 = r2.getErrorIntent(r3)
            return r2
    }

    public final android.content.Intent getSuccessIntent(android.net.Uri r4) {
            r3 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r4, r0)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = r3.callbackURL
            java.lang.String r2 = r3.EXTRA_CALLBACK_PATH
            r0.putExtra(r2, r1)
            java.lang.String r1 = r3.PARAM_AUTH_TOKEN
            java.lang.String r1 = r4.getQueryParameter(r1)
            java.lang.String r2 = "UTF-8"
            java.lang.String r1 = java.net.URLDecoder.decode(r1, r2)
            java.lang.String r2 = r3.EXTRA_AUTHTOKEN
            r0.putExtra(r2, r1)
            java.lang.String r1 = r3.PARAM_URL_DECRYPT
            java.lang.String r4 = r4.getQueryParameter(r1)
            java.lang.String r1 = r3.EXTRA_DECRYPT
            if (r4 != 0) goto L2e
            java.lang.String r4 = "1"
        L2e:
            r0.putExtra(r1, r4)
            java.lang.String r3 = r3.EXTRA_NICKNAME
            lb.b r4 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r4 = r4.a()
            r1 = 1
            r2 = 0
            java.lang.String r4 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.DefaultImpls.userName$default(r4, r2, r1, r2)
            r0.putExtra(r3, r4)
            return r0
    }

    public final android.content.Intent getSuccessIntent(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "token"
            kotlin.jvm.internal.l.g(r4, r0)
            android.content.Intent r0 = r3.intent
            if (r0 != 0) goto Le
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
        Le:
            java.lang.String r1 = r3.EXTRA_CALLBACK_PATH
            java.lang.String r2 = r3.callbackURL
            r0.putExtra(r1, r2)
            java.lang.String r1 = r3.EXTRA_AUTHTOKEN
            r0.putExtra(r1, r4)
            java.lang.String r4 = r3.EXTRA_DECRYPT
            java.lang.String r1 = r3.appUrlDecrypt
            if (r1 == 0) goto L21
            goto L23
        L21:
            java.lang.String r1 = "1"
        L23:
            r0.putExtra(r4, r1)
            java.lang.String r3 = r3.EXTRA_NICKNAME
            lb.b r4 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r4 = r4.a()
            r1 = 1
            r2 = 0
            java.lang.String r4 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.DefaultImpls.userName$default(r4, r2, r1, r2)
            r0.putExtra(r3, r4)
            return r0
    }

    public final java.lang.Object getTpToken(kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.TpTokenResponse> r5) {
            r4 = this;
            java.lang.String r0 = r4.householdId
            r1 = 0
            if (r0 == 0) goto L4f
            java.lang.String r0 = r4.encryptedHouseholdId
            if (r0 != 0) goto La
            goto L4f
        La:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r2 = com.apple.android.music.utils.C4153i.v(r2)
            J7.b.f9237c = r2
            java.lang.Class<J7.b> r2 = J7.b.class
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            vi.d r2 = r3.b(r2)
            monitor-enter(r2)
            J7.b r3 = J7.b.f9238d     // Catch: java.lang.Throwable -> L2f
            if (r3 != 0) goto L31
            J7.b r3 = new J7.b     // Catch: java.lang.Throwable -> L2f
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L2f
            J7.b.f9238d = r3     // Catch: java.lang.Throwable -> L2f
            goto L31
        L2f:
            r4 = move-exception
            goto L4d
        L31:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r2)
            J7.b r0 = J7.b.f9238d
            if (r0 == 0) goto L47
            java.lang.String r1 = r4.householdId
            kotlin.jvm.internal.l.d(r1)
            java.lang.String r4 = r4.encryptedHouseholdId
            kotlin.jvm.internal.l.d(r4)
            java.lang.Object r4 = r0.getTpToken(r1, r4, r5)
            return r4
        L47:
            java.lang.String r4 = "INSTANCE"
            kotlin.jvm.internal.l.m(r4)
            throw r1
        L4d:
            monitor-exit(r2)
            throw r4
        L4f:
            return r1
    }

    public final void parseArguments(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "request_params"
            java.io.Serializable r2 = r2.getSerializable(r0)
            boolean r0 = r2 instanceof java.util.HashMap
            if (r0 == 0) goto L12
            java.util.HashMap r2 = (java.util.HashMap) r2
            goto L13
        L12:
            r2 = 0
        L13:
            if (r2 == 0) goto L33
            java.lang.String r0 = r1.PARAM_CALLBACK_URL
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.callbackURL = r0
            java.lang.String r0 = r1.PARAM_HOUSEHOLD_ID
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.householdId = r0
            java.lang.String r0 = r1.PARAM_ENCRYPTED_HOUSEHOLD_ID
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            r1.encryptedHouseholdId = r2
        L33:
            return
    }

    public final void setCallbackURL(java.lang.String r1) {
            r0 = this;
            r0.callbackURL = r1
            return
    }
}
