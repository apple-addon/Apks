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
public final class PreloadedPlaybackSessionInfo extends I implements PreloadedPlaybackSessionInfoOrBuilder {
    private static final PreloadedPlaybackSessionInfo DEFAULT_INSTANCE = new PreloadedPlaybackSessionInfo();

    @Deprecated
    public static final InterfaceC4912s0<PreloadedPlaybackSessionInfo> PARSER = new AbstractC4880c<PreloadedPlaybackSessionInfo>() { // from class: com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public PreloadedPlaybackSessionInfo parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = PreloadedPlaybackSessionInfo.newBuilder();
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
    public static final int PLAYBACKSESSIONIDENTIFIER_FIELD_NUMBER = 1;
    public static final int PLAYBACKSESSIONPRIORITY_FIELD_NUMBER = 3;
    public static final int PLAYBACKSESSIONREVISION_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private volatile Object playbackSessionIdentifier_;
    private int playbackSessionPriority_;
    private volatile Object playbackSessionRevision_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements PreloadedPlaybackSessionInfoOrBuilder {
        private int bitField0_;
        private Object playbackSessionIdentifier_;
        private int playbackSessionPriority_;
        private Object playbackSessionRevision_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                preloadedPlaybackSessionInfo.playbackSessionIdentifier_ = this.playbackSessionIdentifier_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                preloadedPlaybackSessionInfo.playbackSessionRevision_ = this.playbackSessionRevision_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                preloadedPlaybackSessionInfo.playbackSessionPriority_ = this.playbackSessionPriority_;
                i10 |= 4;
            }
            preloadedPlaybackSessionInfo.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_descriptor;
        }

