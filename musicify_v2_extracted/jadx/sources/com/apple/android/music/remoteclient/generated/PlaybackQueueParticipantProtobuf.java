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
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackQueueParticipantProtobuf extends I implements PlaybackQueueParticipantProtobufOrBuilder {
    public static final int IDENTIFIER_FIELD_NUMBER = 1;
    public static final int IDENTITY_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object identifier_;
    private UserIdentityProtobuf identity_;
    private byte memoizedIsInitialized;
    private static final PlaybackQueueParticipantProtobuf DEFAULT_INSTANCE = new PlaybackQueueParticipantProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<PlaybackQueueParticipantProtobuf> PARSER = new AbstractC4880c<PlaybackQueueParticipantProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public PlaybackQueueParticipantProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = PlaybackQueueParticipantProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements PlaybackQueueParticipantProtobufOrBuilder {
        private int bitField0_;
        private Object identifier_;
        private C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> identityBuilder_;
        private UserIdentityProtobuf identity_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                playbackQueueParticipantProtobuf.identifier_ = this.identifier_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c10 = this.identityBuilder_;
                playbackQueueParticipantProtobuf.identity_ = c10 == null ? this.identity_ : (UserIdentityProtobuf) c10.b();
                i10 |= 2;
            }
            playbackQueueParticipantProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRPlaybackQueueParticipantProto.internal_static_PlaybackQueueParticipantProtobuf_descriptor;
        }

        private C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> getIdentityFieldBuilder() {
            if (this.identityBuilder_ == null) {
                this.identityBuilder_ = new C0<>(getIdentity(), getParentForChildren(), isClean());
                this.identity_ = null;
            }
            return this.identityBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getIdentityFieldBuilder();
            }
        }

        public Builder clearIdentifier() {
            this.identifier_ = PlaybackQueueParticipantProtobuf.getDefaultInstance().getIdentifier();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearIdentity() {
            this.bitField0_ &= -3;
            this.identity_ = null;
            C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c10 = this.identityBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.identityBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRPlaybackQueueParticipantProto.internal_static_PlaybackQueueParticipantProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
        public String getIdentifier() {
            Object obj = this.identifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.identifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
        public AbstractC4890h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.identifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
        public UserIdentityProtobuf getIdentity() {
            C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c10 = this.identityBuilder_;
            if (c10 != null) {
                return (UserIdentityProtobuf) c10.e();
            }
            UserIdentityProtobuf userIdentityProtobuf = this.identity_;
            return userIdentityProtobuf == null ? UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
        }

        public UserIdentityProtobuf.Builder getIdentityBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (UserIdentityProtobuf.Builder) getIdentityFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
        public UserIdentityProtobufOrBuilder getIdentityOrBuilder() {
            C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c10 = this.identityBuilder_;
            if (c10 != null) {
                return (UserIdentityProtobufOrBuilder) c10.f();
            }
            UserIdentityProtobuf userIdentityProtobuf = this.identity_;
            return userIdentityProtobuf == null ? UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
        public boolean hasIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
        public boolean hasIdentity() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRPlaybackQueueParticipantProto.internal_static_PlaybackQueueParticipantProtobuf_fieldAccessorTable;
            fVar.c(PlaybackQueueParticipantProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeIdentity(UserIdentityProtobuf userIdentityProtobuf) {
            UserIdentityProtobuf userIdentityProtobuf2;
            C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c10 = this.identityBuilder_;
            if (c10 != null) {
                c10.g(userIdentityProtobuf);
            } else if ((this.bitField0_ & 2) == 0 || (userIdentityProtobuf2 = this.identity_) == null || userIdentityProtobuf2 == UserIdentityProtobuf.getDefaultInstance()) {
                this.identity_ = userIdentityProtobuf;
            } else {
                getIdentityBuilder().mergeFrom(userIdentityProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setIdentifier(String str) {
            str.getClass();
            this.identifier_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.identifier_ = abstractC4890h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setIdentity(UserIdentityProtobuf userIdentityProtobuf) {
            C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c10 = this.identityBuilder_;
            if (c10 == null) {
                userIdentityProtobuf.getClass();
                this.identity_ = userIdentityProtobuf;
            } else {
                c10.i(userIdentityProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.identifier_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PlaybackQueueParticipantProtobuf build() {
            PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobufBuildPartial = buildPartial();
            if (playbackQueueParticipantProtobufBuildPartial.isInitialized()) {
                return playbackQueueParticipantProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) playbackQueueParticipantProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PlaybackQueueParticipantProtobuf buildPartial() {
            PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf = new PlaybackQueueParticipantProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(playbackQueueParticipantProtobuf);
            }
            onBuilt();
            return playbackQueueParticipantProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PlaybackQueueParticipantProtobuf getDefaultInstanceForType() {
            return PlaybackQueueParticipantProtobuf.getDefaultInstance();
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
            this.identifier_ = "";
            this.identity_ = null;
            C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c10 = this.identityBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.identityBuilder_ = null;
            }
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.identifier_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof PlaybackQueueParticipantProtobuf) {
                return mergeFrom((PlaybackQueueParticipantProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setIdentity(UserIdentityProtobuf.Builder builder) {
            C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c10 = this.identityBuilder_;
            if (c10 == null) {
                this.identity_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder mergeFrom(PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf) {
            if (playbackQueueParticipantProtobuf == PlaybackQueueParticipantProtobuf.getDefaultInstance()) {
                return this;
            }
            if (playbackQueueParticipantProtobuf.hasIdentifier()) {
                this.identifier_ = playbackQueueParticipantProtobuf.identifier_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (playbackQueueParticipantProtobuf.hasIdentity()) {
                mergeIdentity(playbackQueueParticipantProtobuf.getIdentity());
            }
            mo30mergeUnknownFields(playbackQueueParticipantProtobuf.getUnknownFields());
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
                                this.identifier_ = abstractC4892i.m();
                                this.bitField0_ |= 1;
                            } else if (iF != 18) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                abstractC4892i.w(getIdentityFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 2;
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

    public /* synthetic */ PlaybackQueueParticipantProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static PlaybackQueueParticipantProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRPlaybackQueueParticipantProto.internal_static_PlaybackQueueParticipantProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PlaybackQueueParticipantProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueParticipantProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<PlaybackQueueParticipantProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaybackQueueParticipantProtobuf)) {
            return super.equals(obj);
        }
        PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf = (PlaybackQueueParticipantProtobuf) obj;
        if (hasIdentifier() != playbackQueueParticipantProtobuf.hasIdentifier()) {
            return false;
        }
        if ((!hasIdentifier() || getIdentifier().equals(playbackQueueParticipantProtobuf.getIdentifier())) && hasIdentity() == playbackQueueParticipantProtobuf.hasIdentity()) {
            return (!hasIdentity() || getIdentity().equals(playbackQueueParticipantProtobuf.getIdentity())) && getUnknownFields().equals(playbackQueueParticipantProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
    public String getIdentifier() {
        Object obj = this.identifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.identifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
    public AbstractC4890h getIdentifierBytes() {
        Object obj = this.identifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.identifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
    public UserIdentityProtobuf getIdentity() {
        UserIdentityProtobuf userIdentityProtobuf = this.identity_;
        return userIdentityProtobuf == null ? UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
    public UserIdentityProtobufOrBuilder getIdentityOrBuilder() {
        UserIdentityProtobuf userIdentityProtobuf = this.identity_;
        return userIdentityProtobuf == null ? UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<PlaybackQueueParticipantProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.identifier_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC4896k.o(2, getIdentity());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
    public boolean hasIdentifier() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
    public boolean hasIdentity() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getIdentifier().hashCode();
        }
        if (hasIdentity()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getIdentity().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRPlaybackQueueParticipantProto.internal_static_PlaybackQueueParticipantProtobuf_fieldAccessorTable;
        fVar.c(PlaybackQueueParticipantProtobuf.class, Builder.class);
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
        return new PlaybackQueueParticipantProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.identifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.J(2, getIdentity());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private PlaybackQueueParticipantProtobuf(I.b<?> bVar) {
        super(bVar);
        this.identifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(playbackQueueParticipantProtobuf);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static PlaybackQueueParticipantProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PlaybackQueueParticipantProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PlaybackQueueParticipantProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private PlaybackQueueParticipantProtobuf() {
        this.identifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.identifier_ = "";
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueParticipantProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PlaybackQueueParticipantProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (PlaybackQueueParticipantProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (PlaybackQueueParticipantProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
