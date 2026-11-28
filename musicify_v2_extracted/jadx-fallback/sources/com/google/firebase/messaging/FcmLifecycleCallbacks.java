package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class FcmLifecycleCallbacks implements android.app.Application.ActivityLifecycleCallbacks {
    private static final int RECENTLY_LOGGED_MESSAGE_IDS_MAX_SIZE = 10;
    private final java.util.Queue<java.lang.String> recentlyLoggedMessageIds;

    public FcmLifecycleCallbacks() {
            r2 = this;
            r2.<init>()
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r1 = 10
            r0.<init>(r1)
            r2.recentlyLoggedMessageIds = r0
            return
    }

    private /* synthetic */ void lambda$onActivityCreated$0(android.content.Intent r1) {
            r0 = this;
            r0.logNotificationOpen(r1)
            return
    }

    private void logNotificationOpen(android.content.Intent r4) {
            r3 = this;
            r0 = 0
            android.os.Bundle r4 = r4.getExtras()     // Catch: java.lang.RuntimeException -> L25
            if (r4 == 0) goto L25
            java.lang.String r1 = com.google.firebase.messaging.MessagingAnalytics.getMessageId(r4)     // Catch: java.lang.RuntimeException -> L25
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.RuntimeException -> L25
            if (r2 != 0) goto L1f
            java.util.Queue<java.lang.String> r2 = r3.recentlyLoggedMessageIds     // Catch: java.lang.RuntimeException -> L25
            boolean r2 = r2.contains(r1)     // Catch: java.lang.RuntimeException -> L25
            if (r2 == 0) goto L1a
            goto L2e
        L1a:
            java.util.Queue<java.lang.String> r3 = r3.recentlyLoggedMessageIds     // Catch: java.lang.RuntimeException -> L25
            r3.add(r1)     // Catch: java.lang.RuntimeException -> L25
        L1f:
            java.lang.String r3 = "gcm.n.analytics_data"
            android.os.Bundle r0 = r4.getBundle(r3)     // Catch: java.lang.RuntimeException -> L25
        L25:
            boolean r3 = com.google.firebase.messaging.MessagingAnalytics.shouldUploadScionMetrics(r0)
            if (r3 == 0) goto L2e
            com.google.firebase.messaging.MessagingAnalytics.logNotificationOpen(r0)
        L2e:
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    public void onActivityCreated(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            android.content.Intent r1 = r1.getIntent()
            if (r1 != 0) goto L7
            return
        L7:
            r0.logNotificationOpen(r1)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(android.app.Activity r1) {
            r0 = this;
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(android.app.Activity r1) {
            r0 = this;
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(android.app.Activity r1) {
            r0 = this;
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(android.app.Activity r1) {
            r0 = this;
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(android.app.Activity r1) {
            r0 = this;
            return
    }
}