        public Builder clearPlaybackSessionIdentifier() {
            this.playbackSessionIdentifier_ = PreloadedPlaybackSessionInfo.getDefaultInstance().getPlaybackSessionIdentifier();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearPlaybackSessionPriority() {
            this.bitField0_ &= -5;
            this.playbackSessionPriority_ = 0;
            onChanged();
            return this;
        }

        public Builder clearPlaybackSessionRevision() {
            this.playbackSessionRevision_ = PreloadedPlaybackSessionInfo.getDefaultInstance().getPlaybackSessionRevision();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public String getPlaybackSessionIdentifier() {
            Object obj = this.playbackSessionIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.playbackSessionIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public AbstractC4890h getPlaybackSessionIdentifierBytes() {
            Object obj = this.playbackSessionIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playbackSessionIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public int getPlaybackSessionPriority() {
            return this.playbackSessionPriority_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public String getPlaybackSessionRevision() {
            Object obj = this.playbackSessionRevision_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.playbackSessionRevision_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public AbstractC4890h getPlaybackSessionRevisionBytes() {
            Object obj = this.playbackSessionRevision_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playbackSessionRevision_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public boolean hasPlaybackSessionIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public boolean hasPlaybackSessionPriority() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public boolean hasPlaybackSessionRevision() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_fieldAccessorTable;
            fVar.c(PreloadedPlaybackSessionInfo.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setPlaybackSessionIdentifier(String str) {
            str.getClass();
            this.playbackSessionIdentifier_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPlaybackSessionIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.playbackSessionIdentifier_ = abstractC4890h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPlaybackSessionPriority(int i10) {
            this.playbackSessionPriority_ = i10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setPlaybackSessionRevision(String str) {
            str.getClass();
            this.playbackSessionRevision_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setPlaybackSessionRevisionBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.playbackSessionRevision_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.playbackSessionIdentifier_ = "";
            this.playbackSessionRevision_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PreloadedPlaybackSessionInfo build() {
            PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfoBuildPartial = buildPartial();
            if (preloadedPlaybackSessionInfoBuildPartial.isInitialized()) {
                return preloadedPlaybackSessionInfoBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) preloadedPlaybackSessionInfoBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PreloadedPlaybackSessionInfo buildPartial() {
            PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo = new PreloadedPlaybackSessionInfo(this);
            if (this.bitField0_ != 0) {
                buildPartial0(preloadedPlaybackSessionInfo);
            }
            onBuilt();
            return preloadedPlaybackSessionInfo;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PreloadedPlaybackSessionInfo getDefaultInstanceForType() {
            return PreloadedPlaybackSessionInfo.getDefaultInstance();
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
            this.playbackSessionIdentifier_ = "";
            this.playbackSessionRevision_ = "";
            this.playbackSessionPriority_ = 0;
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.playbackSessionIdentifier_ = "";
            this.playbackSessionRevision_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof PreloadedPlaybackSessionInfo) {
                return mergeFrom((PreloadedPlaybackSessionInfo) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo) {
            if (preloadedPlaybackSessionInfo == PreloadedPlaybackSessionInfo.getDefaultInstance()) {
                return this;
            }
            if (preloadedPlaybackSessionInfo.hasPlaybackSessionIdentifier()) {
                this.playbackSessionIdentifier_ = preloadedPlaybackSessionInfo.playbackSessionIdentifier_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (preloadedPlaybackSessionInfo.hasPlaybackSessionRevision()) {
                this.playbackSessionRevision_ = preloadedPlaybackSessionInfo.playbackSessionRevision_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (preloadedPlaybackSessionInfo.hasPlaybackSessionPriority()) {
                setPlaybackSessionPriority(preloadedPlaybackSessionInfo.getPlaybackSessionPriority());
            }
            mo30mergeUnknownFields(preloadedPlaybackSessionInfo.getUnknownFields());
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
                            if (iF == 10) {
                                this.playbackSessionIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= 1;
                            } else if (iF == 18) {
                                this.playbackSessionRevision_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF != 24) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.playbackSessionPriority_ = abstractC4892i.t();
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

    public /* synthetic */ PreloadedPlaybackSessionInfo(Builder builder) {
        this((I.b<?>) builder);
    }

    public static PreloadedPlaybackSessionInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PreloadedPlaybackSessionInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PreloadedPlaybackSessionInfo) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<PreloadedPlaybackSessionInfo> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PreloadedPlaybackSessionInfo)) {
            return super.equals(obj);
        }
        PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo = (PreloadedPlaybackSessionInfo) obj;
        if (hasPlaybackSessionIdentifier() != preloadedPlaybackSessionInfo.hasPlaybackSessionIdentifier()) {
            return false;
        }
        if ((hasPlaybackSessionIdentifier() && !getPlaybackSessionIdentifier().equals(preloadedPlaybackSessionInfo.getPlaybackSessionIdentifier())) || hasPlaybackSessionRevision() != preloadedPlaybackSessionInfo.hasPlaybackSessionRevision()) {
            return false;
        }
        if ((!hasPlaybackSessionRevision() || getPlaybackSessionRevision().equals(preloadedPlaybackSessionInfo.getPlaybackSessionRevision())) && hasPlaybackSessionPriority() == preloadedPlaybackSessionInfo.hasPlaybackSessionPriority()) {
            return (!hasPlaybackSessionPriority() || getPlaybackSessionPriority() == preloadedPlaybackSessionInfo.getPlaybackSessionPriority()) && getUnknownFields().equals(preloadedPlaybackSessionInfo.getUnknownFields());
        }
        return false;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<PreloadedPlaybackSessionInfo> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public String getPlaybackSessionIdentifier() {
        Object obj = this.playbackSessionIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.playbackSessionIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public AbstractC4890h getPlaybackSessionIdentifierBytes() {
        Object obj = this.playbackSessionIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.playbackSessionIdentifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public int getPlaybackSessionPriority() {
        return this.playbackSessionPriority_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public String getPlaybackSessionRevision() {
        Object obj = this.playbackSessionRevision_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.playbackSessionRevision_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public AbstractC4890h getPlaybackSessionRevisionBytes() {
        Object obj = this.playbackSessionRevision_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.playbackSessionRevision_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.playbackSessionIdentifier_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += I.computeStringSize(2, this.playbackSessionRevision_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC4896k.k(3, this.playbackSessionPriority_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public boolean hasPlaybackSessionIdentifier() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public boolean hasPlaybackSessionPriority() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public boolean hasPlaybackSessionRevision() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasPlaybackSessionIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getPlaybackSessionIdentifier().hashCode();
        }
        if (hasPlaybackSessionRevision()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getPlaybackSessionRevision().hashCode();
        }
        if (hasPlaybackSessionPriority()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getPlaybackSessionPriority();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_fieldAccessorTable;
        fVar.c(PreloadedPlaybackSessionInfo.class, Builder.class);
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
        return new PreloadedPlaybackSessionInfo();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.playbackSessionIdentifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.playbackSessionRevision_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.H(3, this.playbackSessionPriority_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private PreloadedPlaybackSessionInfo(I.b<?> bVar) {
        super(bVar);
        this.playbackSessionIdentifier_ = "";
        this.playbackSessionRevision_ = "";
        this.playbackSessionPriority_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(preloadedPlaybackSessionInfo);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static PreloadedPlaybackSessionInfo parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PreloadedPlaybackSessionInfo) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PreloadedPlaybackSessionInfo getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static PreloadedPlaybackSessionInfo parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    private PreloadedPlaybackSessionInfo() {
        this.playbackSessionIdentifier_ = "";
        this.playbackSessionRevision_ = "";
        this.playbackSessionPriority_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.playbackSessionIdentifier_ = "";
        this.playbackSessionRevision_ = "";
    }

    public static PreloadedPlaybackSessionInfo parseFrom(InputStream inputStream) throws IOException {
        return (PreloadedPlaybackSessionInfo) I.parseWithIOException(PARSER, inputStream);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PreloadedPlaybackSessionInfo) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (PreloadedPlaybackSessionInfo) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (PreloadedPlaybackSessionInfo) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
