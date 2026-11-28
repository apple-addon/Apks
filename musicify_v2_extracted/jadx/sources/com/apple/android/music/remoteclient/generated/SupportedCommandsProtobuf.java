package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C4908q;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import com.google.protobuf.z0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SupportedCommandsProtobuf extends I implements SupportedCommandsProtobufOrBuilder {
    private static final SupportedCommandsProtobuf DEFAULT_INSTANCE = new SupportedCommandsProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<SupportedCommandsProtobuf> PARSER = new AbstractC4880c<SupportedCommandsProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public SupportedCommandsProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SupportedCommandsProtobuf.newBuilder();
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
    public static final int SUPPORTEDCOMMAND_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private List<CommandInfoProtobuf> supportedCommand_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements SupportedCommandsProtobufOrBuilder {
        private int bitField0_;
        private z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> supportedCommandBuilder_;
        private List<CommandInfoProtobuf> supportedCommand_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartialRepeatedFields(SupportedCommandsProtobuf supportedCommandsProtobuf) {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            if (z0Var != null) {
                supportedCommandsProtobuf.supportedCommand_ = z0Var.g();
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

        public static final C4908q.b getDescriptor() {
            return MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_descriptor;
        }

        private z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> getSupportedCommandFieldBuilder() {
            if (this.supportedCommandBuilder_ == null) {
                this.supportedCommandBuilder_ = new z0<>(this.supportedCommand_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.supportedCommand_ = null;
            }
            return this.supportedCommandBuilder_;
        }

        public Builder addAllSupportedCommand(Iterable<? extends CommandInfoProtobuf> iterable) {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureSupportedCommandIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.supportedCommand_);
            onChanged();
            return this;
        }

        public Builder addSupportedCommand(CommandInfoProtobuf commandInfoProtobuf) {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            if (z0Var != null) {
                z0Var.f(commandInfoProtobuf);
                return this;
            }
            commandInfoProtobuf.getClass();
            ensureSupportedCommandIsMutable();
            this.supportedCommand_.add(commandInfoProtobuf);
            onChanged();
            return this;
        }

        public CommandInfoProtobuf.Builder addSupportedCommandBuilder() {
            return (CommandInfoProtobuf.Builder) getSupportedCommandFieldBuilder().d(CommandInfoProtobuf.getDefaultInstance());
        }

        public Builder clearSupportedCommand() {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.supportedCommand_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public CommandInfoProtobuf getSupportedCommand(int i10) {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            return z0Var == null ? this.supportedCommand_.get(i10) : (CommandInfoProtobuf) z0Var.m(i10, false);
        }

        public CommandInfoProtobuf.Builder getSupportedCommandBuilder(int i10) {
            return (CommandInfoProtobuf.Builder) getSupportedCommandFieldBuilder().k(i10);
        }

        public List<CommandInfoProtobuf.Builder> getSupportedCommandBuilderList() {
            return getSupportedCommandFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public int getSupportedCommandCount() {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            return z0Var == null ? this.supportedCommand_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public List<CommandInfoProtobuf> getSupportedCommandList() {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.supportedCommand_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public CommandInfoProtobufOrBuilder getSupportedCommandOrBuilder(int i10) {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            return z0Var == null ? this.supportedCommand_.get(i10) : (CommandInfoProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public List<? extends CommandInfoProtobufOrBuilder> getSupportedCommandOrBuilderList() {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.supportedCommand_);
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_fieldAccessorTable;
            fVar.c(SupportedCommandsProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            for (int i10 = 0; i10 < getSupportedCommandCount(); i10++) {
                if (!getSupportedCommand(i10).isInitialized()) {
                    return false;
                }
            }
            return true;
        }

        public Builder removeSupportedCommand(int i10) {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureSupportedCommandIsMutable();
            this.supportedCommand_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setSupportedCommand(int i10, CommandInfoProtobuf commandInfoProtobuf) {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, commandInfoProtobuf);
                return this;
            }
            commandInfoProtobuf.getClass();
            ensureSupportedCommandIsMutable();
            this.supportedCommand_.set(i10, commandInfoProtobuf);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.supportedCommand_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SupportedCommandsProtobuf build() {
            SupportedCommandsProtobuf supportedCommandsProtobufBuildPartial = buildPartial();
            if (supportedCommandsProtobufBuildPartial.isInitialized()) {
                return supportedCommandsProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) supportedCommandsProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SupportedCommandsProtobuf buildPartial() {
            SupportedCommandsProtobuf supportedCommandsProtobuf = new SupportedCommandsProtobuf(this);
            buildPartialRepeatedFields(supportedCommandsProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(supportedCommandsProtobuf);
            }
            onBuilt();
            return supportedCommandsProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SupportedCommandsProtobuf getDefaultInstanceForType() {
            return SupportedCommandsProtobuf.getDefaultInstance();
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

        public CommandInfoProtobuf.Builder addSupportedCommandBuilder(int i10) {
            return (CommandInfoProtobuf.Builder) getSupportedCommandFieldBuilder().c(i10, CommandInfoProtobuf.getDefaultInstance());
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

        private Builder(I.c cVar) {
            super(cVar);
            this.supportedCommand_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            if (z0Var == null) {
                this.supportedCommand_ = Collections.EMPTY_LIST;
            } else {
                this.supportedCommand_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -2;
            return this;
        }

        public Builder addSupportedCommand(int i10, CommandInfoProtobuf commandInfoProtobuf) {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            if (z0Var == null) {
                commandInfoProtobuf.getClass();
                ensureSupportedCommandIsMutable();
                this.supportedCommand_.add(i10, commandInfoProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, commandInfoProtobuf);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SupportedCommandsProtobuf) {
                return mergeFrom((SupportedCommandsProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setSupportedCommand(int i10, CommandInfoProtobuf.Builder builder) {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            if (z0Var == null) {
                ensureSupportedCommandIsMutable();
                this.supportedCommand_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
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
                if (!this.supportedCommandBuilder_.f56488b.isEmpty()) {
                    this.supportedCommandBuilder_.b(supportedCommandsProtobuf.supportedCommand_);
                } else {
                    this.supportedCommandBuilder_.f56487a = null;
                    this.supportedCommandBuilder_ = null;
                    this.supportedCommand_ = supportedCommandsProtobuf.supportedCommand_;
                    this.bitField0_ &= -2;
                    this.supportedCommandBuilder_ = I.alwaysUseFieldBuilders ? getSupportedCommandFieldBuilder() : null;
                }
            }
            mo30mergeUnknownFields(supportedCommandsProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addSupportedCommand(CommandInfoProtobuf.Builder builder) {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            if (z0Var == null) {
                ensureSupportedCommandIsMutable();
                this.supportedCommand_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addSupportedCommand(int i10, CommandInfoProtobuf.Builder builder) {
            z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
            if (z0Var == null) {
                ensureSupportedCommandIsMutable();
                this.supportedCommand_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        private void buildPartial0(SupportedCommandsProtobuf supportedCommandsProtobuf) {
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
                            if (iF != 10) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                CommandInfoProtobuf commandInfoProtobuf = (CommandInfoProtobuf) abstractC4892i.v(CommandInfoProtobuf.PARSER, c4919x);
                                z0<CommandInfoProtobuf, CommandInfoProtobuf.Builder, CommandInfoProtobufOrBuilder> z0Var = this.supportedCommandBuilder_;
                                if (z0Var == null) {
                                    ensureSupportedCommandIsMutable();
                                    this.supportedCommand_.add(commandInfoProtobuf);
                                } else {
                                    z0Var.f(commandInfoProtobuf);
                                }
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

    public /* synthetic */ SupportedCommandsProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SupportedCommandsProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SupportedCommandsProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SupportedCommandsProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SupportedCommandsProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SupportedCommandsProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SupportedCommandsProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iO = 0;
        for (int i11 = 0; i11 < this.supportedCommand_.size(); i11++) {
            iO += AbstractC4896k.o(1, this.supportedCommand_.get(i11));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iO;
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getSupportedCommandCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getSupportedCommandList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_fieldAccessorTable;
        fVar.c(SupportedCommandsProtobuf.class, Builder.class);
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
        for (int i10 = 0; i10 < getSupportedCommandCount(); i10++) {
            if (!getSupportedCommand(i10).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new SupportedCommandsProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        for (int i10 = 0; i10 < this.supportedCommand_.size(); i10++) {
            abstractC4896k.J(1, this.supportedCommand_.get(i10));
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SupportedCommandsProtobuf(I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SupportedCommandsProtobuf supportedCommandsProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(supportedCommandsProtobuf);
    }

    public static SupportedCommandsProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SupportedCommandsProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SupportedCommandsProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SupportedCommandsProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SupportedCommandsProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private SupportedCommandsProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
        this.supportedCommand_ = Collections.EMPTY_LIST;
    }

    public static SupportedCommandsProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SupportedCommandsProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SupportedCommandsProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SupportedCommandsProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SupportedCommandsProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static SupportedCommandsProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SupportedCommandsProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static SupportedCommandsProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SupportedCommandsProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SupportedCommandsProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SupportedCommandsProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
