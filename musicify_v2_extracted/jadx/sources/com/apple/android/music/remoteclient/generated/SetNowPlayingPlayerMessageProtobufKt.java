package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SetNowPlayingPlayerMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SetNowPlayingPlayerMessageProtobufKt {
    public static final SetNowPlayingPlayerMessageProtobufKt INSTANCE = new SetNowPlayingPlayerMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u0004\u0018\u00010\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SetNowPlayingPlayerMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/SetNowPlayingPlayerMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SetNowPlayingPlayerMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/SetNowPlayingPlayerMessageProtobuf;", "value", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "playerPath", "getPlayerPath", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "setPlayerPath", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V", "clearPlayerPath", "", "hasPlayerPath", "", "playerPathOrNull", "getPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetNowPlayingPlayerMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final SetNowPlayingPlayerMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SetNowPlayingPlayerMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SetNowPlayingPlayerMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SetNowPlayingPlayerMessageProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final /* synthetic */ Dsl _create(SetNowPlayingPlayerMessageProtobuf.Builder builder) {
                l.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(SetNowPlayingPlayerMessageProtobuf.Builder builder, C5263g c5263g) {
            this(builder);
        }

        public final /* synthetic */ SetNowPlayingPlayerMessageProtobuf _build() {
            SetNowPlayingPlayerMessageProtobuf setNowPlayingPlayerMessageProtobufBuild = this._builder.build();
            l.f(setNowPlayingPlayerMessageProtobufBuild, "build(...)");
            return setNowPlayingPlayerMessageProtobufBuild;
        }

        public final void clearPlayerPath() {
            this._builder.clearPlayerPath();
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPath() {
            NowPlayingPlayerPathProtobuf playerPath = this._builder.getPlayerPath();
            l.f(playerPath, "getPlayerPath(...)");
            return playerPath;
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPathOrNull(Dsl dsl) {
            l.g(dsl, "<this>");
            return SetNowPlayingPlayerMessageProtobufKtKt.getPlayerPathOrNull(dsl._builder);
        }

        public final boolean hasPlayerPath() {
            return this._builder.hasPlayerPath();
        }

        public final void setPlayerPath(NowPlayingPlayerPathProtobuf value) {
            l.g(value, "value");
            this._builder.setPlayerPath(value);
        }

        private Dsl(SetNowPlayingPlayerMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private SetNowPlayingPlayerMessageProtobufKt() {
    }
}
