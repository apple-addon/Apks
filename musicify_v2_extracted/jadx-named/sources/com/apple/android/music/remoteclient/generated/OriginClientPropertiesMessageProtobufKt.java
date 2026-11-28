package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/OriginClientPropertiesMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OriginClientPropertiesMessageProtobufKt {
    public static final OriginClientPropertiesMessageProtobufKt INSTANCE = new OriginClientPropertiesMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/OriginClientPropertiesMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/OriginClientPropertiesMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/OriginClientPropertiesMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/OriginClientPropertiesMessageProtobuf;", "value", "", "lastPlayingTimestamp", "getLastPlayingTimestamp", "()D", "setLastPlayingTimestamp", "(D)V", "clearLastPlayingTimestamp", "", "hasLastPlayingTimestamp", "", "", "devicePlaybackSessionID", "getDevicePlaybackSessionID", "()Ljava/lang/String;", "setDevicePlaybackSessionID", "(Ljava/lang/String;)V", "clearDevicePlaybackSessionID", "hasDevicePlaybackSessionID", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final OriginClientPropertiesMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/OriginClientPropertiesMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/OriginClientPropertiesMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/OriginClientPropertiesMessageProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(OriginClientPropertiesMessageProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(OriginClientPropertiesMessageProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ OriginClientPropertiesMessageProtobuf _build() {
            OriginClientPropertiesMessageProtobuf originClientPropertiesMessageProtobufBuild = this._builder.build();
            C19981l.m26524f(originClientPropertiesMessageProtobufBuild, "build(...)");
            return originClientPropertiesMessageProtobufBuild;
        }

        public final void clearDevicePlaybackSessionID() {
            this._builder.clearDevicePlaybackSessionID();
        }

        public final void clearLastPlayingTimestamp() {
            this._builder.clearLastPlayingTimestamp();
        }

        public final String getDevicePlaybackSessionID() {
            String devicePlaybackSessionID = this._builder.getDevicePlaybackSessionID();
            C19981l.m26524f(devicePlaybackSessionID, "getDevicePlaybackSessionID(...)");
            return devicePlaybackSessionID;
        }

        public final double getLastPlayingTimestamp() {
            return this._builder.getLastPlayingTimestamp();
        }

        public final boolean hasDevicePlaybackSessionID() {
            return this._builder.hasDevicePlaybackSessionID();
        }

        public final boolean hasLastPlayingTimestamp() {
            return this._builder.hasLastPlayingTimestamp();
        }

        public final void setDevicePlaybackSessionID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setDevicePlaybackSessionID(value);
        }

        public final void setLastPlayingTimestamp(double d10) {
            this._builder.setLastPlayingTimestamp(d10);
        }

        private Dsl(OriginClientPropertiesMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private OriginClientPropertiesMessageProtobufKt() {
    }
}
