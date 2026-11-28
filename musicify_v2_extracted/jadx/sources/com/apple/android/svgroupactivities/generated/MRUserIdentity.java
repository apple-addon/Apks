package com.apple.android.svgroupactivities.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C4908q;
import com.google.protobuf.C4917v;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4889g0;
import com.google.protobuf.InterfaceC4895j0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.K;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRUserIdentity {
    private static C4908q.h descriptor = C4908q.h.s(new String[]{"\n\u0014MRUserIdentity.proto\"´\u0001\n\u0014UserIdentityProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012\u0013\n\u000bdisplayName\u0018\u0002 \u0001(\t\u00124\n\u0004type\u0018\u0003 \u0001(\u000e2&.UserIdentityProtobuf.UserIdentityType\"=\n\u0010UserIdentityType\u0012\u0011\n\rBasicIdentity\u0010\u0000\u0012\u0016\n\u0012ResolvableIdentity\u0010\u0001B/\n-com.apple.android.svgroupactivities.generated"}, new C4908q.h[0]);
    private static final C4908q.b internal_static_UserIdentityProtobuf_descriptor;
    private static final I.f internal_static_UserIdentityProtobuf_fieldAccessorTable;

    /* JADX INFO: compiled from: MusicApp */
    public static final class UserIdentityProtobuf extends I implements UserIdentityProtobufOrBuilder {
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
        public static final InterfaceC4912s0<UserIdentityProtobuf> PARSER = new AbstractC4880c<UserIdentityProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.1
            @Override // com.google.protobuf.InterfaceC4912s0
            public UserIdentityProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                return new UserIdentityProtobuf(abstractC4892i, c4919x, 0);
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

            public static final C4908q.b getDescriptor() {
                return MRUserIdentity.internal_static_UserIdentityProtobuf_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = I.alwaysUseFieldBuilders;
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

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C4908q.b getDescriptorForType() {
                return MRUserIdentity.internal_static_UserIdentityProtobuf_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
            public AbstractC4890h getDisplayNameBytes() {
                Object obj = this.displayName_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.displayName_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
            public AbstractC4890h getIdentifierBytes() {
                Object obj = this.identifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.identifier_ = c0647hG;
                return c0647hG;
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

            @Override // com.google.protobuf.I.b
            public I.f internalGetFieldAccessorTable() {
                I.f fVar = MRUserIdentity.internal_static_UserIdentityProtobuf_fieldAccessorTable;
                fVar.c(UserIdentityProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

            public Builder setDisplayNameBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.bitField0_ |= 2;
                this.displayName_ = abstractC4890h;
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

            public Builder setIdentifierBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.bitField0_ |= 1;
                this.identifier_ = abstractC4890h;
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
                maybeForceBuilderInitialization();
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
                this.identifier_ = "";
                int i10 = this.bitField0_;
                this.displayName_ = "";
                this.type_ = 0;
                this.bitField0_ = i10 & (-8);
                return this;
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

            private Builder(I.c cVar) {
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
                mo30mergeUnknownFields(((I) userIdentityProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public Builder mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws Throwable {
                UserIdentityProtobuf userIdentityProtobuf = null;
                try {
                    try {
                        UserIdentityProtobuf partialFrom = UserIdentityProtobuf.PARSER.parsePartialFrom(abstractC4892i, c4919x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (L e10) {
                        UserIdentityProtobuf userIdentityProtobuf2 = (UserIdentityProtobuf) e10.f55777a;
                        try {
                            throw e10.i();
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
        public enum UserIdentityType implements K.c {
            BasicIdentity(0),
            ResolvableIdentity(1);

            public static final int BasicIdentity_VALUE = 0;
            public static final int ResolvableIdentity_VALUE = 1;
            private final int value;
            private static final K.d<UserIdentityType> internalValueMap = new K.d<UserIdentityType>() { // from class: com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.1
                /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
                public UserIdentityType m169findValueByNumber(int i10) {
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
            return MRUserIdentity.internal_static_UserIdentityProtobuf_descriptor;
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.displayName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
        public AbstractC4890h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.displayName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
        public UserIdentityType getType() {
            UserIdentityType userIdentityTypeValueOf = UserIdentityType.valueOf(this.type_);
            return userIdentityTypeValueOf == null ? UserIdentityType.BasicIdentity : userIdentityTypeValueOf;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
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
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRUserIdentity.internal_static_UserIdentityProtobuf_fieldAccessorTable;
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
            this.unknownFields.writeTo(abstractC4896k);
        }

        public /* synthetic */ UserIdentityProtobuf(AbstractC4892i abstractC4892i, C4919x c4919x, int i10) {
            this(abstractC4892i, c4919x);
        }

        public static Builder newBuilder(UserIdentityProtobuf userIdentityProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(userIdentityProtobuf);
        }

        public static UserIdentityProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
            return PARSER.parseFrom(byteBuffer, c4919x);
        }

        private UserIdentityProtobuf(I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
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

        private UserIdentityProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = "";
            this.displayName_ = "";
            this.type_ = 0;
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

        public static UserIdentityProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (UserIdentityProtobuf) I.parseWithIOException(PARSER, inputStream);
        }

        public static UserIdentityProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (UserIdentityProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
        }

        private UserIdentityProtobuf(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            this();
            c4919x.getClass();
            M0 m10 = M0.f55778b;
            M0.a aVar = new M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iF = abstractC4892i.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.identifier_ = c0647hM;
                            } else if (iF == 18) {
                                AbstractC4890h.C0647h c0647hM2 = abstractC4892i.m();
                                this.bitField0_ |= 2;
                                this.displayName_ = c0647hM2;
                            } else if (iF != 24) {
                                if (!parseUnknownField(abstractC4892i, aVar, c4919x, iF)) {
                                }
                            } else {
                                int iO = abstractC4892i.o();
                                if (UserIdentityType.valueOf(iO) == null) {
                                    aVar.h(3, iO);
                                } else {
                                    this.bitField0_ |= 4;
                                    this.type_ = iO;
                                }
                            }
                        }
                        z10 = true;
                    } catch (L e10) {
                        e10.f55777a = this;
                        throw e10;
                    } catch (IOException e11) {
                        L l = new L(e11);
                        l.f55777a = this;
                        throw l;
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

        public static UserIdentityProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
            return (UserIdentityProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
        }

        public static UserIdentityProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            return (UserIdentityProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface UserIdentityProtobufOrBuilder extends InterfaceC4895j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C4908q.b getDescriptorForType();

        String getDisplayName();

        AbstractC4890h getDisplayNameBytes();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Object getField(C4908q.g gVar);

        String getIdentifier();

        AbstractC4890h getIdentifierBytes();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

        /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

        UserIdentityProtobuf.UserIdentityType getType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ M0 getUnknownFields();

        boolean hasDisplayName();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(C4908q.g gVar);

        boolean hasIdentifier();

        /* synthetic */ boolean hasOneof(C4908q.k kVar);

        boolean hasType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    static {
        C4908q.b bVar = getDescriptor().q().get(0);
        internal_static_UserIdentityProtobuf_descriptor = bVar;
        internal_static_UserIdentityProtobuf_fieldAccessorTable = new I.f(bVar, new String[]{"Identifier", "DisplayName", "Type"});
    }

    private MRUserIdentity() {
    }

    public static C4908q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(C4919x c4919x) {
    }

    public static void registerAllExtensions(C4917v c4917v) {
        registerAllExtensions((C4919x) c4917v);
    }
}
