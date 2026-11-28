package com.apple.android.music.commerce.jsinterface.account;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PrimaryAccount {
    private static final java.lang.String TAG = "PrimaryAccount";

    public PrimaryAccount(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            return
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getAppleId() {
            r0 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L13
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            java.lang.String r0 = r0.userEmail()
            return r0
        L13:
            java.lang.String r0 = ""
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getDsId() {
            r2 = this;
            boolean r2 = A.b.g()
            if (r2 == 0) goto L1b
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            long r0 = r2.dsid()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            return r2
        L1b:
            java.lang.String r2 = "0"
            return r2
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getFirstName() {
            r0 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L17
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            java.lang.String r0 = r0.userFirstName()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        L17:
            java.lang.String r0 = ""
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getLastName() {
            r0 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L17
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            java.lang.String r0 = r0.userLastName()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        L17:
            java.lang.String r0 = ""
            return r0
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getUserName() {
            r1 = this;
            boolean r1 = A.b.g()
            if (r1 == 0) goto L1f
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            lb.b r0 = D1.v.e()
            java.lang.String r0 = r0.k()
            java.lang.String r1 = r1.userName(r0)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            return r1
        L1f:
            java.lang.String r1 = ""
            return r1
    }
}
