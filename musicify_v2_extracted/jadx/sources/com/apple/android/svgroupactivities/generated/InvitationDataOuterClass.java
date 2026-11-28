package com.apple.android.svgroupactivities.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C0;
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
public final class InvitationDataOuterClass {
    private static C4908q.h descriptor = C4908q.h.s(new String[]{"\n\u0014InvitationData.proto\"7\n\u0012HostConnectionInfo\u0012\u0011\n\tpublicKey\u0018\u0001 \u0001(\f\u0012\u000e\n\u0006handle\u0018\u0002 \u0001(\t\"\u0090\u0001\n\u000eInvitationData\u0012\u0014\n\finvitationID\u0018\u0001 \u0001(\f\u0012\u0013\n\u000bdisplayName\u0018\u0002 \u0001(\t\u0012\u0015\n\buserInfo\u0018\u0003 \u0001(\fH\u0000\u0088\u0001\u0001\u0012/\n\u0012hostConnectionInfo\u0018\u0004 \u0001(\u000b2\u0013.HostConnectionInfoB\u000b\n\t_userInfoB/\n-com.apple.android.svgroupactivities.generatedb\u0006proto3"}, new C4908q.h[0]);
    private static final C4908q.b internal_static_HostConnectionInfo_descriptor;
    private static final I.f internal_static_HostConnectionInfo_fieldAccessorTable;
    private static final C4908q.b internal_static_InvitationData_descriptor;
    private static final I.f internal_static_InvitationData_fieldAccessorTable;

