package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.C18026z0;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SupportedCommandsProtobuf extends AbstractC17945I implements SupportedCommandsProtobufOrBuilder {
    private static final SupportedCommandsProtobuf DEFAULT_INSTANCE = new SupportedCommandsProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<SupportedCommandsProtobuf> PARSER = new AbstractC17979c<SupportedCommandsProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public SupportedCommandsProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = SupportedCommandsProtobuf.newBuilder();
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
    public static final int SUPPORTEDCOMMAND_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private List<CommandInfoProtobuf> supportedCommand_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements SupportedCommandsProtobufOrBuilder {
        private int bitField0_;
        private C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> supportedCommandBuilder_;
        private List<CommandInfoProtobuf> supportedCommand_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartialRepeatedFields(SupportedCommandsProtobuf supportedCommandsProtobuf) {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            if (c18026z0 != null) {
                supportedCommandsProtobuf.supportedCommand_ = c18026z0.m23998g();
                return;
            }
            if ((this.bitField0_ & 1) != 0) {
                this.supportedCommand_ = Collections.unmodifiableList(this.supportedCommand_);
                this.bitField0_ &= -2;
            }
            supportedCommandsProtobuf.supportedCommand_ = this.supportedCommand_;
        }

        private void ensureSupportedCommandIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.supportedCommand_ = new ArrayList(this.supportedCommand_);
                this.bitField0_ |= 1;
            }
        }

        public static final C18007q.b getDescriptor() {
            return MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_descriptor;
        }

        private C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> getSupportedCommandFieldBuilder() {
            if (this.supportedCommandBuilder_ == null) {
                this.supportedCommandBuilder_ = new C18026z0<>(this.supportedCommand_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.supportedCommand_ = null;
            }
            return this.supportedCommandBuilder_;
        }

        public Builder addAllSupportedCommand(Iterable<? extends CommandInfoProtobuf> iterable) {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureSupportedCommandIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.supportedCommand_);
            onChanged();
            return this;
        }

        public Builder addSupportedCommand(CommandInfoProtobuf commandInfoProtobuf) {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(commandInfoProtobuf);
                return this;
            }
            commandInfoProtobuf.getClass();
            ensureSupportedCommandIsMutable();
            this.supportedCommand_.add(commandInfoProtobuf);
            onChanged();
            return this;
        }

        public CommandInfoProtobuf.Builder addSupportedCommandBuilder() {
            return (CommandInfoProtobuf.Builder) getSupportedCommandFieldBuilder().m23995d(CommandInfoProtobuf.getDefaultInstance());
        }

        public Builder clearSupportedCommand() {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.supportedCommand_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public CommandInfoProtobuf getSupportedCommand(int i10) {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            return c18026z0 == null ? this.supportedCommand_.get(i10) : (CommandInfoProtobuf) c18026z0.m24004m(i10, false);
        }

        public CommandInfoProtobuf.Builder getSupportedCommandBuilder(int i10) {
            return (CommandInfoProtobuf.Builder) getSupportedCommandFieldBuilder().m24002k(i10);
        }

        public List<CommandInfoProtobuf.Builder> getSupportedCommandBuilderList() {
            return getSupportedCommandFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public int getSupportedCommandCount() {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            return c18026z0 == null ? this.supportedCommand_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public List<CommandInfoProtobuf> getSupportedCommandList() {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.supportedCommand_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public CommandInfoProtobufOrBuilder getSupportedCommandOrBuilder(int i10) {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            return c18026z0 == null ? this.supportedCommand_.get(i10) : (CommandInfoProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public List<? extends CommandInfoProtobufOrBuilder> getSupportedCommandOrBuilderList() {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.supportedCommand_);
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_fieldAccessorTable;
            fVar.m23256c(SupportedCommandsProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            for (int i10 = 0; i10 < getSupportedCommandCount(); i10++) {
                if (!getSupportedCommand(i10).isInitialized()) {
                    return false;
                }
            }
            return true;
        }

        public Builder removeSupportedCommand(int i10) {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureSupportedCommandIsMutable();
            this.supportedCommand_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setSupportedCommand(int i10, CommandInfoProtobuf commandInfoProtobuf) {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, commandInfoProtobuf);
                return this;
            }
            commandInfoProtobuf.getClass();
            ensureSupportedCommandIsMutable();
            this.supportedCommand_.set(i10, commandInfoProtobuf);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.supportedCommand_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SupportedCommandsProtobuf build() {
            SupportedCommandsProtobuf supportedCommandsProtobufBuildPartial = buildPartial();
            if (supportedCommandsProtobufBuildPartial.isInitialized()) {
                return supportedCommandsProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) supportedCommandsProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SupportedCommandsProtobuf buildPartial() {
            SupportedCommandsProtobuf supportedCommandsProtobuf = new SupportedCommandsProtobuf(this);
            buildPartialRepeatedFields(supportedCommandsProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(supportedCommandsProtobuf);
            }
            onBuilt();
            return supportedCommandsProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SupportedCommandsProtobuf getDefaultInstanceForType() {
            return SupportedCommandsProtobuf.getDefaultInstance();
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

        public CommandInfoProtobuf.Builder addSupportedCommandBuilder(int i10) {
            return (CommandInfoProtobuf.Builder) getSupportedCommandFieldBuilder().m23994c(i10, CommandInfoProtobuf.getDefaultInstance());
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

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.supportedCommand_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
            this.bitField0_ = 0;
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            if (c18026z0 == null) {
                this.supportedCommand_ = Collections.EMPTY_LIST;
            } else {
                this.supportedCommand_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -2;
            return this;
        }

        public Builder addSupportedCommand(int i10, CommandInfoProtobuf commandInfoProtobuf) {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            if (c18026z0 == null) {
                commandInfoProtobuf.getClass();
                ensureSupportedCommandIsMutable();
                this.supportedCommand_.add(i10, commandInfoProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, commandInfoProtobuf);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof SupportedCommandsProtobuf) {
                return mergeFrom((SupportedCommandsProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setSupportedCommand(int i10, CommandInfoProtobuf.Builder builder) {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            if (c18026z0 == null) {
                ensureSupportedCommandIsMutable();
                this.supportedCommand_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder mergeFrom(SupportedCommandsProtobuf supportedCommandsProtobuf) {
            if (supportedCommandsProtobuf == SupportedCommandsProtobuf.getDefaultInstance()) {
                return this;
            }
            if (this.supportedCommandBuilder_ == null) {
                if (!supportedCommandsProtobuf.supportedCommand_.isEmpty()) {
                    if (this.supportedCommand_.isEmpty()) {
                        this.supportedCommand_ = supportedCommandsProtobuf.supportedCommand_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureSupportedCommandIsMutable();
                        this.supportedCommand_.addAll(supportedCommandsProtobuf.supportedCommand_);
                    }
                    onChanged();
                }
            } else if (!supportedCommandsProtobuf.supportedCommand_.isEmpty()) {
                if (!this.supportedCommandBuilder_.f57985b.isEmpty()) {
                    this.supportedCommandBuilder_.m23993b(supportedCommandsProtobuf.supportedCommand_);
                } else {
                    this.supportedCommandBuilder_.f57984a = null;
                    this.supportedCommandBuilder_ = null;
                    this.supportedCommand_ = supportedCommandsProtobuf.supportedCommand_;
                    this.bitField0_ &= -2;
                    this.supportedCommandBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getSupportedCommandFieldBuilder() : null;
                }
            }
            mo32335mergeUnknownFields(supportedCommandsProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addSupportedCommand(CommandInfoProtobuf.Builder builder) {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            if (c18026z0 == null) {
                ensureSupportedCommandIsMutable();
                this.supportedCommand_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addSupportedCommand(int i10, CommandInfoProtobuf.Builder builder) {
            C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
            if (c18026z0 == null) {
                ensureSupportedCommandIsMutable();
                this.supportedCommand_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
            return this;
        }

        private void buildPartial0(SupportedCommandsProtobuf supportedCommandsProtobuf) {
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
                            if (iMo23461F != 10) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                CommandInfoProtobuf commandInfoProtobuf = (CommandInfoProtobuf) abstractC17991i.mo23482v(CommandInfoProtobuf.PARSER, c18021x);
                                C18026z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> c18026z0 = this.supportedCommandBuilder_;
                                if (c18026z0 == null) {
                                    ensureSupportedCommandIsMutable();
                                    this.supportedCommand_.add(commandInfoProtobuf);
                                } else {
                                    c18026z0.m23997f(commandInfoProtobuf);
                                }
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

    public /* synthetic */ SupportedCommandsProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static SupportedCommandsProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SupportedCommandsProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SupportedCommandsProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SupportedCommandsProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<SupportedCommandsProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SupportedCommandsProtobuf)) {
            return super.equals(obj);
        }
        SupportedCommandsProtobuf supportedCommandsProtobuf = (SupportedCommandsProtobuf) obj;
        return getSupportedCommandList().equals(supportedCommandsProtobuf.getSupportedCommandList()) && getUnknownFields().equals(supportedCommandsProtobuf.getUnknownFields());
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<SupportedCommandsProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23572o = 0;
        for (int i11 = 0; i11 < this.supportedCommand_.size(); i11++) {
            iM23572o += AbstractC17995k.m23572o(1, this.supportedCommand_.get(i11));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23572o;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
    public CommandInfoProtobuf getSupportedCommand(int i10) {
        return this.supportedCommand_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
    public int getSupportedCommandCount() {
        return this.supportedCommand_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
    public List<CommandInfoProtobuf> getSupportedCommandList() {
        return this.supportedCommand_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
    public CommandInfoProtobufOrBuilder getSupportedCommandOrBuilder(int i10) {
        return this.supportedCommand_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
    public List<? extends CommandInfoProtobufOrBuilder> getSupportedCommandOrBuilderList() {
        return this.supportedCommand_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getSupportedCommandCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getSupportedCommandList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_fieldAccessorTable;
        fVar.m23256c(SupportedCommandsProtobuf.class, Builder.class);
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
        for (int i10 = 0; i10 < getSupportedCommandCount(); i10++) {
            if (!getSupportedCommand(i10).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new SupportedCommandsProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        for (int i10 = 0; i10 < this.supportedCommand_.size(); i10++) {
            abstractC17995k.mo23588J(1, this.supportedCommand_.get(i10));
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private SupportedCommandsProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SupportedCommandsProtobuf supportedCommandsProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(supportedCommandsProtobuf);
    }

    public static SupportedCommandsProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static SupportedCommandsProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SupportedCommandsProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static SupportedCommandsProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SupportedCommandsProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private SupportedCommandsProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
        this.supportedCommand_ = Collections.EMPTY_LIST;
    }

    public static SupportedCommandsProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SupportedCommandsProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SupportedCommandsProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static SupportedCommandsProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SupportedCommandsProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static SupportedCommandsProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SupportedCommandsProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static SupportedCommandsProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (SupportedCommandsProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static SupportedCommandsProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (SupportedCommandsProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
