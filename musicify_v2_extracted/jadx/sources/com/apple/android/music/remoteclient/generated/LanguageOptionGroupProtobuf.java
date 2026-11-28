package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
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
import com.google.protobuf.z0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class LanguageOptionGroupProtobuf extends I implements LanguageOptionGroupProtobufOrBuilder {
    public static final int ALLOWEMPTYSELECTION_FIELD_NUMBER = 1;
    public static final int DEFAULTLANGUAGEOPTION_FIELD_NUMBER = 2;
    public static final int LANGUAGEOPTIONS_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private boolean allowEmptySelection_;
    private int bitField0_;
    private LanguageOptionProtobuf defaultLanguageOption_;
    private List<LanguageOptionProtobuf> languageOptions_;
    private byte memoizedIsInitialized;
    private static final LanguageOptionGroupProtobuf DEFAULT_INSTANCE = new LanguageOptionGroupProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<LanguageOptionGroupProtobuf> PARSER = new AbstractC4880c<LanguageOptionGroupProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public LanguageOptionGroupProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = LanguageOptionGroupProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements LanguageOptionGroupProtobufOrBuilder {
        private boolean allowEmptySelection_;
        private int bitField0_;
        private C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> defaultLanguageOptionBuilder_;
        private LanguageOptionProtobuf defaultLanguageOption_;
        private z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> languageOptionsBuilder_;
        private List<LanguageOptionProtobuf> languageOptions_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(LanguageOptionGroupProtobuf languageOptionGroupProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                languageOptionGroupProtobuf.allowEmptySelection_ = this.allowEmptySelection_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c10 = this.defaultLanguageOptionBuilder_;
                languageOptionGroupProtobuf.defaultLanguageOption_ = c10 == null ? this.defaultLanguageOption_ : (LanguageOptionProtobuf) c10.b();
                i10 |= 2;
            }
            languageOptionGroupProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(LanguageOptionGroupProtobuf languageOptionGroupProtobuf) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            if (z0Var != null) {
                languageOptionGroupProtobuf.languageOptions_ = z0Var.g();
                return;
            }
            if ((this.bitField0_ & 4) != 0) {
                this.languageOptions_ = Collections.unmodifiableList(this.languageOptions_);
                this.bitField0_ &= -5;
            }
            languageOptionGroupProtobuf.languageOptions_ = this.languageOptions_;
        }

        private void ensureLanguageOptionsIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.languageOptions_ = new ArrayList(this.languageOptions_);
                this.bitField0_ |= 4;
            }
        }

        private C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> getDefaultLanguageOptionFieldBuilder() {
            if (this.defaultLanguageOptionBuilder_ == null) {
                this.defaultLanguageOptionBuilder_ = new C0<>(getDefaultLanguageOption(), getParentForChildren(), isClean());
                this.defaultLanguageOption_ = null;
            }
            return this.defaultLanguageOptionBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRContentItemProto.internal_static_LanguageOptionGroupProtobuf_descriptor;
        }

        private z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> getLanguageOptionsFieldBuilder() {
            if (this.languageOptionsBuilder_ == null) {
                this.languageOptionsBuilder_ = new z0<>(this.languageOptions_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                this.languageOptions_ = null;
            }
            return this.languageOptionsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getDefaultLanguageOptionFieldBuilder();
                getLanguageOptionsFieldBuilder();
            }
        }

        public Builder addAllLanguageOptions(Iterable<? extends LanguageOptionProtobuf> iterable) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureLanguageOptionsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.languageOptions_);
            onChanged();
            return this;
        }

        public Builder addLanguageOptions(LanguageOptionProtobuf languageOptionProtobuf) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.f(languageOptionProtobuf);
                return this;
            }
            languageOptionProtobuf.getClass();
            ensureLanguageOptionsIsMutable();
            this.languageOptions_.add(languageOptionProtobuf);
            onChanged();
            return this;
        }

        public LanguageOptionProtobuf.Builder addLanguageOptionsBuilder() {
            return (LanguageOptionProtobuf.Builder) getLanguageOptionsFieldBuilder().d(LanguageOptionProtobuf.getDefaultInstance());
        }

        public Builder clearAllowEmptySelection() {
            this.bitField0_ &= -2;
            this.allowEmptySelection_ = false;
            onChanged();
            return this;
        }

        public Builder clearDefaultLanguageOption() {
            this.bitField0_ &= -3;
            this.defaultLanguageOption_ = null;
            C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c10 = this.defaultLanguageOptionBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.defaultLanguageOptionBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearLanguageOptions() {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.languageOptions_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public boolean getAllowEmptySelection() {
            return this.allowEmptySelection_;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public LanguageOptionProtobuf getDefaultLanguageOption() {
            C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c10 = this.defaultLanguageOptionBuilder_;
            if (c10 != null) {
                return (LanguageOptionProtobuf) c10.e();
            }
            LanguageOptionProtobuf languageOptionProtobuf = this.defaultLanguageOption_;
            return languageOptionProtobuf == null ? LanguageOptionProtobuf.getDefaultInstance() : languageOptionProtobuf;
        }

        public LanguageOptionProtobuf.Builder getDefaultLanguageOptionBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (LanguageOptionProtobuf.Builder) getDefaultLanguageOptionFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public LanguageOptionProtobufOrBuilder getDefaultLanguageOptionOrBuilder() {
            C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c10 = this.defaultLanguageOptionBuilder_;
            if (c10 != null) {
                return (LanguageOptionProtobufOrBuilder) c10.f();
            }
            LanguageOptionProtobuf languageOptionProtobuf = this.defaultLanguageOption_;
            return languageOptionProtobuf == null ? LanguageOptionProtobuf.getDefaultInstance() : languageOptionProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_LanguageOptionGroupProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public LanguageOptionProtobuf getLanguageOptions(int i10) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            return z0Var == null ? this.languageOptions_.get(i10) : (LanguageOptionProtobuf) z0Var.m(i10, false);
        }

        public LanguageOptionProtobuf.Builder getLanguageOptionsBuilder(int i10) {
            return (LanguageOptionProtobuf.Builder) getLanguageOptionsFieldBuilder().k(i10);
        }

        public List<LanguageOptionProtobuf.Builder> getLanguageOptionsBuilderList() {
            return getLanguageOptionsFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public int getLanguageOptionsCount() {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            return z0Var == null ? this.languageOptions_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public List<LanguageOptionProtobuf> getLanguageOptionsList() {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.languageOptions_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public LanguageOptionProtobufOrBuilder getLanguageOptionsOrBuilder(int i10) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            return z0Var == null ? this.languageOptions_.get(i10) : (LanguageOptionProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public List<? extends LanguageOptionProtobufOrBuilder> getLanguageOptionsOrBuilderList() {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.languageOptions_);
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public boolean hasAllowEmptySelection() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public boolean hasDefaultLanguageOption() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRContentItemProto.internal_static_LanguageOptionGroupProtobuf_fieldAccessorTable;
            fVar.c(LanguageOptionGroupProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeDefaultLanguageOption(LanguageOptionProtobuf languageOptionProtobuf) {
            LanguageOptionProtobuf languageOptionProtobuf2;
            C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c10 = this.defaultLanguageOptionBuilder_;
            if (c10 != null) {
                c10.g(languageOptionProtobuf);
            } else if ((this.bitField0_ & 2) == 0 || (languageOptionProtobuf2 = this.defaultLanguageOption_) == null || languageOptionProtobuf2 == LanguageOptionProtobuf.getDefaultInstance()) {
                this.defaultLanguageOption_ = languageOptionProtobuf;
            } else {
                getDefaultLanguageOptionBuilder().mergeFrom(languageOptionProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder removeLanguageOptions(int i10) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureLanguageOptionsIsMutable();
            this.languageOptions_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setAllowEmptySelection(boolean z10) {
            this.allowEmptySelection_ = z10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setDefaultLanguageOption(LanguageOptionProtobuf languageOptionProtobuf) {
            C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c10 = this.defaultLanguageOptionBuilder_;
            if (c10 == null) {
                languageOptionProtobuf.getClass();
                this.defaultLanguageOption_ = languageOptionProtobuf;
            } else {
                c10.i(languageOptionProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setLanguageOptions(int i10, LanguageOptionProtobuf languageOptionProtobuf) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, languageOptionProtobuf);
                return this;
            }
            languageOptionProtobuf.getClass();
            ensureLanguageOptionsIsMutable();
            this.languageOptions_.set(i10, languageOptionProtobuf);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.languageOptions_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public LanguageOptionGroupProtobuf build() {
            LanguageOptionGroupProtobuf languageOptionGroupProtobufBuildPartial = buildPartial();
            if (languageOptionGroupProtobufBuildPartial.isInitialized()) {
                return languageOptionGroupProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) languageOptionGroupProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public LanguageOptionGroupProtobuf buildPartial() {
            LanguageOptionGroupProtobuf languageOptionGroupProtobuf = new LanguageOptionGroupProtobuf(this);
            buildPartialRepeatedFields(languageOptionGroupProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(languageOptionGroupProtobuf);
            }
            onBuilt();
            return languageOptionGroupProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public LanguageOptionGroupProtobuf getDefaultInstanceForType() {
            return LanguageOptionGroupProtobuf.getDefaultInstance();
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

        public LanguageOptionProtobuf.Builder addLanguageOptionsBuilder(int i10) {
            return (LanguageOptionProtobuf.Builder) getLanguageOptionsFieldBuilder().c(i10, LanguageOptionProtobuf.getDefaultInstance());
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
            this.allowEmptySelection_ = false;
            this.defaultLanguageOption_ = null;
            C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c10 = this.defaultLanguageOptionBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.defaultLanguageOptionBuilder_ = null;
            }
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            if (z0Var == null) {
                this.languageOptions_ = Collections.EMPTY_LIST;
            } else {
                this.languageOptions_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -5;
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.languageOptions_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        public Builder addLanguageOptions(int i10, LanguageOptionProtobuf languageOptionProtobuf) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            if (z0Var == null) {
                languageOptionProtobuf.getClass();
                ensureLanguageOptionsIsMutable();
                this.languageOptions_.add(i10, languageOptionProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, languageOptionProtobuf);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof LanguageOptionGroupProtobuf) {
                return mergeFrom((LanguageOptionGroupProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setDefaultLanguageOption(LanguageOptionProtobuf.Builder builder) {
            C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c10 = this.defaultLanguageOptionBuilder_;
            if (c10 == null) {
                this.defaultLanguageOption_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setLanguageOptions(int i10, LanguageOptionProtobuf.Builder builder) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            if (z0Var == null) {
                ensureLanguageOptionsIsMutable();
                this.languageOptions_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder mergeFrom(LanguageOptionGroupProtobuf languageOptionGroupProtobuf) {
            if (languageOptionGroupProtobuf == LanguageOptionGroupProtobuf.getDefaultInstance()) {
                return this;
            }
            if (languageOptionGroupProtobuf.hasAllowEmptySelection()) {
                setAllowEmptySelection(languageOptionGroupProtobuf.getAllowEmptySelection());
            }
            if (languageOptionGroupProtobuf.hasDefaultLanguageOption()) {
                mergeDefaultLanguageOption(languageOptionGroupProtobuf.getDefaultLanguageOption());
            }
            if (this.languageOptionsBuilder_ == null) {
                if (!languageOptionGroupProtobuf.languageOptions_.isEmpty()) {
                    if (this.languageOptions_.isEmpty()) {
                        this.languageOptions_ = languageOptionGroupProtobuf.languageOptions_;
                        this.bitField0_ &= -5;
                    } else {
                        ensureLanguageOptionsIsMutable();
                        this.languageOptions_.addAll(languageOptionGroupProtobuf.languageOptions_);
                    }
                    onChanged();
                }
            } else if (!languageOptionGroupProtobuf.languageOptions_.isEmpty()) {
                if (!this.languageOptionsBuilder_.f56488b.isEmpty()) {
                    this.languageOptionsBuilder_.b(languageOptionGroupProtobuf.languageOptions_);
                } else {
                    this.languageOptionsBuilder_.f56487a = null;
                    this.languageOptionsBuilder_ = null;
                    this.languageOptions_ = languageOptionGroupProtobuf.languageOptions_;
                    this.bitField0_ &= -5;
                    this.languageOptionsBuilder_ = I.alwaysUseFieldBuilders ? getLanguageOptionsFieldBuilder() : null;
                }
            }
            mo30mergeUnknownFields(languageOptionGroupProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addLanguageOptions(LanguageOptionProtobuf.Builder builder) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            if (z0Var == null) {
                ensureLanguageOptionsIsMutable();
                this.languageOptions_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addLanguageOptions(int i10, LanguageOptionProtobuf.Builder builder) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
            if (z0Var == null) {
                ensureLanguageOptionsIsMutable();
                this.languageOptions_.add(i10, builder.build());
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
                            if (iF == 8) {
                                this.allowEmptySelection_ = abstractC4892i.l();
                                this.bitField0_ |= 1;
                            } else if (iF == 18) {
                                abstractC4892i.w(getDefaultLanguageOptionFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 2;
                            } else if (iF != 26) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                LanguageOptionProtobuf languageOptionProtobuf = (LanguageOptionProtobuf) abstractC4892i.v(LanguageOptionProtobuf.PARSER, c4919x);
                                z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.languageOptionsBuilder_;
                                if (z0Var == null) {
                                    ensureLanguageOptionsIsMutable();
                                    this.languageOptions_.add(languageOptionProtobuf);
                                } else {
                                    z0Var.f(languageOptionProtobuf);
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

    public /* synthetic */ LanguageOptionGroupProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static LanguageOptionGroupProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRContentItemProto.internal_static_LanguageOptionGroupProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LanguageOptionGroupProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LanguageOptionGroupProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LanguageOptionGroupProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<LanguageOptionGroupProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LanguageOptionGroupProtobuf)) {
            return super.equals(obj);
        }
        LanguageOptionGroupProtobuf languageOptionGroupProtobuf = (LanguageOptionGroupProtobuf) obj;
        if (hasAllowEmptySelection() != languageOptionGroupProtobuf.hasAllowEmptySelection()) {
            return false;
        }
        if ((!hasAllowEmptySelection() || getAllowEmptySelection() == languageOptionGroupProtobuf.getAllowEmptySelection()) && hasDefaultLanguageOption() == languageOptionGroupProtobuf.hasDefaultLanguageOption()) {
            return (!hasDefaultLanguageOption() || getDefaultLanguageOption().equals(languageOptionGroupProtobuf.getDefaultLanguageOption())) && getLanguageOptionsList().equals(languageOptionGroupProtobuf.getLanguageOptionsList()) && getUnknownFields().equals(languageOptionGroupProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
    public boolean getAllowEmptySelection() {
        return this.allowEmptySelection_;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
    public LanguageOptionProtobuf getDefaultLanguageOption() {
        LanguageOptionProtobuf languageOptionProtobuf = this.defaultLanguageOption_;
        return languageOptionProtobuf == null ? LanguageOptionProtobuf.getDefaultInstance() : languageOptionProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
    public LanguageOptionProtobufOrBuilder getDefaultLanguageOptionOrBuilder() {
        LanguageOptionProtobuf languageOptionProtobuf = this.defaultLanguageOption_;
        return languageOptionProtobuf == null ? LanguageOptionProtobuf.getDefaultInstance() : languageOptionProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
    public LanguageOptionProtobuf getLanguageOptions(int i10) {
        return this.languageOptions_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
    public int getLanguageOptionsCount() {
        return this.languageOptions_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
    public List<LanguageOptionProtobuf> getLanguageOptionsList() {
        return this.languageOptions_;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
    public LanguageOptionProtobufOrBuilder getLanguageOptionsOrBuilder(int i10) {
        return this.languageOptions_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
    public List<? extends LanguageOptionProtobufOrBuilder> getLanguageOptionsOrBuilderList() {
        return this.languageOptions_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<LanguageOptionGroupProtobuf> getParserForType() {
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
            iB += AbstractC4896k.o(2, getDefaultLanguageOption());
        }
        for (int i11 = 0; i11 < this.languageOptions_.size(); i11++) {
            iB += AbstractC4896k.o(3, this.languageOptions_.get(i11));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iB;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
    public boolean hasAllowEmptySelection() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
    public boolean hasDefaultLanguageOption() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasAllowEmptySelection()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + K.b(getAllowEmptySelection());
        }
        if (hasDefaultLanguageOption()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getDefaultLanguageOption().hashCode();
        }
        if (getLanguageOptionsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getLanguageOptionsList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRContentItemProto.internal_static_LanguageOptionGroupProtobuf_fieldAccessorTable;
        fVar.c(LanguageOptionGroupProtobuf.class, Builder.class);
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
        return new LanguageOptionGroupProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.x(1, this.allowEmptySelection_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.J(2, getDefaultLanguageOption());
        }
        for (int i10 = 0; i10 < this.languageOptions_.size(); i10++) {
            abstractC4896k.J(3, this.languageOptions_.get(i10));
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private LanguageOptionGroupProtobuf(I.b<?> bVar) {
        super(bVar);
        this.allowEmptySelection_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(LanguageOptionGroupProtobuf languageOptionGroupProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(languageOptionGroupProtobuf);
    }

    public static LanguageOptionGroupProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static LanguageOptionGroupProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (LanguageOptionGroupProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static LanguageOptionGroupProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public LanguageOptionGroupProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static LanguageOptionGroupProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private LanguageOptionGroupProtobuf() {
        this.allowEmptySelection_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.languageOptions_ = Collections.EMPTY_LIST;
    }

    public static LanguageOptionGroupProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static LanguageOptionGroupProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static LanguageOptionGroupProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (LanguageOptionGroupProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static LanguageOptionGroupProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (LanguageOptionGroupProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static LanguageOptionGroupProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (LanguageOptionGroupProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static LanguageOptionGroupProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (LanguageOptionGroupProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
