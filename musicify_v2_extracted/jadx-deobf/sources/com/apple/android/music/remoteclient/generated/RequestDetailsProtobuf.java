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
public final class RequestDetailsProtobuf extends AbstractC17945I implements RequestDetailsProtobufOrBuilder {
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int QOS_FIELD_NUMBER = 4;
    public static final int REASON_FIELD_NUMBER = 3;
    public static final int REQUESTID_FIELD_NUMBER = 2;
    public static final int STARTDATE_FIELD_NUMBER = 5;
    public static final int USERINITIATED_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private int qos_;
    private volatile Object reason_;
    private volatile Object requestID_;
    private long startDate_;
    private boolean userInitiated_;
    private static final RequestDetailsProtobuf DEFAULT_INSTANCE = new RequestDetailsProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<RequestDetailsProtobuf> PARSER = new AbstractC17979c<RequestDetailsProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public RequestDetailsProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = RequestDetailsProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements RequestDetailsProtobufOrBuilder {
        private int bitField0_;
        private Object name_;
        private int qos_;
        private Object reason_;
        private Object requestID_;
        private long startDate_;
        private boolean userInitiated_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(RequestDetailsProtobuf requestDetailsProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                requestDetailsProtobuf.name_ = this.name_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                requestDetailsProtobuf.requestID_ = this.requestID_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                requestDetailsProtobuf.reason_ = this.reason_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                requestDetailsProtobuf.qos_ = this.qos_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                requestDetailsProtobuf.startDate_ = this.startDate_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                requestDetailsProtobuf.userInitiated_ = this.userInitiated_;
                i10 |= 32;
            }
            requestDetailsProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_descriptor;
        }

