package com.apple.mediaservices.amsuikit.pageview.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0004\"\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSException;", "LFj/i;", "Lgk/y;", "userInfoSequence", "(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;", "", "httpCodeSequence", "", "TAG", "Ljava/lang/String;", "CONTINUATION_KEY_TOKEN", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UICredentialsAuthenticationTaskKt {
    private static final java.lang.String CONTINUATION_KEY_TOKEN = "com.apple.gs.ck";
    private static final java.lang.String TAG = "IdMSAuthenticationTask";

    public static /* synthetic */ java.lang.Integer a(gk.y r0) {
            java.lang.Integer r0 = httpCodeSequence$lambda$2(r0)
            return r0
    }

    public static final /* synthetic */ Fj.i access$httpCodeSequence(com.apple.mediaservices.amskit.AMSException r0) {
            Fj.i r0 = httpCodeSequence(r0)
            return r0
    }

    public static /* synthetic */ gk.y b(com.apple.mediaservices.amskit.AMSException r0) {
            gk.y r0 = userInfoSequence$lambda$1(r0)
            return r0
    }

    private static final Fj.i<java.lang.Integer> httpCodeSequence(com.apple.mediaservices.amskit.AMSException r2) {
            Fj.i r2 = userInfoSequence(r2)
            I.V0 r0 = new I.V0
            r1 = 6
            r0.<init>(r1)
            Fj.e r2 = Fj.t.I(r2, r0)
            return r2
    }

    private static final java.lang.Integer httpCodeSequence$lambda$2(gk.y r3) {
            java.lang.String r0 = "httpCode"
            java.lang.String r1 = "userInfo"
            kotlin.jvm.internal.l.g(r3, r1)
            r1 = 0
            java.lang.Object r2 = r3.get(r0)     // Catch: java.lang.IllegalArgumentException -> L26
            gk.l r2 = (gk.l) r2     // Catch: java.lang.IllegalArgumentException -> L26
            if (r2 != 0) goto L11
            return r1
        L11:
            java.lang.Object r3 = r3.get(r0)     // Catch: java.lang.IllegalArgumentException -> L26
            gk.l r3 = (gk.l) r3     // Catch: java.lang.IllegalArgumentException -> L26
            if (r3 == 0) goto L26
            gk.B r3 = gk.m.l(r3)     // Catch: java.lang.IllegalArgumentException -> L26
            int r3 = gk.m.h(r3)     // Catch: java.lang.IllegalArgumentException -> L26
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.IllegalArgumentException -> L26
            return r3
        L26:
            return r1
    }

    private static final Fj.i<gk.y> userInfoSequence(com.apple.mediaservices.amskit.AMSException r2) {
            Fj.i r2 = com.apple.mediaservices.amskit.AMSExceptionKt.amsErrorsSequence(r2)
            I.U0 r0 = new I.U0
            r1 = 7
            r0.<init>(r1)
            Fj.e r2 = Fj.t.I(r2, r0)
            return r2
    }

    private static final gk.y userInfoSequence$lambda$1(com.apple.mediaservices.amskit.AMSException r2) {
            r0 = 0
            if (r2 == 0) goto L1b
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r2.userInfo
            if (r2 == 0) goto L1b
            r1 = 1
            java.lang.String r2 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r2, r0, r1, r0)
            if (r2 == 0) goto L1b
            gk.c$a r1 = gk.AbstractC5005c.f58899d
            gk.l r2 = r1.e(r2)
            if (r2 == 0) goto L1b
            gk.y r2 = gk.m.k(r2)
            return r2
        L1b:
            return r0
    }
}
