package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SetStateMessageProtobufKt {
    public static final SetStateMessageProtobufKt INSTANCE = new SetStateMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\t\b\u0007\u0018\u0000 j2\u00020\u0001:\u0001jB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u001c\u001a\u00020\u0010J\u0006\u0010\u001d\u001a\u00020\u0012J\u0006\u0010'\u001a\u00020\u0010J\u0006\u0010(\u001a\u00020\u0012J\u0006\u00102\u001a\u00020\u0010J\u0006\u00103\u001a\u00020\u0012J\u0006\u00107\u001a\u00020\u0010J\u0006\u00108\u001a\u00020\u0012J\u0006\u0010?\u001a\u00020\u0010J\u0006\u0010@\u001a\u00020\u0012J\u0006\u0010G\u001a\u00020\u0010J\u0006\u0010H\u001a\u00020\u0012J\u0006\u0010R\u001a\u00020\u0010J\u0006\u0010S\u001a\u00020\u0012J\u0006\u0010]\u001a\u00020\u0010J\u0006\u0010^\u001a\u00020\u0012J\u0006\u0010h\u001a\u00020\u0010J\u0006\u0010i\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u0004\u0018\u00010\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u0016*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R$\u0010\"\u001a\u00020!2\u0006\u0010\b\u001a\u00020!8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0017\u0010)\u001a\u0004\u0018\u00010!*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b*\u0010+R$\u0010-\u001a\u00020,2\u0006\u0010\b\u001a\u00020,8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00104\u001a\u00020,2\u0006\u0010\b\u001a\u00020,8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u0010/\"\u0004\b6\u00101R$\u0010:\u001a\u0002092\u0006\u0010\b\u001a\u0002098G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010B\u001a\u00020A2\u0006\u0010\b\u001a\u00020A8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0017\u0010I\u001a\u0004\u0018\u00010A*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bJ\u0010KR$\u0010M\u001a\u00020L2\u0006\u0010\b\u001a\u00020L8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0017\u0010T\u001a\u0004\u0018\u00010L*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bU\u0010VR$\u0010X\u001a\u00020W2\u0006\u0010\b\u001a\u00020W8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0017\u0010_\u001a\u0004\u0018\u00010W*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b`\u0010aR$\u0010c\u001a\u00020b2\u0006\u0010\b\u001a\u00020b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010e\"\u0004\bf\u0010g¨\u0006k"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;", "value", "Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;", "nowPlayingInfo", "getNowPlayingInfo", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;", "setNowPlayingInfo", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)V", "clearNowPlayingInfo", "", "hasNowPlayingInfo", "", "nowPlayingInfoOrNull", "getNowPlayingInfoOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;", "Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;", "supportedCommands", "getSupportedCommands", "()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;", "setSupportedCommands", "(Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;)V", "clearSupportedCommands", "hasSupportedCommands", "supportedCommandsOrNull", "getSupportedCommandsOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;", "playbackQueue", "getPlaybackQueue", "()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;", "setPlaybackQueue", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V", "clearPlaybackQueue", "hasPlaybackQueue", "playbackQueueOrNull", "getPlaybackQueueOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;", "", "displayID", "getDisplayID", "()Ljava/lang/String;", "setDisplayID", "(Ljava/lang/String;)V", "clearDisplayID", "hasDisplayID", PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME, "getDisplayName", "setDisplayName", "clearDisplayName", "hasDisplayName", "Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;", "playbackState", "getPlaybackState", "()Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;", "setPlaybackState", "(Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;)V", "clearPlaybackState", "hasPlaybackState", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;", "playbackQueueCapabilities", "getPlaybackQueueCapabilities", "()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;", "setPlaybackQueueCapabilities", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;)V", "clearPlaybackQueueCapabilities", "hasPlaybackQueueCapabilities", "playbackQueueCapabilitiesOrNull", "getPlaybackQueueCapabilitiesOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueCapabilitiesProtobuf;", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "playerPath", "getPlayerPath", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "setPlayerPath", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V", "clearPlayerPath", "hasPlayerPath", "playerPathOrNull", "getPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;", "request", "getRequest", "()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;", "setRequest", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)V", "clearRequest", "hasRequest", "requestOrNull", "getRequestOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;", "", "playbackStateTimestamp", "getPlaybackStateTimestamp", "()D", "setPlaybackStateTimestamp", "(D)V", "clearPlaybackStateTimestamp", "hasPlaybackStateTimestamp", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final SetStateMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(SetStateMessageProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(SetStateMessageProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ SetStateMessageProtobuf _build() {
            SetStateMessageProtobuf setStateMessageProtobufBuild = this._builder.build();
            C19981l.m26524f(setStateMessageProtobufBuild, "build(...)");
            return setStateMessageProtobufBuild;
        }

        public final void clearDisplayID() {
            this._builder.clearDisplayID();
        }

        public final void clearDisplayName() {
            this._builder.clearDisplayName();
        }

        public final void clearNowPlayingInfo() {
            this._builder.clearNowPlayingInfo();
        }

        public final void clearPlaybackQueue() {
            this._builder.clearPlaybackQueue();
        }

        public final void clearPlaybackQueueCapabilities() {
            this._builder.clearPlaybackQueueCapabilities();
        }

        public final void clearPlaybackState() {
            this._builder.clearPlaybackState();
        }

        public final void clearPlaybackStateTimestamp() {
            this._builder.clearPlaybackStateTimestamp();
        }

        public final void clearPlayerPath() {
            this._builder.clearPlayerPath();
        }

        public final void clearRequest() {
            this._builder.clearRequest();
        }

        public final void clearSupportedCommands() {
            this._builder.clearSupportedCommands();
        }

        public final String getDisplayID() {
            String displayID = this._builder.getDisplayID();
            C19981l.m26524f(displayID, "getDisplayID(...)");
            return displayID;
        }

        public final String getDisplayName() {
            String displayName = this._builder.getDisplayName();
            C19981l.m26524f(displayName, "getDisplayName(...)");
            return displayName;
        }

        public final NowPlayingInfoProtobuf getNowPlayingInfo() {
            NowPlayingInfoProtobuf nowPlayingInfo = this._builder.getNowPlayingInfo();
            C19981l.m26524f(nowPlayingInfo, "getNowPlayingInfo(...)");
            return nowPlayingInfo;
        }

        public final NowPlayingInfoProtobuf getNowPlayingInfoOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SetStateMessageProtobufKtKt.getNowPlayingInfoOrNull(dsl._builder);
        }

        public final PlaybackQueueProtobuf getPlaybackQueue() {
            PlaybackQueueProtobuf playbackQueue = this._builder.getPlaybackQueue();
            C19981l.m26524f(playbackQueue, "getPlaybackQueue(...)");
            return playbackQueue;
        }

        public final PlaybackQueueCapabilitiesProtobuf getPlaybackQueueCapabilities() {
            PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilities = this._builder.getPlaybackQueueCapabilities();
            C19981l.m26524f(playbackQueueCapabilities, "getPlaybackQueueCapabilities(...)");
            return playbackQueueCapabilities;
        }

        public final PlaybackQueueCapabilitiesProtobuf getPlaybackQueueCapabilitiesOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SetStateMessageProtobufKtKt.getPlaybackQueueCapabilitiesOrNull(dsl._builder);
        }

        public final PlaybackQueueProtobuf getPlaybackQueueOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SetStateMessageProtobufKtKt.getPlaybackQueueOrNull(dsl._builder);
        }

        public final PlaybackStateProtobuf getPlaybackState() {
            PlaybackStateProtobuf playbackState = this._builder.getPlaybackState();
            C19981l.m26524f(playbackState, "getPlaybackState(...)");
            return playbackState;
        }

        public final double getPlaybackStateTimestamp() {
            return this._builder.getPlaybackStateTimestamp();
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPath() {
            NowPlayingPlayerPathProtobuf playerPath = this._builder.getPlayerPath();
            C19981l.m26524f(playerPath, "getPlayerPath(...)");
            return playerPath;
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPathOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SetStateMessageProtobufKtKt.getPlayerPathOrNull(dsl._builder);
        }

        public final PlaybackQueueRequestProtobuf getRequest() {
            PlaybackQueueRequestProtobuf request = this._builder.getRequest();
            C19981l.m26524f(request, "getRequest(...)");
            return request;
        }

        public final PlaybackQueueRequestProtobuf getRequestOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SetStateMessageProtobufKtKt.getRequestOrNull(dsl._builder);
        }

        public final SupportedCommandsProtobuf getSupportedCommands() {
            SupportedCommandsProtobuf supportedCommands = this._builder.getSupportedCommands();
            C19981l.m26524f(supportedCommands, "getSupportedCommands(...)");
            return supportedCommands;
        }

        public final SupportedCommandsProtobuf getSupportedCommandsOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SetStateMessageProtobufKtKt.getSupportedCommandsOrNull(dsl._builder);
        }

        public final boolean hasDisplayID() {
            return this._builder.hasDisplayID();
        }

        public final boolean hasDisplayName() {
            return this._builder.hasDisplayName();
        }

        public final boolean hasNowPlayingInfo() {
            return this._builder.hasNowPlayingInfo();
        }

        public final boolean hasPlaybackQueue() {
            return this._builder.hasPlaybackQueue();
        }

        public final boolean hasPlaybackQueueCapabilities() {
            return this._builder.hasPlaybackQueueCapabilities();
        }

        public final boolean hasPlaybackState() {
            return this._builder.hasPlaybackState();
        }

        public final boolean hasPlaybackStateTimestamp() {
            return this._builder.hasPlaybackStateTimestamp();
        }

        public final boolean hasPlayerPath() {
            return this._builder.hasPlayerPath();
        }

        public final boolean hasRequest() {
            return this._builder.hasRequest();
        }

        public final boolean hasSupportedCommands() {
            return this._builder.hasSupportedCommands();
        }

        public final void setDisplayID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setDisplayID(value);
        }

        public final void setDisplayName(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setDisplayName(value);
        }

        public final void setNowPlayingInfo(NowPlayingInfoProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setNowPlayingInfo(value);
        }

        public final void setPlaybackQueue(PlaybackQueueProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlaybackQueue(value);
        }

        public final void setPlaybackQueueCapabilities(PlaybackQueueCapabilitiesProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlaybackQueueCapabilities(value);
        }

        public final void setPlaybackState(PlaybackStateProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlaybackState(value);
        }

        public final void setPlaybackStateTimestamp(double d10) {
            this._builder.setPlaybackStateTimestamp(d10);
        }

        public final void setPlayerPath(NowPlayingPlayerPathProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlayerPath(value);
        }

        public final void setRequest(PlaybackQueueRequestProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setRequest(value);
        }

        public final void setSupportedCommands(SupportedCommandsProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setSupportedCommands(value);
        }

        private Dsl(SetStateMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private SetStateMessageProtobufKt() {
    }
}
