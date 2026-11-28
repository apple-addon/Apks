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
public final class SetVolumeMutedMessageProtobuf extends I implements SetVolumeMutedMessageProtobufOrBuilder {
    public static final int DETAILS_FIELD_NUMBER = 3;
    public static final int ISMUTED_FIELD_NUMBER = 1;
    public static final int OUTPUTDEVICEUID_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private RequestDetailsProtobuf details_;
    private boolean isMuted_;
    private byte memoizedIsInitialized;
    private volatile Object outputDeviceUID_;
    private static final SetVolumeMutedMessageProtobuf DEFAULT_INSTANCE = new SetVolumeMutedMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<SetVolumeMutedMessageProtobuf> PARSER = new AbstractC4880c<SetVolumeMutedMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public SetVolumeMutedMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SetVolumeMutedMessageProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements SetVolumeMutedMessageProtobufOrBuilder {
        private int bitField0_;
        private C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> detailsBuilder_;
        private RequestDetailsProtobuf details_;
        private boolean isMuted_;
        private Object outputDeviceUID_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SetVolumeMutedMessageProtobuf setVolumeMutedMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                setVolumeMutedMessageProtobuf.isMuted_ = this.isMuted_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                setVolumeMutedMessageProtobuf.outputDeviceUID_ = this.outputDeviceUID_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
                setVolumeMutedMessageProtobuf.details_ = c10 == null ? this.details_ : (RequestDetailsProtobuf) c10.b();
                i10 |= 4;
            }
            setVolumeMutedMessageProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRVolumeMessageProto.internal_static_SetVolumeMutedMessageProtobuf_descriptor;
        }

        private C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> getDetailsFieldBuilder() {
            if (this.detailsBuilder_ == null) {
                this.detailsBuilder_ = new C0<>(getDetails(), getParentForChildren(), isClean());
                this.details_ = null;
            }
            return this.detailsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getDetailsFieldBuilder();
            }
        }

        public Builder clearDetails() {
            this.bitField0_ &= -5;
            this.details_ = null;
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.detailsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearIsMuted() {
            this.bitField0_ &= -2;
            this.isMuted_ = false;
            onChanged();
            return this;
        }

        public Builder clearOutputDeviceUID() {
            this.outputDeviceUID_ = SetVolumeMutedMessageProtobuf.getDefaultInstance().getOutputDeviceUID();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRVolumeMessageProto.internal_static_SetVolumeMutedMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
        public RequestDetailsProtobuf getDetails() {
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                return (RequestDetailsProtobuf) c10.e();
            }
            RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
            return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
        }

        public RequestDetailsProtobuf.Builder getDetailsBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (RequestDetailsProtobuf.Builder) getDetailsFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
        public RequestDetailsProtobufOrBuilder getDetailsOrBuilder() {
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                return (RequestDetailsProtobufOrBuilder) c10.f();
            }
            RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
            return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
        public boolean getIsMuted() {
            return this.isMuted_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
        public String getOutputDeviceUID() {
            Object obj = this.outputDeviceUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.outputDeviceUID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
        public AbstractC4890h getOutputDeviceUIDBytes() {
            Object obj = this.outputDeviceUID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.outputDeviceUID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
        public boolean hasDetails() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
        public boolean hasIsMuted() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
        public boolean hasOutputDeviceUID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRVolumeMessageProto.internal_static_SetVolumeMutedMessageProtobuf_fieldAccessorTable;
            fVar.c(SetVolumeMutedMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeDetails(RequestDetailsProtobuf requestDetailsProtobuf) {
            RequestDetailsProtobuf requestDetailsProtobuf2;
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                c10.g(requestDetailsProtobuf);
            } else if ((this.bitField0_ & 4) == 0 || (requestDetailsProtobuf2 = this.details_) == null || requestDetailsProtobuf2 == RequestDetailsProtobuf.getDefaultInstance()) {
                this.details_ = requestDetailsProtobuf;
            } else {
                getDetailsBuilder().mergeFrom(requestDetailsProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setDetails(RequestDetailsProtobuf requestDetailsProtobuf) {
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 == null) {
                requestDetailsProtobuf.getClass();
                this.details_ = requestDetailsProtobuf;
            } else {
                c10.i(requestDetailsProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setIsMuted(boolean z10) {
            this.isMuted_ = z10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setOutputDeviceUID(String str) {
            str.getClass();
            this.outputDeviceUID_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setOutputDeviceUIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.outputDeviceUID_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.outputDeviceUID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SetVolumeMutedMessageProtobuf build() {
            SetVolumeMutedMessageProtobuf setVolumeMutedMessageProtobufBuildPartial = buildPartial();
            if (setVolumeMutedMessageProtobufBuildPartial.isInitialized()) {
                return setVolumeMutedMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) setVolumeMutedMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SetVolumeMutedMessageProtobuf buildPartial() {
            SetVolumeMutedMessageProtobuf setVolumeMutedMessageProtobuf = new SetVolumeMutedMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(setVolumeMutedMessageProtobuf);
            }
            onBuilt();
            return setVolumeMutedMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SetVolumeMutedMessageProtobuf getDefaultInstanceForType() {
            return SetVolumeMutedMessageProtobuf.getDefaultInstance();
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
            this.isMuted_ = false;
            this.outputDeviceUID_ = "";
            this.details_ = null;
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.detailsBuilder_ = null;
            }
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.outputDeviceUID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SetVolumeMutedMessageProtobuf) {
                return mergeFrom((SetVolumeMutedMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setDetails(RequestDetailsProtobuf.Builder builder) {
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 == null) {
                this.details_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeFrom(SetVolumeMutedMessageProtobuf setVolumeMutedMessageProtobuf) {
            if (setVolumeMutedMessageProtobuf == SetVolumeMutedMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (setVolumeMutedMessageProtobuf.hasIsMuted()) {
                setIsMuted(setVolumeMutedMessageProtobuf.getIsMuted());
            }
            if (setVolumeMutedMessageProtobuf.hasOutputDeviceUID()) {
                this.outputDeviceUID_ = setVolumeMutedMessageProtobuf.outputDeviceUID_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (setVolumeMutedMessageProtobuf.hasDetails()) {
                mergeDetails(setVolumeMutedMessageProtobuf.getDetails());
            }
            mo30mergeUnknownFields(setVolumeMutedMessageProtobuf.getUnknownFields());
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
                            if (iF == 8) {
                                this.isMuted_ = abstractC4892i.l();
                                this.bitField0_ |= 1;
                            } else if (iF == 18) {
                                this.outputDeviceUID_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF != 26) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                abstractC4892i.w(getDetailsFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 4;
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

    public /* synthetic */ SetVolumeMutedMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SetVolumeMutedMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRVolumeMessageProto.internal_static_SetVolumeMutedMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SetVolumeMutedMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SetVolumeMutedMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SetVolumeMutedMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SetVolumeMutedMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetVolumeMutedMessageProtobuf)) {
            return super.equals(obj);
        }
        SetVolumeMutedMessageProtobuf setVolumeMutedMessageProtobuf = (SetVolumeMutedMessageProtobuf) obj;
        if (hasIsMuted() != setVolumeMutedMessageProtobuf.hasIsMuted()) {
            return false;
        }
        if ((hasIsMuted() && getIsMuted() != setVolumeMutedMessageProtobuf.getIsMuted()) || hasOutputDeviceUID() != setVolumeMutedMessageProtobuf.hasOutputDeviceUID()) {
            return false;
        }
        if ((!hasOutputDeviceUID() || getOutputDeviceUID().equals(setVolumeMutedMessageProtobuf.getOutputDeviceUID())) && hasDetails() == setVolumeMutedMessageProtobuf.hasDetails()) {
            return (!hasDetails() || getDetails().equals(setVolumeMutedMessageProtobuf.getDetails())) && getUnknownFields().equals(setVolumeMutedMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
    public RequestDetailsProtobuf getDetails() {
        RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
        return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
    public RequestDetailsProtobufOrBuilder getDetailsOrBuilder() {
        RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
        return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
    public boolean getIsMuted() {
        return this.isMuted_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
    public String getOutputDeviceUID() {
        Object obj = this.outputDeviceUID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.outputDeviceUID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
    public AbstractC4890h getOutputDeviceUIDBytes() {
        Object obj = this.outputDeviceUID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.outputDeviceUID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SetVolumeMutedMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.bitField0_ & 1) != 0 ? AbstractC4896k.b(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iB += I.computeStringSize(2, this.outputDeviceUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iB += AbstractC4896k.o(3, getDetails());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iB;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
    public boolean hasDetails() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
    public boolean hasIsMuted() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufOrBuilder
    public boolean hasOutputDeviceUID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasIsMuted()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + K.b(getIsMuted());
        }
        if (hasOutputDeviceUID()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getOutputDeviceUID().hashCode();
        }
        if (hasDetails()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getDetails().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRVolumeMessageProto.internal_static_SetVolumeMutedMessageProtobuf_fieldAccessorTable;
        fVar.c(SetVolumeMutedMessageProtobuf.class, Builder.class);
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
        return new SetVolumeMutedMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.x(1, this.isMuted_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.outputDeviceUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.J(3, getDetails());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SetVolumeMutedMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.isMuted_ = false;
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SetVolumeMutedMessageProtobuf setVolumeMutedMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(setVolumeMutedMessageProtobuf);
    }

    public static SetVolumeMutedMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SetVolumeMutedMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SetVolumeMutedMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SetVolumeMutedMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SetVolumeMutedMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SetVolumeMutedMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SetVolumeMutedMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private SetVolumeMutedMessageProtobuf() {
        this.isMuted_ = false;
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.outputDeviceUID_ = "";
    }

    public static SetVolumeMutedMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SetVolumeMutedMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SetVolumeMutedMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static SetVolumeMutedMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SetVolumeMutedMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static SetVolumeMutedMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SetVolumeMutedMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SetVolumeMutedMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SetVolumeMutedMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
