package com.apple.mediaservices.amskit.webcontainers.action;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "intent", "Landroid/content/Intent;", "androidContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Intent;Landroid/content/Context;)V", "getIntent", "()Landroid/content/Intent;", "getAndroidContext", "()Landroid/content/Context;", "runAction", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "webActionContext", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;", "(Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenApplicationAction implements com.apple.mediaservices.amskit.webcontainers.IWebAction {
    public static final com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction.Companion Companion = null;
    private final android.content.Context androidContext;
    private final android.content.Intent intent;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0006j\u0002`\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "androidContext", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;", "makeFactory", "(Landroid/content/Context;)Loi/p;", "Factory", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$Factory;", "", "androidContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getAndroidContext", "()Landroid/content/Context;", "run", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "data", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "ignore", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Factory {
            private final android.content.Context androidContext;

            public Factory(android.content.Context r2) {
                    r1 = this;
                    java.lang.String r0 = "androidContext"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r1.<init>()
                    r1.androidContext = r2
                    return
            }

            public final android.content.Context getAndroidContext() {
                    r0 = this;
                    android.content.Context r0 = r0.androidContext
                    return r0
            }

            public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.IWebAction> run(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r10, com.apple.mediaservices.amskit.webcontainers.WebClientContext r11) {
                    r9 = this;
                    java.lang.String r0 = "data"
                    kotlin.jvm.internal.l.g(r10, r0)
                    java.lang.String r0 = "ignore"
                    kotlin.jvm.internal.l.g(r11, r0)
                    org.json.JSONObject r11 = new org.json.JSONObject
                    r0 = 0
                    r1 = 1
                    java.lang.String r10 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r10, r0, r1, r0)
                    r11.<init>(r10)
                    java.lang.String r10 = "actionClass"
                    java.lang.String r10 = r11.getString(r10)
                    java.lang.String r0 = "AMSOpenApplicationAction"
                    boolean r10 = kotlin.jvm.internal.l.c(r10, r0)
                    if (r10 == 0) goto L69
                    java.lang.String r10 = "bundleIdentifier"
                    java.lang.String r10 = r11.getString(r10)
                    android.content.Context r11 = r9.androidContext
                    android.content.pm.PackageManager r11 = r11.getPackageManager()
                    java.lang.String r0 = "getPackageManager(...)"
                    kotlin.jvm.internal.l.f(r11, r0)
                    android.content.Intent r11 = r11.getLaunchIntentForPackage(r10)
                    if (r11 != 0) goto L56
                    com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                    com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                    com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.notFound
                    com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
                    java.lang.String r11 = "failed to get intent for bundleIdentifier="
                    java.lang.String r3 = A.b.e(r11, r10)
                    r5 = 0
                    r6 = 0
                    r4 = 0
                    r7 = 56
                    r8 = 0
                    r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                    com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
                    return r9
                L56:
                    r10 = 268435456(0x10000000, float:2.524355E-29)
                    r11.addFlags(r10)
                    com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                    com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction r0 = new com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction
                    android.content.Context r9 = r9.androidContext
                    r0.<init>(r11, r9)
                    com.apple.mediaservices.amskit.bindings.Expected r9 = r10.success(r0)
                    return r9
                L69:
                    java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
                    java.lang.String r10 = "incorrect action class"
                    r9.<init>(r10)
                    throw r9
            }
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p308oi.p<com.apple.mediaservices.amskit.datastorage.AMSAnyMap, com.apple.mediaservices.amskit.webcontainers.WebClientContext, com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.IWebAction>> makeFactory(android.content.Context r2) {
                r1 = this;
                java.lang.String r1 = "androidContext"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction$Companion$makeFactory$1 r1 = new com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction$Companion$makeFactory$1
                com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction$Companion$Factory r0 = new com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction$Companion$Factory
                r0.<init>(r2)
                r1.<init>(r0)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.webcontainers.action.OpenApplicationAction.Companion = r0
            return
    }

    public OpenApplicationAction(android.content.Intent r2, android.content.Context r3) {
            r1 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "androidContext"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.intent = r2
            r1.androidContext = r3
            return
    }

    public final android.content.Context getAndroidContext() {
            r0 = this;
            android.content.Context r0 = r0.androidContext
            return r0
    }

    public final android.content.Intent getIntent() {
            r0 = this;
            android.content.Intent r0 = r0.intent
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebAction
    public java.lang.Object runAction(com.apple.mediaservices.amskit.webcontainers.WebActionContext r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r2) {
            r0 = this;
            android.content.Context r1 = r0.androidContext
            android.content.Intent r0 = r0.intent
            r1.startActivity(r0)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.datastorage.AMSAny r1 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r2 = 1
            r1.<init>(r2)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r1)
            return r0
    }
}
