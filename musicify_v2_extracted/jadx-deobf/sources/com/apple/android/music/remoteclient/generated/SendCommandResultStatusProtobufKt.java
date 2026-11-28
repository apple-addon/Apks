package com.apple.android.music.remoteclient.generated;

import com.apple.mediaservices.amskit.AMSException;
import com.google.protobuf.AbstractC17989h;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SendCommandResultStatusProtobufKt {
    public static final SendCommandResultStatusProtobufKt INSTANCE = new SendCommandResultStatusProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001EB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R$\u0010 \u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020!8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010,\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020'8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0017\u0010/\u001a\u0004\u0018\u00010'*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b-\u0010.R$\u00105\u001a\u0002002\u0006\u0010\u001b\u001a\u0002008G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0017\u00108\u001a\u0004\u0018\u000100*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b6\u00107R$\u0010>\u001a\u0002092\u0006\u0010\u001b\u001a\u0002098G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010D\u001a\u00020?2\u0006\u0010\u001b\u001a\u00020?8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006F"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf;", "", "clearStatusCode", "()V", "", "hasStatusCode", "()Z", "clearType", "hasType", "clearDialog", "hasDialog", "clearError", "hasError", "clearCustomData", "hasCustomData", "clearCustomDataType", "hasCustomDataType", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$Builder;", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;", "value", "getStatusCode", "()Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;", "setStatusCode", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$CommandHandlerStatus;)V", AMSException.ErrorStatusCode, "Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;", "getType", "()Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;", "setType", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;)V", "type", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;", "getDialog", "()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;", "setDialog", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)V", "dialog", "getDialogOrNull", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;", "dialogOrNull", "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;", "getError", "()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;", "setError", "(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V", "error", "getErrorOrNull", "(Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;", "errorOrNull", "Lcom/google/protobuf/h;", "getCustomData", "()Lcom/google/protobuf/h;", "setCustomData", "(Lcom/google/protobuf/h;)V", "customData", "", "getCustomDataType", "()Ljava/lang/String;", "setCustomDataType", "(Ljava/lang/String;)V", "customDataType", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final SendCommandResultStatusProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(SendCommandResultStatusProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(SendCommandResultStatusProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ SendCommandResultStatusProtobuf _build() {
            SendCommandResultStatusProtobuf sendCommandResultStatusProtobufBuild = this._builder.build();
            C19981l.m26524f(sendCommandResultStatusProtobufBuild, "build(...)");
            return sendCommandResultStatusProtobufBuild;
        }

        public final void clearCustomData() {
            this._builder.clearCustomData();
        }

        public final void clearCustomDataType() {
            this._builder.clearCustomDataType();
        }

        public final void clearDialog() {
            this._builder.clearDialog();
        }

        public final void clearError() {
            this._builder.clearError();
        }

        public final void clearStatusCode() {
            this._builder.clearStatusCode();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        public final AbstractC17989h getCustomData() {
            AbstractC17989h customData = this._builder.getCustomData();
            C19981l.m26524f(customData, "getCustomData(...)");
            return customData;
        }

        public final String getCustomDataType() {
            String customDataType = this._builder.getCustomDataType();
            C19981l.m26524f(customDataType, "getCustomDataType(...)");
            return customDataType;
        }

        public final SendCommandResultHandlerDialogProtobuf getDialog() {
            SendCommandResultHandlerDialogProtobuf dialog = this._builder.getDialog();
            C19981l.m26524f(dialog, "getDialog(...)");
            return dialog;
        }

        public final SendCommandResultHandlerDialogProtobuf getDialogOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SendCommandResultStatusProtobufKtKt.getDialogOrNull(dsl._builder);
        }

        public final ErrorProtobuf getError() {
            ErrorProtobuf error = this._builder.getError();
            C19981l.m26524f(error, "getError(...)");
            return error;
        }

        public final ErrorProtobuf getErrorOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SendCommandResultStatusProtobufKtKt.getErrorOrNull(dsl._builder);
        }

        public final SendCommandResultMessageProtobuf.CommandHandlerStatus getStatusCode() {
            SendCommandResultMessageProtobuf.CommandHandlerStatus statusCode = this._builder.getStatusCode();
            C19981l.m26524f(statusCode, "getStatusCode(...)");
            return statusCode;
        }

        public final SendCommandResultStatusProtobuf.SendCommandResultType getType() {
            SendCommandResultStatusProtobuf.SendCommandResultType type = this._builder.getType();
            C19981l.m26524f(type, "getType(...)");
            return type;
        }

        public final boolean hasCustomData() {
            return this._builder.hasCustomData();
        }

        public final boolean hasCustomDataType() {
            return this._builder.hasCustomDataType();
        }

        public final boolean hasDialog() {
            return this._builder.hasDialog();
        }

        public final boolean hasError() {
            return this._builder.hasError();
        }

        public final boolean hasStatusCode() {
            return this._builder.hasStatusCode();
        }

        public final boolean hasType() {
            return this._builder.hasType();
        }

        public final void setCustomData(AbstractC17989h value) {
            C19981l.m26525g(value, "value");
            this._builder.setCustomData(value);
        }

        public final void setCustomDataType(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setCustomDataType(value);
        }

        public final void setDialog(SendCommandResultHandlerDialogProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setDialog(value);
        }

        public final void setError(ErrorProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setError(value);
        }

        public final void setStatusCode(SendCommandResultMessageProtobuf.CommandHandlerStatus value) {
            C19981l.m26525g(value, "value");
            this._builder.setStatusCode(value);
        }

        public final void setType(SendCommandResultStatusProtobuf.SendCommandResultType value) {
            C19981l.m26525g(value, "value");
            this._builder.setType(value);
        }

        private Dsl(SendCommandResultStatusProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private SendCommandResultStatusProtobufKt() {
    }
}
