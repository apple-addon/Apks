package com.google.android.gms.cast.framework.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.Keep
public class MediaIntentReceiver extends android.content.BroadcastReceiver {
    public static final java.lang.String ACTION_DISCONNECT = "com.google.android.gms.cast.framework.action.DISCONNECT";
    public static final java.lang.String ACTION_FORWARD = "com.google.android.gms.cast.framework.action.FORWARD";
    public static final java.lang.String ACTION_REWIND = "com.google.android.gms.cast.framework.action.REWIND";
    public static final java.lang.String ACTION_SKIP_NEXT = "com.google.android.gms.cast.framework.action.SKIP_NEXT";
    public static final java.lang.String ACTION_SKIP_PREV = "com.google.android.gms.cast.framework.action.SKIP_PREV";
    public static final java.lang.String ACTION_STOP_CASTING = "com.google.android.gms.cast.framework.action.STOP_CASTING";
    public static final java.lang.String ACTION_TOGGLE_PLAYBACK = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK";
    public static final java.lang.String EXTRA_SKIP_STEP_MS = "googlecast-extra_skip_step_ms";
    private static final java.lang.String TAG = "MediaIntentReceiver";
    private static final p146ge.C4993b log = null;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "MediaIntentReceiver"
            r0.<init>(r2, r1)
            com.google.android.gms.cast.framework.media.MediaIntentReceiver.log = r0
            return
    }

    public MediaIntentReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    private static p082de.C4929h getRemoteMediaClient(p060ce.C3205e r1) {
            if (r1 == 0) goto Le
            boolean r0 = r1.c()
            if (r0 != 0) goto L9
            goto Le
        L9:
            de.h r1 = r1.k()
            return r1
        Le:
            r1 = 0
            return r1
    }

    private void seek(p060ce.C3205e r3, long r4) {
            r2 = this;
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 != 0) goto L7
            goto L26
        L7:
            de.h r2 = getRemoteMediaClient(r3)
            if (r2 == 0) goto L26
            boolean r3 = r2.l()
            if (r3 != 0) goto L26
            boolean r3 = r2.p()
            if (r3 != 0) goto L26
            long r0 = r2.b()
            long r0 = r0 + r4
            be.o r3 = new be.o
            r3.<init>(r0)
            r2.u(r3)
        L26:
            return
    }

    private void togglePlayback(p060ce.C3205e r1) {
            r0 = this;
            de.h r0 = getRemoteMediaClient(r1)
            if (r0 != 0) goto L7
            return
        L7:
            r0.v()
            return
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context r10, android.content.Intent r11) {
            r9 = this;
            java.lang.String r0 = r11.getAction()
            ge.b r1 = com.google.android.gms.cast.framework.media.MediaIntentReceiver.log
            java.lang.Object[] r2 = new java.lang.Object[]{r0}
            java.lang.String r3 = "onReceive action: %s"
            r1.a(r3, r2)
            if (r0 != 0) goto L13
            goto Lae
        L13:
            ce.b r1 = p060ce.C3202b.e(r10)
            ce.j r1 = r1.c()
            ce.i r2 = r1.d()
            if (r2 == 0) goto Lae
            int r3 = r0.hashCode()
            r4 = 1
            r5 = 0
            switch(r3) {
                case -1699820260: goto L71;
                case -945151566: goto L67;
                case -945080078: goto L5d;
                case -668151673: goto L53;
                case -124479363: goto L49;
                case 235550565: goto L3f;
                case 1362116196: goto L35;
                case 1997055314: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L7b
        L2b:
            java.lang.String r3 = "android.intent.action.MEDIA_BUTTON"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L7b
            r3 = 7
            goto L7c
        L35:
            java.lang.String r3 = "com.google.android.gms.cast.framework.action.FORWARD"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L7b
            r3 = 3
            goto L7c
        L3f:
            java.lang.String r3 = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L7b
            r3 = r5
            goto L7c
        L49:
            java.lang.String r3 = "com.google.android.gms.cast.framework.action.DISCONNECT"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L7b
            r3 = 6
            goto L7c
        L53:
            java.lang.String r3 = "com.google.android.gms.cast.framework.action.STOP_CASTING"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L7b
            r3 = 5
            goto L7c
        L5d:
            java.lang.String r3 = "com.google.android.gms.cast.framework.action.SKIP_PREV"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L7b
            r3 = 2
            goto L7c
        L67:
            java.lang.String r3 = "com.google.android.gms.cast.framework.action.SKIP_NEXT"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L7b
            r3 = r4
            goto L7c
        L71:
            java.lang.String r3 = "com.google.android.gms.cast.framework.action.REWIND"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L7b
            r3 = 4
            goto L7c
        L7b:
            r3 = -1
        L7c:
            r6 = 0
            java.lang.String r8 = "googlecast-extra_skip_step_ms"
            switch(r3) {
                case 0: goto Lab;
                case 1: goto La7;
                case 2: goto La3;
                case 3: goto L9b;
                case 4: goto L93;
                case 5: goto L8f;
                case 6: goto L8b;
                case 7: goto L87;
                default: goto L83;
            }
        L83:
            r9.onReceiveOtherAction(r10, r0, r11)
            return
        L87:
            r9.onReceiveActionMediaButton(r2, r11)
            return
        L8b:
            r1.b(r5)
            return
        L8f:
            r1.b(r4)
            return
        L93:
            long r10 = r11.getLongExtra(r8, r6)
            r9.onReceiveActionRewind(r2, r10)
            return
        L9b:
            long r10 = r11.getLongExtra(r8, r6)
            r9.onReceiveActionForward(r2, r10)
            return
        La3:
            r9.onReceiveActionSkipPrev(r2)
            return
        La7:
            r9.onReceiveActionSkipNext(r2)
            return
        Lab:
            r9.onReceiveActionTogglePlayback(r2)
        Lae:
            return
    }

    public void onReceiveActionForward(p060ce.AbstractC3209i r2, long r3) {
            r1 = this;
            boolean r0 = r2 instanceof p060ce.C3205e
            if (r0 == 0) goto L9
            ce.e r2 = (p060ce.C3205e) r2
            r1.seek(r2, r3)
        L9:
            return
    }

    public void onReceiveActionMediaButton(p060ce.AbstractC3209i r3, android.content.Intent r4) {
            r2 = this;
            boolean r0 = r3 instanceof p060ce.C3205e
            if (r0 == 0) goto L2f
            java.lang.String r0 = "android.intent.extra.KEY_EVENT"
            boolean r1 = r4.hasExtra(r0)
            if (r1 != 0) goto Ld
            goto L2f
        Ld:
            android.os.Bundle r4 = r4.getExtras()
            p283ne.C5538m.h(r4)
            java.lang.Object r4 = r4.get(r0)
            android.view.KeyEvent r4 = (android.view.KeyEvent) r4
            if (r4 == 0) goto L2f
            int r0 = r4.getAction()
            if (r0 != 0) goto L2f
            int r4 = r4.getKeyCode()
            r0 = 85
            if (r4 != r0) goto L2f
            ce.e r3 = (p060ce.C3205e) r3
            r2.togglePlayback(r3)
        L2f:
            return
    }

    public void onReceiveActionRewind(p060ce.AbstractC3209i r2, long r3) {
            r1 = this;
            boolean r0 = r2 instanceof p060ce.C3205e
            if (r0 == 0) goto La
            ce.e r2 = (p060ce.C3205e) r2
            long r3 = -r3
            r1.seek(r2, r3)
        La:
            return
    }

    public void onReceiveActionSkipNext(p060ce.AbstractC3209i r1) {
            r0 = this;
            boolean r0 = r1 instanceof p060ce.C3205e
            if (r0 == 0) goto L16
            ce.e r1 = (p060ce.C3205e) r1
            de.h r0 = getRemoteMediaClient(r1)
            if (r0 == 0) goto L16
            boolean r1 = r0.p()
            if (r1 == 0) goto L13
            goto L16
        L13:
            r0.r()
        L16:
            return
    }

    public void onReceiveActionSkipPrev(p060ce.AbstractC3209i r1) {
            r0 = this;
            boolean r0 = r1 instanceof p060ce.C3205e
            if (r0 == 0) goto L16
            ce.e r1 = (p060ce.C3205e) r1
            de.h r0 = getRemoteMediaClient(r1)
            if (r0 == 0) goto L16
            boolean r1 = r0.p()
            if (r1 == 0) goto L13
            goto L16
        L13:
            r0.s()
        L16:
            return
    }

    public void onReceiveActionTogglePlayback(p060ce.AbstractC3209i r2) {
            r1 = this;
            boolean r0 = r2 instanceof p060ce.C3205e
            if (r0 == 0) goto L9
            ce.e r2 = (p060ce.C3205e) r2
            r1.togglePlayback(r2)
        L9:
            return
    }

    public void onReceiveOtherAction(android.content.Context r1, java.lang.String r2, android.content.Intent r3) {
            r0 = this;
            return
    }

    @java.lang.Deprecated
    public void onReceiveOtherAction(java.lang.String r2, android.content.Intent r3) {
            r1 = this;
            r0 = 0
            r1.onReceiveOtherAction(r0, r2, r3)
            return
    }
}
