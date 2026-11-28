package com.apple.android.music.commerce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0014X\u0094D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/commerce/AccountCreationWebViewModel;", "Lcom/apple/android/music/commerce/WebViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "extras", "", "populateParamsFromBundle", "(Landroid/os/Bundle;)V", "", "requestUrl", "Ltb/c$a;", "getRequest", "(Ljava/lang/String;)Ltb/c$a;", "", "isIntegrityVerificationNeeded", "Z", "()Z", "accountType", "Ljava/lang/String;", "cipType", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountCreationWebViewModel extends com.apple.android.music.commerce.WebViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.commerce.AccountCreationWebViewModel.a Companion = null;
    private static final java.lang.String KEY_SIGNUP = "signup";
    private static final java.lang.String QUERY_PARAM_KEY_CONTEXT = "context";
    private static final java.lang.String QUERY_PARAM_VALUE_RAID = "restrictedEmailAndroid";
    private static final java.lang.String QUERY_PARAM_VALUE_SIMPLE_CARRIER = "simpleCarrier";
    private static final java.lang.String TAG = "AccountCreationWebViewModel";
    private java.lang.String accountType;
    private java.lang.String cipType;
    private final boolean isIntegrityVerificationNeeded;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.commerce.AccountCreationWebViewModel$a r0 = new com.apple.android.music.commerce.AccountCreationWebViewModel$a
            r0.<init>()
            com.apple.android.music.commerce.AccountCreationWebViewModel.Companion = r0
            return
    }

    public AccountCreationWebViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            r2 = 1
            r1.isIntegrityVerificationNeeded = r2
            return
    }

    @Override // com.apple.android.music.commerce.WebViewModel
    public tb.c.a getRequest(java.lang.String r4) {
            r3 = this;
            P8.a r4 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r4 = r4.a()
            java.lang.String r4 = r4.a()
            tb.c$a r0 = new tb.c$a
            r0.<init>()
            java.lang.String r1 = com.apple.android.music.commerce.AccountCreationWebViewModel.KEY_SIGNUP
            java.lang.String r2 = "keyName"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.f76189a = r1
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r0.e(r1)
            java.lang.String r1 = "guid"
            r0.g(r1, r4)
            java.lang.String r4 = r3.cipType
            if (r4 == 0) goto L2e
            java.lang.String r3 = com.apple.android.music.commerce.AccountCreationWebViewModel.QUERY_PARAM_KEY_CONTEXT
            r0.g(r3, r4)
            return r0
        L2e:
            java.lang.String r3 = r3.accountType
            if (r3 == 0) goto L42
            java.lang.String r4 = "carrier"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L42
            java.lang.String r3 = com.apple.android.music.commerce.AccountCreationWebViewModel.QUERY_PARAM_KEY_CONTEXT
            java.lang.String r4 = com.apple.android.music.commerce.AccountCreationWebViewModel.QUERY_PARAM_VALUE_SIMPLE_CARRIER
            r0.g(r3, r4)
            return r0
        L42:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r3 = com.apple.android.music.utils.C4153i.v(r3)
            if (r3 == 0) goto L55
            java.lang.String r3 = com.apple.android.music.commerce.AccountCreationWebViewModel.QUERY_PARAM_KEY_CONTEXT
            java.lang.String r4 = com.apple.android.music.commerce.AccountCreationWebViewModel.QUERY_PARAM_VALUE_RAID
            r0.g(r3, r4)
        L55:
            return r0
    }

    @Override // com.apple.android.music.commerce.WebViewModel
    public boolean isIntegrityVerificationNeeded() {
            r0 = this;
            boolean r0 = r0.isIntegrityVerificationNeeded
            return r0
    }

    @Override // com.apple.android.music.commerce.WebViewModel
    public void populateParamsFromBundle(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.l.g(r2, r0)
            super.populateParamsFromBundle(r2)
            java.lang.String r0 = "key_create_account_type"
            java.lang.String r0 = r2.getString(r0)
            r1.accountType = r0
            java.lang.String r0 = "cip_account_type"
            java.lang.String r2 = r2.getString(r0)
            r1.cipType = r2
            return
    }
}
