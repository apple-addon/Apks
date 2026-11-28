package com.apple.android.svgroupactivities.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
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
public final class InvitationDataOuterClass {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\u0014InvitationData.proto\"7\n\u0012HostConnectionInfo\u0012\u0011\n\tpublicKey\u0018\u0001 \u0001(\f\u0012\u000e\n\u0006handle\u0018\u0002 \u0001(\t\"\u0090\u0001\n\u000eInvitationData\u0012\u0014\n\finvitationID\u0018\u0001 \u0001(\f\u0012\u0013\n\u000bdisplayName\u0018\u0002 \u0001(\t\u0012\u0015\n\buserInfo\u0018\u0003 \u0001(\fH\u0000\u0088\u0001\u0001\u0012/\n\u0012hostConnectionInfo\u0018\u0004 \u0001(\u000b2\u0013.HostConnectionInfoB\u000b\n\t_userInfoB/\n-com.apple.android.svgroupactivities.generatedb\u0006proto3"}, new C18007q.h[0]);
    private static final C18007q.b internal_static_HostConnectionInfo_descriptor;
    private static final AbstractC17945I.f internal_static_HostConnectionInfo_fieldAccessorTable;
    private static final C18007q.b internal_static_InvitationData_descriptor;
    private static final AbstractC17945I.f internal_static_InvitationData_fieldAccessorTable;

    /* JADX INFO: compiled from: MusicApp */
    public static final class HostConnectionInfo extends AbstractC17945I implements HostConnectionInfoOrBuilder {
        public static final int HANDLE_FIELD_NUMBER = 2;
        public static final int PUBLICKEY_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private volatile Object handle_;
        private byte memoizedIsInitialized;
        private AbstractC17989h publicKey_;
        private static final HostConnectionInfo DEFAULT_INSTANCE = new HostConnectionInfo();
        private static final InterfaceC18012s0<HostConnectionInfo> PARSER = new AbstractC17979c<HostConnectionInfo>() { // from class: com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfo.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public HostConnectionInfo parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new HostConnectionInfo(abstractC17991i, c18021x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements HostConnectionInfoOrBuilder {
            private Object handle_;
            private AbstractC17989h publicKey_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return InvitationDataOuterClass.internal_static_HostConnectionInfo_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = AbstractC17945I.alwaysUseFieldBuilders;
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

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return InvitationDataOuterClass.internal_static_HostConnectionInfo_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfoOrBuilder
            public String getHandle() {
                Object obj = this.handle_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                this.handle_ = strM23438B;
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfoOrBuilder
            public AbstractC17989h getHandleBytes() {
                Object obj = this.handle_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.handle_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfoOrBuilder
            public AbstractC17989h getPublicKey() {
                return this.publicKey_;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = InvitationDataOuterClass.internal_static_HostConnectionInfo_fieldAccessorTable;
                fVar.m23256c(HostConnectionInfo.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setHandle(String str) {
                str.getClass();
                this.handle_ = str;
                onChanged();
                return this;
            }

            public Builder setHandleBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                AbstractC17977b.checkByteStringIsUtf8(abstractC17989h);
                this.handle_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setPublicKey(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.publicKey_ = abstractC17989h;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.publicKey_ = AbstractC17989h.f57332b;
                this.handle_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public HostConnectionInfo build() {
                HostConnectionInfo hostConnectionInfoBuildPartial = buildPartial();
                if (hostConnectionInfoBuildPartial.isInitialized()) {
                    return hostConnectionInfoBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) hostConnectionInfoBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public HostConnectionInfo buildPartial() {
                HostConnectionInfo hostConnectionInfo = new HostConnectionInfo(this);
                hostConnectionInfo.publicKey_ = this.publicKey_;
                hostConnectionInfo.handle_ = this.handle_;
                onBuilt();
                return hostConnectionInfo;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public HostConnectionInfo getDefaultInstanceForType() {
                return HostConnectionInfo.getDefaultInstance();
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
                this.publicKey_ = AbstractC17989h.f57332b;
                this.handle_ = "";
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.publicKey_ = AbstractC17989h.f57332b;
                this.handle_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof HostConnectionInfo) {
                    return mergeFrom((HostConnectionInfo) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder mergeFrom(HostConnectionInfo hostConnectionInfo) {
                if (hostConnectionInfo == HostConnectionInfo.getDefaultInstance()) {
                    return this;
                }
                if (hostConnectionInfo.getPublicKey() != AbstractC17989h.f57332b) {
                    setPublicKey(hostConnectionInfo.getPublicKey());
                }
                if (!hostConnectionInfo.getHandle().isEmpty()) {
                    this.handle_ = hostConnectionInfo.handle_;
                    onChanged();
                }
                mo32335mergeUnknownFields(((AbstractC17945I) hostConnectionInfo).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                HostConnectionInfo hostConnectionInfo = null;
                try {
                    try {
                        HostConnectionInfo hostConnectionInfo2 = (HostConnectionInfo) HostConnectionInfo.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (hostConnectionInfo2 != null) {
                            mergeFrom(hostConnectionInfo2);
                        }
                        return this;
                    } catch (C17951L e10) {
                        HostConnectionInfo hostConnectionInfo3 = (HostConnectionInfo) e10.f57255a;
                        try {
                            throw e10.m23291i();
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
            this((AbstractC17945I.b<?>) builder);
        }

        public static HostConnectionInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return InvitationDataOuterClass.internal_static_HostConnectionInfo_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static HostConnectionInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (HostConnectionInfo) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static HostConnectionInfo parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<HostConnectionInfo> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            this.handle_ = strM23438B;
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfoOrBuilder
        public AbstractC17989h getHandleBytes() {
            Object obj = this.handle_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.handle_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<HostConnectionInfo> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.HostConnectionInfoOrBuilder
        public AbstractC17989h getPublicKey() {
            return this.publicKey_;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iM23560c = !this.publicKey_.isEmpty() ? AbstractC17995k.m23560c(1, this.publicKey_) : 0;
            if (!AbstractC17945I.isStringEmpty(this.handle_)) {
                iM23560c += AbstractC17945I.computeStringSize(2, this.handle_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iM23560c;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = this.unknownFields.hashCode() + ((getHandle().hashCode() + ((((getPublicKey().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = InvitationDataOuterClass.internal_static_HostConnectionInfo_fieldAccessorTable;
            fVar.m23256c(HostConnectionInfo.class, Builder.class);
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
            return new HostConnectionInfo();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if (!this.publicKey_.isEmpty()) {
                abstractC17995k.mo23604z(1, this.publicKey_);
            }
            if (!AbstractC17945I.isStringEmpty(this.handle_)) {
                AbstractC17945I.writeString(abstractC17995k, 2, this.handle_);
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ HostConnectionInfo(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(HostConnectionInfo hostConnectionInfo) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(hostConnectionInfo);
        }

        public static HostConnectionInfo parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private HostConnectionInfo(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static HostConnectionInfo parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (HostConnectionInfo) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static HostConnectionInfo parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public HostConnectionInfo getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static HostConnectionInfo parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private HostConnectionInfo() {
            this.memoizedIsInitialized = (byte) -1;
            this.publicKey_ = AbstractC17989h.f57332b;
            this.handle_ = "";
        }

        public static HostConnectionInfo parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static HostConnectionInfo parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static HostConnectionInfo parseFrom(InputStream inputStream) throws IOException {
            return (HostConnectionInfo) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        private HostConnectionInfo(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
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
                                this.publicKey_ = abstractC17991i.mo23473m();
                            } else if (iMo23461F != 18) {
                                if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.handle_ = abstractC17991i.mo23460E();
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

        public static HostConnectionInfo parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (HostConnectionInfo) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static HostConnectionInfo parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (HostConnectionInfo) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static HostConnectionInfo parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (HostConnectionInfo) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface HostConnectionInfoOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        String getHandle();

        AbstractC17989h getHandleBytes();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        AbstractC17989h getPublicKey();

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class InvitationData extends AbstractC17945I implements InvitationDataOrBuilder {
        public static final int DISPLAYNAME_FIELD_NUMBER = 2;
        public static final int HOSTCONNECTIONINFO_FIELD_NUMBER = 4;
        public static final int INVITATIONID_FIELD_NUMBER = 1;
        public static final int USERINFO_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile Object displayName_;
        private HostConnectionInfo hostConnectionInfo_;
        private AbstractC17989h invitationID_;
        private byte memoizedIsInitialized;
        private AbstractC17989h userInfo_;
        private static final InvitationData DEFAULT_INSTANCE = new InvitationData();
        private static final InterfaceC18012s0<InvitationData> PARSER = new AbstractC17979c<InvitationData>() { // from class: com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationData.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public InvitationData parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new InvitationData(abstractC17991i, c18021x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements InvitationDataOrBuilder {
            private int bitField0_;
            private Object displayName_;
            private C17934C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> hostConnectionInfoBuilder_;
            private HostConnectionInfo hostConnectionInfo_;
            private AbstractC17989h invitationID_;
            private AbstractC17989h userInfo_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return InvitationDataOuterClass.internal_static_InvitationData_descriptor;
            }

            private C17934C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> getHostConnectionInfoFieldBuilder() {
                if (this.hostConnectionInfoBuilder_ == null) {
                    this.hostConnectionInfoBuilder_ = new C17934C0<>(getHostConnectionInfo(), getParentForChildren(), isClean());
                    this.hostConnectionInfo_ = null;
                }
                return this.hostConnectionInfoBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = AbstractC17945I.alwaysUseFieldBuilders;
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

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return InvitationDataOuterClass.internal_static_InvitationData_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public String getDisplayName() {
                Object obj = this.displayName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                this.displayName_ = strM23438B;
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public AbstractC17989h getDisplayNameBytes() {
                Object obj = this.displayName_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.displayName_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public HostConnectionInfo getHostConnectionInfo() {
                C17934C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> c17934c0 = this.hostConnectionInfoBuilder_;
                if (c17934c0 != null) {
                    return (HostConnectionInfo) c17934c0.m23149e();
                }
                HostConnectionInfo hostConnectionInfo = this.hostConnectionInfo_;
                return hostConnectionInfo == null ? HostConnectionInfo.getDefaultInstance() : hostConnectionInfo;
            }

            public HostConnectionInfo.Builder getHostConnectionInfoBuilder() {
                onChanged();
                return (HostConnectionInfo.Builder) getHostConnectionInfoFieldBuilder().m23148d();
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public HostConnectionInfoOrBuilder getHostConnectionInfoOrBuilder() {
                C17934C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> c17934c0 = this.hostConnectionInfoBuilder_;
                if (c17934c0 != null) {
                    return (HostConnectionInfoOrBuilder) c17934c0.m23150f();
                }
                HostConnectionInfo hostConnectionInfo = this.hostConnectionInfo_;
                return hostConnectionInfo == null ? HostConnectionInfo.getDefaultInstance() : hostConnectionInfo;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public AbstractC17989h getInvitationID() {
                return this.invitationID_;
            }

            @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
            public AbstractC17989h getUserInfo() {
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

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = InvitationDataOuterClass.internal_static_InvitationData_fieldAccessorTable;
                fVar.m23256c(InvitationData.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeHostConnectionInfo(HostConnectionInfo hostConnectionInfo) {
                C17934C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> c17934c0 = this.hostConnectionInfoBuilder_;
                if (c17934c0 != null) {
                    c17934c0.m23151g(hostConnectionInfo);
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

            public Builder setDisplayNameBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                AbstractC17977b.checkByteStringIsUtf8(abstractC17989h);
                this.displayName_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setHostConnectionInfo(HostConnectionInfo hostConnectionInfo) {
                C17934C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> c17934c0 = this.hostConnectionInfoBuilder_;
                if (c17934c0 != null) {
                    c17934c0.m23153i(hostConnectionInfo);
                    return this;
                }
                hostConnectionInfo.getClass();
                this.hostConnectionInfo_ = hostConnectionInfo;
                onChanged();
                return this;
            }

            public Builder setInvitationID(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.invitationID_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setUserInfo(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 1;
                this.userInfo_ = abstractC17989h;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                AbstractC17989h.h hVar = AbstractC17989h.f57332b;
                this.invitationID_ = hVar;
                this.displayName_ = "";
                this.userInfo_ = hVar;
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public InvitationData build() {
                InvitationData invitationDataBuildPartial = buildPartial();
                if (invitationDataBuildPartial.isInitialized()) {
                    return invitationDataBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) invitationDataBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public InvitationData buildPartial() {
                InvitationData invitationData = new InvitationData(this);
                int i10 = this.bitField0_;
                invitationData.invitationID_ = this.invitationID_;
                invitationData.displayName_ = this.displayName_;
                int i11 = (i10 & 1) == 0 ? 0 : 1;
                invitationData.userInfo_ = this.userInfo_;
                C17934C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> c17934c0 = this.hostConnectionInfoBuilder_;
                if (c17934c0 == null) {
                    invitationData.hostConnectionInfo_ = this.hostConnectionInfo_;
                } else {
                    invitationData.hostConnectionInfo_ = (HostConnectionInfo) c17934c0.m23146b();
                }
                invitationData.bitField0_ = i11;
                onBuilt();
                return invitationData;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public InvitationData getDefaultInstanceForType() {
                return InvitationData.getDefaultInstance();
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
                AbstractC17989h.h hVar = AbstractC17989h.f57332b;
                this.invitationID_ = hVar;
                this.displayName_ = "";
                this.userInfo_ = hVar;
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
                C17934C0<HostConnectionInfo, HostConnectionInfo.Builder, HostConnectionInfoOrBuilder> c17934c0 = this.hostConnectionInfoBuilder_;
                if (c17934c0 == null) {
                    this.hostConnectionInfo_ = builder.build();
                    onChanged();
                    return this;
                }
                c17934c0.m23153i(builder.build());
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof InvitationData) {
                    return mergeFrom((InvitationData) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                AbstractC17989h.h hVar = AbstractC17989h.f57332b;
                this.invitationID_ = hVar;
                this.displayName_ = "";
                this.userInfo_ = hVar;
                maybeForceBuilderInitialization();
            }

            public Builder mergeFrom(InvitationData invitationData) {
                if (invitationData == InvitationData.getDefaultInstance()) {
                    return this;
                }
                if (invitationData.getInvitationID() != AbstractC17989h.f57332b) {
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
                mo32335mergeUnknownFields(((AbstractC17945I) invitationData).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                InvitationData invitationData = null;
                try {
                    try {
                        InvitationData invitationData2 = (InvitationData) InvitationData.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (invitationData2 != null) {
                            mergeFrom(invitationData2);
                        }
                        return this;
                    } catch (C17951L e10) {
                        InvitationData invitationData3 = (InvitationData) e10.f57255a;
                        try {
                            throw e10.m23291i();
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
            this((AbstractC17945I.b<?>) builder);
        }

        public static InvitationData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return InvitationDataOuterClass.internal_static_InvitationData_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static InvitationData parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (InvitationData) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static InvitationData parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<InvitationData> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            this.displayName_ = strM23438B;
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
        public AbstractC17989h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.displayName_ = hVarM23436g;
            return hVarM23436g;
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
        public AbstractC17989h getInvitationID() {
            return this.invitationID_;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<InvitationData> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iM23560c = !this.invitationID_.isEmpty() ? AbstractC17995k.m23560c(1, this.invitationID_) : 0;
            if (!AbstractC17945I.isStringEmpty(this.displayName_)) {
                iM23560c += AbstractC17945I.computeStringSize(2, this.displayName_);
            }
            if ((1 & this.bitField0_) != 0) {
                iM23560c += AbstractC17995k.m23560c(3, this.userInfo_);
            }
            if (this.hostConnectionInfo_ != null) {
                iM23560c += AbstractC17995k.m23572o(4, getHostConnectionInfo());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iM23560c;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.InvitationDataOuterClass.InvitationDataOrBuilder
        public AbstractC17989h getUserInfo() {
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

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDisplayName().hashCode() + ((((getInvitationID().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53);
            if (hasUserInfo()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getUserInfo().hashCode();
            }
            if (hasHostConnectionInfo()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getHostConnectionInfo().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = InvitationDataOuterClass.internal_static_InvitationData_fieldAccessorTable;
            fVar.m23256c(InvitationData.class, Builder.class);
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
            return new InvitationData();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if (!this.invitationID_.isEmpty()) {
                abstractC17995k.mo23604z(1, this.invitationID_);
            }
            if (!AbstractC17945I.isStringEmpty(this.displayName_)) {
                AbstractC17945I.writeString(abstractC17995k, 2, this.displayName_);
            }
            if ((this.bitField0_ & 1) != 0) {
                abstractC17995k.mo23604z(3, this.userInfo_);
            }
            if (this.hostConnectionInfo_ != null) {
                abstractC17995k.mo23588J(4, getHostConnectionInfo());
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ InvitationData(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(InvitationData invitationData) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(invitationData);
        }

        public static InvitationData parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private InvitationData(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static InvitationData parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (InvitationData) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static InvitationData parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public InvitationData getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static InvitationData parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private InvitationData() {
            this.memoizedIsInitialized = (byte) -1;
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            this.invitationID_ = hVar;
            this.displayName_ = "";
            this.userInfo_ = hVar;
        }

        public static InvitationData parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static InvitationData parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static InvitationData parseFrom(InputStream inputStream) throws IOException {
            return (InvitationData) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        public static InvitationData parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (InvitationData) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        private InvitationData(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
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
                                this.invitationID_ = abstractC17991i.mo23473m();
                            } else if (iMo23461F == 18) {
                                this.displayName_ = abstractC17991i.mo23460E();
                            } else if (iMo23461F == 26) {
                                this.bitField0_ |= 1;
                                this.userInfo_ = abstractC17991i.mo23473m();
                            } else if (iMo23461F != 34) {
                                if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                }
                            } else {
                                HostConnectionInfo hostConnectionInfo = this.hostConnectionInfo_;
                                HostConnectionInfo.Builder builder = hostConnectionInfo != null ? hostConnectionInfo.toBuilder() : null;
                                HostConnectionInfo hostConnectionInfo2 = (HostConnectionInfo) abstractC17991i.mo23482v(HostConnectionInfo.parser(), c18021x);
                                this.hostConnectionInfo_ = hostConnectionInfo2;
                                if (builder != null) {
                                    builder.mergeFrom(hostConnectionInfo2);
                                    this.hostConnectionInfo_ = builder.buildPartial();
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

        public static InvitationData parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (InvitationData) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static InvitationData parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (InvitationData) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface InvitationDataOrBuilder extends InterfaceC17994j0 {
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

        HostConnectionInfo getHostConnectionInfo();

        HostConnectionInfoOrBuilder getHostConnectionInfoOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        AbstractC17989h getInvitationID();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        AbstractC17989h getUserInfo();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        boolean hasHostConnectionInfo();

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        boolean hasUserInfo();

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_HostConnectionInfo_descriptor = bVar;
        internal_static_HostConnectionInfo_fieldAccessorTable = new AbstractC17945I.f(bVar, new String[]{"PublicKey", "Handle"});
        C18007q.b bVar2 = getDescriptor().m23975q().get(1);
        internal_static_InvitationData_descriptor = bVar2;
        internal_static_InvitationData_fieldAccessorTable = new AbstractC17945I.f(bVar2, new String[]{"InvitationID", "DisplayName", "UserInfo", "HostConnectionInfo", "UserInfo"});
    }

    private InvitationDataOuterClass() {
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
