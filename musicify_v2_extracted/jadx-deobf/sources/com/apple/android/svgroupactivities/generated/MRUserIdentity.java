package com.apple.android.svgroupactivities.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC17988g0;
import com.google.protobuf.InterfaceC17994j0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRUserIdentity {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\u0014MRUserIdentity.proto\"´\u0001\n\u0014UserIdentityProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012\u0013\n\u000bdisplayName\u0018\u0002 \u0001(\t\u00124\n\u0004type\u0018\u0003 \u0001(\u000e2&.UserIdentityProtobuf.UserIdentityType\"=\n\u0010UserIdentityType\u0012\u0011\n\rBasicIdentity\u0010\u0000\u0012\u0016\n\u0012ResolvableIdentity\u0010\u0001B/\n-com.apple.android.svgroupactivities.generated"}, new C18007q.h[0]);
    private static final C18007q.b internal_static_UserIdentityProtobuf_descriptor;
    private static final AbstractC17945I.f internal_static_UserIdentityProtobuf_fieldAccessorTable;

    /* JADX INFO: compiled from: MusicApp */
    public static final class UserIdentityProtobuf extends AbstractC17945I implements UserIdentityProtobufOrBuilder {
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
        public static final InterfaceC18012s0<UserIdentityProtobuf> PARSER = new AbstractC17979c<UserIdentityProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public UserIdentityProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new UserIdentityProtobuf(abstractC17991i, c18021x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements UserIdentityProtobufOrBuilder {
            private int bitField0_;
            private Object displayName_;
            private Object identifier_;
            private int type_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return MRUserIdentity.internal_static_UserIdentityProtobuf_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = AbstractC17945I.alwaysUseFieldBuilders;
            }

            public Builder clearDisplayName() {
                this.bitField0_ &= -3;
                this.displayName_ = UserIdentityProtobuf.getDefaultInstance().getDisplayName();
                onChanged();
                return this;
            }

            public Builder clearIdentifier() {
                this.bitField0_ &= -2;
                this.identifier_ = UserIdentityProtobuf.getDefaultInstance().getIdentifier();
                onChanged();
                return this;
            }

            public Builder clearType() {
                this.bitField0_ &= -5;
                this.type_ = 0;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRUserIdentity.internal_static_UserIdentityProtobuf_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
            public String getDisplayName() {
                Object obj = this.displayName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.displayName_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
            public AbstractC17989h getDisplayNameBytes() {
                Object obj = this.displayName_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.displayName_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
            public AbstractC17989h getIdentifierBytes() {
                Object obj = this.identifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.identifier_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
            public UserIdentityType getType() {
                UserIdentityType userIdentityTypeValueOf = UserIdentityType.valueOf(this.type_);
                return userIdentityTypeValueOf == null ? UserIdentityType.BasicIdentity : userIdentityTypeValueOf;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
            public boolean hasDisplayName() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
            public boolean hasIdentifier() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
            public boolean hasType() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRUserIdentity.internal_static_UserIdentityProtobuf_fieldAccessorTable;
                fVar.m23256c(UserIdentityProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setDisplayName(String str) {
                str.getClass();
                this.bitField0_ |= 2;
                this.displayName_ = str;
                onChanged();
                return this;
            }

            public Builder setDisplayNameBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 2;
                this.displayName_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setIdentifier(String str) {
                str.getClass();
                this.bitField0_ |= 1;
                this.identifier_ = str;
                onChanged();
                return this;
            }

            public Builder setIdentifierBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 1;
                this.identifier_ = abstractC17989h;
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

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.identifier_ = "";
                this.displayName_ = "";
                this.type_ = 0;
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public UserIdentityProtobuf build() {
                UserIdentityProtobuf userIdentityProtobufBuildPartial = buildPartial();
                if (userIdentityProtobufBuildPartial.isInitialized()) {
                    return userIdentityProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) userIdentityProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public UserIdentityProtobuf buildPartial() {
                UserIdentityProtobuf userIdentityProtobuf = new UserIdentityProtobuf(this);
                int i10 = this.bitField0_;
                int i11 = (i10 & 1) != 0 ? 1 : 0;
                userIdentityProtobuf.identifier_ = this.identifier_;
                if ((i10 & 2) != 0) {
                    i11 |= 2;
                }
                userIdentityProtobuf.displayName_ = this.displayName_;
                if ((i10 & 4) != 0) {
                    i11 |= 4;
                }
                userIdentityProtobuf.type_ = this.type_;
                userIdentityProtobuf.bitField0_ = i11;
                onBuilt();
                return userIdentityProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public UserIdentityProtobuf getDefaultInstanceForType() {
                return UserIdentityProtobuf.getDefaultInstance();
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
                this.identifier_ = "";
                int i10 = this.bitField0_;
                this.displayName_ = "";
                this.type_ = 0;
                this.bitField0_ = i10 & (-8);
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof UserIdentityProtobuf) {
                    return mergeFrom((UserIdentityProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.identifier_ = "";
                this.displayName_ = "";
                this.type_ = 0;
                maybeForceBuilderInitialization();
            }

            public Builder mergeFrom(UserIdentityProtobuf userIdentityProtobuf) {
                if (userIdentityProtobuf == UserIdentityProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (userIdentityProtobuf.hasIdentifier()) {
                    this.bitField0_ |= 1;
                    this.identifier_ = userIdentityProtobuf.identifier_;
                    onChanged();
                }
                if (userIdentityProtobuf.hasDisplayName()) {
                    this.bitField0_ |= 2;
                    this.displayName_ = userIdentityProtobuf.displayName_;
                    onChanged();
                }
                if (userIdentityProtobuf.hasType()) {
                    setType(userIdentityProtobuf.getType());
                }
                mo32335mergeUnknownFields(((AbstractC17945I) userIdentityProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                UserIdentityProtobuf userIdentityProtobuf = null;
                try {
                    try {
                        UserIdentityProtobuf partialFrom = UserIdentityProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        UserIdentityProtobuf userIdentityProtobuf2 = (UserIdentityProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            userIdentityProtobuf = userIdentityProtobuf2;
                            if (userIdentityProtobuf != null) {
                                mergeFrom(userIdentityProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (userIdentityProtobuf != null) {
                        mergeFrom(userIdentityProtobuf);
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public enum UserIdentityType implements C17949K.c {
            BasicIdentity(0),
            ResolvableIdentity(1);

            public static final int BasicIdentity_VALUE = 0;
            public static final int ResolvableIdentity_VALUE = 1;
            private final int value;
            private static final C17949K.d<UserIdentityType> internalValueMap = new C17949K.d<UserIdentityType>() { // from class: com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.1
                /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
                public UserIdentityType m32474findValueByNumber(int i10) {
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

            public static final C18007q.e getDescriptor() {
                return UserIdentityProtobuf.getDescriptor().m23947r().get(0);
            }

            public static C17949K.d<UserIdentityType> internalGetValueMap() {
                return internalValueMap;
            }

            public final C18007q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.C17949K.c
            public final int getNumber() {
                return this.value;
            }

            public final C18007q.f getValueDescriptor() {
                return getDescriptor().m23958q().get(ordinal());
            }

            @Deprecated
            public static UserIdentityType valueOf(int i10) {
                return forNumber(i10);
            }

            public static UserIdentityType valueOf(C18007q.f fVar) {
                if (fVar.f57912d == getDescriptor()) {
                    return VALUES[fVar.f57909a];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public /* synthetic */ UserIdentityProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static UserIdentityProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRUserIdentity.internal_static_UserIdentityProtobuf_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static UserIdentityProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (UserIdentityProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UserIdentityProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<UserIdentityProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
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
                return (!hasType() || this.type_ == userIdentityProtobuf.type_) && this.unknownFields.equals(userIdentityProtobuf.unknownFields);
            }
            return false;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.displayName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
        public AbstractC17989h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.displayName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
        public AbstractC17989h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.identifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<UserIdentityProtobuf> getParserForType() {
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
                iComputeStringSize += AbstractC17945I.computeStringSize(2, this.displayName_);
            }
            if ((this.bitField0_ & 4) != 0) {
                iComputeStringSize += AbstractC17995k.m23563f(3, this.type_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
        public UserIdentityType getType() {
            UserIdentityType userIdentityTypeValueOf = UserIdentityType.valueOf(this.type_);
            return userIdentityTypeValueOf == null ? UserIdentityType.BasicIdentity : userIdentityTypeValueOf;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
        public boolean hasDisplayName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
        public boolean hasIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
        public boolean hasType() {
            return (this.bitField0_ & 4) != 0;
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
            if (hasDisplayName()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getDisplayName().hashCode();
            }
            if (hasType()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + this.type_;
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRUserIdentity.internal_static_UserIdentityProtobuf_fieldAccessorTable;
            fVar.m23256c(UserIdentityProtobuf.class, Builder.class);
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
            return new UserIdentityProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 1, this.identifier_);
            }
            if ((this.bitField0_ & 2) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 2, this.displayName_);
            }
            if ((this.bitField0_ & 4) != 0) {
                abstractC17995k.mo23586H(3, this.type_);
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ UserIdentityProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(UserIdentityProtobuf userIdentityProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(userIdentityProtobuf);
        }

        public static UserIdentityProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private UserIdentityProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static UserIdentityProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (UserIdentityProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static UserIdentityProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public UserIdentityProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static UserIdentityProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private UserIdentityProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = "";
            this.displayName_ = "";
            this.type_ = 0;
        }

        public static UserIdentityProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static UserIdentityProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static UserIdentityProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (UserIdentityProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        public static UserIdentityProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (UserIdentityProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        private UserIdentityProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        if (iMo23461F != 0) {
                            if (iMo23461F == 10) {
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.identifier_ = hVarMo23473m;
                            } else if (iMo23461F == 18) {
                                AbstractC17989h.h hVarMo23473m2 = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                                this.displayName_ = hVarMo23473m2;
                            } else if (iMo23461F != 24) {
                                if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                }
                            } else {
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (UserIdentityType.valueOf(iMo23475o) == null) {
                                    aVar.m23321h(3, iMo23475o);
                                } else {
                                    this.bitField0_ |= 4;
                                    this.type_ = iMo23475o;
                                }
                            }
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        e10.f57255a = this;
                        throw e10;
                    } catch (IOException e11) {
                        C17951L c17951l = new C17951L(e11);
                        c17951l.f57255a = this;
                        throw c17951l;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static UserIdentityProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (UserIdentityProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static UserIdentityProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (UserIdentityProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface UserIdentityProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        String getDisplayName();

        AbstractC17989h getDisplayNameBytes();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        String getIdentifier();

        AbstractC17989h getIdentifierBytes();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        UserIdentityProtobuf.UserIdentityType getType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        boolean hasDisplayName();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        boolean hasIdentifier();

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        boolean hasType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_UserIdentityProtobuf_descriptor = bVar;
        internal_static_UserIdentityProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar, new String[]{"Identifier", "DisplayName", "Type"});
    }

    private MRUserIdentity() {
    }

    public static C18007q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(C18021x c18021x) {
    }

    public static void registerAllExtensions(C18017v c18017v) {
        registerAllExtensions((C18021x) c18017v);
    }
}
