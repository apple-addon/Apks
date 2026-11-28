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
public final class SetVolumeMessageProtobuf extends AbstractC17945I implements SetVolumeMessageProtobufOrBuilder {
    public static final int DETAILS_FIELD_NUMBER = 3;
    public static final int OUTPUTDEVICEUID_FIELD_NUMBER = 2;
    public static final int VOLUME_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private RequestDetailsProtobuf details_;
    private byte memoizedIsInitialized;
    private volatile Object outputDeviceUID_;
    private float volume_;
    private static final SetVolumeMessageProtobuf DEFAULT_INSTANCE = new SetVolumeMessageProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<SetVolumeMessageProtobuf> PARSER = new AbstractC17979c<SetVolumeMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public SetVolumeMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = SetVolumeMessageProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements SetVolumeMessageProtobufOrBuilder {
        private int bitField0_;
        private C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> detailsBuilder_;
        private RequestDetailsProtobuf details_;
        private Object outputDeviceUID_;
        private float volume_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SetVolumeMessageProtobuf setVolumeMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                setVolumeMessageProtobuf.volume_ = this.volume_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                setVolumeMessageProtobuf.outputDeviceUID_ = this.outputDeviceUID_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
                setVolumeMessageProtobuf.details_ = c17934c0 == null ? this.details_ : (RequestDetailsProtobuf) c17934c0.m23146b();
                i10 |= 4;
            }
            setVolumeMessageProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRVolumeMessageProto.internal_static_SetVolumeMessageProtobuf_descriptor;
        }

        private C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> getDetailsFieldBuilder() {
            if (this.detailsBuilder_ == null) {
                this.detailsBuilder_ = new C17934C0<>(getDetails(), getParentForChildren(), isClean());
                this.details_ = null;
            }
            return this.detailsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getDetailsFieldBuilder();
            }
        }

        public Builder clearDetails() {
            this.bitField0_ &= -5;
            this.details_ = null;
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.detailsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearOutputDeviceUID() {
            this.outputDeviceUID_ = SetVolumeMessageProtobuf.getDefaultInstance().getOutputDeviceUID();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearVolume() {
            this.bitField0_ &= -2;
            this.volume_ = 0.0f;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRVolumeMessageProto.internal_static_SetVolumeMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
        public RequestDetailsProtobuf getDetails() {
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                return (RequestDetailsProtobuf) c17934c0.m23149e();
            }
            RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
            return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
        }

        public RequestDetailsProtobuf.Builder getDetailsBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (RequestDetailsProtobuf.Builder) getDetailsFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
        public RequestDetailsProtobufOrBuilder getDetailsOrBuilder() {
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                return (RequestDetailsProtobufOrBuilder) c17934c0.m23150f();
            }
            RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
            return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
        public String getOutputDeviceUID() {
            Object obj = this.outputDeviceUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.outputDeviceUID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
        public AbstractC17989h getOutputDeviceUIDBytes() {
            Object obj = this.outputDeviceUID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.outputDeviceUID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
        public float getVolume() {
            return this.volume_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
        public boolean hasDetails() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
        public boolean hasOutputDeviceUID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
        public boolean hasVolume() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRVolumeMessageProto.internal_static_SetVolumeMessageProtobuf_fieldAccessorTable;
            fVar.m23256c(SetVolumeMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeDetails(RequestDetailsProtobuf requestDetailsProtobuf) {
            RequestDetailsProtobuf requestDetailsProtobuf2;
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(requestDetailsProtobuf);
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
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 == null) {
                requestDetailsProtobuf.getClass();
                this.details_ = requestDetailsProtobuf;
            } else {
                c17934c0.m23153i(requestDetailsProtobuf);
            }
            this.bitField0_ |= 4;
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

        public Builder setOutputDeviceUIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.outputDeviceUID_ = abstractC17989h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setVolume(float f10) {
            this.volume_ = f10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.outputDeviceUID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SetVolumeMessageProtobuf build() {
            SetVolumeMessageProtobuf setVolumeMessageProtobufBuildPartial = buildPartial();
            if (setVolumeMessageProtobufBuildPartial.isInitialized()) {
                return setVolumeMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) setVolumeMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SetVolumeMessageProtobuf buildPartial() {
            SetVolumeMessageProtobuf setVolumeMessageProtobuf = new SetVolumeMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(setVolumeMessageProtobuf);
            }
            onBuilt();
            return setVolumeMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SetVolumeMessageProtobuf getDefaultInstanceForType() {
            return SetVolumeMessageProtobuf.getDefaultInstance();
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
            this.volume_ = 0.0f;
            this.outputDeviceUID_ = "";
            this.details_ = null;
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.detailsBuilder_ = null;
            }
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.outputDeviceUID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof SetVolumeMessageProtobuf) {
                return mergeFrom((SetVolumeMessageProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setDetails(RequestDetailsProtobuf.Builder builder) {
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 == null) {
                this.details_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeFrom(SetVolumeMessageProtobuf setVolumeMessageProtobuf) {
            if (setVolumeMessageProtobuf == SetVolumeMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (setVolumeMessageProtobuf.hasVolume()) {
                setVolume(setVolumeMessageProtobuf.getVolume());
            }
            if (setVolumeMessageProtobuf.hasOutputDeviceUID()) {
                this.outputDeviceUID_ = setVolumeMessageProtobuf.outputDeviceUID_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (setVolumeMessageProtobuf.hasDetails()) {
                mergeDetails(setVolumeMessageProtobuf.getDetails());
            }
            mo32335mergeUnknownFields(setVolumeMessageProtobuf.getUnknownFields());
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
                            if (iMo23461F == 13) {
                                this.volume_ = abstractC17991i.mo23478r();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 18) {
                                this.outputDeviceUID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F != 26) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                abstractC17991i.mo23483w(getDetailsFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 4;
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

    public /* synthetic */ SetVolumeMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static SetVolumeMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRVolumeMessageProto.internal_static_SetVolumeMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SetVolumeMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SetVolumeMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SetVolumeMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<SetVolumeMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetVolumeMessageProtobuf)) {
            return super.equals(obj);
        }
        SetVolumeMessageProtobuf setVolumeMessageProtobuf = (SetVolumeMessageProtobuf) obj;
        if (hasVolume() != setVolumeMessageProtobuf.hasVolume()) {
            return false;
        }
        if ((hasVolume() && Float.floatToIntBits(getVolume()) != Float.floatToIntBits(setVolumeMessageProtobuf.getVolume())) || hasOutputDeviceUID() != setVolumeMessageProtobuf.hasOutputDeviceUID()) {
            return false;
        }
        if ((!hasOutputDeviceUID() || getOutputDeviceUID().equals(setVolumeMessageProtobuf.getOutputDeviceUID())) && hasDetails() == setVolumeMessageProtobuf.hasDetails()) {
            return (!hasDetails() || getDetails().equals(setVolumeMessageProtobuf.getDetails())) && getUnknownFields().equals(setVolumeMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
    public RequestDetailsProtobuf getDetails() {
        RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
        return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
    public RequestDetailsProtobufOrBuilder getDetailsOrBuilder() {
        RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
        return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
    public String getOutputDeviceUID() {
        Object obj = this.outputDeviceUID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.outputDeviceUID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
    public AbstractC17989h getOutputDeviceUIDBytes() {
        Object obj = this.outputDeviceUID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.outputDeviceUID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<SetVolumeMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23566i = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23566i(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23566i += AbstractC17945I.computeStringSize(2, this.outputDeviceUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23566i += AbstractC17995k.m23572o(3, getDetails());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23566i;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
    public float getVolume() {
        return this.volume_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
    public boolean hasDetails() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
    public boolean hasOutputDeviceUID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder
    public boolean hasVolume() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasVolume()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + Float.floatToIntBits(getVolume());
        }
        if (hasOutputDeviceUID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getOutputDeviceUID().hashCode();
        }
        if (hasDetails()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getDetails().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRVolumeMessageProto.internal_static_SetVolumeMessageProtobuf_fieldAccessorTable;
        fVar.m23256c(SetVolumeMessageProtobuf.class, Builder.class);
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
        return new SetVolumeMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.m23585G(this.volume_, 1);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.outputDeviceUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23588J(3, getDetails());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private SetVolumeMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.volume_ = 0.0f;
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SetVolumeMessageProtobuf setVolumeMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(setVolumeMessageProtobuf);
    }

    public static SetVolumeMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static SetVolumeMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SetVolumeMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static SetVolumeMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SetVolumeMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SetVolumeMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SetVolumeMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    private SetVolumeMessageProtobuf() {
        this.volume_ = 0.0f;
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.outputDeviceUID_ = "";
    }

    public static SetVolumeMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static SetVolumeMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SetVolumeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static SetVolumeMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SetVolumeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static SetVolumeMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (SetVolumeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static SetVolumeMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (SetVolumeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
