package com.apple.android.music.playback.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/playback/model/VocalAttenuationState;", "", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public @interface VocalAttenuationState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int DISABLED_BY_USER = 1;
    public static final int DISABLED_UNSUPPORTED_DEVICE = 2;
    public static final int DISABLED_UNSUPPORTED_ITEM = 3;
    public static final int DISABLED_UNSUPPORTED_PLAYBACK_FORMAT = 4;
    public static final int ENABLED = 0;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/playback/model/VocalAttenuationState$Companion;", "", "<init>", "()V", "ENABLED", "", "DISABLED_BY_USER", "DISABLED_UNSUPPORTED_DEVICE", "DISABLED_UNSUPPORTED_ITEM", "DISABLED_UNSUPPORTED_PLAYBACK_FORMAT", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int DISABLED_BY_USER = 1;
        public static final int DISABLED_UNSUPPORTED_DEVICE = 2;
        public static final int DISABLED_UNSUPPORTED_ITEM = 3;
        public static final int DISABLED_UNSUPPORTED_PLAYBACK_FORMAT = 4;
        public static final int ENABLED = 0;

        private Companion() {
        }
    }
}
