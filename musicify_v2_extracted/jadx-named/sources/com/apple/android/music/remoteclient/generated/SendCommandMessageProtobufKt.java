package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.model.notifications.InappNotificationsDB;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SendCommandMessageProtobufKt {
    public static final SendCommandMessageProtobufKt INSTANCE = new SendCommandMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012J\u0006\u0010$\u001a\u00020\u0010J\u0006\u0010%\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u0013*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u001e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010&\u001a\u0004\u0018\u00010\u001e*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;", "value", "Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;", InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_COMMAND, "getCommand", "()Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;", "setCommand", "(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)V", "clearCommand", "", "hasCommand", "", "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;", "options", "getOptions", "()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;", "setOptions", "(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V", "clearOptions", "hasOptions", "optionsOrNull", "getOptionsOrNull", "(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "playerPath", "getPlayerPath", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "setPlayerPath", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V", "clearPlayerPath", "hasPlayerPath", "playerPathOrNull", "getPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final SendCommandMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(SendCommandMessageProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(SendCommandMessageProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ SendCommandMessageProtobuf _build() {
            SendCommandMessageProtobuf sendCommandMessageProtobufBuild = this._builder.build();
            C19981l.m26524f(sendCommandMessageProtobufBuild, "build(...)");
            return sendCommandMessageProtobufBuild;
        }

        public final void clearCommand() {
            this._builder.clearCommand();
        }

        public final void clearOptions() {
            this._builder.clearOptions();
        }

        public final void clearPlayerPath() {
            this._builder.clearPlayerPath();
        }

        public final CommandProtobuf getCommand() {
            CommandProtobuf command = this._builder.getCommand();
            C19981l.m26524f(command, "getCommand(...)");
            return command;
        }

        public final CommandOptionsProtobuf getOptions() {
            CommandOptionsProtobuf options = this._builder.getOptions();
            C19981l.m26524f(options, "getOptions(...)");
            return options;
        }

        public final CommandOptionsProtobuf getOptionsOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SendCommandMessageProtobufKtKt.getOptionsOrNull(dsl._builder);
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPath() {
            NowPlayingPlayerPathProtobuf playerPath = this._builder.getPlayerPath();
            C19981l.m26524f(playerPath, "getPlayerPath(...)");
            return playerPath;
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPathOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SendCommandMessageProtobufKtKt.getPlayerPathOrNull(dsl._builder);
        }

        public final boolean hasCommand() {
            return this._builder.hasCommand();
        }

        public final boolean hasOptions() {
            return this._builder.hasOptions();
        }

        public final boolean hasPlayerPath() {
            return this._builder.hasPlayerPath();
        }

        public final void setCommand(CommandProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setCommand(value);
        }

        public final void setOptions(CommandOptionsProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setOptions(value);
        }

        public final void setPlayerPath(NowPlayingPlayerPathProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlayerPath(value);
        }

        private Dsl(SendCommandMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private SendCommandMessageProtobufKt() {
    }
}
