package com.apple.android.music.ttml;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr f50627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f50628b;

    public g() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f50628b = r0
            return
    }

    public final void a(long r11, boolean r13) {
            r10 = this;
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r10.f50627a
            if (r0 == 0) goto L19
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r0.get()
            if (r0 == 0) goto L19
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r10.f50627a
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r0.get()
            long r0 = r0.getAdamId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L1b
        L19:
            java.lang.String r0 = "null"
        L1b:
            r0.toString()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r10.f50627a
            r1 = -1
            if (r0 == 0) goto L41
            int r2 = r10.f50628b
            if (r2 == r1) goto L41
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r0.get()
            if (r0 == 0) goto L41
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r2 = com.apple.android.music.playback.reporting.PlayActivityEventsReporter.getInstance()
            com.apple.android.music.ttml.i r3 = new com.apple.android.music.ttml.i
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r10.f50627a
            r3.<init>(r0)
            int r0 = r10.f50628b
            long r4 = (long) r0
            r8 = 7
            r6 = r11
            r9 = r13
            r2.addLyricsPlayEvent(r3, r4, r6, r8, r9)
        L41:
            r11 = 0
            r10.f50627a = r11
            r10.f50628b = r1
            return
    }

    public final void b(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r4, long r5) {
            r3 = this;
            java.lang.String r0 = "null"
            if (r4 == 0) goto L17
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r1 = r4.get()
            if (r1 == 0) goto L17
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r1 = r4.get()
            long r1 = r1.getAdamId()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            goto L18
        L17:
            r1 = r0
        L18:
            r1.toString()
            if (r4 == 0) goto L2f
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r1 = r4.get()
            if (r1 == 0) goto L2f
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r4.get()
            long r0 = r0.getQueueId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L2f:
            r0.toString()
            r3.f50627a = r4
            int r4 = (int) r5
            r3.f50628b = r4
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r3 = com.apple.android.music.playback.reporting.PlayActivityEventsReporter.getInstance()
            r3.startLyricsPlayEvent()
            return
    }
}
