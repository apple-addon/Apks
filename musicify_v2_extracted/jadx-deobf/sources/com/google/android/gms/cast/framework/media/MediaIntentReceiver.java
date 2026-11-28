package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.annotation.Keep;
import be.C10005o;
import de.C18127h;
import ge.C18732b;
import ne.C20856m;
import p582ce.AbstractC10316i;
import p582ce.C10309b;
import p582ce.C10312e;
import p582ce.C10317j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Keep
public class MediaIntentReceiver extends BroadcastReceiver {
    public static final String ACTION_DISCONNECT = "com.google.android.gms.cast.framework.action.DISCONNECT";
    public static final String ACTION_FORWARD = "com.google.android.gms.cast.framework.action.FORWARD";
    public static final String ACTION_REWIND = "com.google.android.gms.cast.framework.action.REWIND";
    public static final String ACTION_SKIP_NEXT = "com.google.android.gms.cast.framework.action.SKIP_NEXT";
    public static final String ACTION_SKIP_PREV = "com.google.android.gms.cast.framework.action.SKIP_PREV";
    public static final String ACTION_STOP_CASTING = "com.google.android.gms.cast.framework.action.STOP_CASTING";
    public static final String ACTION_TOGGLE_PLAYBACK = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK";
    public static final String EXTRA_SKIP_STEP_MS = "googlecast-extra_skip_step_ms";
    private static final String TAG = "MediaIntentReceiver";
    private static final C18732b log = new C18732b(TAG, null);

    private static C18127h getRemoteMediaClient(C10312e c10312e) {
        if (c10312e == null || !c10312e.m14800c()) {
            return null;
        }
        return c10312e.m14793k();
    }

    private void seek(C10312e c10312e, long j10) {
        C18127h remoteMediaClient;
        if (j10 == 0 || (remoteMediaClient = getRemoteMediaClient(c10312e)) == null || remoteMediaClient.m24137l() || remoteMediaClient.m24141p()) {
            return;
        }
        remoteMediaClient.m24146u(new C10005o(remoteMediaClient.m24127b() + j10));
    }

    private void togglePlayback(C10312e c10312e) {
        C18127h remoteMediaClient = getRemoteMediaClient(c10312e);
        if (remoteMediaClient == null) {
            return;
        }
        remoteMediaClient.m24147v();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C10317j c10317jM14783c;
        AbstractC10316i abstractC10316iM14805d;
        String action = intent.getAction();
        log.m24856a("onReceive action: %s", action);
        if (action == null || (abstractC10316iM14805d = (c10317jM14783c = C10309b.m14779e(context).m14783c()).m14805d()) == null) {
            return;
        }
        switch (action) {
            case "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK":
                onReceiveActionTogglePlayback(abstractC10316iM14805d);
                break;
            case "com.google.android.gms.cast.framework.action.SKIP_NEXT":
                onReceiveActionSkipNext(abstractC10316iM14805d);
                break;
            case "com.google.android.gms.cast.framework.action.SKIP_PREV":
                onReceiveActionSkipPrev(abstractC10316iM14805d);
                break;
            case "com.google.android.gms.cast.framework.action.FORWARD":
                onReceiveActionForward(abstractC10316iM14805d, intent.getLongExtra(EXTRA_SKIP_STEP_MS, 0L));
                break;
            case "com.google.android.gms.cast.framework.action.REWIND":
                onReceiveActionRewind(abstractC10316iM14805d, intent.getLongExtra(EXTRA_SKIP_STEP_MS, 0L));
                break;
            case "com.google.android.gms.cast.framework.action.STOP_CASTING":
                c10317jM14783c.m14803b(true);
                break;
            case "com.google.android.gms.cast.framework.action.DISCONNECT":
                c10317jM14783c.m14803b(false);
                break;
            case "android.intent.action.MEDIA_BUTTON":
                onReceiveActionMediaButton(abstractC10316iM14805d, intent);
                break;
            default:
                onReceiveOtherAction(context, action, intent);
                break;
        }
    }

    public void onReceiveActionForward(AbstractC10316i abstractC10316i, long j10) {
        if (abstractC10316i instanceof C10312e) {
            seek((C10312e) abstractC10316i, j10);
        }
    }

    public void onReceiveActionMediaButton(AbstractC10316i abstractC10316i, Intent intent) {
        if ((abstractC10316i instanceof C10312e) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            C20856m.m27427h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((C10312e) abstractC10316i);
            }
        }
    }

    public void onReceiveActionRewind(AbstractC10316i abstractC10316i, long j10) {
        if (abstractC10316i instanceof C10312e) {
            seek((C10312e) abstractC10316i, -j10);
        }
    }

    public void onReceiveActionSkipNext(AbstractC10316i abstractC10316i) {
        C18127h remoteMediaClient;
        if (!(abstractC10316i instanceof C10312e) || (remoteMediaClient = getRemoteMediaClient((C10312e) abstractC10316i)) == null || remoteMediaClient.m24141p()) {
            return;
        }
        remoteMediaClient.m24143r();
    }

    public void onReceiveActionSkipPrev(AbstractC10316i abstractC10316i) {
        C18127h remoteMediaClient;
        if (!(abstractC10316i instanceof C10312e) || (remoteMediaClient = getRemoteMediaClient((C10312e) abstractC10316i)) == null || remoteMediaClient.m24141p()) {
            return;
        }
        remoteMediaClient.m24144s();
    }

    public void onReceiveActionTogglePlayback(AbstractC10316i abstractC10316i) {
        if (abstractC10316i instanceof C10312e) {
            togglePlayback((C10312e) abstractC10316i);
        }
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }
}
