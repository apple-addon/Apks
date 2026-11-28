package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.annotation.Keep;
import p038be.C3126o;
import p060ce.AbstractC3209i;
import p060ce.C3202b;
import p060ce.C3205e;
import p060ce.C3210j;
import p082de.C4929h;
import p146ge.C4993b;
import p283ne.C5538m;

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
    private static final C4993b log = new C4993b(TAG, null);

    private static C4929h getRemoteMediaClient(C3205e c3205e) {
        if (c3205e == null || !c3205e.c()) {
            return null;
        }
        return c3205e.k();
    }

    private void seek(C3205e c3205e, long j10) {
        C4929h remoteMediaClient;
        if (j10 == 0 || (remoteMediaClient = getRemoteMediaClient(c3205e)) == null || remoteMediaClient.l() || remoteMediaClient.p()) {
            return;
        }
        remoteMediaClient.u(new C3126o(remoteMediaClient.b() + j10));
    }

    private void togglePlayback(C3205e c3205e) {
        C4929h remoteMediaClient = getRemoteMediaClient(c3205e);
        if (remoteMediaClient == null) {
            return;
        }
        remoteMediaClient.v();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C3210j c3210jC;
        AbstractC3209i abstractC3209iD;
        String action = intent.getAction();
        log.a("onReceive action: %s", action);
        if (action == null || (abstractC3209iD = (c3210jC = C3202b.e(context).c()).d()) == null) {
            return;
        }
        switch (action) {
            case "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK":
                onReceiveActionTogglePlayback(abstractC3209iD);
                break;
            case "com.google.android.gms.cast.framework.action.SKIP_NEXT":
                onReceiveActionSkipNext(abstractC3209iD);
                break;
            case "com.google.android.gms.cast.framework.action.SKIP_PREV":
                onReceiveActionSkipPrev(abstractC3209iD);
                break;
            case "com.google.android.gms.cast.framework.action.FORWARD":
                onReceiveActionForward(abstractC3209iD, intent.getLongExtra(EXTRA_SKIP_STEP_MS, 0L));
                break;
            case "com.google.android.gms.cast.framework.action.REWIND":
                onReceiveActionRewind(abstractC3209iD, intent.getLongExtra(EXTRA_SKIP_STEP_MS, 0L));
                break;
            case "com.google.android.gms.cast.framework.action.STOP_CASTING":
                c3210jC.b(true);
                break;
            case "com.google.android.gms.cast.framework.action.DISCONNECT":
                c3210jC.b(false);
                break;
            case "android.intent.action.MEDIA_BUTTON":
                onReceiveActionMediaButton(abstractC3209iD, intent);
                break;
            default:
                onReceiveOtherAction(context, action, intent);
                break;
        }
    }

    public void onReceiveActionForward(AbstractC3209i abstractC3209i, long j10) {
        if (abstractC3209i instanceof C3205e) {
            seek((C3205e) abstractC3209i, j10);
        }
    }

    public void onReceiveActionMediaButton(AbstractC3209i abstractC3209i, Intent intent) {
        if ((abstractC3209i instanceof C3205e) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            C5538m.h(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((C3205e) abstractC3209i);
            }
        }
    }

    public void onReceiveActionRewind(AbstractC3209i abstractC3209i, long j10) {
        if (abstractC3209i instanceof C3205e) {
            seek((C3205e) abstractC3209i, -j10);
        }
    }

    public void onReceiveActionSkipNext(AbstractC3209i abstractC3209i) {
        C4929h remoteMediaClient;
        if (!(abstractC3209i instanceof C3205e) || (remoteMediaClient = getRemoteMediaClient((C3205e) abstractC3209i)) == null || remoteMediaClient.p()) {
            return;
        }
        remoteMediaClient.r();
    }

    public void onReceiveActionSkipPrev(AbstractC3209i abstractC3209i) {
        C4929h remoteMediaClient;
        if (!(abstractC3209i instanceof C3205e) || (remoteMediaClient = getRemoteMediaClient((C3205e) abstractC3209i)) == null || remoteMediaClient.p()) {
            return;
        }
        remoteMediaClient.s();
    }

    public void onReceiveActionTogglePlayback(AbstractC3209i abstractC3209i) {
        if (abstractC3209i instanceof C3205e) {
            togglePlayback((C3205e) abstractC3209i);
        }
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }
}