        public Builder clearName() {
            this.name_ = RequestDetailsProtobuf.getDefaultInstance().getName();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearQos() {
            this.bitField0_ &= -9;
            this.qos_ = 0;
            onChanged();
            return this;
        }

        public Builder clearReason() {
            this.reason_ = RequestDetailsProtobuf.getDefaultInstance().getReason();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearRequestID() {
            this.requestID_ = RequestDetailsProtobuf.getDefaultInstance().getRequestID();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearStartDate() {
            this.bitField0_ &= -17;
            this.startDate_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearUserInitiated() {
            this.bitField0_ &= -33;
            this.userInitiated_ = false;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.name_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public AbstractC17989h getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.name_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public int getQos() {
            return this.qos_;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public String getReason() {
            Object obj = this.reason_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.reason_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public AbstractC17989h getReasonBytes() {
            Object obj = this.reason_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.reason_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public String getRequestID() {
            Object obj = this.requestID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.requestID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public AbstractC17989h getRequestIDBytes() {
            Object obj = this.requestID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.requestID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public long getStartDate() {
            return this.startDate_;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean getUserInitiated() {
            return this.userInitiated_;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean hasQos() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean hasReason() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean hasRequestID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean hasStartDate() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean hasUserInitiated() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_fieldAccessorTable;
            fVar.m23256c(RequestDetailsProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setName(String str) {
            str.getClass();
            this.name_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.name_ = abstractC17989h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setQos(int i10) {
            this.qos_ = i10;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setReason(String str) {
            str.getClass();
            this.reason_ = str;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setReasonBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.reason_ = abstractC17989h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setRequestID(String str) {
            str.getClass();
            this.requestID_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setRequestIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.requestID_ = abstractC17989h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setStartDate(long j10) {
            this.startDate_ = j10;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setUserInitiated(boolean z10) {
            this.userInitiated_ = z10;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.name_ = "";
            this.requestID_ = "";
            this.reason_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public RequestDetailsProtobuf build() {
            RequestDetailsProtobuf requestDetailsProtobufBuildPartial = buildPartial();
            if (requestDetailsProtobufBuildPartial.isInitialized()) {
                return requestDetailsProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) requestDetailsProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public RequestDetailsProtobuf buildPartial() {
            RequestDetailsProtobuf requestDetailsProtobuf = new RequestDetailsProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(requestDetailsProtobuf);
            }
            onBuilt();
            return requestDetailsProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public RequestDetailsProtobuf getDefaultInstanceForType() {
            return RequestDetailsProtobuf.getDefaultInstance();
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
            this.name_ = "";
            this.requestID_ = "";
            this.reason_ = "";
            this.qos_ = 0;
            this.startDate_ = 0L;
            this.userInitiated_ = false;
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.name_ = "";
            this.requestID_ = "";
            this.reason_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof RequestDetailsProtobuf) {
                return mergeFrom((RequestDetailsProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder mergeFrom(RequestDetailsProtobuf requestDetailsProtobuf) {
            if (requestDetailsProtobuf == RequestDetailsProtobuf.getDefaultInstance()) {
                return this;
            }
            if (requestDetailsProtobuf.hasName()) {
                this.name_ = requestDetailsProtobuf.name_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (requestDetailsProtobuf.hasRequestID()) {
                this.requestID_ = requestDetailsProtobuf.requestID_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (requestDetailsProtobuf.hasReason()) {
                this.reason_ = requestDetailsProtobuf.reason_;
                this.bitField0_ |= 4;
                onChanged();
            }
            if (requestDetailsProtobuf.hasQos()) {
                setQos(requestDetailsProtobuf.getQos());
            }
            if (requestDetailsProtobuf.hasStartDate()) {
                setStartDate(requestDetailsProtobuf.getStartDate());
            }
            if (requestDetailsProtobuf.hasUserInitiated()) {
                setUserInitiated(requestDetailsProtobuf.getUserInitiated());
            }
            mo32335mergeUnknownFields(requestDetailsProtobuf.getUnknownFields());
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
                                this.name_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 18) {
                                this.requestID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F == 26) {
                                this.reason_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 4;
                            } else if (iMo23461F == 32) {
                                this.qos_ = abstractC17991i.mo23462G();
                                this.bitField0_ |= 8;
                            } else if (iMo23461F == 40) {
                                this.startDate_ = abstractC17991i.mo23463H();
                                this.bitField0_ |= 16;
                            } else if (iMo23461F != 48) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.userInitiated_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 32;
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

    public /* synthetic */ RequestDetailsProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static RequestDetailsProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static RequestDetailsProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RequestDetailsProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RequestDetailsProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<RequestDetailsProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RequestDetailsProtobuf)) {
            return super.equals(obj);
        }
        RequestDetailsProtobuf requestDetailsProtobuf = (RequestDetailsProtobuf) obj;
        if (hasName() != requestDetailsProtobuf.hasName()) {
            return false;
        }
        if ((hasName() && !getName().equals(requestDetailsProtobuf.getName())) || hasRequestID() != requestDetailsProtobuf.hasRequestID()) {
            return false;
        }
        if ((hasRequestID() && !getRequestID().equals(requestDetailsProtobuf.getRequestID())) || hasReason() != requestDetailsProtobuf.hasReason()) {
            return false;
        }
        if ((hasReason() && !getReason().equals(requestDetailsProtobuf.getReason())) || hasQos() != requestDetailsProtobuf.hasQos()) {
            return false;
        }
        if ((hasQos() && getQos() != requestDetailsProtobuf.getQos()) || hasStartDate() != requestDetailsProtobuf.hasStartDate()) {
            return false;
        }
        if ((!hasStartDate() || getStartDate() == requestDetailsProtobuf.getStartDate()) && hasUserInitiated() == requestDetailsProtobuf.hasUserInitiated()) {
            return (!hasUserInitiated() || getUserInitiated() == requestDetailsProtobuf.getUserInitiated()) && getUnknownFields().equals(requestDetailsProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.name_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public AbstractC17989h getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.name_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<RequestDetailsProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public int getQos() {
        return this.qos_;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public String getReason() {
        Object obj = this.reason_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.reason_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public AbstractC17989h getReasonBytes() {
        Object obj = this.reason_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.reason_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public String getRequestID() {
        Object obj = this.requestID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.requestID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public AbstractC17989h getRequestIDBytes() {
        Object obj = this.requestID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.requestID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.name_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(2, this.requestID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(3, this.reason_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iComputeStringSize += AbstractC17995k.m23575r(4, this.qos_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iComputeStringSize += AbstractC17995k.m23577t(5, this.startDate_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iComputeStringSize += AbstractC17995k.m23559b(6);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public long getStartDate() {
        return this.startDate_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean getUserInitiated() {
        return this.userInitiated_;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean hasQos() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean hasReason() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean hasRequestID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean hasStartDate() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean hasUserInitiated() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getName().hashCode();
        }
        if (hasRequestID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getRequestID().hashCode();
        }
        if (hasReason()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getReason().hashCode();
        }
        if (hasQos()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getQos();
        }
        if (hasStartDate()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + C17949K.m23278c(getStartDate());
        }
        if (hasUserInitiated()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + C17949K.m23277b(getUserInitiated());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_fieldAccessorTable;
        fVar.m23256c(RequestDetailsProtobuf.class, Builder.class);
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
        return new RequestDetailsProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 1, this.name_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.requestID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 3, this.reason_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23596R(4, this.qos_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23598T(5, this.startDate_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC17995k.mo23602x(6, this.userInitiated_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private RequestDetailsProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.name_ = "";
        this.requestID_ = "";
        this.reason_ = "";
        this.qos_ = 0;
        this.startDate_ = 0L;
        this.userInitiated_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(RequestDetailsProtobuf requestDetailsProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(requestDetailsProtobuf);
    }

    public static RequestDetailsProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static RequestDetailsProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (RequestDetailsProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static RequestDetailsProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public RequestDetailsProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static RequestDetailsProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static RequestDetailsProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static RequestDetailsProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static RequestDetailsProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (RequestDetailsProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static RequestDetailsProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (RequestDetailsProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    private RequestDetailsProtobuf() {
        this.name_ = "";
        this.requestID_ = "";
        this.reason_ = "";
        this.qos_ = 0;
        this.startDate_ = 0L;
        this.userInitiated_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        this.requestID_ = "";
        this.reason_ = "";
    }

    public static RequestDetailsProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (RequestDetailsProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static RequestDetailsProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (RequestDetailsProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
