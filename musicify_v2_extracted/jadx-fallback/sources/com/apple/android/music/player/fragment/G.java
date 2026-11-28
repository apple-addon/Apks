package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G extends androidx.databinding.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46448a;

    public G(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.f46448a = r1
            r0.<init>()
            return
    }

    @Override // androidx.databinding.h.a
    public final void a(int r5, androidx.databinding.h r6) {
            r4 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r4 = r4.f46448a
            J4.x r5 = r4.getMediaBrowser()
            if (r5 == 0) goto Ld
            long r5 = r5.getCurrentPosition()
            goto Lf
        Ld:
            r5 = 0
        Lf:
            androidx.databinding.i r0 = r4.f46534F0
            boolean r0 = r0.f30586a
            java.lang.String r1 = "null"
            if (r0 == 0) goto L42
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r4.f46560f1
            if (r0 == 0) goto L84
            com.apple.android.music.ttml.f r0 = r4.f46554Z0
            com.apple.android.music.ttml.g r0 = r0.b()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r2 = r4.f46560f1
            r0.b(r2, r5)
            java.lang.String r5 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r5 = r4.f46560f1
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r5 = r5.get()
            if (r5 == 0) goto L3e
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r4 = r4.f46560f1
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r4 = r4.get()
            long r4 = r4.getAdamId()
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
        L3e:
            r1.toString()
            return
        L42:
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r4.f46560f1
            if (r0 == 0) goto L84
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r0.get()
            if (r0 == 0) goto L5f
            com.apple.android.music.player.Y0 r0 = r4.f46817b
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r2 = r4.f46560f1
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r2 = r2.get()
            com.apple.android.music.model.BaseContentItem r3 = r4.f46746Z
            boolean r0 = com.apple.android.music.player.f1.l(r0, r2, r3)
            if (r0 == 0) goto L5d
            goto L5f
        L5d:
            r0 = 0
            goto L60
        L5f:
            r0 = 1
        L60:
            com.apple.android.music.ttml.f r2 = r4.f46554Z0
            com.apple.android.music.ttml.g r2 = r2.b()
            r2.a(r5, r0)
            java.lang.String r5 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r5 = r4.f46560f1
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r5 = r5.get()
            if (r5 == 0) goto L81
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r4 = r4.f46560f1
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r4 = r4.get()
            long r4 = r4.getAdamId()
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
        L81:
            r1.toString()
        L84:
            return
    }
}
