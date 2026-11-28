package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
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
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SendCommandMessageProtobuf extends I implements SendCommandMessageProtobufOrBuilder {
    public static final int COMMAND_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 2;
    public static final int PLAYERPATH_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private int command_;
    private byte memoizedIsInitialized;
    private CommandOptionsProtobuf options_;
    private NowPlayingPlayerPathProtobuf playerPath_;
    private static final SendCommandMessageProtobuf DEFAULT_INSTANCE = new SendCommandMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<SendCommandMessageProtobuf> PARSER = new AbstractC4880c<SendCommandMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public SendCommandMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SendCommandMessageProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements SendCommandMessageProtobufOrBuilder {
        private int bitField0_;
        private int command_;
        private C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> optionsBuilder_;
        private CommandOptionsProtobuf options_;
        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SendCommandMessageProtobuf sendCommandMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                sendCommandMessageProtobuf.command_ = this.command_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.optionsBuilder_;
                sendCommandMessageProtobuf.options_ = c10 == null ? this.options_ : (CommandOptionsProtobuf) c10.b();
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c11 = this.playerPathBuilder_;
                sendCommandMessageProtobuf.playerPath_ = c11 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c11.b();
                i10 |= 4;
            }
            sendCommandMessageProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRSendCommandMessageProto.internal_static_SendCommandMessageProtobuf_descriptor;
        }

        private C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> getOptionsFieldBuilder() {
            if (this.optionsBuilder_ == null) {
                this.optionsBuilder_ = new C0<>(getOptions(), getParentForChildren(), isClean());
                this.options_ = null;
            }
            return this.optionsBuilder_;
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
                getOptionsFieldBuilder();
                getPlayerPathFieldBuilder();
            }
        }

        public Builder clearCommand() {
            this.bitField0_ &= -2;
            this.command_ = 0;
            onChanged();
            return this;
        }

        public Builder clearOptions() {
            this.bitField0_ &= -3;
            this.options_ = null;
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.optionsBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.optionsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlayerPath() {
            this.bitField0_ &= -5;
            this.playerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
        public CommandProtobuf getCommand() {
            CommandProtobuf commandProtobufForNumber = CommandProtobuf.forNumber(this.command_);
            return commandProtobufForNumber == null ? CommandProtobuf.CommandProtobuf_Unknown : commandProtobufForNumber;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRSendCommandMessageProto.internal_static_SendCommandMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
        public CommandOptionsProtobuf getOptions() {
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.optionsBuilder_;
            if (c10 != null) {
                return (CommandOptionsProtobuf) c10.e();
            }
            CommandOptionsProtobuf commandOptionsProtobuf = this.options_;
            return commandOptionsProtobuf == null ? CommandOptionsProtobuf.getDefaultInstance() : commandOptionsProtobuf;
        }

        public CommandOptionsProtobuf.Builder getOptionsBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (CommandOptionsProtobuf.Builder) getOptionsFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
        public CommandOptionsProtobufOrBuilder getOptionsOrBuilder() {
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.optionsBuilder_;
            if (c10 != null) {
                return (CommandOptionsProtobufOrBuilder) c10.f();
            }
            CommandOptionsProtobuf commandOptionsProtobuf = this.options_;
            return commandOptionsProtobuf == null ? CommandOptionsProtobuf.getDefaultInstance() : commandOptionsProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobuf) c10.e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c10.f();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
        public boolean hasCommand() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
        public boolean hasOptions() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
        public boolean hasPlayerPath() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSendCommandMessageProto.internal_static_SendCommandMessageProtobuf_fieldAccessorTable;
            fVar.c(SendCommandMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return !hasOptions() || getOptions().isInitialized();
        }

        public Builder mergeOptions(CommandOptionsProtobuf commandOptionsProtobuf) {
            CommandOptionsProtobuf commandOptionsProtobuf2;
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.optionsBuilder_;
            if (c10 != null) {
                c10.g(commandOptionsProtobuf);
            } else if ((this.bitField0_ & 2) == 0 || (commandOptionsProtobuf2 = this.options_) == null || commandOptionsProtobuf2 == CommandOptionsProtobuf.getDefaultInstance()) {
                this.options_ = commandOptionsProtobuf;
            } else {
                getOptionsBuilder().mergeFrom(commandOptionsProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder mergePlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf2;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.g(nowPlayingPlayerPathProtobuf);
            } else if ((this.bitField0_ & 4) == 0 || (nowPlayingPlayerPathProtobuf2 = this.playerPath_) == null || nowPlayingPlayerPathProtobuf2 == NowPlayingPlayerPathProtobuf.getDefaultInstance()) {
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                getPlayerPathBuilder().mergeFrom(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setCommand(CommandProtobuf commandProtobuf) {
            commandProtobuf.getClass();
            this.bitField0_ |= 1;
            this.command_ = commandProtobuf.getNumber();
            onChanged();
            return this;
        }

        public Builder setOptions(CommandOptionsProtobuf commandOptionsProtobuf) {
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.optionsBuilder_;
            if (c10 == null) {
                commandOptionsProtobuf.getClass();
                this.options_ = commandOptionsProtobuf;
            } else {
                c10.i(commandOptionsProtobuf);
            }
            this.bitField0_ |= 2;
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
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.command_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendCommandMessageProtobuf build() {
            SendCommandMessageProtobuf sendCommandMessageProtobufBuildPartial = buildPartial();
            if (sendCommandMessageProtobufBuildPartial.isInitialized()) {
                return sendCommandMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) sendCommandMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendCommandMessageProtobuf buildPartial() {
            SendCommandMessageProtobuf sendCommandMessageProtobuf = new SendCommandMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(sendCommandMessageProtobuf);
            }
            onBuilt();
            return sendCommandMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SendCommandMessageProtobuf getDefaultInstanceForType() {
            return SendCommandMessageProtobuf.getDefaultInstance();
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
            this.command_ = 0;
            this.options_ = null;
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.optionsBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.optionsBuilder_ = null;
            }
            this.playerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c11 = this.playerPathBuilder_;
            if (c11 != null) {
                c11.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.command_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SendCommandMessageProtobuf) {
                return mergeFrom((SendCommandMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setOptions(CommandOptionsProtobuf.Builder builder) {
            C0<CommandOptionsProtobuf, CommandOptionsProtobuf.Builder, CommandOptionsProtobufOrBuilder> c10 = this.optionsBuilder_;
            if (c10 == null) {
                this.options_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 2;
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
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeFrom(SendCommandMessageProtobuf sendCommandMessageProtobuf) {
            if (sendCommandMessageProtobuf == SendCommandMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (sendCommandMessageProtobuf.hasCommand()) {
                setCommand(sendCommandMessageProtobuf.getCommand());
            }
            if (sendCommandMessageProtobuf.hasOptions()) {
                mergeOptions(sendCommandMessageProtobuf.getOptions());
            }
            if (sendCommandMessageProtobuf.hasPlayerPath()) {
                mergePlayerPath(sendCommandMessageProtobuf.getPlayerPath());
            }
            mo30mergeUnknownFields(sendCommandMessageProtobuf.getUnknownFields());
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
                                if (CommandProtobuf.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.command_ = iO;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iF == 18) {
                                abstractC4892i.w(getOptionsFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 2;
                            } else if (iF != 26) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                abstractC4892i.w(getPlayerPathFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 4;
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

    public /* synthetic */ SendCommandMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SendCommandMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSendCommandMessageProto.internal_static_SendCommandMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SendCommandMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SendCommandMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SendCommandMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SendCommandMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendCommandMessageProtobuf)) {
            return super.equals(obj);
        }
        SendCommandMessageProtobuf sendCommandMessageProtobuf = (SendCommandMessageProtobuf) obj;
        if (hasCommand() != sendCommandMessageProtobuf.hasCommand()) {
            return false;
        }
        if ((hasCommand() && this.command_ != sendCommandMessageProtobuf.command_) || hasOptions() != sendCommandMessageProtobuf.hasOptions()) {
            return false;
        }
        if ((!hasOptions() || getOptions().equals(sendCommandMessageProtobuf.getOptions())) && hasPlayerPath() == sendCommandMessageProtobuf.hasPlayerPath()) {
            return (!hasPlayerPath() || getPlayerPath().equals(sendCommandMessageProtobuf.getPlayerPath())) && getUnknownFields().equals(sendCommandMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
    public CommandProtobuf getCommand() {
        CommandProtobuf commandProtobufForNumber = CommandProtobuf.forNumber(this.command_);
        return commandProtobufForNumber == null ? CommandProtobuf.CommandProtobuf_Unknown : commandProtobufForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
    public CommandOptionsProtobuf getOptions() {
        CommandOptionsProtobuf commandOptionsProtobuf = this.options_;
        return commandOptionsProtobuf == null ? CommandOptionsProtobuf.getDefaultInstance() : commandOptionsProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
    public CommandOptionsProtobufOrBuilder getOptionsOrBuilder() {
        CommandOptionsProtobuf commandOptionsProtobuf = this.options_;
        return commandOptionsProtobuf == null ? CommandOptionsProtobuf.getDefaultInstance() : commandOptionsProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SendCommandMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getPlayerPath() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.command_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iF += AbstractC4896k.o(2, getOptions());
        }
        if ((this.bitField0_ & 4) != 0) {
            iF += AbstractC4896k.o(3, getPlayerPath());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iF;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
    public boolean hasCommand() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
    public boolean hasOptions() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder
    public boolean hasPlayerPath() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasCommand()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.command_;
        }
        if (hasOptions()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getOptions().hashCode();
        }
        if (hasPlayerPath()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getPlayerPath().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSendCommandMessageProto.internal_static_SendCommandMessageProtobuf_fieldAccessorTable;
        fVar.c(SendCommandMessageProtobuf.class, Builder.class);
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
        if (!hasOptions() || getOptions().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new SendCommandMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.command_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.J(2, getOptions());
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.J(3, getPlayerPath());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SendCommandMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.command_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SendCommandMessageProtobuf sendCommandMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sendCommandMessageProtobuf);
    }

    public static SendCommandMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SendCommandMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendCommandMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendCommandMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SendCommandMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SendCommandMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private SendCommandMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
        this.command_ = 0;
    }

    public static SendCommandMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SendCommandMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SendCommandMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SendCommandMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static SendCommandMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendCommandMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendCommandMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SendCommandMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SendCommandMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SendCommandMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
