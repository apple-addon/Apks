package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\r\u001a\u00020\b*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/media3/exoplayer/drm/p;", "", "safeRelease", "(Landroidx/media3/exoplayer/drm/p;)V", "", "safeGetMaxHdcpLevel", "(Landroidx/media3/exoplayer/drm/p;)I", "safeGetConnectedHdcpLevel", "", "safeGetSecurityLevel", "(Landroidx/media3/exoplayer/drm/p;)Ljava/lang/String;", "prop", "defaultValue", "getPropertyStringNoThrow", "(Landroidx/media3/exoplayer/drm/p;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lz3/w;", "Landroid/content/Context;", "context", "Lkotlin/Pair;", "", "getLocationIfNeeded", "(Lz3/w;Landroid/content/Context;)Lkotlin/Pair;", "SV_MediaPlayback_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlaybackExtentionsKt {
    public static final kotlin.Pair<java.lang.Double, java.lang.Double> getLocationIfNeeded(p509z3.C7059w r2, android.content.Context r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            z3.y r2 = r2.f86992d
            android.os.Bundle r2 = r2.f87167J
            r0 = 0
            if (r2 == 0) goto L17
            java.lang.String r1 = "sendLocationToPlaybackKeyServerWhenOptedIn"
            boolean r0 = r2.getBoolean(r1, r0)
        L17:
            r2 = 0
            if (r0 == 0) goto L2d
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r3 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.with(r3)
            android.util.Pair r3 = r3.getLastKnownLocation()
            if (r3 == 0) goto L2d
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Object r0 = r3.first
            java.lang.Object r3 = r3.second
            r2.<init>(r0, r3)
        L2d:
            java.util.Objects.toString(r2)
            return r2
    }

    public static final java.lang.String getPropertyStringNoThrow(androidx.media3.exoplayer.drm.p r1, java.lang.String r2, java.lang.String r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "prop"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r1 = r1.getPropertyString(r2)     // Catch: java.lang.Exception -> L17
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Exception -> L17
            return r1
        L17:
            r1 = move-exception
            com.google.firebase.crashlytics.FirebaseCrashlytics r2 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r2.recordException(r1)
            r1.getMessage()
            return r3
    }

    public static final int safeGetConnectedHdcpLevel(androidx.media3.exoplayer.drm.p r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r1 = r1.i()     // Catch: java.lang.Exception -> La
            return r1
        La:
            r1 = move-exception
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r0.recordException(r1)
            r1.getMessage()
            r1 = 0
            return r1
    }

    public static final int safeGetMaxHdcpLevel(androidx.media3.exoplayer.drm.p r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r1 = r1.g()     // Catch: java.lang.Exception -> La
            return r1
        La:
            r1 = move-exception
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r0.recordException(r1)
            r1.getMessage()
            r1 = 0
            return r1
    }

    public static final java.lang.String safeGetSecurityLevel(androidx.media3.exoplayer.drm.p r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "securityLevel"
            java.lang.String r1 = "L3"
            java.lang.String r2 = getPropertyStringNoThrow(r2, r0, r1)
            return r2
    }

    public static final void safeRelease(androidx.media3.exoplayer.drm.p r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.release()     // Catch: java.lang.Exception -> L9
            return
        L9:
            r1 = move-exception
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r0.recordException(r1)
            r1.getMessage()
            return
    }
}
