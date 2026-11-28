package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C0;
import com.google.protobuf.C4908q;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SendCommandResultMessageProtobuf extends I implements SendCommandResultMessageProtobufOrBuilder {
    public static final int COMMANDID_FIELD_NUMBER = 4;
    public static final int COMMANDRESULT_FIELD_NUMBER = 6;
    public static final int HANDLERRETURNSTATUSDATA_FIELD_NUMBER = 3;
    public static final int HANDLERRETURNSTATUS_FIELD_NUMBER = 2;
    public static final int PLAYERPATH_FIELD_NUMBER = 5;
    public static final int SENDERROR_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object commandID_;
    private SendCommandResultProtobuf commandResult_;
    private List<AbstractC4890h> handlerReturnStatusData_;
    private List<Integer> handlerReturnStatus_;
    private byte memoizedIsInitialized;
    private NowPlayingPlayerPathProtobuf playerPath_;
    private int sendError_;
    private static final K.h.a<Integer, CommandHandlerStatus> handlerReturnStatus_converter_ = new K.h.a<Integer, CommandHandlerStatus>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.1
        @Override // com.google.protobuf.K.h.a
        public CommandHandlerStatus convert(Integer num) {
            CommandHandlerStatus commandHandlerStatusForNumber = CommandHandlerStatus.forNumber(num.intValue());
            return commandHandlerStatusForNumber == null ? CommandHandlerStatus.CommandHandlerStatus_Success : commandHandlerStatusForNumber;
        }
    };
    private static final SendCommandResultMessageProtobuf DEFAULT_INSTANCE = new SendCommandResultMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<SendCommandResultMessageProtobuf> PARSER = new AbstractC4880c<SendCommandResultMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.2
        @Override // com.google.protobuf.InterfaceC4912s0
        public SendCommandResultMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SendCommandResultMessageProtobuf.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC4892i, c4919x);
                return builderNewBuilder.buildPartial();
            } catch (K0 e10) {
                L lA = e10.a();
                lA.f55777a = builderNewBuilder.buildPartial();
                throw lA;
            } catch (L e11) {
                e11.f55777a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                L l = new L(e12);
                l.f55777a = builderNewBuilder.buildPartial();
                throw l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements SendCommandResultMessageProtobufOrBuilder {
        private int bitField0_;
        private Object commandID_;
        private C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> commandResultBuilder_;
        private SendCommandResultProtobuf commandResult_;
        private List<AbstractC4890h> handlerReturnStatusData_;
        private List<Integer> handlerReturnStatus_;
        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;
        private int sendError_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                sendCommandResultMessageProtobuf.sendError_ = this.sendError_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 8) != 0) {
                sendCommandResultMessageProtobuf.commandID_ = this.commandID_;
                i10 |= 2;
            }
            if ((i11 & 16) != 0) {
                C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
                sendCommandResultMessageProtobuf.playerPath_ = c10 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c10.b();
                i10 |= 4;
            }
            if ((i11 & 32) != 0) {
                C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c11 = this.commandResultBuilder_;
                sendCommandResultMessageProtobuf.commandResult_ = c11 == null ? this.commandResult_ : (SendCommandResultProtobuf) c11.b();
                i10 |= 8;
            }
            sendCommandResultMessageProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf) {
            if ((this.bitField0_ & 2) != 0) {
                this.handlerReturnStatus_ = Collections.unmodifiableList(this.handlerReturnStatus_);
                this.bitField0_ &= -3;
            }
            sendCommandResultMessageProtobuf.handlerReturnStatus_ = this.handlerReturnStatus_;
            if ((this.bitField0_ & 4) != 0) {
                this.handlerReturnStatusData_ = Collections.unmodifiableList(this.handlerReturnStatusData_);
                this.bitField0_ &= -5;
            }
            sendCommandResultMessageProtobuf.handlerReturnStatusData_ = this.handlerReturnStatusData_;
        }

        private void ensureHandlerReturnStatusDataIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.handlerReturnStatusData_ = new ArrayList(this.handlerReturnStatusData_);
                this.bitField0_ |= 4;
            }
        }

        private void ensureHandlerReturnStatusIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.handlerReturnStatus_ = new ArrayList(this.handlerReturnStatus_);
                this.bitField0_ |= 2;
            }
        }

        private C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> getCommandResultFieldBuilder() {
            if (this.commandResultBuilder_ == null) {
                this.commandResultBuilder_ = new C0<>(getCommandResult(), getParentForChildren(), isClean());
                this.commandResult_ = null;
            }
            return this.commandResultBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_descriptor;
        }

        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
            if (this.playerPathBuilder_ == null) {
                this.playerPathBuilder_ = new C0<>(getPlayerPath(), getParentForChildren(), isClean());
                this.playerPath_ = null;
            }
            return this.playerPathBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getPlayerPathFieldBuilder();
                getCommandResultFieldBuilder();
            }
        }

        public Builder addAllHandlerReturnStatus(Iterable<? extends CommandHandlerStatus> iterable) {
            ensureHandlerReturnStatusIsMutable();
            Iterator<? extends CommandHandlerStatus> it = iterable.iterator();
            while (it.hasNext()) {
                this.handlerReturnStatus_.add(Integer.valueOf(it.next().getNumber()));
            }
            onChanged();
            return this;
        }

        public Builder addAllHandlerReturnStatusData(Iterable<? extends AbstractC4890h> iterable) {
            ensureHandlerReturnStatusDataIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.handlerReturnStatusData_);
            onChanged();
            return this;
        }

        public Builder addHandlerReturnStatus(CommandHandlerStatus commandHandlerStatus) {
            commandHandlerStatus.getClass();
            ensureHandlerReturnStatusIsMutable();
            this.handlerReturnStatus_.add(Integer.valueOf(commandHandlerStatus.getNumber()));
            onChanged();
            return this;
        }

        public Builder addHandlerReturnStatusData(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureHandlerReturnStatusDataIsMutable();
            this.handlerReturnStatusData_.add(abstractC4890h);
            onChanged();
            return this;
        }

        public Builder clearCommandID() {
            this.commandID_ = SendCommandResultMessageProtobuf.getDefaultInstance().getCommandID();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearCommandResult() {
            this.bitField0_ &= -33;
            this.commandResult_ = null;
            C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c10 = this.commandResultBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.commandResultBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearHandlerReturnStatus() {
            this.handlerReturnStatus_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearHandlerReturnStatusData() {
            this.handlerReturnStatusData_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearPlayerPath() {
            this.bitField0_ &= -17;
            this.playerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSendError() {
            this.bitField0_ &= -2;
            this.sendError_ = 0;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public String getCommandID() {
            Object obj = this.commandID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.commandID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public AbstractC4890h getCommandIDBytes() {
            Object obj = this.commandID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.commandID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public SendCommandResultProtobuf getCommandResult() {
            C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c10 = this.commandResultBuilder_;
            if (c10 != null) {
                return (SendCommandResultProtobuf) c10.e();
            }
            SendCommandResultProtobuf sendCommandResultProtobuf = this.commandResult_;
            return sendCommandResultProtobuf == null ? SendCommandResultProtobuf.getDefaultInstance() : sendCommandResultProtobuf;
        }

        public SendCommandResultProtobuf.Builder getCommandResultBuilder() {
            this.bitField0_ |= 32;
            onChanged();
            return (SendCommandResultProtobuf.Builder) getCommandResultFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public SendCommandResultProtobufOrBuilder getCommandResultOrBuilder() {
            C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c10 = this.commandResultBuilder_;
            if (c10 != null) {
                return (SendCommandResultProtobufOrBuilder) c10.f();
            }
            SendCommandResultProtobuf sendCommandResultProtobuf = this.commandResult_;
            return sendCommandResultProtobuf == null ? SendCommandResultProtobuf.getDefaultInstance() : sendCommandResultProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public CommandHandlerStatus getHandlerReturnStatus(int i10) {
            return (CommandHandlerStatus) SendCommandResultMessageProtobuf.handlerReturnStatus_converter_.convert(this.handlerReturnStatus_.get(i10));
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public int getHandlerReturnStatusCount() {
            return this.handlerReturnStatus_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public AbstractC4890h getHandlerReturnStatusData(int i10) {
            return this.handlerReturnStatusData_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public int getHandlerReturnStatusDataCount() {
            return this.handlerReturnStatusData_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public List<AbstractC4890h> getHandlerReturnStatusDataList() {
            return (this.bitField0_ & 4) != 0 ? Collections.unmodifiableList(this.handlerReturnStatusData_) : this.handlerReturnStatusData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public List<CommandHandlerStatus> getHandlerReturnStatusList() {
            return new K.h(this.handlerReturnStatus_, SendCommandResultMessageProtobuf.handlerReturnStatus_converter_);
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobuf) c10.e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= 16;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c10.f();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public SendError getSendError() {
            SendError sendErrorForNumber = SendError.forNumber(this.sendError_);
            return sendErrorForNumber == null ? SendError.SendError_None : sendErrorForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public boolean hasCommandID() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public boolean hasCommandResult() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public boolean hasPlayerPath() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public boolean hasSendError() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_fieldAccessorTable;
            fVar.c(SendCommandResultMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return !hasCommandResult() || getCommandResult().isInitialized();
        }

        public Builder mergeCommandResult(SendCommandResultProtobuf sendCommandResultProtobuf) {
            SendCommandResultProtobuf sendCommandResultProtobuf2;
            C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c10 = this.commandResultBuilder_;
            if (c10 != null) {
                c10.g(sendCommandResultProtobuf);
            } else if ((this.bitField0_ & 32) == 0 || (sendCommandResultProtobuf2 = this.commandResult_) == null || sendCommandResultProtobuf2 == SendCommandResultProtobuf.getDefaultInstance()) {
                this.commandResult_ = sendCommandResultProtobuf;
            } else {
                getCommandResultBuilder().mergeFrom(sendCommandResultProtobuf);
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder mergePlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf2;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.g(nowPlayingPlayerPathProtobuf);
            } else if ((this.bitField0_ & 16) == 0 || (nowPlayingPlayerPathProtobuf2 = this.playerPath_) == null || nowPlayingPlayerPathProtobuf2 == NowPlayingPlayerPathProtobuf.getDefaultInstance()) {
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                getPlayerPathBuilder().mergeFrom(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setCommandID(String str) {
            str.getClass();
            this.commandID_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setCommandIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.commandID_ = abstractC4890h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setCommandResult(SendCommandResultProtobuf sendCommandResultProtobuf) {
            C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c10 = this.commandResultBuilder_;
            if (c10 == null) {
                sendCommandResultProtobuf.getClass();
                this.commandResult_ = sendCommandResultProtobuf;
            } else {
                c10.i(sendCommandResultProtobuf);
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setHandlerReturnStatus(int i10, CommandHandlerStatus commandHandlerStatus) {
            commandHandlerStatus.getClass();
            ensureHandlerReturnStatusIsMutable();
            this.handlerReturnStatus_.set(i10, Integer.valueOf(commandHandlerStatus.getNumber()));
            onChanged();
            return this;
        }

        public Builder setHandlerReturnStatusData(int i10, AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureHandlerReturnStatusDataIsMutable();
            this.handlerReturnStatusData_.set(i10, abstractC4890h);
            onChanged();
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                c10.i(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setSendError(SendError sendError) {
            sendError.getClass();
            this.bitField0_ |= 1;
            this.sendError_ = sendError.getNumber();
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.sendError_ = 0;
            List list = Collections.EMPTY_LIST;
            this.handlerReturnStatus_ = list;
            this.handlerReturnStatusData_ = list;
            this.commandID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendCommandResultMessageProtobuf build() {
            SendCommandResultMessageProtobuf sendCommandResultMessageProtobufBuildPartial = buildPartial();
            if (sendCommandResultMessageProtobufBuildPartial.isInitialized()) {
                return sendCommandResultMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) sendCommandResultMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendCommandResultMessageProtobuf buildPartial() {
            SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf = new SendCommandResultMessageProtobuf(this);
            buildPartialRepeatedFields(sendCommandResultMessageProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(sendCommandResultMessageProtobuf);
            }
            onBuilt();
            return sendCommandResultMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SendCommandResultMessageProtobuf getDefaultInstanceForType() {
            return SendCommandResultMessageProtobuf.getDefaultInstance();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder setField(C4908q.g gVar, Object obj) {
            return (Builder) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
            return (Builder) super.mo31setRepeatedField(gVar, i10, obj);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final Builder setUnknownFields(M0 m10) {
            return (Builder) super.setUnknownFields(m10);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo28clearOneof(C4908q.k kVar) {
            return (Builder) super.mo28clearOneof(kVar);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo30mergeUnknownFields(M0 m10) {
            return (Builder) super.mo30mergeUnknownFields(m10);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.sendError_ = 0;
            List list = Collections.EMPTY_LIST;
            this.handlerReturnStatus_ = list;
            this.bitField0_ = 0;
            this.handlerReturnStatusData_ = list;
            this.commandID_ = "";
            this.playerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            this.commandResult_ = null;
            C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c11 = this.commandResultBuilder_;
            if (c11 != null) {
                c11.f55632a = null;
                this.commandResultBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SendCommandResultMessageProtobuf) {
                return mergeFrom((SendCommandResultMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setCommandResult(SendCommandResultProtobuf.Builder builder) {
            C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c10 = this.commandResultBuilder_;
            if (c10 == null) {
                this.commandResult_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 == null) {
                this.playerPath_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.sendError_ = 0;
            List list = Collections.EMPTY_LIST;
            this.handlerReturnStatus_ = list;
            this.handlerReturnStatusData_ = list;
            this.commandID_ = "";
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf) {
            if (sendCommandResultMessageProtobuf == SendCommandResultMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (sendCommandResultMessageProtobuf.hasSendError()) {
                setSendError(sendCommandResultMessageProtobuf.getSendError());
            }
            if (!sendCommandResultMessageProtobuf.handlerReturnStatus_.isEmpty()) {
                if (this.handlerReturnStatus_.isEmpty()) {
                    this.handlerReturnStatus_ = sendCommandResultMessageProtobuf.handlerReturnStatus_;
                    this.bitField0_ &= -3;
                } else {
                    ensureHandlerReturnStatusIsMutable();
                    this.handlerReturnStatus_.addAll(sendCommandResultMessageProtobuf.handlerReturnStatus_);
                }
                onChanged();
            }
            if (!sendCommandResultMessageProtobuf.handlerReturnStatusData_.isEmpty()) {
                if (this.handlerReturnStatusData_.isEmpty()) {
                    this.handlerReturnStatusData_ = sendCommandResultMessageProtobuf.handlerReturnStatusData_;
                    this.bitField0_ &= -5;
                } else {
                    ensureHandlerReturnStatusDataIsMutable();
                    this.handlerReturnStatusData_.addAll(sendCommandResultMessageProtobuf.handlerReturnStatusData_);
                }
                onChanged();
            }
            if (sendCommandResultMessageProtobuf.hasCommandID()) {
                this.commandID_ = sendCommandResultMessageProtobuf.commandID_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (sendCommandResultMessageProtobuf.hasPlayerPath()) {
                mergePlayerPath(sendCommandResultMessageProtobuf.getPlayerPath());
            }
            if (sendCommandResultMessageProtobuf.hasCommandResult()) {
                mergeCommandResult(sendCommandResultMessageProtobuf.getCommandResult());
            }
            mo30mergeUnknownFields(sendCommandResultMessageProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public Builder mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            c4919x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iF = abstractC4892i.F();
                        if (iF != 0) {
                            if (iF == 8) {
                                int iO = abstractC4892i.o();
                                if (SendError.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.sendError_ = iO;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iF == 16) {
                                int iO2 = abstractC4892i.o();
                                if (CommandHandlerStatus.forNumber(iO2) == null) {
                                    mergeUnknownVarintField(2, iO2);
                                } else {
                                    ensureHandlerReturnStatusIsMutable();
                                    this.handlerReturnStatus_.add(Integer.valueOf(iO2));
                                }
                            } else if (iF == 18) {
                                int iK = abstractC4892i.k(abstractC4892i.x());
                                while (abstractC4892i.e() > 0) {
                                    int iO3 = abstractC4892i.o();
                                    if (CommandHandlerStatus.forNumber(iO3) == null) {
                                        mergeUnknownVarintField(2, iO3);
                                    } else {
                                        ensureHandlerReturnStatusIsMutable();
                                        this.handlerReturnStatus_.add(Integer.valueOf(iO3));
                                    }
                                }
                                abstractC4892i.j(iK);
                            } else if (iF == 26) {
                                AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                ensureHandlerReturnStatusDataIsMutable();
                                this.handlerReturnStatusData_.add(c0647hM);
                            } else if (iF == 34) {
                                this.commandID_ = abstractC4892i.m();
                                this.bitField0_ |= 8;
                            } else if (iF == 42) {
                                abstractC4892i.w(getPlayerPathFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 16;
                            } else if (iF != 50) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                abstractC4892i.w(getCommandResultFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 32;
                            }
                        }
                        z10 = true;
                    } catch (L e10) {
                        throw e10.i();
                    }
                } catch (Throwable th2) {
                    onChanged();
                    throw th2;
                }
            }
            onChanged();
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum CommandHandlerStatus implements K.c {
        CommandHandlerStatus_Success(0),
        CommandHandlerStatus_NoSuchContent(1),
        CommandHandlerStatus_CommandFailed(2),
        CommandHandlerStatus_NoActionableNowPlayingItem(10),
        CommandHandlerStatus_DeviceNotFound(20),
        CommandHandlerStatus_UIKitLegacy(3),
        CommandHandlerStatus_SkipAdProhibited(100),
        CommandHandlerStatus_QueueIsUserCurated(101),
        CommandHandlerStatus_UserModifiedQueueDisable(102),
        CommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem(103),
        CommandHandlerStatus_SubscriptionRequiredForSharedQueue(104),
        CommandHandlerStatus_InsertionPositionNotSpecified(105),
        CommandHandlerStatus_InvalidInsertionPosition(106),
        CommandHandlerStatus_RequestParametersOutOfBounds(107),
        CommandHandlerStatus_SkipLimitReached(108),
        CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems(109),
        CommandHandlerStatus_AuthenticationFailure(401),
        CommandHandlerStatus_MediaServicesUnavailable(501);

        public static final int CommandHandlerStatus_AuthenticationFailure_VALUE = 401;
        public static final int CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems_VALUE = 109;
        public static final int CommandHandlerStatus_CommandFailed_VALUE = 2;
        public static final int CommandHandlerStatus_DeviceNotFound_VALUE = 20;
        public static final int CommandHandlerStatus_InsertionPositionNotSpecified_VALUE = 105;
        public static final int CommandHandlerStatus_InvalidInsertionPosition_VALUE = 106;
        public static final int CommandHandlerStatus_MediaServicesUnavailable_VALUE = 501;
        public static final int CommandHandlerStatus_NoActionableNowPlayingItem_VALUE = 10;
        public static final int CommandHandlerStatus_NoSuchContent_VALUE = 1;
        public static final int CommandHandlerStatus_QueueIsUserCurated_VALUE = 101;
        public static final int CommandHandlerStatus_RequestParametersOutOfBounds_VALUE = 107;
        public static final int CommandHandlerStatus_SkipAdProhibited_VALUE = 100;
        public static final int CommandHandlerStatus_SkipLimitReached_VALUE = 108;
        public static final int CommandHandlerStatus_SubscriptionRequiredForSharedQueue_VALUE = 104;
        public static final int CommandHandlerStatus_Success_VALUE = 0;
        public static final int CommandHandlerStatus_UIKitLegacy_VALUE = 3;
        public static final int CommandHandlerStatus_UserModifiedQueueDisable_VALUE = 102;
        public static final int CommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem_VALUE = 103;
        private final int value;
        private static final K.d<CommandHandlerStatus> internalValueMap = new K.d<CommandHandlerStatus>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CommandHandlerStatus m124findValueByNumber(int i10) {
                return CommandHandlerStatus.forNumber(i10);
            }
        };
        private static final CommandHandlerStatus[] VALUES = values();

        CommandHandlerStatus(int i10) {
            this.value = i10;
        }

        public static CommandHandlerStatus forNumber(int i10) {
            if (i10 == 0) {
                return CommandHandlerStatus_Success;
            }
            if (i10 == 1) {
                return CommandHandlerStatus_NoSuchContent;
            }
            if (i10 == 2) {
                return CommandHandlerStatus_CommandFailed;
            }
            if (i10 == 3) {
                return CommandHandlerStatus_UIKitLegacy;
            }
            if (i10 == 10) {
                return CommandHandlerStatus_NoActionableNowPlayingItem;
            }
            if (i10 == 20) {
                return CommandHandlerStatus_DeviceNotFound;
            }
            if (i10 == 401) {
                return CommandHandlerStatus_AuthenticationFailure;
            }
            if (i10 == 501) {
                return CommandHandlerStatus_MediaServicesUnavailable;
            }
            switch (i10) {
                case 100:
                    return CommandHandlerStatus_SkipAdProhibited;
                case 101:
                    return CommandHandlerStatus_QueueIsUserCurated;
                case 102:
                    return CommandHandlerStatus_UserModifiedQueueDisable;
                case 103:
                    return CommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem;
                case 104:
                    return CommandHandlerStatus_SubscriptionRequiredForSharedQueue;
                case 105:
                    return CommandHandlerStatus_InsertionPositionNotSpecified;
                case 106:
                    return CommandHandlerStatus_InvalidInsertionPosition;
                case 107:
                    return CommandHandlerStatus_RequestParametersOutOfBounds;
                case 108:
                    return CommandHandlerStatus_SkipLimitReached;
                case 109:
                    return CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems;
                default:
                    return null;
            }
        }

        public static final C4908q.e getDescriptor() {
            return SendCommandResultMessageProtobuf.getDescriptor().r().get(1);
        }

        public static K.d<CommandHandlerStatus> internalGetValueMap() {
            return internalValueMap;
        }

        public final C4908q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
            return this.value;
        }

        public final C4908q.f getValueDescriptor() {
            return getDescriptor().q().get(ordinal());
        }

        @Deprecated
        public static CommandHandlerStatus valueOf(int i10) {
            return forNumber(i10);
        }

        public static CommandHandlerStatus valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum SendError implements K.c {
        SendError_None(0),
        SendError_ApplicationNotFound(1),
        SendError_ConnectionFailed(2),
        SendError_Ignored(3),
        SendError_CouldNotLaunchApplication(4),
        SendError_TimedOut(5),
        SendError_OriginDoesNotExist(6),
        SendError_InvalidOptions(7),
        SendError_NoCommandHandlers(8),
        SendError_ApplicationNotInstalled(9),
        SendError_NotSupported(10);

        public static final int SendError_ApplicationNotFound_VALUE = 1;
        public static final int SendError_ApplicationNotInstalled_VALUE = 9;
        public static final int SendError_ConnectionFailed_VALUE = 2;
        public static final int SendError_CouldNotLaunchApplication_VALUE = 4;
        public static final int SendError_Ignored_VALUE = 3;
        public static final int SendError_InvalidOptions_VALUE = 7;
        public static final int SendError_NoCommandHandlers_VALUE = 8;
        public static final int SendError_None_VALUE = 0;
        public static final int SendError_NotSupported_VALUE = 10;
        public static final int SendError_OriginDoesNotExist_VALUE = 6;
        public static final int SendError_TimedOut_VALUE = 5;
        private final int value;
        private static final K.d<SendError> internalValueMap = new K.d<SendError>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SendError m125findValueByNumber(int i10) {
                return SendError.forNumber(i10);
            }
        };
        private static final SendError[] VALUES = values();

        SendError(int i10) {
            this.value = i10;
        }

        public static SendError forNumber(int i10) {
            switch (i10) {
                case 0:
                    return SendError_None;
                case 1:
                    return SendError_ApplicationNotFound;
                case 2:
                    return SendError_ConnectionFailed;
                case 3:
                    return SendError_Ignored;
                case 4:
                    return SendError_CouldNotLaunchApplication;
                case 5:
                    return SendError_TimedOut;
                case 6:
                    return SendError_OriginDoesNotExist;
                case 7:
                    return SendError_InvalidOptions;
                case 8:
                    return SendError_NoCommandHandlers;
                case 9:
                    return SendError_ApplicationNotInstalled;
                case 10:
                    return SendError_NotSupported;
                default:
                    return null;
            }
        }

        public static final C4908q.e getDescriptor() {
            return SendCommandResultMessageProtobuf.getDescriptor().r().get(0);
        }

        public static K.d<SendError> internalGetValueMap() {
            return internalValueMap;
        }

        public final C4908q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
            return this.value;
        }

        public final C4908q.f getValueDescriptor() {
            return getDescriptor().q().get(ordinal());
        }

        @Deprecated
        public static SendError valueOf(int i10) {
            return forNumber(i10);
        }

        public static SendError valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ SendCommandResultMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SendCommandResultMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SendCommandResultMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SendCommandResultMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendCommandResultMessageProtobuf)) {
            return super.equals(obj);
        }
        SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf = (SendCommandResultMessageProtobuf) obj;
        if (hasSendError() != sendCommandResultMessageProtobuf.hasSendError()) {
            return false;
        }
        if ((hasSendError() && this.sendError_ != sendCommandResultMessageProtobuf.sendError_) || !this.handlerReturnStatus_.equals(sendCommandResultMessageProtobuf.handlerReturnStatus_) || !getHandlerReturnStatusDataList().equals(sendCommandResultMessageProtobuf.getHandlerReturnStatusDataList()) || hasCommandID() != sendCommandResultMessageProtobuf.hasCommandID()) {
            return false;
        }
        if ((hasCommandID() && !getCommandID().equals(sendCommandResultMessageProtobuf.getCommandID())) || hasPlayerPath() != sendCommandResultMessageProtobuf.hasPlayerPath()) {
            return false;
        }
        if ((!hasPlayerPath() || getPlayerPath().equals(sendCommandResultMessageProtobuf.getPlayerPath())) && hasCommandResult() == sendCommandResultMessageProtobuf.hasCommandResult()) {
            return (!hasCommandResult() || getCommandResult().equals(sendCommandResultMessageProtobuf.getCommandResult())) && getUnknownFields().equals(sendCommandResultMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public String getCommandID() {
        Object obj = this.commandID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.commandID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public AbstractC4890h getCommandIDBytes() {
        Object obj = this.commandID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.commandID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public SendCommandResultProtobuf getCommandResult() {
        SendCommandResultProtobuf sendCommandResultProtobuf = this.commandResult_;
        return sendCommandResultProtobuf == null ? SendCommandResultProtobuf.getDefaultInstance() : sendCommandResultProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public SendCommandResultProtobufOrBuilder getCommandResultOrBuilder() {
        SendCommandResultProtobuf sendCommandResultProtobuf = this.commandResult_;
        return sendCommandResultProtobuf == null ? SendCommandResultProtobuf.getDefaultInstance() : sendCommandResultProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public CommandHandlerStatus getHandlerReturnStatus(int i10) {
        return handlerReturnStatus_converter_.convert(this.handlerReturnStatus_.get(i10));
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public int getHandlerReturnStatusCount() {
        return this.handlerReturnStatus_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public AbstractC4890h getHandlerReturnStatusData(int i10) {
        return this.handlerReturnStatusData_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public int getHandlerReturnStatusDataCount() {
        return this.handlerReturnStatusData_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public List<AbstractC4890h> getHandlerReturnStatusDataList() {
        return this.handlerReturnStatusData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public List<CommandHandlerStatus> getHandlerReturnStatusList() {
        return new K.h(this.handlerReturnStatus_, handlerReturnStatus_converter_);
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SendCommandResultMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getPlayerPath() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public SendError getSendError() {
        SendError sendErrorForNumber = SendError.forNumber(this.sendError_);
        return sendErrorForNumber == null ? SendError.SendError_None : sendErrorForNumber;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.sendError_) : 0;
        int iL = 0;
        for (int i11 = 0; i11 < this.handlerReturnStatus_.size(); i11++) {
            iL += AbstractC4896k.l(this.handlerReturnStatus_.get(i11).intValue());
        }
        int size = this.handlerReturnStatus_.size() + iF + iL;
        int iD = 0;
        for (int i12 = 0; i12 < this.handlerReturnStatusData_.size(); i12++) {
            iD += AbstractC4896k.d(this.handlerReturnStatusData_.get(i12));
        }
        int size2 = getHandlerReturnStatusDataList().size() + size + iD;
        if ((this.bitField0_ & 2) != 0) {
            size2 += I.computeStringSize(4, this.commandID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            size2 += AbstractC4896k.o(5, getPlayerPath());
        }
        if ((this.bitField0_ & 8) != 0) {
            size2 += AbstractC4896k.o(6, getCommandResult());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size2;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public boolean hasCommandID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public boolean hasCommandResult() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public boolean hasPlayerPath() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public boolean hasSendError() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasSendError()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.sendError_;
        }
        if (getHandlerReturnStatusCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + this.handlerReturnStatus_.hashCode();
        }
        if (getHandlerReturnStatusDataCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getHandlerReturnStatusDataList().hashCode();
        }
        if (hasCommandID()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getCommandID().hashCode();
        }
        if (hasPlayerPath()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getPlayerPath().hashCode();
        }
        if (hasCommandResult()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + getCommandResult().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_fieldAccessorTable;
        fVar.c(SendCommandResultMessageProtobuf.class, Builder.class);
        return fVar;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        byte b10 = this.memoizedIsInitialized;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!hasCommandResult() || getCommandResult().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new SendCommandResultMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.sendError_);
        }
        for (int i10 = 0; i10 < this.handlerReturnStatus_.size(); i10++) {
            abstractC4896k.H(2, this.handlerReturnStatus_.get(i10).intValue());
        }
        for (int i11 = 0; i11 < this.handlerReturnStatusData_.size(); i11++) {
            abstractC4896k.z(3, this.handlerReturnStatusData_.get(i11));
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 4, this.commandID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.J(5, getPlayerPath());
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.J(6, getCommandResult());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SendCommandResultMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.sendError_ = 0;
        this.commandID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sendCommandResultMessageProtobuf);
    }

    public static SendCommandResultMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SendCommandResultMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendCommandResultMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendCommandResultMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SendCommandResultMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SendCommandResultMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SendCommandResultMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private SendCommandResultMessageProtobuf() {
        this.sendError_ = 0;
        this.commandID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.sendError_ = 0;
        List list = Collections.EMPTY_LIST;
        this.handlerReturnStatus_ = list;
        this.handlerReturnStatusData_ = list;
        this.commandID_ = "";
    }

    public static SendCommandResultMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SendCommandResultMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendCommandResultMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendCommandResultMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SendCommandResultMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SendCommandResultMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SendCommandResultMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
