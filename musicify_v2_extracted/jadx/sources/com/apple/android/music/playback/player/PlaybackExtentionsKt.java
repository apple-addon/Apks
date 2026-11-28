package com.apple.android.music.playback.player;

import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\r\u001a\u00020\b*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/media3/exoplayer/drm/p;", "", "safeRelease", "(Landroidx/media3/exoplayer/drm/p;)V", "", "safeGetMaxHdcpLevel", "(Landroidx/media3/exoplayer/drm/p;)I", "safeGetConnectedHdcpLevel", "", "safeGetSecurityLevel", "(Landroidx/media3/exoplayer/drm/p;)Ljava/lang/String;", "prop", "defaultValue", "getPropertyStringNoThrow", "(Landroidx/media3/exoplayer/drm/p;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lz3/w;", "Landroid/content/Context;", "context", "Lkotlin/Pair;", "", "getLocationIfNeeded", "(Lz3/w;Landroid/content/Context;)Lkotlin/Pair;", "SV_MediaPlayback_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlaybackExtentionsKt {
    public static final Pair<Double, Double> getLocationIfNeeded(C7059w c7059w, Context context) {
        android.util.Pair<Double, Double> lastKnownLocation;
        kotlin.jvm.internal.l.g(c7059w, "<this>");
        kotlin.jvm.internal.l.g(context, "context");
        Bundle bundle = c7059w.f86992d.f87167J;
        boolean z10 = bundle != null ? bundle.getBoolean("sendLocationToPlaybackKeyServerWhenOptedIn", false) : false;
        Pair<Double, Double> pair = null;
        if (z10 && (lastKnownLocation = MediaPlaybackPreferences.with(context).getLastKnownLocation()) != null) {
            pair = new Pair<>(lastKnownLocation.first, lastKnownLocation.second);
        }
        Objects.toString(pair);
        return pair;
    }

    public static final String getPropertyStringNoThrow(androidx.media3.exoplayer.drm.p pVar, String prop, String defaultValue) {
        kotlin.jvm.internal.l.g(pVar, "<this>");
        kotlin.jvm.internal.l.g(prop, "prop");
        kotlin.jvm.internal.l.g(defaultValue, "defaultValue");
        try {
            String propertyString = pVar.getPropertyString(prop);
            kotlin.jvm.internal.l.d(propertyString);
            return propertyString;
        } catch (Exception e10) {
            FirebaseCrashlytics.getInstance().recordException(e10);
            e10.getMessage();
            return defaultValue;
        }
    }

    public static final int safeGetConnectedHdcpLevel(androidx.media3.exoplayer.drm.p pVar) {
        kotlin.jvm.internal.l.g(pVar, "<this>");
        try {
            return pVar.i();
        } catch (Exception e10) {
            FirebaseCrashlytics.getInstance().recordException(e10);
            e10.getMessage();
            return 0;
        }
    }

    public static final int safeGetMaxHdcpLevel(androidx.media3.exoplayer.drm.p pVar) {
        kotlin.jvm.internal.l.g(pVar, "<this>");
        try {
            return pVar.g();
        } catch (Exception e10) {
            FirebaseCrashlytics.getInstance().recordException(e10);
            e10.getMessage();
            return 0;
        }
    }

    public static final String safeGetSecurityLevel(androidx.media3.exoplayer.drm.p pVar) {
        kotlin.jvm.internal.l.g(pVar, "<this>");
        return getPropertyStringNoThrow(pVar, PlayerTrackSelector.SECURITY_LEVEL_PROPERTY_KEY, PlayerTrackSelector.WIDEVINE_L3);
    }

    public static final void safeRelease(androidx.media3.exoplayer.drm.p pVar) {
        kotlin.jvm.internal.l.g(pVar, "<this>");
        try {
            pVar.release();
        } catch (Exception e10) {
            FirebaseCrashlytics.getInstance().recordException(e10);
            e10.getMessage();
        }
    }
}