    /* JADX INFO: compiled from: MusicApp */
    public static final class HostConnectionInfo extends I implements HostConnectionInfoOrBuilder {
        public static final int HANDLE_FIELD_NUMBER = 2;
        public static final int PUBLICKEY_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private volatile Object handle_;
        private byte memoizedIsInitialized;
        private AbstractC4890h publicKey_;
        private static final HostConnectionInfo DEFAULT_INSTANCE = new HostConnectionInfo();
        private static final InterfaceC4912s0<HostConnectionInfo> PARSER = new AbstractC4880c<HostConnectionInfo>() { // from class: com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfo.1
            @Override // com.google.protobuf.InterfaceC4912s0
            public HostConnectionInfo parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                return new HostConnectionInfo(abstractC4892i, c4919x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends I.b<Builder> implements HostConnectionInfoOrBuilder {
            private Object handle_;
            private AbstractC4890h publicKey_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C4908q.b getDescriptor() {
                return InvitationDataOuterClass.internal_static_HostConnectionInfo_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = I.alwaysUseFieldBuilders;
            }

            public Builder clearHandle() {
                this.handle_ = HostConnectionInfo.getDefaultInstance().getHandle();
                onChanged();
                return this;
            }

            public Builder clearPublicKey() {
                this.publicKey_ = HostConnectionInfo.getDefaultInstance().getPublicKey();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C4908q.b getDescriptorForType() {
                return InvitationDataOuterClass.internal_static_HostConnectionInfo_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfoOrBuilder
            public String getHandle() {
                Object obj = this.handle_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                this.handle_ = strB;
                return strB;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfoOrBuilder
            public AbstractC4890h getHandleBytes() {
                Object obj = this.handle_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.handle_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfoOrBuilder
            public AbstractC4890h getPublicKey() {
                return this.publicKey_;
            }

            @Override // com.google.protobuf.I.b
            public I.f internalGetFieldAccessorTable() {
                I.f fVar = InvitationDataOuterClass.internal_static_HostConnectionInfo_fieldAccessorTable;
                fVar.c(HostConnectionInfo.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setHandle(String str) {
                str.getClass();
                this.handle_ = str;
                onChanged();
                return this;
            }

            public Builder setHandleBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                AbstractC4878b.checkByteStringIsUtf8(abstractC4890h);
                this.handle_ = abstractC4890h;
                onChanged();
                return this;
            }

            public Builder setPublicKey(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.publicKey_ = abstractC4890h;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.publicKey_ = AbstractC4890h.f55854b;
                this.handle_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder addRepeatedField(C4908q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public HostConnectionInfo build() {
                HostConnectionInfo hostConnectionInfoBuildPartial = buildPartial();
                if (hostConnectionInfoBuildPartial.isInitialized()) {
                    return hostConnectionInfoBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) hostConnectionInfoBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public HostConnectionInfo buildPartial() {
                HostConnectionInfo hostConnectionInfo = new HostConnectionInfo(this);
                hostConnectionInfo.publicKey_ = this.publicKey_;
                hostConnectionInfo.handle_ = this.handle_;
                onBuilt();
                return hostConnectionInfo;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder clearField(C4908q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public HostConnectionInfo getDefaultInstanceForType() {
                return HostConnectionInfo.getDefaultInstance();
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
                this.publicKey_ = AbstractC4890h.f55854b;
                this.handle_ = "";
                return this;
            }

            private Builder(I.c cVar) {
                super(cVar);
                this.publicKey_ = AbstractC4890h.f55854b;
                this.handle_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo29clone() {
                return (Builder) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof HostConnectionInfo) {
                    return mergeFrom((HostConnectionInfo) interfaceC4883d0);
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            public Builder mergeFrom(HostConnectionInfo hostConnectionInfo) {
                if (hostConnectionInfo == HostConnectionInfo.getDefaultInstance()) {
                    return this;
                }
                if (hostConnectionInfo.getPublicKey() != AbstractC4890h.f55854b) {
                    setPublicKey(hostConnectionInfo.getPublicKey());
                }
                if (!hostConnectionInfo.getHandle().isEmpty()) {
                    this.handle_ = hostConnectionInfo.handle_;
                    onChanged();
                }
                mo30mergeUnknownFields(((I) hostConnectionInfo).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public Builder mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws Throwable {
                HostConnectionInfo hostConnectionInfo = null;
                try {
                    try {
                        HostConnectionInfo hostConnectionInfo2 = (HostConnectionInfo) HostConnectionInfo.PARSER.parsePartialFrom(abstractC4892i, c4919x);
                        if (hostConnectionInfo2 != null) {
                            mergeFrom(hostConnectionInfo2);
                        }
                        return this;
                    } catch (L e10) {
                        HostConnectionInfo hostConnectionInfo3 = (HostConnectionInfo) e10.f55777a;
                        try {
                            throw e10.i();
                        } catch (Throwable th2) {
                            th = th2;
                            hostConnectionInfo = hostConnectionInfo3;
                            if (hostConnectionInfo != null) {
                                mergeFrom(hostConnectionInfo);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (hostConnectionInfo != null) {
                        mergeFrom(hostConnectionInfo);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ HostConnectionInfo(Builder builder) {
            this((I.b<?>) builder);
        }

        public static HostConnectionInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C4908q.b getDescriptor() {
            return InvitationDataOuterClass.internal_static_HostConnectionInfo_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static HostConnectionInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (HostConnectionInfo) I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static HostConnectionInfo parseFrom(ByteBuffer byteBuffer) throws L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC4912s0<HostConnectionInfo> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof HostConnectionInfo)) {
                return super.equals(obj);
            }
            HostConnectionInfo hostConnectionInfo = (HostConnectionInfo) obj;
            return getPublicKey().equals(hostConnectionInfo.getPublicKey()) && getHandle().equals(hostConnectionInfo.getHandle()) && this.unknownFields.equals(hostConnectionInfo.unknownFields);
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfoOrBuilder
        public String getHandle() {
            Object obj = this.handle_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            this.handle_ = strB;
            return strB;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfoOrBuilder
        public AbstractC4890h getHandleBytes() {
            Object obj = this.handle_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.handle_ = c0647hG;
            return c0647hG;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public InterfaceC4912s0<HostConnectionInfo> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfoOrBuilder
        public AbstractC4890h getPublicKey() {
            return this.publicKey_;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iC = !this.publicKey_.isEmpty() ? AbstractC4896k.c(1, this.publicKey_) : 0;
            if (!I.isStringEmpty(this.handle_)) {
                iC += I.computeStringSize(2, this.handle_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iC;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = this.unknownFields.hashCode() + ((getHandle().hashCode() + ((((getPublicKey().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.I
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = InvitationDataOuterClass.internal_static_HostConnectionInfo_fieldAccessorTable;
            fVar.c(HostConnectionInfo.class, Builder.class);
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
            return new HostConnectionInfo();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if (!this.publicKey_.isEmpty()) {
                abstractC4896k.z(1, this.publicKey_);
            }
            if (!I.isStringEmpty(this.handle_)) {
                I.writeString(abstractC4896k, 2, this.handle_);
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        public /* synthetic */ HostConnectionInfo(AbstractC4892i abstractC4892i, C4919x c4919x, int i10) {
            this(abstractC4892i, c4919x);
        }

        public static Builder newBuilder(HostConnectionInfo hostConnectionInfo) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(hostConnectionInfo);
        }

        public static HostConnectionInfo parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
            return PARSER.parseFrom(byteBuffer, c4919x);
        }

        private HostConnectionInfo(I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static HostConnectionInfo parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (HostConnectionInfo) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
        }

        public static HostConnectionInfo parseFrom(AbstractC4890h abstractC4890h) throws L {
            return PARSER.parseFrom(abstractC4890h);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public HostConnectionInfo getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static HostConnectionInfo parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
            return PARSER.parseFrom(abstractC4890h, c4919x);
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private HostConnectionInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.publicKey_ = AbstractC4890h.f55854b;
            this.handle_ = "";
        }

        public static HostConnectionInfo parseFrom(byte[] bArr) throws L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.I
        public Builder newBuilderForType(I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static HostConnectionInfo parseFrom(byte[] bArr, C4919x c4919x) throws L {
            return PARSER.parseFrom(bArr, c4919x);
        }

        public static HostConnectionInfo parseFrom(InputStream inputStream) throws IOException {
            return (HostConnectionInfo) I.parseWithIOException(PARSER, inputStream);
        }

        private HostConnectionInfo(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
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
                                this.publicKey_ = abstractC4892i.m();
                            } else if (iF != 18) {
                                if (!parseUnknownField(abstractC4892i, aVar, c4919x, iF)) {
                                }
                            } else {
                                this.handle_ = abstractC4892i.E();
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

        public static HostConnectionInfo parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (HostConnectionInfo) I.parseWithIOException(PARSER, inputStream, c4919x);
        }

        public static HostConnectionInfo parseFrom(AbstractC4892i abstractC4892i) throws IOException {
            return (HostConnectionInfo) I.parseWithIOException(PARSER, abstractC4892i);
        }

        public static HostConnectionInfo parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            return (HostConnectionInfo) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface HostConnectionInfoOrBuilder extends InterfaceC4895j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Object getField(C4908q.g gVar);

        String getHandle();

        AbstractC4890h getHandleBytes();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

        AbstractC4890h getPublicKey();

        /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ M0 getUnknownFields();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(C4908q.g gVar);

        /* synthetic */ boolean hasOneof(C4908q.k kVar);

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class InvitationData extends I implements InvitationDataOrBuilder {
        public static final int DISPLAYNAME_FIELD_NUMBER = 2;
        public static final int HOSTCONNECTIONINFO_FIELD_NUMBER = 4;
        public static final int INVITATIONID_FIELD_NUMBER = 1;
        public static final int USERINFO_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile Object displayName_;
        private HostConnectionInfo hostConnectionInfo_;
        private AbstractC4890h invitationID_;
        private byte memoizedIsInitialized;
        private AbstractC4890h userInfo_;
        private static final InvitationData DEFAULT_INSTANCE = new InvitationData();
        private static final InterfaceC4912s0<InvitationData> PARSER = new AbstractC4880c<InvitationData>() { // from class: com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationData.1
            @Override // com.google.protobuf.InterfaceC4912s0
            public InvitationData parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                return new InvitationData(abstractC4892i, c4919x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends I.b<Builder> implements InvitationDataOrBuilder {
            private int bitField0_;
            private Object displayName_;
            private C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> hostConnectionInfoBuilder_;
            private HostConnectionInfo hostConnectionInfo_;
            private AbstractC4890h invitationID_;
            private AbstractC4890h userInfo_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C4908q.b getDescriptor() {
                return InvitationDataOuterClass.internal_static_InvitationData_descriptor;
            }

            private C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> getHostConnectionInfoFieldBuilder() {
                if (this.hostConnectionInfoBuilder_ == null) {
                    this.hostConnectionInfoBuilder_ = new C0<>(getHostConnectionInfo(), getParentForChildren(), isClean());
                    this.hostConnectionInfo_ = null;
                }
                return this.hostConnectionInfoBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = I.alwaysUseFieldBuilders;
            }

            public Builder clearDisplayName() {
                this.displayName_ = InvitationData.getDefaultInstance().getDisplayName();
                onChanged();
                return this;
            }

            public Builder clearHostConnectionInfo() {
                if (this.hostConnectionInfoBuilder_ == null) {
                    this.hostConnectionInfo_ = null;
                    onChanged();
                    return this;
                }
                this.hostConnectionInfo_ = null;
                this.hostConnectionInfoBuilder_ = null;
                return this;
            }

            public Builder clearInvitationID() {
                this.invitationID_ = InvitationData.getDefaultInstance().getInvitationID();
                onChanged();
                return this;
            }

            public Builder clearUserInfo() {
                this.bitField0_ &= -2;
                this.userInfo_ = InvitationData.getDefaultInstance().getUserInfo();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C4908q.b getDescriptorForType() {
                return InvitationDataOuterClass.internal_static_InvitationData_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public String getDisplayName() {
                Object obj = this.displayName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                this.displayName_ = strB;
                return strB;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public AbstractC4890h getDisplayNameBytes() {
                Object obj = this.displayName_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.displayName_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public HostConnectionInfo getHostConnectionInfo() {
                C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> c10 = this.hostConnectionInfoBuilder_;
                if (c10 != null) {
                    return (HostConnectionInfo) c10.e();
                }
                HostConnectionInfo hostConnectionInfo = this.hostConnectionInfo_;
                return hostConnectionInfo == null ? HostConnectionInfo.getDefaultInstance() : hostConnectionInfo;
            }

            public HostConnectionInfo.Builder getHostConnectionInfoBuilder() {
                onChanged();
                return (HostConnectionInfo.Builder) getHostConnectionInfoFieldBuilder().d();
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public HostConnectionInfoOrBuilder getHostConnectionInfoOrBuilder() {
                C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> c10 = this.hostConnectionInfoBuilder_;
                if (c10 != null) {
                    return (HostConnectionInfoOrBuilder) c10.f();
                }
                HostConnectionInfo hostConnectionInfo = this.hostConnectionInfo_;
                return hostConnectionInfo == null ? HostConnectionInfo.getDefaultInstance() : hostConnectionInfo;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public AbstractC4890h getInvitationID() {
                return this.invitationID_;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public AbstractC4890h getUserInfo() {
                return this.userInfo_;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public boolean hasHostConnectionInfo() {
                return (this.hostConnectionInfoBuilder_ == null && this.hostConnectionInfo_ == null) ? false : true;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public boolean hasUserInfo() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.protobuf.I.b
            public I.f internalGetFieldAccessorTable() {
                I.f fVar = InvitationDataOuterClass.internal_static_InvitationData_fieldAccessorTable;
                fVar.c(InvitationData.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeHostConnectionInfo(HostConnectionInfo hostConnectionInfo) {
                C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> c10 = this.hostConnectionInfoBuilder_;
                if (c10 != null) {
                    c10.g(hostConnectionInfo);
                    return this;
                }
                HostConnectionInfo hostConnectionInfo2 = this.hostConnectionInfo_;
                if (hostConnectionInfo2 != null) {
                    this.hostConnectionInfo_ = HostConnectionInfo.newBuilder(hostConnectionInfo2).mergeFrom(hostConnectionInfo).buildPartial();
                } else {
                    this.hostConnectionInfo_ = hostConnectionInfo;
                }
                onChanged();
                return this;
            }

            public Builder setDisplayName(String str) {
                str.getClass();
                this.displayName_ = str;
                onChanged();
                return this;
            }

            public Builder setDisplayNameBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                AbstractC4878b.checkByteStringIsUtf8(abstractC4890h);
                this.displayName_ = abstractC4890h;
                onChanged();
                return this;
            }

            public Builder setHostConnectionInfo(HostConnectionInfo hostConnectionInfo) {
                C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> c10 = this.hostConnectionInfoBuilder_;
                if (c10 != null) {
                    c10.i(hostConnectionInfo);
                    return this;
                }
                hostConnectionInfo.getClass();
                this.hostConnectionInfo_ = hostConnectionInfo;
                onChanged();
                return this;
            }

            public Builder setInvitationID(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.invitationID_ = abstractC4890h;
                onChanged();
                return this;
            }

            public Builder setUserInfo(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.bitField0_ |= 1;
                this.userInfo_ = abstractC4890h;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
                this.invitationID_ = c0647h;
                this.displayName_ = "";
                this.userInfo_ = c0647h;
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder addRepeatedField(C4908q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public InvitationData build() {
                InvitationData invitationDataBuildPartial = buildPartial();
                if (invitationDataBuildPartial.isInitialized()) {
                    return invitationDataBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) invitationDataBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public InvitationData buildPartial() {
                InvitationData invitationData = new InvitationData(this);
                int i10 = this.bitField0_;
                invitationData.invitationID_ = this.invitationID_;
                invitationData.displayName_ = this.displayName_;
                int i11 = (i10 & 1) == 0 ? 0 : 1;
                invitationData.userInfo_ = this.userInfo_;
                C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> c10 = this.hostConnectionInfoBuilder_;
                if (c10 == null) {
                    invitationData.hostConnectionInfo_ = this.hostConnectionInfo_;
                } else {
                    invitationData.hostConnectionInfo_ = (HostConnectionInfo) c10.b();
                }
                invitationData.bitField0_ = i11;
                onBuilt();
                return invitationData;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder clearField(C4908q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public InvitationData getDefaultInstanceForType() {
                return InvitationData.getDefaultInstance();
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
                AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
                this.invitationID_ = c0647h;
                this.displayName_ = "";
                this.userInfo_ = c0647h;
                this.bitField0_ &= -2;
                if (this.hostConnectionInfoBuilder_ == null) {
                    this.hostConnectionInfo_ = null;
                    return this;
                }
                this.hostConnectionInfo_ = null;
                this.hostConnectionInfoBuilder_ = null;
                return this;
            }

            public Builder setHostConnectionInfo(HostConnectionInfo.Builder builder) {
                C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> c10 = this.hostConnectionInfoBuilder_;
                if (c10 == null) {
                    this.hostConnectionInfo_ = builder.build();
                    onChanged();
                    return this;
                }
                c10.i(builder.build());
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo29clone() {
                return (Builder) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof InvitationData) {
                    return mergeFrom((InvitationData) interfaceC4883d0);
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            private Builder(I.c cVar) {
                super(cVar);
                AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
                this.invitationID_ = c0647h;
                this.displayName_ = "";
                this.userInfo_ = c0647h;
                maybeForceBuilderInitialization();
            }

            public Builder mergeFrom(InvitationData invitationData) {
                if (invitationData == InvitationData.getDefaultInstance()) {
                    return this;
                }
                if (invitationData.getInvitationID() != AbstractC4890h.f55854b) {
                    setInvitationID(invitationData.getInvitationID());
                }
                if (!invitationData.getDisplayName().isEmpty()) {
                    this.displayName_ = invitationData.displayName_;
                    onChanged();
                }
                if (invitationData.hasUserInfo()) {
                    setUserInfo(invitationData.getUserInfo());
                }
                if (invitationData.hasHostConnectionInfo()) {
                    mergeHostConnectionInfo(invitationData.getHostConnectionInfo());
                }
                mo30mergeUnknownFields(((I) invitationData).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public Builder mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws Throwable {
                InvitationData invitationData = null;
                try {
                    try {
                        InvitationData invitationData2 = (InvitationData) InvitationData.PARSER.parsePartialFrom(abstractC4892i, c4919x);
                        if (invitationData2 != null) {
                            mergeFrom(invitationData2);
                        }
                        return this;
                    } catch (L e10) {
                        InvitationData invitationData3 = (InvitationData) e10.f55777a;
                        try {
                            throw e10.i();
                        } catch (Throwable th2) {
                            th = th2;
                            invitationData = invitationData3;
                            if (invitationData != null) {
                                mergeFrom(invitationData);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (invitationData != null) {
                        mergeFrom(invitationData);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ InvitationData(Builder builder) {
            this((I.b<?>) builder);
        }

        public static InvitationData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C4908q.b getDescriptor() {
            return InvitationDataOuterClass.internal_static_InvitationData_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static InvitationData parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (InvitationData) I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static InvitationData parseFrom(ByteBuffer byteBuffer) throws L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC4912s0<InvitationData> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof InvitationData)) {
                return super.equals(obj);
            }
            InvitationData invitationData = (InvitationData) obj;
            if (!getInvitationID().equals(invitationData.getInvitationID()) || !getDisplayName().equals(invitationData.getDisplayName()) || hasUserInfo() != invitationData.hasUserInfo()) {
                return false;
            }
            if ((!hasUserInfo() || getUserInfo().equals(invitationData.getUserInfo())) && hasHostConnectionInfo() == invitationData.hasHostConnectionInfo()) {
                return (!hasHostConnectionInfo() || getHostConnectionInfo().equals(invitationData.getHostConnectionInfo())) && this.unknownFields.equals(invitationData.unknownFields);
            }
            return false;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            this.displayName_ = strB;
            return strB;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
        public AbstractC4890h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.displayName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
        public HostConnectionInfo getHostConnectionInfo() {
            HostConnectionInfo hostConnectionInfo = this.hostConnectionInfo_;
            return hostConnectionInfo == null ? HostConnectionInfo.getDefaultInstance() : hostConnectionInfo;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
        public HostConnectionInfoOrBuilder getHostConnectionInfoOrBuilder() {
            return getHostConnectionInfo();
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
        public AbstractC4890h getInvitationID() {
            return this.invitationID_;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public InterfaceC4912s0<InvitationData> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iC = !this.invitationID_.isEmpty() ? AbstractC4896k.c(1, this.invitationID_) : 0;
            if (!I.isStringEmpty(this.displayName_)) {
                iC += I.computeStringSize(2, this.displayName_);
            }
            if ((1 & this.bitField0_) != 0) {
                iC += AbstractC4896k.c(3, this.userInfo_);
            }
            if (this.hostConnectionInfo_ != null) {
                iC += AbstractC4896k.o(4, getHostConnectionInfo());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iC;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
        public AbstractC4890h getUserInfo() {
            return this.userInfo_;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
        public boolean hasHostConnectionInfo() {
            return this.hostConnectionInfo_ != null;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
        public boolean hasUserInfo() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDisplayName().hashCode() + ((((getInvitationID().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53);
            if (hasUserInfo()) {
                iHashCode = b.a(iHashCode, 37, 3, 53) + getUserInfo().hashCode();
            }
            if (hasHostConnectionInfo()) {
                iHashCode = b.a(iHashCode, 37, 4, 53) + getHostConnectionInfo().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = InvitationDataOuterClass.internal_static_InvitationData_fieldAccessorTable;
            fVar.c(InvitationData.class, Builder.class);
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
            return new InvitationData();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if (!this.invitationID_.isEmpty()) {
                abstractC4896k.z(1, this.invitationID_);
            }
            if (!I.isStringEmpty(this.displayName_)) {
                I.writeString(abstractC4896k, 2, this.displayName_);
            }
            if ((this.bitField0_ & 1) != 0) {
                abstractC4896k.z(3, this.userInfo_);
            }
            if (this.hostConnectionInfo_ != null) {
                abstractC4896k.J(4, getHostConnectionInfo());
            }
            this.unknownFields.writeTo(abstractC4896k);
        }

        public /* synthetic */ InvitationData(AbstractC4892i abstractC4892i, C4919x c4919x, int i10) {
            this(abstractC4892i, c4919x);
        }

        public static Builder newBuilder(InvitationData invitationData) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(invitationData);
        }

        public static InvitationData parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
            return PARSER.parseFrom(byteBuffer, c4919x);
        }

        private InvitationData(I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static InvitationData parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (InvitationData) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
        }

        public static InvitationData parseFrom(AbstractC4890h abstractC4890h) throws L {
            return PARSER.parseFrom(abstractC4890h);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public InvitationData getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static InvitationData parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
            return PARSER.parseFrom(abstractC4890h, c4919x);
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private InvitationData() {
            this.memoizedIsInitialized = (byte) -1;
            AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
            this.invitationID_ = c0647h;
            this.displayName_ = "";
            this.userInfo_ = c0647h;
        }

        public static InvitationData parseFrom(byte[] bArr) throws L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.I
        public Builder newBuilderForType(I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static InvitationData parseFrom(byte[] bArr, C4919x c4919x) throws L {
            return PARSER.parseFrom(bArr, c4919x);
        }

        public static InvitationData parseFrom(InputStream inputStream) throws IOException {
            return (InvitationData) I.parseWithIOException(PARSER, inputStream);
        }

        public static InvitationData parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (InvitationData) I.parseWithIOException(PARSER, inputStream, c4919x);
        }

        private InvitationData(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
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
                                this.invitationID_ = abstractC4892i.m();
                            } else if (iF == 18) {
                                this.displayName_ = abstractC4892i.E();
                            } else if (iF == 26) {
                                this.bitField0_ |= 1;
                                this.userInfo_ = abstractC4892i.m();
                            } else if (iF != 34) {
                                if (!parseUnknownField(abstractC4892i, aVar, c4919x, iF)) {
                                }
                            } else {
                                HostConnectionInfo hostConnectionInfo = this.hostConnectionInfo_;
                                HostConnectionInfo.Builder builder = hostConnectionInfo != null ? hostConnectionInfo.toBuilder() : null;
                                HostConnectionInfo hostConnectionInfo2 = (HostConnectionInfo) abstractC4892i.v(HostConnectionInfo.parser(), c4919x);
                                this.hostConnectionInfo_ = hostConnectionInfo2;
                                if (builder != null) {
                                    builder.mergeFrom(hostConnectionInfo2);
                                    this.hostConnectionInfo_ = builder.buildPartial();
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

        public static InvitationData parseFrom(AbstractC4892i abstractC4892i) throws IOException {
            return (InvitationData) I.parseWithIOException(PARSER, abstractC4892i);
        }

        public static InvitationData parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            return (InvitationData) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface InvitationDataOrBuilder extends InterfaceC4895j0 {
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

        HostConnectionInfo getHostConnectionInfo();

        HostConnectionInfoOrBuilder getHostConnectionInfoOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        AbstractC4890h getInvitationID();

        /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

        /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ M0 getUnknownFields();

        AbstractC4890h getUserInfo();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(C4908q.g gVar);

        boolean hasHostConnectionInfo();

        /* synthetic */ boolean hasOneof(C4908q.k kVar);

        boolean hasUserInfo();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    static {
        C4908q.b bVar = getDescriptor().q().get(0);
        internal_static_HostConnectionInfo_descriptor = bVar;
        internal_static_HostConnectionInfo_fieldAccessorTable = new I.f(bVar, new String[]{"PublicKey", "Handle"});
        C4908q.b bVar2 = getDescriptor().q().get(1);
        internal_static_InvitationData_descriptor = bVar2;
        internal_static_InvitationData_fieldAccessorTable = new I.f(bVar2, new String[]{"InvitationID", "DisplayName", "UserInfo", "HostConnectionInfo", "UserInfo"});
    }

    private InvitationDataOuterClass() {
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
