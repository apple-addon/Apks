package com.apple.android.music.remoteclient.generated;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SendCommandResultProtobufKt {
    public static final SendCommandResultProtobufKt INSTANCE = new SendCommandResultProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 C2\u00020\u0001:\u0002CDB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0012H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J-\u0010\u001e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0087\n¢\u0006\u0004\b\u001f\u0010\u001dJ0\u0010$\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0012H\u0087\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0007¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u000bJ\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R$\u00100\u001a\u00020+2\u0006\u0010\u0014\u001a\u00020+8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0017\u00103\u001a\u0004\u0018\u00010+*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b1\u00102R$\u00109\u001a\u0002042\u0006\u0010\u0014\u001a\u0002048G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001d\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00118F¢\u0006\u0006\u001a\u0004\b:\u0010;R$\u0010B\u001a\u00020=2\u0006\u0010\u0014\u001a\u00020=8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006E"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf;", "", "clearPlayerPath", "()V", "", "hasPlayerPath", "()Z", "clearSendError", "hasSendError", "Ldh/a;", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf;", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobufKt$Dsl$StatusesProxy;", "value", "addStatuses", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf;)V", "add", "plusAssignStatuses", "plusAssign", "", "values", "addAllStatuses", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllStatuses", "", "index", "setStatuses", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf;)V", "set", "clearStatuses", "(Ldh/a;)V", "clear", "clearSendErrorDescription", "hasSendErrorDescription", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf$Builder;", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "getPlayerPath", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "setPlayerPath", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V", "playerPath", "getPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "playerPathOrNull", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;", "getSendError", "()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;", "setSendError", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;)V", "sendError", "getStatuses", "()Ldh/a;", "statuses", "", "getSendErrorDescription", "()Ljava/lang/String;", "setSendErrorDescription", "(Ljava/lang/String;)V", "sendErrorDescription", "Companion", "StatusesProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final SendCommandResultProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(SendCommandResultProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandResultProtobufKt$Dsl$StatusesProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class StatusesProxy extends AbstractC18156b {
            private StatusesProxy() {
            }
        }

        public /* synthetic */ Dsl(SendCommandResultProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ SendCommandResultProtobuf _build() {
            SendCommandResultProtobuf sendCommandResultProtobufBuild = this._builder.build();
            C19981l.m26524f(sendCommandResultProtobufBuild, "build(...)");
            return sendCommandResultProtobufBuild;
        }

        public final /* synthetic */ void addAllStatuses(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllStatuses(values);
        }

        public final /* synthetic */ void addStatuses(C18155a c18155a, SendCommandResultStatusProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addStatuses(value);
        }

        public final void clearPlayerPath() {
            this._builder.clearPlayerPath();
        }

        public final void clearSendError() {
            this._builder.clearSendError();
        }

        public final void clearSendErrorDescription() {
            this._builder.clearSendErrorDescription();
        }

        public final /* synthetic */ void clearStatuses(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearStatuses();
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPath() {
            NowPlayingPlayerPathProtobuf playerPath = this._builder.getPlayerPath();
            C19981l.m26524f(playerPath, "getPlayerPath(...)");
            return playerPath;
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPathOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SendCommandResultProtobufKtKt.getPlayerPathOrNull(dsl._builder);
        }

        public final SendCommandResultMessageProtobuf.SendError getSendError() {
            SendCommandResultMessageProtobuf.SendError sendError = this._builder.getSendError();
            C19981l.m26524f(sendError, "getSendError(...)");
            return sendError;
        }

        public final String getSendErrorDescription() {
            String sendErrorDescription = this._builder.getSendErrorDescription();
            C19981l.m26524f(sendErrorDescription, "getSendErrorDescription(...)");
            return sendErrorDescription;
        }

        public final /* synthetic */ C18155a getStatuses() {
            List<SendCommandResultStatusProtobuf> statusesList = this._builder.getStatusesList();
            C19981l.m26524f(statusesList, "getStatusesList(...)");
            return new C18155a(statusesList);
        }

        public final boolean hasPlayerPath() {
            return this._builder.hasPlayerPath();
        }

        public final boolean hasSendError() {
            return this._builder.hasSendError();
        }

        public final boolean hasSendErrorDescription() {
            return this._builder.hasSendErrorDescription();
        }

        public final /* synthetic */ void plusAssignAllStatuses(C18155a<SendCommandResultStatusProtobuf, StatusesProxy> c18155a, Iterable<SendCommandResultStatusProtobuf> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllStatuses(c18155a, values);
        }

        public final /* synthetic */ void plusAssignStatuses(C18155a<SendCommandResultStatusProtobuf, StatusesProxy> c18155a, SendCommandResultStatusProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addStatuses(c18155a, value);
        }

        public final void setPlayerPath(NowPlayingPlayerPathProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlayerPath(value);
        }

        public final void setSendError(SendCommandResultMessageProtobuf.SendError value) {
            C19981l.m26525g(value, "value");
            this._builder.setSendError(value);
        }

        public final void setSendErrorDescription(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setSendErrorDescription(value);
        }

        public final /* synthetic */ void setStatuses(C18155a c18155a, int i10, SendCommandResultStatusProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setStatuses(i10, value);
        }

        private Dsl(SendCommandResultProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private SendCommandResultProtobufKt() {
    }
}
