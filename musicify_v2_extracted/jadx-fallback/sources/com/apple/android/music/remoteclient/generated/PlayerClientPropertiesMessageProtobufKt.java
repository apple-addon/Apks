package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerClientPropertiesMessageProtobufKt {
    public static final com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKt INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u001c\u001a\u00020\u0010J\u0006\u0010\u001d\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u0004\u0018\u00010\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf;", "value", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "playerPath", "getPlayerPath", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "setPlayerPath", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V", "clearPlayerPath", "", "hasPlayerPath", "", "playerPathOrNull", "getPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "", "lastPlayingTimestamp", "getLastPlayingTimestamp", "()D", "setLastPlayingTimestamp", "(D)V", "clearLastPlayingTimestamp", "hasLastPlayingTimestamp", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {
        public static final com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKt.Dsl.Companion Companion = null;
        private final com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/PlayerClientPropertiesMessageProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final /* synthetic */ com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKt.Dsl _create(com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf.Builder r2) {
                    r1 = this;
                    java.lang.String r1 = "builder"
                    kotlin.jvm.internal.l.g(r2, r1)
                    com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKt$Dsl r1 = new com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKt$Dsl
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKt$Dsl$Companion r0 = new com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKt$Dsl$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKt.Dsl.Companion = r0
                return
        }

        private Dsl(com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf.Builder r1) {
                r0 = this;
                r0.<init>()
                r0._builder = r1
                return
        }

        public /* synthetic */ Dsl(com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf.Builder r1, kotlin.jvm.internal.C5263g r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public final /* synthetic */ com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf _build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf r1 = r1.build()
                java.lang.String r0 = "build(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final void clearLastPlayingTimestamp() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf$Builder r0 = r0._builder
                r0.clearLastPlayingTimestamp()
                return
        }

        public final void clearPlayerPath() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf$Builder r0 = r0._builder
                r0.clearPlayerPath()
                return
        }

        public final double getLastPlayingTimestamp() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf$Builder r2 = r2._builder
                double r0 = r2.getLastPlayingTimestamp()
                return r0
        }

        public final com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r1.getPlayerPath()
                java.lang.String r0 = "getPlayerPath(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPathOrNull(com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKt.Dsl r1) {
                r0 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf$Builder r0 = r1._builder
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKtKt.getPlayerPathOrNull(r0)
                return r0
        }

        public final boolean hasLastPlayingTimestamp() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasLastPlayingTimestamp()
                return r0
        }

        public final boolean hasPlayerPath() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasPlayerPath()
                return r0
        }

        public final void setLastPlayingTimestamp(double r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf$Builder r0 = r0._builder
                r0.setLastPlayingTimestamp(r1)
                return
        }

        public final void setPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobuf$Builder r1 = r1._builder
                r1.setPlayerPath(r2)
                return
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKt r0 = new com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKt
            r0.<init>()
            com.apple.android.music.remoteclient.generated.PlayerClientPropertiesMessageProtobufKt.INSTANCE = r0
            return
    }

    private PlayerClientPropertiesMessageProtobufKt() {
            r0 = this;
            r0.<init>()
            return
    }
}
