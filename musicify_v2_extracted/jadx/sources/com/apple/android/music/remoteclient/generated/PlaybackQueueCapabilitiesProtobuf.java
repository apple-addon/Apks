package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackQueueCapabilitiesProtobuf extends I implements PlaybackQueueCapabilitiesProtobufOrBuilder {
    private static final PlaybackQueueCapabilitiesProtobuf DEFAULT_INSTANCE = new PlaybackQueueCapabilitiesProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<PlaybackQueueCapabilitiesProtobuf> PARSER = new AbstractC4880c<PlaybackQueueCapabilitiesProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public PlaybackQueueCapabilitiesProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = PlaybackQueueCapabilitiesProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements PlaybackQueueCapabilitiesProtobufOrBuilder {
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

        public static final C4908q.b getDescriptor() {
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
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

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRPlaybackQueueProto.internal_static_PlaybackQueueCapabilitiesProtobuf_fieldAccessorTable;
            fVar.c(PlaybackQueueCapabilitiesProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PlaybackQueueCapabilitiesProtobuf build() {
            PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobufBuildPartial = buildPartial();
            if (playbackQueueCapabilitiesProtobufBuildPartial.isInitialized()) {
                return playbackQueueCapabilitiesProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) playbackQueueCapabilitiesProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PlaybackQueueCapabilitiesProtobuf buildPartial() {
            PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf = new PlaybackQueueCapabilitiesProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(playbackQueueCapabilitiesProtobuf);
            }
            onBuilt();
            return playbackQueueCapabilitiesProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PlaybackQueueCapabilitiesProtobuf getDefaultInstanceForType() {
            return PlaybackQueueCapabilitiesProtobuf.getDefaultInstance();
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

        private Builder(I.c cVar) {
            super(cVar);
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
            this.requestByRange_ = false;
            this.requestByIdentifiers_ = false;
            this.requestByRequest_ = false;
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof PlaybackQueueCapabilitiesProtobuf) {
                return mergeFrom((PlaybackQueueCapabilitiesProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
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
            mo30mergeUnknownFields(playbackQueueCapabilitiesProtobuf.getUnknownFields());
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
                                this.requestByRange_ = abstractC4892i.l();
                                this.bitField0_ |= 1;
                            } else if (iF == 16) {
                                this.requestByIdentifiers_ = abstractC4892i.l();
                                this.bitField0_ |= 2;
                            } else if (iF != 24) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.requestByRequest_ = abstractC4892i.l();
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

    public /* synthetic */ PlaybackQueueCapabilitiesProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static PlaybackQueueCapabilitiesProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRPlaybackQueueProto.internal_static_PlaybackQueueCapabilitiesProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PlaybackQueueCapabilitiesProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueCapabilitiesProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<PlaybackQueueCapabilitiesProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<PlaybackQueueCapabilitiesProtobuf> getParserForType() {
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

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.bitField0_ & 1) != 0 ? AbstractC4896k.b(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iB += AbstractC4896k.b(2);
        }
        if ((this.bitField0_ & 4) != 0) {
            iB += AbstractC4896k.b(3);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iB;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasRequestByRange()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + K.b(getRequestByRange());
        }
        if (hasRequestByIdentifiers()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + K.b(getRequestByIdentifiers());
        }
        if (hasRequestByRequest()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + K.b(getRequestByRequest());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRPlaybackQueueProto.internal_static_PlaybackQueueCapabilitiesProtobuf_fieldAccessorTable;
        fVar.c(PlaybackQueueCapabilitiesProtobuf.class, Builder.class);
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
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new PlaybackQueueCapabilitiesProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.x(1, this.requestByRange_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.x(2, this.requestByIdentifiers_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.x(3, this.requestByRequest_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private PlaybackQueueCapabilitiesProtobuf(I.b<?> bVar) {
        super(bVar);
        this.requestByRange_ = false;
        this.requestByIdentifiers_ = false;
        this.requestByRequest_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(playbackQueueCapabilitiesProtobuf);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PlaybackQueueCapabilitiesProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PlaybackQueueCapabilitiesProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    private PlaybackQueueCapabilitiesProtobuf() {
        this.requestByRange_ = false;
        this.requestByIdentifiers_ = false;
        this.requestByRequest_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueCapabilitiesProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PlaybackQueueCapabilitiesProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (PlaybackQueueCapabilitiesProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static PlaybackQueueCapabilitiesProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (PlaybackQueueCapabilitiesProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
