package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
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
import com.google.protobuf.C18026z0;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorProtobuf extends AbstractC17945I implements ErrorProtobufOrBuilder {
    public static final int CODE_FIELD_NUMBER = 2;
    public static final int DOMAIN_FIELD_NUMBER = 1;
    public static final int LOCALIZEDDESCRIPTION_FIELD_NUMBER = 3;
    public static final int LOCALIZEDFAILUREREASON_FIELD_NUMBER = 4;
    public static final int UNDERLYINGERRORS_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private int code_;
    private volatile Object domain_;
    private volatile Object localizedDescription_;
    private volatile Object localizedFailureReason_;
    private byte memoizedIsInitialized;
    private List<ErrorProtobuf> underlyingErrors_;
    private static final ErrorProtobuf DEFAULT_INSTANCE = new ErrorProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<ErrorProtobuf> PARSER = new AbstractC17979c<ErrorProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.ErrorProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public ErrorProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = ErrorProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements ErrorProtobufOrBuilder {
        private int bitField0_;
        private int code_;
        private Object domain_;
        private Object localizedDescription_;
        private Object localizedFailureReason_;
        private C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> underlyingErrorsBuilder_;
        private List<ErrorProtobuf> underlyingErrors_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(ErrorProtobuf errorProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                errorProtobuf.domain_ = this.domain_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                errorProtobuf.code_ = this.code_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                errorProtobuf.localizedDescription_ = this.localizedDescription_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                errorProtobuf.localizedFailureReason_ = this.localizedFailureReason_;
                i10 |= 8;
            }
            errorProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(ErrorProtobuf errorProtobuf) {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            if (c18026z0 != null) {
                errorProtobuf.underlyingErrors_ = c18026z0.m23998g();
                return;
            }
            if ((this.bitField0_ & 16) != 0) {
                this.underlyingErrors_ = Collections.unmodifiableList(this.underlyingErrors_);
                this.bitField0_ &= -17;
            }
            errorProtobuf.underlyingErrors_ = this.underlyingErrors_;
        }

        private void ensureUnderlyingErrorsIsMutable() {
            if ((this.bitField0_ & 16) == 0) {
                this.underlyingErrors_ = new ArrayList(this.underlyingErrors_);
                this.bitField0_ |= 16;
            }
        }

        public static final C18007q.b getDescriptor() {
            return MRErrorProto.internal_static_ErrorProtobuf_descriptor;
        }

        private C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> getUnderlyingErrorsFieldBuilder() {
            if (this.underlyingErrorsBuilder_ == null) {
                this.underlyingErrorsBuilder_ = new C18026z0<>(this.underlyingErrors_, (this.bitField0_ & 16) != 0, getParentForChildren(), isClean());
                this.underlyingErrors_ = null;
            }
            return this.underlyingErrorsBuilder_;
        }

        public Builder addAllUnderlyingErrors(Iterable<? extends ErrorProtobuf> iterable) {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureUnderlyingErrorsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.underlyingErrors_);
            onChanged();
            return this;
        }

        public Builder addUnderlyingErrors(ErrorProtobuf errorProtobuf) {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(errorProtobuf);
                return this;
            }
            errorProtobuf.getClass();
            ensureUnderlyingErrorsIsMutable();
            this.underlyingErrors_.add(errorProtobuf);
            onChanged();
            return this;
        }

        public Builder addUnderlyingErrorsBuilder() {
            return (Builder) getUnderlyingErrorsFieldBuilder().m23995d(ErrorProtobuf.getDefaultInstance());
        }

        public Builder clearCode() {
            this.bitField0_ &= -3;
            this.code_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDomain() {
            this.domain_ = ErrorProtobuf.getDefaultInstance().getDomain();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearLocalizedDescription() {
            this.localizedDescription_ = ErrorProtobuf.getDefaultInstance().getLocalizedDescription();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearLocalizedFailureReason() {
            this.localizedFailureReason_ = ErrorProtobuf.getDefaultInstance().getLocalizedFailureReason();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearUnderlyingErrors() {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.underlyingErrors_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public int getCode() {
            return this.code_;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRErrorProto.internal_static_ErrorProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public String getDomain() {
            Object obj = this.domain_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.domain_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public AbstractC17989h getDomainBytes() {
            Object obj = this.domain_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.domain_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public String getLocalizedDescription() {
            Object obj = this.localizedDescription_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.localizedDescription_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public AbstractC17989h getLocalizedDescriptionBytes() {
            Object obj = this.localizedDescription_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.localizedDescription_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public String getLocalizedFailureReason() {
            Object obj = this.localizedFailureReason_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.localizedFailureReason_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public AbstractC17989h getLocalizedFailureReasonBytes() {
            Object obj = this.localizedFailureReason_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.localizedFailureReason_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public ErrorProtobuf getUnderlyingErrors(int i10) {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            return c18026z0 == null ? this.underlyingErrors_.get(i10) : (ErrorProtobuf) c18026z0.m24004m(i10, false);
        }

        public Builder getUnderlyingErrorsBuilder(int i10) {
            return (Builder) getUnderlyingErrorsFieldBuilder().m24002k(i10);
        }

        public List<Builder> getUnderlyingErrorsBuilderList() {
            return getUnderlyingErrorsFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public int getUnderlyingErrorsCount() {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            return c18026z0 == null ? this.underlyingErrors_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public List<ErrorProtobuf> getUnderlyingErrorsList() {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.underlyingErrors_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public ErrorProtobufOrBuilder getUnderlyingErrorsOrBuilder(int i10) {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            return c18026z0 == null ? this.underlyingErrors_.get(i10) : (ErrorProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public List<? extends ErrorProtobufOrBuilder> getUnderlyingErrorsOrBuilderList() {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.underlyingErrors_);
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public boolean hasCode() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public boolean hasDomain() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public boolean hasLocalizedDescription() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public boolean hasLocalizedFailureReason() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRErrorProto.internal_static_ErrorProtobuf_fieldAccessorTable;
            fVar.m23256c(ErrorProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder removeUnderlyingErrors(int i10) {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureUnderlyingErrorsIsMutable();
            this.underlyingErrors_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setCode(int i10) {
            this.code_ = i10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDomain(String str) {
            str.getClass();
            this.domain_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setDomainBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.domain_ = abstractC17989h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setLocalizedDescription(String str) {
            str.getClass();
            this.localizedDescription_ = str;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setLocalizedDescriptionBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.localizedDescription_ = abstractC17989h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setLocalizedFailureReason(String str) {
            str.getClass();
            this.localizedFailureReason_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setLocalizedFailureReasonBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.localizedFailureReason_ = abstractC17989h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setUnderlyingErrors(int i10, ErrorProtobuf errorProtobuf) {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, errorProtobuf);
                return this;
            }
            errorProtobuf.getClass();
            ensureUnderlyingErrorsIsMutable();
            this.underlyingErrors_.set(i10, errorProtobuf);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.domain_ = "";
            this.localizedDescription_ = "";
            this.localizedFailureReason_ = "";
            this.underlyingErrors_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ErrorProtobuf build() {
            ErrorProtobuf errorProtobufBuildPartial = buildPartial();
            if (errorProtobufBuildPartial.isInitialized()) {
                return errorProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) errorProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ErrorProtobuf buildPartial() {
            ErrorProtobuf errorProtobuf = new ErrorProtobuf(this);
            buildPartialRepeatedFields(errorProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(errorProtobuf);
            }
            onBuilt();
            return errorProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ErrorProtobuf getDefaultInstanceForType() {
            return ErrorProtobuf.getDefaultInstance();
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

        public Builder addUnderlyingErrorsBuilder(int i10) {
            return (Builder) getUnderlyingErrorsFieldBuilder().m23994c(i10, ErrorProtobuf.getDefaultInstance());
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
            this.domain_ = "";
            this.code_ = 0;
            this.localizedDescription_ = "";
            this.localizedFailureReason_ = "";
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            if (c18026z0 == null) {
                this.underlyingErrors_ = Collections.EMPTY_LIST;
            } else {
                this.underlyingErrors_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -17;
            return this;
        }

        public Builder addUnderlyingErrors(int i10, ErrorProtobuf errorProtobuf) {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            if (c18026z0 == null) {
                errorProtobuf.getClass();
                ensureUnderlyingErrorsIsMutable();
                this.underlyingErrors_.add(i10, errorProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, errorProtobuf);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof ErrorProtobuf) {
                return mergeFrom((ErrorProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setUnderlyingErrors(int i10, Builder builder) {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            if (c18026z0 == null) {
                ensureUnderlyingErrorsIsMutable();
                this.underlyingErrors_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.domain_ = "";
            this.localizedDescription_ = "";
            this.localizedFailureReason_ = "";
            this.underlyingErrors_ = Collections.EMPTY_LIST;
        }

        public Builder mergeFrom(ErrorProtobuf errorProtobuf) {
            if (errorProtobuf == ErrorProtobuf.getDefaultInstance()) {
                return this;
            }
            if (errorProtobuf.hasDomain()) {
                this.domain_ = errorProtobuf.domain_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (errorProtobuf.hasCode()) {
                setCode(errorProtobuf.getCode());
            }
            if (errorProtobuf.hasLocalizedDescription()) {
                this.localizedDescription_ = errorProtobuf.localizedDescription_;
                this.bitField0_ |= 4;
                onChanged();
            }
            if (errorProtobuf.hasLocalizedFailureReason()) {
                this.localizedFailureReason_ = errorProtobuf.localizedFailureReason_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (this.underlyingErrorsBuilder_ == null) {
                if (!errorProtobuf.underlyingErrors_.isEmpty()) {
                    if (this.underlyingErrors_.isEmpty()) {
                        this.underlyingErrors_ = errorProtobuf.underlyingErrors_;
                        this.bitField0_ &= -17;
                    } else {
                        ensureUnderlyingErrorsIsMutable();
                        this.underlyingErrors_.addAll(errorProtobuf.underlyingErrors_);
                    }
                    onChanged();
                }
            } else if (!errorProtobuf.underlyingErrors_.isEmpty()) {
                if (!this.underlyingErrorsBuilder_.f57985b.isEmpty()) {
                    this.underlyingErrorsBuilder_.m23993b(errorProtobuf.underlyingErrors_);
                } else {
                    this.underlyingErrorsBuilder_.f57984a = null;
                    this.underlyingErrorsBuilder_ = null;
                    this.underlyingErrors_ = errorProtobuf.underlyingErrors_;
                    this.bitField0_ &= -17;
                    this.underlyingErrorsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getUnderlyingErrorsFieldBuilder() : null;
                }
            }
            mo32335mergeUnknownFields(errorProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addUnderlyingErrors(Builder builder) {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            if (c18026z0 == null) {
                ensureUnderlyingErrorsIsMutable();
                this.underlyingErrors_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addUnderlyingErrors(int i10, Builder builder) {
            C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
            if (c18026z0 == null) {
                ensureUnderlyingErrorsIsMutable();
                this.underlyingErrors_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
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
                                this.domain_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 16) {
                                this.code_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F == 26) {
                                this.localizedDescription_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 4;
                            } else if (iMo23461F == 34) {
                                this.localizedFailureReason_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8;
                            } else if (iMo23461F != 42) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                ErrorProtobuf errorProtobuf = (ErrorProtobuf) abstractC17991i.mo23482v(ErrorProtobuf.PARSER, c18021x);
                                C18026z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> c18026z0 = this.underlyingErrorsBuilder_;
                                if (c18026z0 == null) {
                                    ensureUnderlyingErrorsIsMutable();
                                    this.underlyingErrors_.add(errorProtobuf);
                                } else {
                                    c18026z0.m23997f(errorProtobuf);
                                }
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

    public /* synthetic */ ErrorProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static ErrorProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRErrorProto.internal_static_ErrorProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ErrorProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ErrorProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ErrorProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<ErrorProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ErrorProtobuf)) {
            return super.equals(obj);
        }
        ErrorProtobuf errorProtobuf = (ErrorProtobuf) obj;
        if (hasDomain() != errorProtobuf.hasDomain()) {
            return false;
        }
        if ((hasDomain() && !getDomain().equals(errorProtobuf.getDomain())) || hasCode() != errorProtobuf.hasCode()) {
            return false;
        }
        if ((hasCode() && getCode() != errorProtobuf.getCode()) || hasLocalizedDescription() != errorProtobuf.hasLocalizedDescription()) {
            return false;
        }
        if ((!hasLocalizedDescription() || getLocalizedDescription().equals(errorProtobuf.getLocalizedDescription())) && hasLocalizedFailureReason() == errorProtobuf.hasLocalizedFailureReason()) {
            return (!hasLocalizedFailureReason() || getLocalizedFailureReason().equals(errorProtobuf.getLocalizedFailureReason())) && getUnderlyingErrorsList().equals(errorProtobuf.getUnderlyingErrorsList()) && getUnknownFields().equals(errorProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public String getDomain() {
        Object obj = this.domain_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.domain_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public AbstractC17989h getDomainBytes() {
        Object obj = this.domain_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.domain_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public String getLocalizedDescription() {
        Object obj = this.localizedDescription_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.localizedDescription_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public AbstractC17989h getLocalizedDescriptionBytes() {
        Object obj = this.localizedDescription_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.localizedDescription_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public String getLocalizedFailureReason() {
        Object obj = this.localizedFailureReason_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.localizedFailureReason_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public AbstractC17989h getLocalizedFailureReasonBytes() {
        Object obj = this.localizedFailureReason_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.localizedFailureReason_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<ErrorProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.domain_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC17995k.m23568k(2, this.code_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(3, this.localizedDescription_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(4, this.localizedFailureReason_);
        }
        for (int i11 = 0; i11 < this.underlyingErrors_.size(); i11++) {
            iComputeStringSize += AbstractC17995k.m23572o(5, this.underlyingErrors_.get(i11));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public ErrorProtobuf getUnderlyingErrors(int i10) {
        return this.underlyingErrors_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public int getUnderlyingErrorsCount() {
        return this.underlyingErrors_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public List<ErrorProtobuf> getUnderlyingErrorsList() {
        return this.underlyingErrors_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public ErrorProtobufOrBuilder getUnderlyingErrorsOrBuilder(int i10) {
        return this.underlyingErrors_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public List<? extends ErrorProtobufOrBuilder> getUnderlyingErrorsOrBuilderList() {
        return this.underlyingErrors_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public boolean hasCode() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public boolean hasDomain() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public boolean hasLocalizedDescription() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public boolean hasLocalizedFailureReason() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasDomain()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getDomain().hashCode();
        }
        if (hasCode()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getCode();
        }
        if (hasLocalizedDescription()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getLocalizedDescription().hashCode();
        }
        if (hasLocalizedFailureReason()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getLocalizedFailureReason().hashCode();
        }
        if (getUnderlyingErrorsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getUnderlyingErrorsList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRErrorProto.internal_static_ErrorProtobuf_fieldAccessorTable;
        fVar.m23256c(ErrorProtobuf.class, Builder.class);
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
        return new ErrorProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 1, this.domain_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23586H(2, this.code_);
        }
        if ((this.bitField0_ & 4) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 3, this.localizedDescription_);
        }
        if ((this.bitField0_ & 8) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 4, this.localizedFailureReason_);
        }
        for (int i10 = 0; i10 < this.underlyingErrors_.size(); i10++) {
            abstractC17995k.mo23588J(5, this.underlyingErrors_.get(i10));
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private ErrorProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.domain_ = "";
        this.code_ = 0;
        this.localizedDescription_ = "";
        this.localizedFailureReason_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ErrorProtobuf errorProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(errorProtobuf);
    }

    public static ErrorProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static ErrorProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ErrorProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static ErrorProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ErrorProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ErrorProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ErrorProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ErrorProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static ErrorProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (ErrorProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    private ErrorProtobuf() {
        this.domain_ = "";
        this.code_ = 0;
        this.localizedDescription_ = "";
        this.localizedFailureReason_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.domain_ = "";
        this.localizedDescription_ = "";
        this.localizedFailureReason_ = "";
        this.underlyingErrors_ = Collections.EMPTY_LIST;
    }

    public static ErrorProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ErrorProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static ErrorProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (ErrorProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static ErrorProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (ErrorProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
