package com.apple.mediaservices.amsfacade;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fH¦@¢\u0006\u0004\b\u0010\u0010\u000bJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0004\b\u0011\u0010\u000bJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0014\u0010\u000bJ\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0004JJ\u0010\"\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0014\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\u00150\u001dH @¢\u0006\u0004\b \u0010!R&\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150#\u0012\u0004\u0012\u00020\u00150\u001d8 X \u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/apple/mediaservices/amsfacade/AmsApi;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "signIn", "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signOut", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "loginToICloud", "acceptPrivacy", "", "needsPrivacyAcceptance", "getMetricsClientId", "getMediaToken", "performHeartBeat", "performBootstrapAuthenticateTask", "", "reset", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Landroid/os/Bundle;", "signInBundle", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "onPageViewState", "performUISignIn$app_fuseRelease", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performUISignIn", "Lkotlin/Function0;", "getPageViewWrapper$app_fuseRelease", "()Loi/q;", "pageViewWrapper", "AuthType", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AmsApi implements java.lang.AutoCloseable {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "", "<init>", "(Ljava/lang/String;I)V", "Silent", "SilentPreferred", "Interactive", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum AuthType extends java.lang.Enum<com.apple.mediaservices.amsfacade.AmsApi.AuthType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amsfacade.AmsApi.AuthType[] $VALUES = null;
        public static final com.apple.mediaservices.amsfacade.AmsApi.AuthType Interactive = null;
        public static final com.apple.mediaservices.amsfacade.AmsApi.AuthType Silent = null;
        public static final com.apple.mediaservices.amsfacade.AmsApi.AuthType SilentPreferred = null;

        private static final /* synthetic */ com.apple.mediaservices.amsfacade.AmsApi.AuthType[] $values() {
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r0 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.Silent
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.SilentPreferred
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r2 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.Interactive
                com.apple.mediaservices.amsfacade.AmsApi$AuthType[] r0 = new com.apple.mediaservices.amsfacade.AmsApi.AuthType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r0 = new com.apple.mediaservices.amsfacade.AmsApi$AuthType
                java.lang.String r1 = "Silent"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.mediaservices.amsfacade.AmsApi.AuthType.Silent = r0
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r0 = new com.apple.mediaservices.amsfacade.AmsApi$AuthType
                java.lang.String r1 = "SilentPreferred"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.mediaservices.amsfacade.AmsApi.AuthType.SilentPreferred = r0
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r0 = new com.apple.mediaservices.amsfacade.AmsApi$AuthType
                java.lang.String r1 = "Interactive"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.mediaservices.amsfacade.AmsApi.AuthType.Interactive = r0
                com.apple.mediaservices.amsfacade.AmsApi$AuthType[] r0 = $values()
                com.apple.mediaservices.amsfacade.AmsApi.AuthType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amsfacade.AmsApi.AuthType.$ENTRIES = r0
                return
        }

        private AuthType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.mediaservices.amsfacade.AmsApi.AuthType> getEntries() {
                hi.a r0 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amsfacade.AmsApi.AuthType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amsfacade.AmsApi$AuthType> r0 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = (com.apple.mediaservices.amsfacade.AmsApi.AuthType) r1
                return r1
        }

        public static com.apple.mediaservices.amsfacade.AmsApi.AuthType[] values() {
                com.apple.mediaservices.amsfacade.AmsApi$AuthType[] r0 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amsfacade.AmsApi$AuthType[] r0 = (com.apple.mediaservices.amsfacade.AmsApi.AuthType[]) r0
                return r0
        }
    }

    public AmsApi() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ java.lang.Object performUISignIn$app_fuseRelease$default(com.apple.mediaservices.amsfacade.AmsApi r7, android.content.Context r8, Nj.G r9, com.apple.mediaservices.amsfacade.AmsApi.AuthType r10, android.os.Bundle r11, p308oi.l r12, kotlin.coroutines.Continuation r13, int r14, java.lang.Object r15) {
            if (r15 != 0) goto L13
            r14 = r14 & 8
            if (r14 == 0) goto L7
            r11 = 0
        L7:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            java.lang.Object r7 = r0.performUISignIn$app_fuseRelease(r1, r2, r3, r4, r5, r6)
            return r7
        L13:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            java.lang.String r8 = "Super calls with default arguments not supported in this target, function: performUISignIn"
            r7.<init>(r8)
            throw r7
    }

    public static /* synthetic */ java.lang.Object signIn$default(com.apple.mediaservices.amsfacade.AmsApi r0, com.apple.mediaservices.amsfacade.AmsApi.AuthType r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Ld
            r3 = r3 & 1
            if (r3 == 0) goto L8
            com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.Interactive
        L8:
            java.lang.Object r0 = r0.signIn(r1, r2)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: signIn"
            r0.<init>(r1)
            throw r0
    }

    public abstract java.lang.Object acceptPrivacy(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1);

    public abstract java.lang.Object getMediaToken(kotlin.coroutines.Continuation<? super java.lang.String> r1);

    public abstract java.lang.Object getMetricsClientId(kotlin.coroutines.Continuation<? super java.lang.String> r1);

    public abstract p308oi.q<p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> getPageViewWrapper$app_fuseRelease();

    public abstract java.lang.Object loginToICloud(kotlin.coroutines.Continuation<? super java.lang.String> r1);

    public abstract java.lang.Object needsPrivacyAcceptance(kotlin.coroutines.Continuation<? super java.lang.Boolean> r1);

    public abstract java.lang.Object performBootstrapAuthenticateTask(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1);

    public abstract java.lang.Object performHeartBeat(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1);

    public abstract java.lang.Object performUISignIn$app_fuseRelease(android.content.Context r1, Nj.G r2, com.apple.mediaservices.amsfacade.AmsApi.AuthType r3, android.os.Bundle r4, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r6);

    public abstract void reset();

    @p020ai.InterfaceC2824d
    public abstract java.lang.Object signIn(com.apple.mediaservices.amsfacade.AmsApi.AuthType r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r2);

    public abstract java.lang.Object signOut(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1);
}
