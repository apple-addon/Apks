package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PreloadedPlaybackSessionInfoKt {
    public static final PreloadedPlaybackSessionInfoKt INSTANCE = new PreloadedPlaybackSessionInfoKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0012J\u0006\u0010\u001e\u001a\u00020\u0010J\u0006\u0010\u001f\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006!"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;", "value", "", "playbackSessionIdentifier", "getPlaybackSessionIdentifier", "()Ljava/lang/String;", "setPlaybackSessionIdentifier", "(Ljava/lang/String;)V", "clearPlaybackSessionIdentifier", "", "hasPlaybackSessionIdentifier", "", "playbackSessionRevision", "getPlaybackSessionRevision", "setPlaybackSessionRevision", "clearPlaybackSessionRevision", "hasPlaybackSessionRevision", "", "playbackSessionPriority", "getPlaybackSessionPriority", "()I", "setPlaybackSessionPriority", "(I)V", "clearPlaybackSessionPriority", "hasPlaybackSessionPriority", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final PreloadedPlaybackSessionInfo.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfoKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(PreloadedPlaybackSessionInfo.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(PreloadedPlaybackSessionInfo.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ PreloadedPlaybackSessionInfo _build() {
            PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfoBuild = this._builder.build();
            C19981l.m26524f(preloadedPlaybackSessionInfoBuild, "build(...)");
            return preloadedPlaybackSessionInfoBuild;
        }

        public final void clearPlaybackSessionIdentifier() {
            this._builder.clearPlaybackSessionIdentifier();
        }

        public final void clearPlaybackSessionPriority() {
            this._builder.clearPlaybackSessionPriority();
        }

        public final void clearPlaybackSessionRevision() {
            this._builder.clearPlaybackSessionRevision();
        }

        public final String getPlaybackSessionIdentifier() {
            String playbackSessionIdentifier = this._builder.getPlaybackSessionIdentifier();
            C19981l.m26524f(playbackSessionIdentifier, "getPlaybackSessionIdentifier(...)");
            return playbackSessionIdentifier;
        }

        public final int getPlaybackSessionPriority() {
            return this._builder.getPlaybackSessionPriority();
        }

        public final String getPlaybackSessionRevision() {
            String playbackSessionRevision = this._builder.getPlaybackSessionRevision();
            C19981l.m26524f(playbackSessionRevision, "getPlaybackSessionRevision(...)");
            return playbackSessionRevision;
        }

        public final boolean hasPlaybackSessionIdentifier() {
            return this._builder.hasPlaybackSessionIdentifier();
        }

        public final boolean hasPlaybackSessionPriority() {
            return this._builder.hasPlaybackSessionPriority();
        }

        public final boolean hasPlaybackSessionRevision() {
            return this._builder.hasPlaybackSessionRevision();
        }

        public final void setPlaybackSessionIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlaybackSessionIdentifier(value);
        }

        public final void setPlaybackSessionPriority(int i10) {
            this._builder.setPlaybackSessionPriority(i10);
        }

        public final void setPlaybackSessionRevision(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlaybackSessionRevision(value);
        }

        private Dsl(PreloadedPlaybackSessionInfo.Builder builder) {
            this._builder = builder;
        }
    }

    private PreloadedPlaybackSessionInfoKt() {
    }
}
