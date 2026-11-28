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
public final class RequestDetailsProtobuf extends I implements RequestDetailsProtobufOrBuilder {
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
    public static final InterfaceC4912s0<RequestDetailsProtobuf> PARSER = new AbstractC4880c<RequestDetailsProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public RequestDetailsProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = RequestDetailsProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements RequestDetailsProtobufOrBuilder {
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

        public static final C4908q.b getDescriptor() {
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.name_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public AbstractC4890h getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.name_ = c0647hG;
            return c0647hG;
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.reason_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public AbstractC4890h getReasonBytes() {
            Object obj = this.reason_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.reason_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public String getRequestID() {
            Object obj = this.requestID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.requestID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public AbstractC4890h getRequestIDBytes() {
            Object obj = this.requestID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.requestID_ = c0647hG;
            return c0647hG;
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

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_fieldAccessorTable;
            fVar.c(RequestDetailsProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public Builder setNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.name_ = abstractC4890h;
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

        public Builder setReasonBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.reason_ = abstractC4890h;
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

        public Builder setRequestIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.requestID_ = abstractC4890h;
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

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.name_ = "";
            this.requestID_ = "";
            this.reason_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public RequestDetailsProtobuf build() {
            RequestDetailsProtobuf requestDetailsProtobufBuildPartial = buildPartial();
            if (requestDetailsProtobufBuildPartial.isInitialized()) {
                return requestDetailsProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) requestDetailsProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public RequestDetailsProtobuf buildPartial() {
            RequestDetailsProtobuf requestDetailsProtobuf = new RequestDetailsProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(requestDetailsProtobuf);
            }
            onBuilt();
            return requestDetailsProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public RequestDetailsProtobuf getDefaultInstanceForType() {
            return RequestDetailsProtobuf.getDefaultInstance();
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
            this.name_ = "";
            this.requestID_ = "";
            this.reason_ = "";
            this.qos_ = 0;
            this.startDate_ = 0L;
            this.userInitiated_ = false;
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.name_ = "";
            this.requestID_ = "";
            this.reason_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof RequestDetailsProtobuf) {
                return mergeFrom((RequestDetailsProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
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
            mo30mergeUnknownFields(requestDetailsProtobuf.getUnknownFields());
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
                                this.name_ = abstractC4892i.m();
                                this.bitField0_ |= 1;
                            } else if (iF == 18) {
                                this.requestID_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF == 26) {
                                this.reason_ = abstractC4892i.m();
                                this.bitField0_ |= 4;
                            } else if (iF == 32) {
                                this.qos_ = abstractC4892i.G();
                                this.bitField0_ |= 8;
                            } else if (iF == 40) {
                                this.startDate_ = abstractC4892i.H();
                                this.bitField0_ |= 16;
                            } else if (iF != 48) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.userInitiated_ = abstractC4892i.l();
                                this.bitField0_ |= 32;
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

    public /* synthetic */ RequestDetailsProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static RequestDetailsProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static RequestDetailsProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RequestDetailsProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RequestDetailsProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<RequestDetailsProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.name_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public AbstractC4890h getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.name_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<RequestDetailsProtobuf> getParserForType() {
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.reason_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public AbstractC4890h getReasonBytes() {
        Object obj = this.reason_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.reason_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public String getRequestID() {
        Object obj = this.requestID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.requestID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public AbstractC4890h getRequestIDBytes() {
        Object obj = this.requestID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.requestID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.name_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += I.computeStringSize(2, this.requestID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += I.computeStringSize(3, this.reason_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iComputeStringSize += AbstractC4896k.r(4, this.qos_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iComputeStringSize += AbstractC4896k.t(5, this.startDate_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iComputeStringSize += AbstractC4896k.b(6);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public long getStartDate() {
        return this.startDate_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasName()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getName().hashCode();
        }
        if (hasRequestID()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getRequestID().hashCode();
        }
        if (hasReason()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getReason().hashCode();
        }
        if (hasQos()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getQos();
        }
        if (hasStartDate()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + K.c(getStartDate());
        }
        if (hasUserInitiated()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + K.b(getUserInitiated());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_fieldAccessorTable;
        fVar.c(RequestDetailsProtobuf.class, Builder.class);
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
        return new RequestDetailsProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.name_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.requestID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 3, this.reason_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.R(4, this.qos_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.T(5, this.startDate_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC4896k.x(6, this.userInitiated_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private RequestDetailsProtobuf(I.b<?> bVar) {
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

    public static RequestDetailsProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static RequestDetailsProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (RequestDetailsProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static RequestDetailsProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public RequestDetailsProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static RequestDetailsProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static RequestDetailsProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static RequestDetailsProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static RequestDetailsProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (RequestDetailsProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static RequestDetailsProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (RequestDetailsProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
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

    public static RequestDetailsProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (RequestDetailsProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static RequestDetailsProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (RequestDetailsProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
