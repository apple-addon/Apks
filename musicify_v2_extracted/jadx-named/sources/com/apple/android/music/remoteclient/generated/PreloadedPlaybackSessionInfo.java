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
public final class PreloadedPlaybackSessionInfo extends AbstractC17945I implements PreloadedPlaybackSessionInfoOrBuilder {
    private static final PreloadedPlaybackSessionInfo DEFAULT_INSTANCE = new PreloadedPlaybackSessionInfo();

    @Deprecated
    public static final InterfaceC18012s0<PreloadedPlaybackSessionInfo> PARSER = new AbstractC17979c<PreloadedPlaybackSessionInfo>() { // from class: com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public PreloadedPlaybackSessionInfo parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = PreloadedPlaybackSessionInfo.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements PreloadedPlaybackSessionInfoOrBuilder {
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

        public static final C18007q.b getDescriptor() {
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public String getPlaybackSessionIdentifier() {
            Object obj = this.playbackSessionIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.playbackSessionIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public AbstractC17989h getPlaybackSessionIdentifierBytes() {
            Object obj = this.playbackSessionIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.playbackSessionIdentifier_ = hVarM23436g;
            return hVarM23436g;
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.playbackSessionRevision_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public AbstractC17989h getPlaybackSessionRevisionBytes() {
            Object obj = this.playbackSessionRevision_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.playbackSessionRevision_ = hVarM23436g;
            return hVarM23436g;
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_fieldAccessorTable;
            fVar.m23256c(PreloadedPlaybackSessionInfo.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public Builder setPlaybackSessionIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.playbackSessionIdentifier_ = abstractC17989h;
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

        public Builder setPlaybackSessionRevisionBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.playbackSessionRevision_ = abstractC17989h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.playbackSessionIdentifier_ = "";
            this.playbackSessionRevision_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public PreloadedPlaybackSessionInfo build() {
            PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfoBuildPartial = buildPartial();
            if (preloadedPlaybackSessionInfoBuildPartial.isInitialized()) {
                return preloadedPlaybackSessionInfoBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) preloadedPlaybackSessionInfoBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public PreloadedPlaybackSessionInfo buildPartial() {
            PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo = new PreloadedPlaybackSessionInfo(this);
            if (this.bitField0_ != 0) {
                buildPartial0(preloadedPlaybackSessionInfo);
            }
            onBuilt();
            return preloadedPlaybackSessionInfo;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PreloadedPlaybackSessionInfo getDefaultInstanceForType() {
            return PreloadedPlaybackSessionInfo.getDefaultInstance();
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
            this.playbackSessionIdentifier_ = "";
            this.playbackSessionRevision_ = "";
            this.playbackSessionPriority_ = 0;
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.playbackSessionIdentifier_ = "";
            this.playbackSessionRevision_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof PreloadedPlaybackSessionInfo) {
                return mergeFrom((PreloadedPlaybackSessionInfo) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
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
            mo32335mergeUnknownFields(preloadedPlaybackSessionInfo.getUnknownFields());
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
                            if (iMo23461F == 10) {
                                this.playbackSessionIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 18) {
                                this.playbackSessionRevision_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F != 24) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.playbackSessionPriority_ = abstractC17991i.mo23480t();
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

    public /* synthetic */ PreloadedPlaybackSessionInfo(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static PreloadedPlaybackSessionInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PreloadedPlaybackSessionInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PreloadedPlaybackSessionInfo) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<PreloadedPlaybackSessionInfo> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<PreloadedPlaybackSessionInfo> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public String getPlaybackSessionIdentifier() {
        Object obj = this.playbackSessionIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.playbackSessionIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public AbstractC17989h getPlaybackSessionIdentifierBytes() {
        Object obj = this.playbackSessionIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.playbackSessionIdentifier_ = hVarM23436g;
        return hVarM23436g;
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.playbackSessionRevision_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public AbstractC17989h getPlaybackSessionRevisionBytes() {
        Object obj = this.playbackSessionRevision_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.playbackSessionRevision_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.playbackSessionIdentifier_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(2, this.playbackSessionRevision_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC17995k.m23568k(3, this.playbackSessionPriority_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasPlaybackSessionIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getPlaybackSessionIdentifier().hashCode();
        }
        if (hasPlaybackSessionRevision()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getPlaybackSessionRevision().hashCode();
        }
        if (hasPlaybackSessionPriority()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getPlaybackSessionPriority();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_fieldAccessorTable;
        fVar.m23256c(PreloadedPlaybackSessionInfo.class, Builder.class);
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
        return new PreloadedPlaybackSessionInfo();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 1, this.playbackSessionIdentifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.playbackSessionRevision_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23586H(3, this.playbackSessionPriority_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private PreloadedPlaybackSessionInfo(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.playbackSessionIdentifier_ = "";
        this.playbackSessionRevision_ = "";
        this.playbackSessionPriority_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PreloadedPlaybackSessionInfo preloadedPlaybackSessionInfo) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(preloadedPlaybackSessionInfo);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static PreloadedPlaybackSessionInfo parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (PreloadedPlaybackSessionInfo) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PreloadedPlaybackSessionInfo getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static PreloadedPlaybackSessionInfo parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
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
        return (PreloadedPlaybackSessionInfo) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (PreloadedPlaybackSessionInfo) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (PreloadedPlaybackSessionInfo) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static PreloadedPlaybackSessionInfo parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (PreloadedPlaybackSessionInfo) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
