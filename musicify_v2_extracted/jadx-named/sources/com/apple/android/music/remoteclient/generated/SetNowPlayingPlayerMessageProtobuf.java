package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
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
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SetNowPlayingPlayerMessageProtobuf extends AbstractC17945I implements SetNowPlayingPlayerMessageProtobufOrBuilder {
    private static final SetNowPlayingPlayerMessageProtobuf DEFAULT_INSTANCE = new SetNowPlayingPlayerMessageProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<SetNowPlayingPlayerMessageProtobuf> PARSER = new AbstractC17979c<SetNowPlayingPlayerMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SetNowPlayingPlayerMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public SetNowPlayingPlayerMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = SetNowPlayingPlayerMessageProtobuf.newBuilder();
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
    public static final int PLAYERPATH_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private NowPlayingPlayerPathProtobuf playerPath_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements SetNowPlayingPlayerMessageProtobufOrBuilder {
        private int bitField0_;
        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SetNowPlayingPlayerMessageProtobuf setNowPlayingPlayerMessageProtobuf) {
            int i10 = 1;
            if ((this.bitField0_ & 1) != 0) {
                C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
                setNowPlayingPlayerMessageProtobuf.playerPath_ = c17934c0 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c17934c0.m23146b();
            } else {
                i10 = 0;
            }
            setNowPlayingPlayerMessageProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRSetStateMessageProto.internal_static_SetNowPlayingPlayerMessageProtobuf_descriptor;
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
            }
        }

        public Builder clearPlayerPath() {
            this.bitField0_ &= -2;
            this.playerPath_ = null;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playerPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRSetStateMessageProto.internal_static_SetNowPlayingPlayerMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetNowPlayingPlayerMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobuf) c17934c0.m23149e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetNowPlayingPlayerMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c17934c0.m23150f();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetNowPlayingPlayerMessageProtobufOrBuilder
        public boolean hasPlayerPath() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRSetStateMessageProto.f49661x5b84ae06;
            fVar.m23256c(SetNowPlayingPlayerMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergePlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf2;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(nowPlayingPlayerPathProtobuf);
            } else if ((this.bitField0_ & 1) == 0 || (nowPlayingPlayerPathProtobuf2 = this.playerPath_) == null || nowPlayingPlayerPathProtobuf2 == NowPlayingPlayerPathProtobuf.getDefaultInstance()) {
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                getPlayerPathBuilder().mergeFrom(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= 1;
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
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SetNowPlayingPlayerMessageProtobuf build() {
            SetNowPlayingPlayerMessageProtobuf setNowPlayingPlayerMessageProtobufBuildPartial = buildPartial();
            if (setNowPlayingPlayerMessageProtobufBuildPartial.isInitialized()) {
                return setNowPlayingPlayerMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) setNowPlayingPlayerMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SetNowPlayingPlayerMessageProtobuf buildPartial() {
            SetNowPlayingPlayerMessageProtobuf setNowPlayingPlayerMessageProtobuf = new SetNowPlayingPlayerMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(setNowPlayingPlayerMessageProtobuf);
            }
            onBuilt();
            return setNowPlayingPlayerMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SetNowPlayingPlayerMessageProtobuf getDefaultInstanceForType() {
            return SetNowPlayingPlayerMessageProtobuf.getDefaultInstance();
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

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
            this.bitField0_ = 0;
            this.playerPath_ = null;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playerPathBuilder_ = null;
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
            if (interfaceC17982d0 instanceof SetNowPlayingPlayerMessageProtobuf) {
                return mergeFrom((SetNowPlayingPlayerMessageProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 == null) {
                this.playerPath_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder mergeFrom(SetNowPlayingPlayerMessageProtobuf setNowPlayingPlayerMessageProtobuf) {
            if (setNowPlayingPlayerMessageProtobuf == SetNowPlayingPlayerMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (setNowPlayingPlayerMessageProtobuf.hasPlayerPath()) {
                mergePlayerPath(setNowPlayingPlayerMessageProtobuf.getPlayerPath());
            }
            mo32335mergeUnknownFields(setNowPlayingPlayerMessageProtobuf.getUnknownFields());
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
                            if (iMo23461F != 10) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                abstractC17991i.mo23483w(getPlayerPathFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 1;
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

    public /* synthetic */ SetNowPlayingPlayerMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static SetNowPlayingPlayerMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRSetStateMessageProto.internal_static_SetNowPlayingPlayerMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SetNowPlayingPlayerMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SetNowPlayingPlayerMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SetNowPlayingPlayerMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<SetNowPlayingPlayerMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetNowPlayingPlayerMessageProtobuf)) {
            return super.equals(obj);
        }
        SetNowPlayingPlayerMessageProtobuf setNowPlayingPlayerMessageProtobuf = (SetNowPlayingPlayerMessageProtobuf) obj;
        if (hasPlayerPath() != setNowPlayingPlayerMessageProtobuf.hasPlayerPath()) {
            return false;
        }
        return (!hasPlayerPath() || getPlayerPath().equals(setNowPlayingPlayerMessageProtobuf.getPlayerPath())) && getUnknownFields().equals(setNowPlayingPlayerMessageProtobuf.getUnknownFields());
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<SetNowPlayingPlayerMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetNowPlayingPlayerMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getPlayerPath() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetNowPlayingPlayerMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int serializedSize = getUnknownFields().getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC17995k.m23572o(1, getPlayerPath()) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetNowPlayingPlayerMessageProtobufOrBuilder
    public boolean hasPlayerPath() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasPlayerPath()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getPlayerPath().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRSetStateMessageProto.f49661x5b84ae06;
        fVar.m23256c(SetNowPlayingPlayerMessageProtobuf.class, Builder.class);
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
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new SetNowPlayingPlayerMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23588J(1, getPlayerPath());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private SetNowPlayingPlayerMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SetNowPlayingPlayerMessageProtobuf setNowPlayingPlayerMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(setNowPlayingPlayerMessageProtobuf);
    }

    public static SetNowPlayingPlayerMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static SetNowPlayingPlayerMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SetNowPlayingPlayerMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static SetNowPlayingPlayerMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SetNowPlayingPlayerMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private SetNowPlayingPlayerMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static SetNowPlayingPlayerMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SetNowPlayingPlayerMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SetNowPlayingPlayerMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static SetNowPlayingPlayerMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SetNowPlayingPlayerMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static SetNowPlayingPlayerMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SetNowPlayingPlayerMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static SetNowPlayingPlayerMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (SetNowPlayingPlayerMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static SetNowPlayingPlayerMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (SetNowPlayingPlayerMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
