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
public final class UserIdentityProtobuf extends I implements UserIdentityProtobufOrBuilder {
    public static final int DISPLAYNAME_FIELD_NUMBER = 2;
    public static final int IDENTIFIER_FIELD_NUMBER = 1;
    public static final int TYPE_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object displayName_;
    private volatile Object identifier_;
    private byte memoizedIsInitialized;
    private int type_;
    private static final UserIdentityProtobuf DEFAULT_INSTANCE = new UserIdentityProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<UserIdentityProtobuf> PARSER = new AbstractC4880c<UserIdentityProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public UserIdentityProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = UserIdentityProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements UserIdentityProtobufOrBuilder {
        private int bitField0_;
        private Object displayName_;
        private Object identifier_;
        private int type_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(UserIdentityProtobuf userIdentityProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                userIdentityProtobuf.identifier_ = this.identifier_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                userIdentityProtobuf.displayName_ = this.displayName_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                userIdentityProtobuf.type_ = this.type_;
                i10 |= 4;
            }
            userIdentityProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRUserIdentityProto.internal_static_UserIdentityProtobuf_descriptor;
        }

        public Builder clearDisplayName() {
            this.displayName_ = UserIdentityProtobuf.getDefaultInstance().getDisplayName();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearIdentifier() {
            this.identifier_ = UserIdentityProtobuf.getDefaultInstance().getIdentifier();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= -5;
            this.type_ = 0;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRUserIdentityProto.internal_static_UserIdentityProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.displayName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
        public AbstractC4890h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.displayName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
        public AbstractC4890h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.identifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
        public UserIdentityType getType() {
            UserIdentityType userIdentityTypeForNumber = UserIdentityType.forNumber(this.type_);
            return userIdentityTypeForNumber == null ? UserIdentityType.BasicIdentity : userIdentityTypeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
        public boolean hasDisplayName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
        public boolean hasIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
        public boolean hasType() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRUserIdentityProto.internal_static_UserIdentityProtobuf_fieldAccessorTable;
            fVar.c(UserIdentityProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setDisplayName(String str) {
            str.getClass();
            this.displayName_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDisplayNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.displayName_ = abstractC4890h;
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

        public Builder setType(UserIdentityType userIdentityType) {
            userIdentityType.getClass();
            this.bitField0_ |= 4;
            this.type_ = userIdentityType.getNumber();
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.identifier_ = "";
            this.displayName_ = "";
            this.type_ = 0;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public UserIdentityProtobuf build() {
            UserIdentityProtobuf userIdentityProtobufBuildPartial = buildPartial();
            if (userIdentityProtobufBuildPartial.isInitialized()) {
                return userIdentityProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) userIdentityProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public UserIdentityProtobuf buildPartial() {
            UserIdentityProtobuf userIdentityProtobuf = new UserIdentityProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(userIdentityProtobuf);
            }
            onBuilt();
            return userIdentityProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public UserIdentityProtobuf getDefaultInstanceForType() {
            return UserIdentityProtobuf.getDefaultInstance();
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
            this.displayName_ = "";
            this.type_ = 0;
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.identifier_ = "";
            this.displayName_ = "";
            this.type_ = 0;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof UserIdentityProtobuf) {
                return mergeFrom((UserIdentityProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(UserIdentityProtobuf userIdentityProtobuf) {
            if (userIdentityProtobuf == UserIdentityProtobuf.getDefaultInstance()) {
                return this;
            }
            if (userIdentityProtobuf.hasIdentifier()) {
                this.identifier_ = userIdentityProtobuf.identifier_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (userIdentityProtobuf.hasDisplayName()) {
                this.displayName_ = userIdentityProtobuf.displayName_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (userIdentityProtobuf.hasType()) {
                setType(userIdentityProtobuf.getType());
            }
            mo30mergeUnknownFields(userIdentityProtobuf.getUnknownFields());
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
                            } else if (iF == 18) {
                                this.displayName_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF != 24) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                int iO = abstractC4892i.o();
                                if (UserIdentityType.forNumber(iO) == null) {
                                    mergeUnknownVarintField(3, iO);
                                } else {
                                    this.type_ = iO;
                                    this.bitField0_ |= 4;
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

    /* JADX INFO: compiled from: MusicApp */
    public enum UserIdentityType implements K.c {
        BasicIdentity(0),
        ResolvableIdentity(1);

        public static final int BasicIdentity_VALUE = 0;
        public static final int ResolvableIdentity_VALUE = 1;
        private final int value;
        private static final K.d<UserIdentityType> internalValueMap = new K.d<UserIdentityType>() { // from class: com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public UserIdentityType m155findValueByNumber(int i10) {
                return UserIdentityType.forNumber(i10);
            }
        };
        private static final UserIdentityType[] VALUES = values();

        UserIdentityType(int i10) {
            this.value = i10;
        }

        public static UserIdentityType forNumber(int i10) {
            if (i10 == 0) {
                return BasicIdentity;
            }
            if (i10 != 1) {
                return null;
            }
            return ResolvableIdentity;
        }

        public static final C4908q.e getDescriptor() {
            return UserIdentityProtobuf.getDescriptor().r().get(0);
        }

        public static K.d<UserIdentityType> internalGetValueMap() {
            return internalValueMap;
        }

        public final C4908q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
            return this.value;
        }

        public final C4908q.f getValueDescriptor() {
            return getDescriptor().q().get(ordinal());
        }

        @Deprecated
        public static UserIdentityType valueOf(int i10) {
            return forNumber(i10);
        }

        public static UserIdentityType valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ UserIdentityProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static UserIdentityProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRUserIdentityProto.internal_static_UserIdentityProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static UserIdentityProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (UserIdentityProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UserIdentityProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<UserIdentityProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserIdentityProtobuf)) {
            return super.equals(obj);
        }
        UserIdentityProtobuf userIdentityProtobuf = (UserIdentityProtobuf) obj;
        if (hasIdentifier() != userIdentityProtobuf.hasIdentifier()) {
            return false;
        }
        if ((hasIdentifier() && !getIdentifier().equals(userIdentityProtobuf.getIdentifier())) || hasDisplayName() != userIdentityProtobuf.hasDisplayName()) {
            return false;
        }
        if ((!hasDisplayName() || getDisplayName().equals(userIdentityProtobuf.getDisplayName())) && hasType() == userIdentityProtobuf.hasType()) {
            return (!hasType() || this.type_ == userIdentityProtobuf.type_) && getUnknownFields().equals(userIdentityProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
    public String getDisplayName() {
        Object obj = this.displayName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.displayName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
    public AbstractC4890h getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.displayName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
    public AbstractC4890h getIdentifierBytes() {
        Object obj = this.identifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.identifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<UserIdentityProtobuf> getParserForType() {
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
            iComputeStringSize += I.computeStringSize(2, this.displayName_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC4896k.f(3, this.type_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
    public UserIdentityType getType() {
        UserIdentityType userIdentityTypeForNumber = UserIdentityType.forNumber(this.type_);
        return userIdentityTypeForNumber == null ? UserIdentityType.BasicIdentity : userIdentityTypeForNumber;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
    public boolean hasDisplayName() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
    public boolean hasIdentifier() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
    public boolean hasType() {
        return (this.bitField0_ & 4) != 0;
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
        if (hasDisplayName()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getDisplayName().hashCode();
        }
        if (hasType()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + this.type_;
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRUserIdentityProto.internal_static_UserIdentityProtobuf_fieldAccessorTable;
        fVar.c(UserIdentityProtobuf.class, Builder.class);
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
        return new UserIdentityProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.identifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.displayName_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.H(3, this.type_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private UserIdentityProtobuf(I.b<?> bVar) {
        super(bVar);
        this.identifier_ = "";
        this.displayName_ = "";
        this.type_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(UserIdentityProtobuf userIdentityProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(userIdentityProtobuf);
    }

    public static UserIdentityProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static UserIdentityProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (UserIdentityProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static UserIdentityProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public UserIdentityProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static UserIdentityProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static UserIdentityProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static UserIdentityProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    private UserIdentityProtobuf() {
        this.identifier_ = "";
        this.displayName_ = "";
        this.type_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.identifier_ = "";
        this.displayName_ = "";
        this.type_ = 0;
    }

    public static UserIdentityProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (UserIdentityProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static UserIdentityProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (UserIdentityProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static UserIdentityProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (UserIdentityProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static UserIdentityProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (UserIdentityProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
