package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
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
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackQueueCapabilitiesProtobuf extends AbstractC17945I implements PlaybackQueueCapabilitiesProtobufOrBuilder {
    private static final PlaybackQueueCapabilitiesProtobuf DEFAULT_INSTANCE = new PlaybackQueueCapabilitiesProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<PlaybackQueueCapabilitiesProtobuf> PARSER = new AbstractC17979c<PlaybackQueueCapabilitiesProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public PlaybackQueueCapabilitiesProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = PlaybackQueueCapabilitiesProtobuf.newBuilder();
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
    public static final int REQUESTBYIDENTIFIERS_FIELD_NUMBER = 2;
    public static final int REQUESTBYRANGE_FIELD_NUMBER = 1;
    public static final int REQUESTBYREQUEST_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private boolean requestByIdentifiers_;
    private boolean requestByRange_;
    private boolean requestByRequest_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements PlaybackQueueCapabilitiesProtobufOrBuilder {
        private int bitField0_;
        private boolean requestByIdentifiers_;
        private boolean requestByRange_;
        private boolean requestByRequest_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                playbackQueueCapabilitiesProtobuf.requestByRange_ = this.requestByRange_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                playbackQueueCapabilitiesProtobuf.requestByIdentifiers_ = this.requestByIdentifiers_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                playbackQueueCapabilitiesProtobuf.requestByRequest_ = this.requestByRequest_;
                i10 |= 4;
            }
            playbackQueueCapabilitiesProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRPlaybackQueueProto.internal_static_PlaybackQueueCapabilitiesProtobuf_descriptor;
        }

        public Builder clearRequestByIdentifiers() {
            this.bitField0_ &= -3;
            this.requestByIdentifiers_ = false;
            onChanged();
            return this;
        }

        public Builder clearRequestByRange() {
            this.bitField0_ &= -2;
            this.requestByRange_ = false;
            onChanged();
            return this;
        }

        public Builder clearRequestByRequest() {
            this.bitField0_ &= -5;
            this.requestByRequest_ = false;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRPlaybackQueueProto.internal_static_PlaybackQueueCapabilitiesProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder
        public boolean getRequestByIdentifiers() {
            return this.requestByIdentifiers_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder
        public boolean getRequestByRange() {
            return this.requestByRange_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder
        public boolean getRequestByRequest() {
            return this.requestByRequest_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder
        public boolean hasRequestByIdentifiers() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder
        public boolean hasRequestByRange() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder
        public boolean hasRequestByRequest() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRPlaybackQueueProto.f49645x31d8c8c4;
            fVar.m23256c(PlaybackQueueCapabilitiesProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setRequestByIdentifiers(boolean z10) {
            this.requestByIdentifiers_ = z10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setRequestByRange(boolean z10) {
            this.requestByRange_ = z10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setRequestByRequest(boolean z10) {
            this.requestByRequest_ = z10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public PlaybackQueueCapabilitiesProtobuf build() {
            PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobufBuildPartial = buildPartial();
            if (playbackQueueCapabilitiesProtobufBuildPartial.isInitialized()) {
                return playbackQueueCapabilitiesProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) playbackQueueCapabilitiesProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public PlaybackQueueCapabilitiesProtobuf buildPartial() {
            PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf = new PlaybackQueueCapabilitiesProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(playbackQueueCapabilitiesProtobuf);
            }
            onBuilt();
            return playbackQueueCapabilitiesProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PlaybackQueueCapabilitiesProtobuf getDefaultInstanceForType() {
            return PlaybackQueueCapabilitiesProtobuf.getDefaultInstance();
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

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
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
            this.requestByRange_ = false;
            this.requestByIdentifiers_ = false;
            this.requestByRequest_ = false;
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof PlaybackQueueCapabilitiesProtobuf) {
                return mergeFrom((PlaybackQueueCapabilitiesProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder mergeFrom(PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf) {
            if (playbackQueueCapabilitiesProtobuf == PlaybackQueueCapabilitiesProtobuf.getDefaultInstance()) {
                return this;
            }
            if (playbackQueueCapabilitiesProtobuf.hasRequestByRange()) {
                setRequestByRange(playbackQueueCapabilitiesProtobuf.getRequestByRange());
            }
            if (playbackQueueCapabilitiesProtobuf.hasRequestByIdentifiers()) {
                setRequestByIdentifiers(playbackQueueCapabilitiesProtobuf.getRequestByIdentifiers());
            }
            if (playbackQueueCapabilitiesProtobuf.hasRequestByRequest()) {
                setRequestByRequest(playbackQueueCapabilitiesProtobuf.getRequestByRequest());
            }
            mo32335mergeUnknownFields(playbackQueueCapabilitiesProtobuf.getUnknownFields());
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
                                this.requestByRange_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 16) {
                                this.requestByIdentifiers_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F != 24) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.requestByRequest_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 4;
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

    public /* synthetic */ PlaybackQueueCapabilitiesProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static PlaybackQueueCapabilitiesProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRPlaybackQueueProto.internal_static_PlaybackQueueCapabilitiesProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PlaybackQueueCapabilitiesProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueCapabilitiesProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<PlaybackQueueCapabilitiesProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaybackQueueCapabilitiesProtobuf)) {
            return super.equals(obj);
        }
        PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf = (PlaybackQueueCapabilitiesProtobuf) obj;
        if (hasRequestByRange() != playbackQueueCapabilitiesProtobuf.hasRequestByRange()) {
            return false;
        }
        if ((hasRequestByRange() && getRequestByRange() != playbackQueueCapabilitiesProtobuf.getRequestByRange()) || hasRequestByIdentifiers() != playbackQueueCapabilitiesProtobuf.hasRequestByIdentifiers()) {
            return false;
        }
        if ((!hasRequestByIdentifiers() || getRequestByIdentifiers() == playbackQueueCapabilitiesProtobuf.getRequestByIdentifiers()) && hasRequestByRequest() == playbackQueueCapabilitiesProtobuf.hasRequestByRequest()) {
            return (!hasRequestByRequest() || getRequestByRequest() == playbackQueueCapabilitiesProtobuf.getRequestByRequest()) && getUnknownFields().equals(playbackQueueCapabilitiesProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<PlaybackQueueCapabilitiesProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder
    public boolean getRequestByIdentifiers() {
        return this.requestByIdentifiers_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder
    public boolean getRequestByRange() {
        return this.requestByRange_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder
    public boolean getRequestByRequest() {
        return this.requestByRequest_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23559b = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23559b(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23559b += AbstractC17995k.m23559b(2);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23559b += AbstractC17995k.m23559b(3);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23559b;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder
    public boolean hasRequestByIdentifiers() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder
    public boolean hasRequestByRange() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder
    public boolean hasRequestByRequest() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasRequestByRange()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + C17949K.m23277b(getRequestByRange());
        }
        if (hasRequestByIdentifiers()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + C17949K.m23277b(getRequestByIdentifiers());
        }
        if (hasRequestByRequest()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + C17949K.m23277b(getRequestByRequest());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRPlaybackQueueProto.f49645x31d8c8c4;
        fVar.m23256c(PlaybackQueueCapabilitiesProtobuf.class, Builder.class);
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
        return new PlaybackQueueCapabilitiesProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23602x(1, this.requestByRange_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23602x(2, this.requestByIdentifiers_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23602x(3, this.requestByRequest_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private PlaybackQueueCapabilitiesProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.requestByRange_ = false;
        this.requestByIdentifiers_ = false;
        this.requestByRequest_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(playbackQueueCapabilitiesProtobuf);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (PlaybackQueueCapabilitiesProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PlaybackQueueCapabilitiesProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    private PlaybackQueueCapabilitiesProtobuf() {
        this.requestByRange_ = false;
        this.requestByIdentifiers_ = false;
        this.requestByRequest_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueCapabilitiesProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (PlaybackQueueCapabilitiesProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (PlaybackQueueCapabilitiesProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (PlaybackQueueCapabilitiesProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
