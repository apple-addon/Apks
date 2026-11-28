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
public final class PlaybackQueueContextProtobuf extends I implements PlaybackQueueContextProtobufOrBuilder {
    private static final PlaybackQueueContextProtobuf DEFAULT_INSTANCE = new PlaybackQueueContextProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<PlaybackQueueContextProtobuf> PARSER = new AbstractC4880c<PlaybackQueueContextProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public PlaybackQueueContextProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = PlaybackQueueContextProtobuf.newBuilder();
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
    public static final int REVISION_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private volatile Object revision_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements PlaybackQueueContextProtobufOrBuilder {
        private int bitField0_;
        private Object revision_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(PlaybackQueueContextProtobuf playbackQueueContextProtobuf) {
            int i10 = 1;
            if ((this.bitField0_ & 1) != 0) {
                playbackQueueContextProtobuf.revision_ = this.revision_;
            } else {
                i10 = 0;
            }
            playbackQueueContextProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRPlaybackQueueProto.internal_static_PlaybackQueueContextProtobuf_descriptor;
        }

        public Builder clearRevision() {
            this.revision_ = PlaybackQueueContextProtobuf.getDefaultInstance().getRevision();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRPlaybackQueueProto.internal_static_PlaybackQueueContextProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder
        public String getRevision() {
            Object obj = this.revision_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.revision_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder
        public AbstractC4890h getRevisionBytes() {
            Object obj = this.revision_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.revision_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder
        public boolean hasRevision() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRPlaybackQueueProto.internal_static_PlaybackQueueContextProtobuf_fieldAccessorTable;
            fVar.c(PlaybackQueueContextProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setRevision(String str) {
            str.getClass();
            this.revision_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setRevisionBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.revision_ = abstractC4890h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.revision_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PlaybackQueueContextProtobuf build() {
            PlaybackQueueContextProtobuf playbackQueueContextProtobufBuildPartial = buildPartial();
            if (playbackQueueContextProtobufBuildPartial.isInitialized()) {
                return playbackQueueContextProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) playbackQueueContextProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PlaybackQueueContextProtobuf buildPartial() {
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf = new PlaybackQueueContextProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(playbackQueueContextProtobuf);
            }
            onBuilt();
            return playbackQueueContextProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PlaybackQueueContextProtobuf getDefaultInstanceForType() {
            return PlaybackQueueContextProtobuf.getDefaultInstance();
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

        private Builder(I.c cVar) {
            super(cVar);
            this.revision_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.revision_ = "";
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof PlaybackQueueContextProtobuf) {
                return mergeFrom((PlaybackQueueContextProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(PlaybackQueueContextProtobuf playbackQueueContextProtobuf) {
            if (playbackQueueContextProtobuf == PlaybackQueueContextProtobuf.getDefaultInstance()) {
                return this;
            }
            if (playbackQueueContextProtobuf.hasRevision()) {
                this.revision_ = playbackQueueContextProtobuf.revision_;
                this.bitField0_ |= 1;
                onChanged();
            }
            mo30mergeUnknownFields(playbackQueueContextProtobuf.getUnknownFields());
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
                            if (iF != 10) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.revision_ = abstractC4892i.m();
                                this.bitField0_ |= 1;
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

    public /* synthetic */ PlaybackQueueContextProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static PlaybackQueueContextProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRPlaybackQueueProto.internal_static_PlaybackQueueContextProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PlaybackQueueContextProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueContextProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueContextProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<PlaybackQueueContextProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaybackQueueContextProtobuf)) {
            return super.equals(obj);
        }
        PlaybackQueueContextProtobuf playbackQueueContextProtobuf = (PlaybackQueueContextProtobuf) obj;
        if (hasRevision() != playbackQueueContextProtobuf.hasRevision()) {
            return false;
        }
        return (!hasRevision() || getRevision().equals(playbackQueueContextProtobuf.getRevision())) && getUnknownFields().equals(playbackQueueContextProtobuf.getUnknownFields());
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<PlaybackQueueContextProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder
    public String getRevision() {
        Object obj = this.revision_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.revision_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder
    public AbstractC4890h getRevisionBytes() {
        Object obj = this.revision_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.revision_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int serializedSize = getUnknownFields().getSerializedSize() + ((this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.revision_) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder
    public boolean hasRevision() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasRevision()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getRevision().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRPlaybackQueueProto.internal_static_PlaybackQueueContextProtobuf_fieldAccessorTable;
        fVar.c(PlaybackQueueContextProtobuf.class, Builder.class);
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
        return new PlaybackQueueContextProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.revision_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private PlaybackQueueContextProtobuf(I.b<?> bVar) {
        super(bVar);
        this.revision_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PlaybackQueueContextProtobuf playbackQueueContextProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(playbackQueueContextProtobuf);
    }

    public static PlaybackQueueContextProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static PlaybackQueueContextProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PlaybackQueueContextProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static PlaybackQueueContextProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PlaybackQueueContextProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static PlaybackQueueContextProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private PlaybackQueueContextProtobuf() {
        this.revision_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.revision_ = "";
    }

    public static PlaybackQueueContextProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PlaybackQueueContextProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static PlaybackQueueContextProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueContextProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueContextProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PlaybackQueueContextProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static PlaybackQueueContextProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (PlaybackQueueContextProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static PlaybackQueueContextProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (PlaybackQueueContextProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
