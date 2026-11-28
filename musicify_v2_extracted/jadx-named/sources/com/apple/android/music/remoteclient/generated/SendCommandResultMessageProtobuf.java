package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SendCommandResultMessageProtobuf extends AbstractC17945I implements SendCommandResultMessageProtobufOrBuilder {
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
    private List<AbstractC17989h> handlerReturnStatusData_;
    private List<Integer> handlerReturnStatus_;
    private byte memoizedIsInitialized;
    private NowPlayingPlayerPathProtobuf playerPath_;
    private int sendError_;
    private static final C17949K.h.a<Integer, CommandHandlerStatus> handlerReturnStatus_converter_ = new C17949K.h.a<Integer, CommandHandlerStatus>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.1
        @Override // com.google.protobuf.C17949K.h.a
        public CommandHandlerStatus convert(Integer num) {
            CommandHandlerStatus commandHandlerStatusForNumber = CommandHandlerStatus.forNumber(num.intValue());
            return commandHandlerStatusForNumber == null ? CommandHandlerStatus.CommandHandlerStatus_Success : commandHandlerStatusForNumber;
        }
    };
    private static final SendCommandResultMessageProtobuf DEFAULT_INSTANCE = new SendCommandResultMessageProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<SendCommandResultMessageProtobuf> PARSER = new AbstractC17979c<SendCommandResultMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.2
        @Override // com.google.protobuf.InterfaceC18012s0
        public SendCommandResultMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = SendCommandResultMessageProtobuf.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC17991i, c18021x);
                return builderNewBuilder.buildPartial();
            } catch (C17950K0 e10) {
                C17951L c17951lM23282a = e10.m23282a();
                c17951lM23282a.f57255a = builderNewBuilder.buildPartial();
                throw c17951lM23282a;
            } catch (C17951L e11) {
                e11.f57255a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                C17951L c17951l = new C17951L(e12);
                c17951l.f57255a = builderNewBuilder.buildPartial();
                throw c17951l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements SendCommandResultMessageProtobufOrBuilder {
        private int bitField0_;
        private Object commandID_;
        private C17934C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> commandResultBuilder_;
        private SendCommandResultProtobuf commandResult_;
        private List<AbstractC17989h> handlerReturnStatusData_;
        private List<Integer> handlerReturnStatus_;
        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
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
                C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
                sendCommandResultMessageProtobuf.playerPath_ = c17934c0 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c17934c0.m23146b();
                i10 |= 4;
            }
            if ((i11 & 32) != 0) {
                C17934C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c17934c1 = this.commandResultBuilder_;
                sendCommandResultMessageProtobuf.commandResult_ = c17934c1 == null ? this.commandResult_ : (SendCommandResultProtobuf) c17934c1.m23146b();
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

        private C17934C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> getCommandResultFieldBuilder() {
            if (this.commandResultBuilder_ == null) {
                this.commandResultBuilder_ = new C17934C0<>(getCommandResult(), getParentForChildren(), isClean());
                this.commandResult_ = null;
            }
            return this.commandResultBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_descriptor;
        }

        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
            if (this.playerPathBuilder_ == null) {
                this.playerPathBuilder_ = new C17934C0<>(getPlayerPath(), getParentForChildren(), isClean());
                this.playerPath_ = null;
            }
            return this.playerPathBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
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

        public Builder addAllHandlerReturnStatusData(Iterable<? extends AbstractC17989h> iterable) {
            ensureHandlerReturnStatusDataIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.handlerReturnStatusData_);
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

        public Builder addHandlerReturnStatusData(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureHandlerReturnStatusDataIsMutable();
            this.handlerReturnStatusData_.add(abstractC17989h);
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
            C17934C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c17934c0 = this.commandResultBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.commandID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public AbstractC17989h getCommandIDBytes() {
            Object obj = this.commandID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.commandID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public SendCommandResultProtobuf getCommandResult() {
            C17934C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c17934c0 = this.commandResultBuilder_;
            if (c17934c0 != null) {
                return (SendCommandResultProtobuf) c17934c0.m23149e();
            }
            SendCommandResultProtobuf sendCommandResultProtobuf = this.commandResult_;
            return sendCommandResultProtobuf == null ? SendCommandResultProtobuf.getDefaultInstance() : sendCommandResultProtobuf;
        }

        public SendCommandResultProtobuf.Builder getCommandResultBuilder() {
            this.bitField0_ |= 32;
            onChanged();
            return (SendCommandResultProtobuf.Builder) getCommandResultFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public SendCommandResultProtobufOrBuilder getCommandResultOrBuilder() {
            C17934C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c17934c0 = this.commandResultBuilder_;
            if (c17934c0 != null) {
                return (SendCommandResultProtobufOrBuilder) c17934c0.m23150f();
            }
            SendCommandResultProtobuf sendCommandResultProtobuf = this.commandResult_;
            return sendCommandResultProtobuf == null ? SendCommandResultProtobuf.getDefaultInstance() : sendCommandResultProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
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
        public AbstractC17989h getHandlerReturnStatusData(int i10) {
            return this.handlerReturnStatusData_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public int getHandlerReturnStatusDataCount() {
            return this.handlerReturnStatusData_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public List<AbstractC17989h> getHandlerReturnStatusDataList() {
            return (this.bitField0_ & 4) != 0 ? Collections.unmodifiableList(this.handlerReturnStatusData_) : this.handlerReturnStatusData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public List<CommandHandlerStatus> getHandlerReturnStatusList() {
            return new C17949K.h(this.handlerReturnStatus_, SendCommandResultMessageProtobuf.handlerReturnStatus_converter_);
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobuf) c17934c0.m23149e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= 16;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c17934c0.m23150f();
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRSendCommandResultMessageProtobuf.f49657x2faf97ab;
            fVar.m23256c(SendCommandResultMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return !hasCommandResult() || getCommandResult().isInitialized();
        }

        public Builder mergeCommandResult(SendCommandResultProtobuf sendCommandResultProtobuf) {
            SendCommandResultProtobuf sendCommandResultProtobuf2;
            C17934C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c17934c0 = this.commandResultBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(sendCommandResultProtobuf);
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
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(nowPlayingPlayerPathProtobuf);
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

        public Builder setCommandIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.commandID_ = abstractC17989h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setCommandResult(SendCommandResultProtobuf sendCommandResultProtobuf) {
            C17934C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c17934c0 = this.commandResultBuilder_;
            if (c17934c0 == null) {
                sendCommandResultProtobuf.getClass();
                this.commandResult_ = sendCommandResultProtobuf;
            } else {
                c17934c0.m23153i(sendCommandResultProtobuf);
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

        public Builder setHandlerReturnStatusData(int i10, AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureHandlerReturnStatusDataIsMutable();
            this.handlerReturnStatusData_.set(i10, abstractC17989h);
            onChanged();
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                c17934c0.m23153i(nowPlayingPlayerPathProtobuf);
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

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SendCommandResultMessageProtobuf build() {
            SendCommandResultMessageProtobuf sendCommandResultMessageProtobufBuildPartial = buildPartial();
            if (sendCommandResultMessageProtobufBuildPartial.isInitialized()) {
                return sendCommandResultMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) sendCommandResultMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SendCommandResultMessageProtobuf buildPartial() {
            SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf = new SendCommandResultMessageProtobuf(this);
            buildPartialRepeatedFields(sendCommandResultMessageProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(sendCommandResultMessageProtobuf);
            }
            onBuilt();
            return sendCommandResultMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SendCommandResultMessageProtobuf getDefaultInstanceForType() {
            return SendCommandResultMessageProtobuf.getDefaultInstance();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder setField(C18007q.g gVar, Object obj) {
            return (Builder) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
            return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public final Builder setUnknownFields(C17954M0 c17954m0) {
            return (Builder) super.setUnknownFields(c17954m0);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo32333clearOneof(C18007q.k kVar) {
            return (Builder) super.mo32333clearOneof(kVar);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
            return (Builder) super.mo32335mergeUnknownFields(c17954m0);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
            this.bitField0_ = 0;
            this.sendError_ = 0;
            List list = Collections.EMPTY_LIST;
            this.handlerReturnStatus_ = list;
            this.bitField0_ = 0;
            this.handlerReturnStatusData_ = list;
            this.commandID_ = "";
            this.playerPath_ = null;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playerPathBuilder_ = null;
            }
            this.commandResult_ = null;
            C17934C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c17934c1 = this.commandResultBuilder_;
            if (c17934c1 != null) {
                c17934c1.f57109a = null;
                this.commandResultBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof SendCommandResultMessageProtobuf) {
                return mergeFrom((SendCommandResultMessageProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setCommandResult(SendCommandResultProtobuf.Builder builder) {
            C17934C0<SendCommandResultProtobuf, SendCommandResultProtobuf.Builder, SendCommandResultProtobufOrBuilder> c17934c0 = this.commandResultBuilder_;
            if (c17934c0 == null) {
                this.commandResult_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 == null) {
                this.playerPath_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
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
            mo32335mergeUnknownFields(sendCommandResultMessageProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
        public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            c18021x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        if (iMo23461F != 0) {
                            if (iMo23461F == 8) {
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (SendError.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(1, iMo23475o);
                                } else {
                                    this.sendError_ = iMo23475o;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iMo23461F == 16) {
                                int iMo23475o2 = abstractC17991i.mo23475o();
                                if (CommandHandlerStatus.forNumber(iMo23475o2) == null) {
                                    mergeUnknownVarintField(2, iMo23475o2);
                                } else {
                                    ensureHandlerReturnStatusIsMutable();
                                    this.handlerReturnStatus_.add(Integer.valueOf(iMo23475o2));
                                }
                            } else if (iMo23461F == 18) {
                                int iMo23471k = abstractC17991i.mo23471k(abstractC17991i.mo23484x());
                                while (abstractC17991i.mo23467e() > 0) {
                                    int iMo23475o3 = abstractC17991i.mo23475o();
                                    if (CommandHandlerStatus.forNumber(iMo23475o3) == null) {
                                        mergeUnknownVarintField(2, iMo23475o3);
                                    } else {
                                        ensureHandlerReturnStatusIsMutable();
                                        this.handlerReturnStatus_.add(Integer.valueOf(iMo23475o3));
                                    }
                                }
                                abstractC17991i.mo23470j(iMo23471k);
                            } else if (iMo23461F == 26) {
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                ensureHandlerReturnStatusDataIsMutable();
                                this.handlerReturnStatusData_.add(hVarMo23473m);
                            } else if (iMo23461F == 34) {
                                this.commandID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8;
                            } else if (iMo23461F == 42) {
                                abstractC17991i.mo23483w(getPlayerPathFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 16;
                            } else if (iMo23461F != 50) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                abstractC17991i.mo23483w(getCommandResultFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 32;
                            }
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        throw e10.m23291i();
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
    public enum CommandHandlerStatus implements C17949K.c {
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

        /* JADX INFO: renamed from: CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems_VALUE */
        public static final int f49690x60a87fa0 = 109;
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

        /* JADX INFO: renamed from: CommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem_VALUE */
        public static final int f49692x1a9516e4 = 103;
        private final int value;
        private static final C17949K.d<CommandHandlerStatus> internalValueMap = new C17949K.d<CommandHandlerStatus>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public CommandHandlerStatus m32429findValueByNumber(int i10) {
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

        public static final C18007q.e getDescriptor() {
            return SendCommandResultMessageProtobuf.getDescriptor().m23947r().get(1);
        }

        public static C17949K.d<CommandHandlerStatus> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static CommandHandlerStatus valueOf(int i10) {
            return forNumber(i10);
        }

        public static CommandHandlerStatus valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum SendError implements C17949K.c {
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
        private static final C17949K.d<SendError> internalValueMap = new C17949K.d<SendError>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SendError m32430findValueByNumber(int i10) {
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

        public static final C18007q.e getDescriptor() {
            return SendCommandResultMessageProtobuf.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<SendError> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static SendError valueOf(int i10) {
            return forNumber(i10);
        }

        public static SendError valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ SendCommandResultMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static SendCommandResultMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SendCommandResultMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<SendCommandResultMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.commandID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public AbstractC17989h getCommandIDBytes() {
        Object obj = this.commandID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.commandID_ = hVarM23436g;
        return hVarM23436g;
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
    public AbstractC17989h getHandlerReturnStatusData(int i10) {
        return this.handlerReturnStatusData_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public int getHandlerReturnStatusDataCount() {
        return this.handlerReturnStatusData_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public List<AbstractC17989h> getHandlerReturnStatusDataList() {
        return this.handlerReturnStatusData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public List<CommandHandlerStatus> getHandlerReturnStatusList() {
        return new C17949K.h(this.handlerReturnStatus_, handlerReturnStatus_converter_);
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<SendCommandResultMessageProtobuf> getParserForType() {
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.sendError_) : 0;
        int iM23569l = 0;
        for (int i11 = 0; i11 < this.handlerReturnStatus_.size(); i11++) {
            iM23569l += AbstractC17995k.m23569l(this.handlerReturnStatus_.get(i11).intValue());
        }
        int size = this.handlerReturnStatus_.size() + iM23563f + iM23569l;
        int iM23561d = 0;
        for (int i12 = 0; i12 < this.handlerReturnStatusData_.size(); i12++) {
            iM23561d += AbstractC17995k.m23561d(this.handlerReturnStatusData_.get(i12));
        }
        int size2 = getHandlerReturnStatusDataList().size() + size + iM23561d;
        if ((this.bitField0_ & 2) != 0) {
            size2 += AbstractC17945I.computeStringSize(4, this.commandID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            size2 += AbstractC17995k.m23572o(5, getPlayerPath());
        }
        if ((this.bitField0_ & 8) != 0) {
            size2 += AbstractC17995k.m23572o(6, getCommandResult());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size2;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasSendError()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.sendError_;
        }
        if (getHandlerReturnStatusCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + this.handlerReturnStatus_.hashCode();
        }
        if (getHandlerReturnStatusDataCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getHandlerReturnStatusDataList().hashCode();
        }
        if (hasCommandID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getCommandID().hashCode();
        }
        if (hasPlayerPath()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getPlayerPath().hashCode();
        }
        if (hasCommandResult()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + getCommandResult().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRSendCommandResultMessageProtobuf.f49657x2faf97ab;
        fVar.m23256c(SendCommandResultMessageProtobuf.class, Builder.class);
        return fVar;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new SendCommandResultMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.sendError_);
        }
        for (int i10 = 0; i10 < this.handlerReturnStatus_.size(); i10++) {
            abstractC17995k.mo23586H(2, this.handlerReturnStatus_.get(i10).intValue());
        }
        for (int i11 = 0; i11 < this.handlerReturnStatusData_.size(); i11++) {
            abstractC17995k.mo23604z(3, this.handlerReturnStatusData_.get(i11));
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 4, this.commandID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23588J(5, getPlayerPath());
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23588J(6, getCommandResult());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private SendCommandResultMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.sendError_ = 0;
        this.commandID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sendCommandResultMessageProtobuf);
    }

    public static SendCommandResultMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static SendCommandResultMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SendCommandResultMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static SendCommandResultMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SendCommandResultMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SendCommandResultMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SendCommandResultMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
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

    public static SendCommandResultMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static SendCommandResultMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SendCommandResultMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static SendCommandResultMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (SendCommandResultMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static SendCommandResultMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (SendCommandResultMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
