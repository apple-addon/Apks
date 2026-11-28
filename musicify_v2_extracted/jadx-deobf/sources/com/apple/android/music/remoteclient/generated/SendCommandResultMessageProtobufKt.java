package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17989h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SendCommandResultMessageProtobufKt {
    public static final SendCommandResultMessageProtobufKt INSTANCE = new SendCommandResultMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 Z2\u00020\u0001:\u0003Z[\\B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0016\u0010\u0014J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0087\n¢\u0006\u0004\b\u001d\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0007¢\u0006\u0004\b#\u0010$J'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0\u000f2\u0006\u0010\u0012\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0\u000f2\u0006\u0010\u0012\u001a\u00020&H\u0087\n¢\u0006\u0004\b*\u0010)J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020&0\u0018H\u0007¢\u0006\u0004\b+\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020&0\u0018H\u0087\n¢\u0006\u0004\b,\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020&H\u0087\u0002¢\u0006\u0004\b-\u0010.J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0\u000fH\u0007¢\u0006\u0004\b/\u0010$J\r\u00100\u001a\u00020\t¢\u0006\u0004\b0\u0010\u000bJ\r\u00101\u001a\u00020\f¢\u0006\u0004\b1\u0010\u000eJ\r\u00102\u001a\u00020\t¢\u0006\u0004\b2\u0010\u000bJ\r\u00103\u001a\u00020\f¢\u0006\u0004\b3\u0010\u000eJ\r\u00104\u001a\u00020\t¢\u0006\u0004\b4\u0010\u000bJ\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R$\u0010<\u001a\u0002072\u0006\u0010\u0012\u001a\u0002078G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001d\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8F¢\u0006\u0006\u001a\u0004\b=\u0010>R\u001d\u0010A\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0\u000f8F¢\u0006\u0006\u001a\u0004\b@\u0010>R$\u0010G\u001a\u00020B2\u0006\u0010\u0012\u001a\u00020B8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010M\u001a\u00020H2\u0006\u0010\u0012\u001a\u00020H8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0017\u0010P\u001a\u0004\u0018\u00010H*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bN\u0010OR$\u0010V\u001a\u00020Q2\u0006\u0010\u0012\u001a\u00020Q8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0017\u0010Y\u001a\u0004\u0018\u00010Q*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006]"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;", "", "clearSendError", "()V", "", "hasSendError", "()Z", "Ldh/a;", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$HandlerReturnStatusProxy;", "value", "addHandlerReturnStatus", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;)V", "add", "plusAssignHandlerReturnStatus", "plusAssign", "", "values", "addAllHandlerReturnStatus", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllHandlerReturnStatus", "", "index", "setHandlerReturnStatus", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;)V", "set", "clearHandlerReturnStatus", "(Ldh/a;)V", "clear", "Lcom/google/protobuf/h;", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$HandlerReturnStatusDataProxy;", "addHandlerReturnStatusData", "(Ldh/a;Lcom/google/protobuf/h;)V", "plusAssignHandlerReturnStatusData", "addAllHandlerReturnStatusData", "plusAssignAllHandlerReturnStatusData", "setHandlerReturnStatusData", "(Ldh/a;ILcom/google/protobuf/h;)V", "clearHandlerReturnStatusData", "clearCommandID", "hasCommandID", "clearPlayerPath", "hasPlayerPath", "clearCommandResult", "hasCommandResult", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;", "getSendError", "()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;", "setSendError", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;)V", "sendError", "getHandlerReturnStatus", "()Ldh/a;", "handlerReturnStatus", "getHandlerReturnStatusData", "handlerReturnStatusData", "", "getCommandID", "()Ljava/lang/String;", "setCommandID", "(Ljava/lang/String;)V", "commandID", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "getPlayerPath", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "setPlayerPath", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V", "playerPath", "getPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "playerPathOrNull", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;", "getCommandResult", "()Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;", "setCommandResult", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;)V", "commandResult", "getCommandResultOrNull", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;", "commandResultOrNull", "Companion", "HandlerReturnStatusProxy", "HandlerReturnStatusDataProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final SendCommandResultMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(SendCommandResultMessageProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$HandlerReturnStatusDataProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class HandlerReturnStatusDataProxy extends AbstractC18156b {
            private HandlerReturnStatusDataProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobufKt$Dsl$HandlerReturnStatusProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class HandlerReturnStatusProxy extends AbstractC18156b {
            private HandlerReturnStatusProxy() {
            }
        }

        public /* synthetic */ Dsl(SendCommandResultMessageProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ SendCommandResultMessageProtobuf _build() {
            SendCommandResultMessageProtobuf sendCommandResultMessageProtobufBuild = this._builder.build();
            C19981l.m26524f(sendCommandResultMessageProtobufBuild, "build(...)");
            return sendCommandResultMessageProtobufBuild;
        }

        public final /* synthetic */ void addAllHandlerReturnStatus(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllHandlerReturnStatus(values);
        }

        public final /* synthetic */ void addAllHandlerReturnStatusData(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllHandlerReturnStatusData(values);
        }

        public final /* synthetic */ void addHandlerReturnStatus(C18155a c18155a, SendCommandResultMessageProtobuf.CommandHandlerStatus value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addHandlerReturnStatus(value);
        }

        public final /* synthetic */ void addHandlerReturnStatusData(C18155a c18155a, AbstractC17989h value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addHandlerReturnStatusData(value);
        }

        public final void clearCommandID() {
            this._builder.clearCommandID();
        }

        public final void clearCommandResult() {
            this._builder.clearCommandResult();
        }

        public final /* synthetic */ void clearHandlerReturnStatus(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearHandlerReturnStatus();
        }

        public final /* synthetic */ void clearHandlerReturnStatusData(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearHandlerReturnStatusData();
        }

        public final void clearPlayerPath() {
            this._builder.clearPlayerPath();
        }

        public final void clearSendError() {
            this._builder.clearSendError();
        }

        public final String getCommandID() {
            String commandID = this._builder.getCommandID();
            C19981l.m26524f(commandID, "getCommandID(...)");
            return commandID;
        }

        public final SendCommandResultProtobuf getCommandResult() {
            SendCommandResultProtobuf commandResult = this._builder.getCommandResult();
            C19981l.m26524f(commandResult, "getCommandResult(...)");
            return commandResult;
        }

        public final SendCommandResultProtobuf getCommandResultOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SendCommandResultMessageProtobufKtKt.getCommandResultOrNull(dsl._builder);
        }

        public final /* synthetic */ C18155a getHandlerReturnStatus() {
            List<SendCommandResultMessageProtobuf.CommandHandlerStatus> handlerReturnStatusList = this._builder.getHandlerReturnStatusList();
            C19981l.m26524f(handlerReturnStatusList, "getHandlerReturnStatusList(...)");
            return new C18155a(handlerReturnStatusList);
        }

        public final /* synthetic */ C18155a getHandlerReturnStatusData() {
            List<AbstractC17989h> handlerReturnStatusDataList = this._builder.getHandlerReturnStatusDataList();
            C19981l.m26524f(handlerReturnStatusDataList, "getHandlerReturnStatusDataList(...)");
            return new C18155a(handlerReturnStatusDataList);
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPath() {
            NowPlayingPlayerPathProtobuf playerPath = this._builder.getPlayerPath();
            C19981l.m26524f(playerPath, "getPlayerPath(...)");
            return playerPath;
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPathOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SendCommandResultMessageProtobufKtKt.getPlayerPathOrNull(dsl._builder);
        }

        public final SendCommandResultMessageProtobuf.SendError getSendError() {
            SendCommandResultMessageProtobuf.SendError sendError = this._builder.getSendError();
            C19981l.m26524f(sendError, "getSendError(...)");
            return sendError;
        }

        public final boolean hasCommandID() {
            return this._builder.hasCommandID();
        }

        public final boolean hasCommandResult() {
            return this._builder.hasCommandResult();
        }

        public final boolean hasPlayerPath() {
            return this._builder.hasPlayerPath();
        }

        public final boolean hasSendError() {
            return this._builder.hasSendError();
        }

        public final /* synthetic */ void plusAssignAllHandlerReturnStatus(C18155a<SendCommandResultMessageProtobuf.CommandHandlerStatus, HandlerReturnStatusProxy> c18155a, Iterable<? extends SendCommandResultMessageProtobuf.CommandHandlerStatus> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllHandlerReturnStatus(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllHandlerReturnStatusData(C18155a<AbstractC17989h, HandlerReturnStatusDataProxy> c18155a, Iterable<? extends AbstractC17989h> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllHandlerReturnStatusData(c18155a, values);
        }

        public final /* synthetic */ void plusAssignHandlerReturnStatus(C18155a<SendCommandResultMessageProtobuf.CommandHandlerStatus, HandlerReturnStatusProxy> c18155a, SendCommandResultMessageProtobuf.CommandHandlerStatus value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addHandlerReturnStatus(c18155a, value);
        }

        public final /* synthetic */ void plusAssignHandlerReturnStatusData(C18155a<AbstractC17989h, HandlerReturnStatusDataProxy> c18155a, AbstractC17989h value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addHandlerReturnStatusData(c18155a, value);
        }

        public final void setCommandID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setCommandID(value);
        }

        public final void setCommandResult(SendCommandResultProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setCommandResult(value);
        }

        public final /* synthetic */ void setHandlerReturnStatus(C18155a c18155a, int i10, SendCommandResultMessageProtobuf.CommandHandlerStatus value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setHandlerReturnStatus(i10, value);
        }

        public final /* synthetic */ void setHandlerReturnStatusData(C18155a c18155a, int i10, AbstractC17989h value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setHandlerReturnStatusData(i10, value);
        }

        public final void setPlayerPath(NowPlayingPlayerPathProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlayerPath(value);
        }

        public final void setSendError(SendCommandResultMessageProtobuf.SendError value) {
            C19981l.m26525g(value, "value");
            this._builder.setSendError(value);
        }

        private Dsl(SendCommandResultMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private SendCommandResultMessageProtobufKt() {
    }
}
