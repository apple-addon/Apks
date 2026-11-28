package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3885b0 implements Ea.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3891e0 f46337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.net.Uri f46338b;

    public C3885b0(com.apple.android.music.player.C3891e0 r1, android.net.Uri r2) {
            r0 = this;
            r0.<init>()
            r0.f46337a = r1
            r0.f46338b = r2
            return
    }

    @Override // Ea.b.a
    public final void a(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2) {
            r1 = this;
            if (r2 == 0) goto Ld
            com.apple.android.music.player.e0 r1 = r1.f46337a
            com.apple.android.music.player.m0 r1 = r1.f46374a
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            r0 = 1
            r1.prepare(r2, r0, r0)
            return
        Ld:
            android.net.Uri r1 = r1.f46338b
            java.util.Objects.toString(r1)
            return
    }
}
