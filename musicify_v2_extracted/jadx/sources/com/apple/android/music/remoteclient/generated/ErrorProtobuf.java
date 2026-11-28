package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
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
import com.google.protobuf.z0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorProtobuf extends I implements ErrorProtobufOrBuilder {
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
    public static final InterfaceC4912s0<ErrorProtobuf> PARSER = new AbstractC4880c<ErrorProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.ErrorProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public ErrorProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = ErrorProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements ErrorProtobufOrBuilder {
        private int bitField0_;
        private int code_;
        private Object domain_;
        private Object localizedDescription_;
        private Object localizedFailureReason_;
        private z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> underlyingErrorsBuilder_;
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
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            if (z0Var != null) {
                errorProtobuf.underlyingErrors_ = z0Var.g();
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

        public static final C4908q.b getDescriptor() {
            return MRErrorProto.internal_static_ErrorProtobuf_descriptor;
        }

        private z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> getUnderlyingErrorsFieldBuilder() {
            if (this.underlyingErrorsBuilder_ == null) {
                this.underlyingErrorsBuilder_ = new z0<>(this.underlyingErrors_, (this.bitField0_ & 16) != 0, getParentForChildren(), isClean());
                this.underlyingErrors_ = null;
            }
            return this.underlyingErrorsBuilder_;
        }

        public Builder addAllUnderlyingErrors(Iterable<? extends ErrorProtobuf> iterable) {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureUnderlyingErrorsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.underlyingErrors_);
            onChanged();
            return this;
        }

        public Builder addUnderlyingErrors(ErrorProtobuf errorProtobuf) {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            if (z0Var != null) {
                z0Var.f(errorProtobuf);
                return this;
            }
            errorProtobuf.getClass();
            ensureUnderlyingErrorsIsMutable();
            this.underlyingErrors_.add(errorProtobuf);
            onChanged();
            return this;
        }

        public Builder addUnderlyingErrorsBuilder() {
            return (Builder) getUnderlyingErrorsFieldBuilder().d(ErrorProtobuf.getDefaultInstance());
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
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            if (z0Var != null) {
                z0Var.h();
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRErrorProto.internal_static_ErrorProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public String getDomain() {
            Object obj = this.domain_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.domain_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public AbstractC4890h getDomainBytes() {
            Object obj = this.domain_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.domain_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public String getLocalizedDescription() {
            Object obj = this.localizedDescription_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.localizedDescription_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public AbstractC4890h getLocalizedDescriptionBytes() {
            Object obj = this.localizedDescription_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.localizedDescription_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public String getLocalizedFailureReason() {
            Object obj = this.localizedFailureReason_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.localizedFailureReason_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public AbstractC4890h getLocalizedFailureReasonBytes() {
            Object obj = this.localizedFailureReason_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.localizedFailureReason_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public ErrorProtobuf getUnderlyingErrors(int i10) {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            return z0Var == null ? this.underlyingErrors_.get(i10) : (ErrorProtobuf) z0Var.m(i10, false);
        }

        public Builder getUnderlyingErrorsBuilder(int i10) {
            return (Builder) getUnderlyingErrorsFieldBuilder().k(i10);
        }

        public List<Builder> getUnderlyingErrorsBuilderList() {
            return getUnderlyingErrorsFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public int getUnderlyingErrorsCount() {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            return z0Var == null ? this.underlyingErrors_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public List<ErrorProtobuf> getUnderlyingErrorsList() {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.underlyingErrors_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public ErrorProtobufOrBuilder getUnderlyingErrorsOrBuilder(int i10) {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            return z0Var == null ? this.underlyingErrors_.get(i10) : (ErrorProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public List<? extends ErrorProtobufOrBuilder> getUnderlyingErrorsOrBuilderList() {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.underlyingErrors_);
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

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRErrorProto.internal_static_ErrorProtobuf_fieldAccessorTable;
            fVar.c(ErrorProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder removeUnderlyingErrors(int i10) {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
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

        public Builder setDomainBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.domain_ = abstractC4890h;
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

        public Builder setLocalizedDescriptionBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.localizedDescription_ = abstractC4890h;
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

        public Builder setLocalizedFailureReasonBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.localizedFailureReason_ = abstractC4890h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setUnderlyingErrors(int i10, ErrorProtobuf errorProtobuf) {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, errorProtobuf);
                return this;
            }
            errorProtobuf.getClass();
            ensureUnderlyingErrorsIsMutable();
            this.underlyingErrors_.set(i10, errorProtobuf);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.domain_ = "";
            this.localizedDescription_ = "";
            this.localizedFailureReason_ = "";
            this.underlyingErrors_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public ErrorProtobuf build() {
            ErrorProtobuf errorProtobufBuildPartial = buildPartial();
            if (errorProtobufBuildPartial.isInitialized()) {
                return errorProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) errorProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public ErrorProtobuf buildPartial() {
            ErrorProtobuf errorProtobuf = new ErrorProtobuf(this);
            buildPartialRepeatedFields(errorProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(errorProtobuf);
            }
            onBuilt();
            return errorProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ErrorProtobuf getDefaultInstanceForType() {
            return ErrorProtobuf.getDefaultInstance();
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

        public Builder addUnderlyingErrorsBuilder(int i10) {
            return (Builder) getUnderlyingErrorsFieldBuilder().c(i10, ErrorProtobuf.getDefaultInstance());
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
            this.domain_ = "";
            this.code_ = 0;
            this.localizedDescription_ = "";
            this.localizedFailureReason_ = "";
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            if (z0Var == null) {
                this.underlyingErrors_ = Collections.EMPTY_LIST;
            } else {
                this.underlyingErrors_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -17;
            return this;
        }

        public Builder addUnderlyingErrors(int i10, ErrorProtobuf errorProtobuf) {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            if (z0Var == null) {
                errorProtobuf.getClass();
                ensureUnderlyingErrorsIsMutable();
                this.underlyingErrors_.add(i10, errorProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, errorProtobuf);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof ErrorProtobuf) {
                return mergeFrom((ErrorProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setUnderlyingErrors(int i10, Builder builder) {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            if (z0Var == null) {
                ensureUnderlyingErrorsIsMutable();
                this.underlyingErrors_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        private Builder(I.c cVar) {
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
                if (!this.underlyingErrorsBuilder_.f56488b.isEmpty()) {
                    this.underlyingErrorsBuilder_.b(errorProtobuf.underlyingErrors_);
                } else {
                    this.underlyingErrorsBuilder_.f56487a = null;
                    this.underlyingErrorsBuilder_ = null;
                    this.underlyingErrors_ = errorProtobuf.underlyingErrors_;
                    this.bitField0_ &= -17;
                    this.underlyingErrorsBuilder_ = I.alwaysUseFieldBuilders ? getUnderlyingErrorsFieldBuilder() : null;
                }
            }
            mo30mergeUnknownFields(errorProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addUnderlyingErrors(Builder builder) {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            if (z0Var == null) {
                ensureUnderlyingErrorsIsMutable();
                this.underlyingErrors_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addUnderlyingErrors(int i10, Builder builder) {
            z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
            if (z0Var == null) {
                ensureUnderlyingErrorsIsMutable();
                this.underlyingErrors_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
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
                                this.domain_ = abstractC4892i.m();
                                this.bitField0_ |= 1;
                            } else if (iF == 16) {
                                this.code_ = abstractC4892i.t();
                                this.bitField0_ |= 2;
                            } else if (iF == 26) {
                                this.localizedDescription_ = abstractC4892i.m();
                                this.bitField0_ |= 4;
                            } else if (iF == 34) {
                                this.localizedFailureReason_ = abstractC4892i.m();
                                this.bitField0_ |= 8;
                            } else if (iF != 42) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                ErrorProtobuf errorProtobuf = (ErrorProtobuf) abstractC4892i.v(ErrorProtobuf.PARSER, c4919x);
                                z0<ErrorProtobuf, Builder, ErrorProtobufOrBuilder> z0Var = this.underlyingErrorsBuilder_;
                                if (z0Var == null) {
                                    ensureUnderlyingErrorsIsMutable();
                                    this.underlyingErrors_.add(errorProtobuf);
                                } else {
                                    z0Var.f(errorProtobuf);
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

    public /* synthetic */ ErrorProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static ErrorProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRErrorProto.internal_static_ErrorProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ErrorProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ErrorProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ErrorProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<ErrorProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.domain_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public AbstractC4890h getDomainBytes() {
        Object obj = this.domain_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.domain_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public String getLocalizedDescription() {
        Object obj = this.localizedDescription_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.localizedDescription_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public AbstractC4890h getLocalizedDescriptionBytes() {
        Object obj = this.localizedDescription_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.localizedDescription_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public String getLocalizedFailureReason() {
        Object obj = this.localizedFailureReason_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.localizedFailureReason_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public AbstractC4890h getLocalizedFailureReasonBytes() {
        Object obj = this.localizedFailureReason_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.localizedFailureReason_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<ErrorProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.domain_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC4896k.k(2, this.code_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += I.computeStringSize(3, this.localizedDescription_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iComputeStringSize += I.computeStringSize(4, this.localizedFailureReason_);
        }
        for (int i11 = 0; i11 < this.underlyingErrors_.size(); i11++) {
            iComputeStringSize += AbstractC4896k.o(5, this.underlyingErrors_.get(i11));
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasDomain()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getDomain().hashCode();
        }
        if (hasCode()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getCode();
        }
        if (hasLocalizedDescription()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getLocalizedDescription().hashCode();
        }
        if (hasLocalizedFailureReason()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getLocalizedFailureReason().hashCode();
        }
        if (getUnderlyingErrorsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getUnderlyingErrorsList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRErrorProto.internal_static_ErrorProtobuf_fieldAccessorTable;
        fVar.c(ErrorProtobuf.class, Builder.class);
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
        return new ErrorProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.domain_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.H(2, this.code_);
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 3, this.localizedDescription_);
        }
        if ((this.bitField0_ & 8) != 0) {
            I.writeString(abstractC4896k, 4, this.localizedFailureReason_);
        }
        for (int i10 = 0; i10 < this.underlyingErrors_.size(); i10++) {
            abstractC4896k.J(5, this.underlyingErrors_.get(i10));
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private ErrorProtobuf(I.b<?> bVar) {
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

    public static ErrorProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static ErrorProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (ErrorProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static ErrorProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ErrorProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ErrorProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ErrorProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ErrorProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static ErrorProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (ErrorProtobuf) I.parseWithIOException(PARSER, inputStream);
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

    public static ErrorProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (ErrorProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static ErrorProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (ErrorProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static ErrorProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (ErrorProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
