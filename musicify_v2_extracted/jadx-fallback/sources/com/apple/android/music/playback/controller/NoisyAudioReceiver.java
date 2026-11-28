package com.apple.android.music.playback.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class NoisyAudioReceiver extends android.content.BroadcastReceiver {
    private static final android.content.IntentFilter NOISY_AUDIO_INTENT_FILTER = null;
    private final android.content.Context applicationContext;
    private final com.apple.android.music.playback.controller.MediaPlayerController playerController;
    private boolean registered;
    private final android.os.Handler scheduler;

    static {
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.media.AUDIO_BECOMING_NOISY"
            r0.<init>(r1)
            com.apple.android.music.playback.controller.NoisyAudioReceiver.NOISY_AUDIO_INTENT_FILTER = r0
            return
    }

    public NoisyAudioReceiver(android.content.Context r1, android.os.Handler r2, com.apple.android.music.playback.controller.MediaPlayerController r3) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.applicationContext = r1
            r0.scheduler = r2
            r0.playerController = r3
            r1 = 0
            r0.registered = r1
            return
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context r1, android.content.Intent r2) {
            r0 = this;
            java.lang.String r1 = "android.media.AUDIO_BECOMING_NOISY"
            java.lang.String r2 = r2.getAction()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L11
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.playerController
            r0.pause()
        L11:
            return
    }

    public void register() {
            r4 = this;
            boolean r0 = r4.registered
            if (r0 != 0) goto L11
            android.content.Context r0 = r4.applicationContext
            android.content.IntentFilter r1 = com.apple.android.music.playback.controller.NoisyAudioReceiver.NOISY_AUDIO_INTENT_FILTER
            r2 = 0
            android.os.Handler r3 = r4.scheduler
            r0.registerReceiver(r4, r1, r2, r3)
            r0 = 1
            r4.registered = r0
        L11:
            return
    }

    public void unregister() {
            r1 = this;
            boolean r0 = r1.registered
            if (r0 == 0) goto Lc
            android.content.Context r0 = r1.applicationContext
            r0.unregisterReceiver(r1)
            r0 = 0
            r1.registered = r0
        Lc:
            return
    }
}
