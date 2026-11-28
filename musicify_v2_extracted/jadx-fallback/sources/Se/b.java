package Se;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p227ke.a.AbstractC0741a {
    @Override // p227ke.a.AbstractC0741a
    public final ke.a.f b(android.content.Context r8, android.os.Looper r9, p283ne.C5529d r10, java.lang.Object r11, ke.g.a r12, ke.g.b r13) {
            r7 = this;
            Se.a r11 = (Se.a) r11
            Te.a r0 = new Te.a
            r10.getClass()
            java.lang.Integer r7 = r10.f65974h
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r11 = "com.google.android.gms.signin.internal.clientRequestedAccount"
            android.accounts.Account r1 = r10.f65967a
            r4.putParcelable(r11, r1)
            if (r7 == 0) goto L20
            java.lang.String r11 = "com.google.android.gms.common.internal.ClientSettings.sessionId"
            int r7 = r7.intValue()
            r4.putInt(r11, r7)
        L20:
            java.lang.String r7 = "com.google.android.gms.signin.internal.offlineAccessRequested"
            r11 = 0
            r4.putBoolean(r7, r11)
            java.lang.String r7 = "com.google.android.gms.signin.internal.idTokenRequested"
            r4.putBoolean(r7, r11)
            java.lang.String r7 = "com.google.android.gms.signin.internal.serverClientId"
            r1 = 0
            r4.putString(r7, r1)
            java.lang.String r7 = "com.google.android.gms.signin.internal.usePromptModeForAuthCode"
            r2 = 1
            r4.putBoolean(r7, r2)
            java.lang.String r7 = "com.google.android.gms.signin.internal.forceCodeForRefreshToken"
            r4.putBoolean(r7, r11)
            java.lang.String r7 = "com.google.android.gms.signin.internal.hostedDomain"
            r4.putString(r7, r1)
            java.lang.String r7 = "com.google.android.gms.signin.internal.logSessionId"
            r4.putString(r7, r1)
            java.lang.String r7 = "com.google.android.gms.signin.internal.waitForAccessTokenRefresh"
            r4.putBoolean(r7, r11)
            r1 = r8
            r2 = r9
            r3 = r10
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }
}
