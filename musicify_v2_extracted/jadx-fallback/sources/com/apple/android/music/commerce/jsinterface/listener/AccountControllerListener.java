package com.apple.android.music.commerce.jsinterface.listener;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface AccountControllerListener {
    java.lang.String getAppleId();

    java.lang.String getDSID();

    java.lang.String getFirstName();

    java.lang.String getLastName();

    java.lang.String getUserName();

    void onBuyRequested(java.lang.String r1, java.lang.String r2);

    void onSignInRequested(java.lang.String r1);

    void onSubscriptionRequested(java.lang.String r1);
}
