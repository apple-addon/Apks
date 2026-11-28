package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3841o implements android.app.Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(android.app.Activity r1, android.os.Bundle r2) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(android.app.Activity r1) {
            r0 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }
}
