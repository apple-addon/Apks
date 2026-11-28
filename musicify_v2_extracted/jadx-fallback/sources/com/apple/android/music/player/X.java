package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static com.apple.android.music.player.X f46288c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.ArrayList<com.apple.android.music.player.X.a> f46289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.playback.controller.MediaPlayerController f46290b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(com.apple.android.music.player.X.a r1, com.apple.android.music.playback.controller.MediaPlayerController r2);
    }

    public static synchronized com.apple.android.music.player.X a() {
            java.lang.Class<com.apple.android.music.player.X> r0 = com.apple.android.music.player.X.class
            monitor-enter(r0)
            com.apple.android.music.player.X r1 = com.apple.android.music.player.X.f46288c     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L18
            com.apple.android.music.player.X r1 = new com.apple.android.music.player.X     // Catch: java.lang.Throwable -> L16
            r1.<init>()     // Catch: java.lang.Throwable -> L16
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L16
            r2.<init>()     // Catch: java.lang.Throwable -> L16
            r1.f46289a = r2     // Catch: java.lang.Throwable -> L16
            com.apple.android.music.player.X.f46288c = r1     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r1 = move-exception
            goto L1c
        L18:
            com.apple.android.music.player.X r1 = com.apple.android.music.player.X.f46288c     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r1
    }

    public final Z9.a b() {
            r3 = this;
            com.apple.android.music.playback.controller.MediaPlayerController r3 = r3.f46290b
            boolean r0 = r3 instanceof Y9.f
            if (r0 == 0) goto L25
            Y9.f r3 = (Y9.f) r3
            Z9.a r0 = r3.f26827h
            boolean r1 = r0 instanceof p012aa.b
            if (r1 == 0) goto L22
            pa.e r1 = r3.f26825f
            if (r1 == 0) goto L22
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.android.music.player.mediaremote.externalimpl.RemotePartyNoOpImpl"
            kotlin.jvm.internal.l.e(r0, r2)
            aa.b r0 = (p012aa.b) r0
            java.util.ArrayList r0 = r0.f28929a
            aa.a r2 = new aa.a
            r2.<init>(r3, r1, r0)
            r3.f26827h = r2
        L22:
            Z9.a r3 = r3.f26827h
            return r3
        L25:
            aa.b r3 = new aa.b
            r3.<init>()
            return r3
    }

    public final void c(com.apple.android.music.playback.controller.MediaPlayerController r2) {
            r1 = this;
            r1.f46290b = r2
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.ArrayList<com.apple.android.music.player.X$a> r1 = r1.f46289a
            r0.<init>(r1)
            java.util.Iterator r1 = r0.iterator()
        Ld:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r1.next()
            com.apple.android.music.player.X$a r0 = (com.apple.android.music.player.X.a) r0
            r0.a(r0, r2)
            goto Ld
        L1d:
            return
    }
}
