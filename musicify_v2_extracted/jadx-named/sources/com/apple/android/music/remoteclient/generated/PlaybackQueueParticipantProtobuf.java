package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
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
public final class PlaybackQueueParticipantProtobuf extends AbstractC17945I implements PlaybackQueueParticipantProtobufOrBuilder {
    public static final int IDENTIFIER_FIELD_NUMBER = 1;
    public static final int IDENTITY_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object identifier_;
    private UserIdentityProtobuf identity_;
    private byte memoizedIsInitialized;
    private static final PlaybackQueueParticipantProtobuf DEFAULT_INSTANCE = new PlaybackQueueParticipantProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<PlaybackQueueParticipantProtobuf> PARSER = new AbstractC17979c<PlaybackQueueParticipantProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public PlaybackQueueParticipantProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = PlaybackQueueParticipantProtobuf.newBuilder();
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements PlaybackQueueParticipantProtobufOrBuilder {
        private int bitField0_;
        private Object identifier_;
        private C17934C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> identityBuilder_;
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
                C17934C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                playbackQueueParticipantProtobuf.identity_ = c17934c0 == null ? this.identity_ : (UserIdentityProtobuf) c17934c0.m23146b();
                i10 |= 2;
            }
            playbackQueueParticipantProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRPlaybackQueueParticipantProto.internal_static_PlaybackQueueParticipantProtobuf_descriptor;
        }

        private C17934C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> getIdentityFieldBuilder() {
            if (this.identityBuilder_ == null) {
                this.identityBuilder_ = new C17934C0<>(getIdentity(), getParentForChildren(), isClean());
                this.identity_ = null;
            }
            return this.identityBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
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
            C17934C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.identityBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRPlaybackQueueParticipantProto.internal_static_PlaybackQueueParticipantProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
        public String getIdentifier() {
            Object obj = this.identifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.identifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
        public AbstractC17989h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.identifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
        public UserIdentityProtobuf getIdentity() {
            C17934C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
            if (c17934c0 != null) {
                return (UserIdentityProtobuf) c17934c0.m23149e();
            }
            UserIdentityProtobuf userIdentityProtobuf = this.identity_;
            return userIdentityProtobuf == null ? UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
        }

        public UserIdentityProtobuf.Builder getIdentityBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (UserIdentityProtobuf.Builder) getIdentityFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
        public UserIdentityProtobufOrBuilder getIdentityOrBuilder() {
            C17934C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
            if (c17934c0 != null) {
                return (UserIdentityProtobufOrBuilder) c17934c0.m23150f();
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRPlaybackQueueParticipantProto.f49642xe1898b95;
            fVar.m23256c(PlaybackQueueParticipantProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeIdentity(UserIdentityProtobuf userIdentityProtobuf) {
            UserIdentityProtobuf userIdentityProtobuf2;
            C17934C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(userIdentityProtobuf);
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

        public Builder setIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.identifier_ = abstractC17989h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setIdentity(UserIdentityProtobuf userIdentityProtobuf) {
            C17934C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
            if (c17934c0 == null) {
                userIdentityProtobuf.getClass();
                this.identity_ = userIdentityProtobuf;
            } else {
                c17934c0.m23153i(userIdentityProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.identifier_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public PlaybackQueueParticipantProtobuf build() {
            PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobufBuildPartial = buildPartial();
            if (playbackQueueParticipantProtobufBuildPartial.isInitialized()) {
                return playbackQueueParticipantProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) playbackQueueParticipantProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public PlaybackQueueParticipantProtobuf buildPartial() {
            PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf = new PlaybackQueueParticipantProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(playbackQueueParticipantProtobuf);
            }
            onBuilt();
            return playbackQueueParticipantProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PlaybackQueueParticipantProtobuf getDefaultInstanceForType() {
            return PlaybackQueueParticipantProtobuf.getDefaultInstance();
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
            this.identifier_ = "";
            this.identity_ = null;
            C17934C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.identityBuilder_ = null;
            }
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.identifier_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof PlaybackQueueParticipantProtobuf) {
                return mergeFrom((PlaybackQueueParticipantProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setIdentity(UserIdentityProtobuf.Builder builder) {
            C17934C0<UserIdentityProtobuf, UserIdentityProtobuf.Builder, UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
            if (c17934c0 == null) {
                this.identity_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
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
            mo32335mergeUnknownFields(playbackQueueParticipantProtobuf.getUnknownFields());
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
                                this.identifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F != 18) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                abstractC17991i.mo23483w(getIdentityFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 2;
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

    public /* synthetic */ PlaybackQueueParticipantProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static PlaybackQueueParticipantProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRPlaybackQueueParticipantProto.internal_static_PlaybackQueueParticipantProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PlaybackQueueParticipantProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueParticipantProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<PlaybackQueueParticipantProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.identifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder
    public AbstractC17989h getIdentifierBytes() {
        Object obj = this.identifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.identifier_ = hVarM23436g;
        return hVarM23436g;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<PlaybackQueueParticipantProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.identifier_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC17995k.m23572o(2, getIdentity());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getIdentifier().hashCode();
        }
        if (hasIdentity()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getIdentity().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRPlaybackQueueParticipantProto.f49642xe1898b95;
        fVar.m23256c(PlaybackQueueParticipantProtobuf.class, Builder.class);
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
        return new PlaybackQueueParticipantProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 1, this.identifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23588J(2, getIdentity());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private PlaybackQueueParticipantProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.identifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(playbackQueueParticipantProtobuf);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static PlaybackQueueParticipantProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (PlaybackQueueParticipantProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PlaybackQueueParticipantProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private PlaybackQueueParticipantProtobuf() {
        this.identifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.identifier_ = "";
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueParticipantProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (PlaybackQueueParticipantProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (PlaybackQueueParticipantProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static PlaybackQueueParticipantProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (PlaybackQueueParticipantProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
