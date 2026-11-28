package com.apple.android.music.playback.player.recorder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorderResponse;", "", "<init>", "()V", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayActivityEventRecorderResponse {
    public static final com.apple.android.music.playback.player.recorder.PlayActivityEventRecorderResponse.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorderResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "", "toEventRecorderResponse", "(Ltb/f;)Z", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final boolean toEventRecorderResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r1) {
                r0 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                B extends com.apple.android.music.storeapi.modelprivate.Response r0 = r1.f76211b
                com.apple.android.music.storeapi.modelprivate.Error r0 = r0.getError()
                if (r0 != 0) goto Lf
                r0 = 1
                return r0
            Lf:
                r0 = 0
                return r0
        }
    }

    static {
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorderResponse$Companion r0 = new com.apple.android.music.playback.player.recorder.PlayActivityEventRecorderResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.recorder.PlayActivityEventRecorderResponse.Companion = r0
            return
    }

    public PlayActivityEventRecorderResponse() {
            r0 = this;
            r0.<init>()
            return
    }
}
