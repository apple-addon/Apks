package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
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
public final class LanguageOptionGroupProtobuf extends AbstractC17945I implements LanguageOptionGroupProtobufOrBuilder {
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
    public static final InterfaceC18012s0<LanguageOptionGroupProtobuf> PARSER = new AbstractC17979c<LanguageOptionGroupProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public LanguageOptionGroupProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = LanguageOptionGroupProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements LanguageOptionGroupProtobufOrBuilder {
        private boolean allowEmptySelection_;
        private int bitField0_;
        private C17934C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> defaultLanguageOptionBuilder_;
        private LanguageOptionProtobuf defaultLanguageOption_;
        private C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> languageOptionsBuilder_;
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
                C17934C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c17934c0 = this.defaultLanguageOptionBuilder_;
                languageOptionGroupProtobuf.defaultLanguageOption_ = c17934c0 == null ? this.defaultLanguageOption_ : (LanguageOptionProtobuf) c17934c0.m23146b();
                i10 |= 2;
            }
            languageOptionGroupProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(LanguageOptionGroupProtobuf languageOptionGroupProtobuf) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            if (c18026z0 != null) {
                languageOptionGroupProtobuf.languageOptions_ = c18026z0.m23998g();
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

        private C17934C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> getDefaultLanguageOptionFieldBuilder() {
            if (this.defaultLanguageOptionBuilder_ == null) {
                this.defaultLanguageOptionBuilder_ = new C17934C0<>(getDefaultLanguageOption(), getParentForChildren(), isClean());
                this.defaultLanguageOption_ = null;
            }
            return this.defaultLanguageOptionBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRContentItemProto.internal_static_LanguageOptionGroupProtobuf_descriptor;
        }

        private C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> getLanguageOptionsFieldBuilder() {
            if (this.languageOptionsBuilder_ == null) {
                this.languageOptionsBuilder_ = new C18026z0<>(this.languageOptions_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                this.languageOptions_ = null;
            }
            return this.languageOptionsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getDefaultLanguageOptionFieldBuilder();
                getLanguageOptionsFieldBuilder();
            }
        }

        public Builder addAllLanguageOptions(Iterable<? extends LanguageOptionProtobuf> iterable) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureLanguageOptionsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.languageOptions_);
            onChanged();
            return this;
        }

        public Builder addLanguageOptions(LanguageOptionProtobuf languageOptionProtobuf) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(languageOptionProtobuf);
                return this;
            }
            languageOptionProtobuf.getClass();
            ensureLanguageOptionsIsMutable();
            this.languageOptions_.add(languageOptionProtobuf);
            onChanged();
            return this;
        }

        public LanguageOptionProtobuf.Builder addLanguageOptionsBuilder() {
            return (LanguageOptionProtobuf.Builder) getLanguageOptionsFieldBuilder().m23995d(LanguageOptionProtobuf.getDefaultInstance());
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
            C17934C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c17934c0 = this.defaultLanguageOptionBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.defaultLanguageOptionBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearLanguageOptions() {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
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
            C17934C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c17934c0 = this.defaultLanguageOptionBuilder_;
            if (c17934c0 != null) {
                return (LanguageOptionProtobuf) c17934c0.m23149e();
            }
            LanguageOptionProtobuf languageOptionProtobuf = this.defaultLanguageOption_;
            return languageOptionProtobuf == null ? LanguageOptionProtobuf.getDefaultInstance() : languageOptionProtobuf;
        }

        public LanguageOptionProtobuf.Builder getDefaultLanguageOptionBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (LanguageOptionProtobuf.Builder) getDefaultLanguageOptionFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public LanguageOptionProtobufOrBuilder getDefaultLanguageOptionOrBuilder() {
            C17934C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c17934c0 = this.defaultLanguageOptionBuilder_;
            if (c17934c0 != null) {
                return (LanguageOptionProtobufOrBuilder) c17934c0.m23150f();
            }
            LanguageOptionProtobuf languageOptionProtobuf = this.defaultLanguageOption_;
            return languageOptionProtobuf == null ? LanguageOptionProtobuf.getDefaultInstance() : languageOptionProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_LanguageOptionGroupProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public LanguageOptionProtobuf getLanguageOptions(int i10) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            return c18026z0 == null ? this.languageOptions_.get(i10) : (LanguageOptionProtobuf) c18026z0.m24004m(i10, false);
        }

        public LanguageOptionProtobuf.Builder getLanguageOptionsBuilder(int i10) {
            return (LanguageOptionProtobuf.Builder) getLanguageOptionsFieldBuilder().m24002k(i10);
        }

        public List<LanguageOptionProtobuf.Builder> getLanguageOptionsBuilderList() {
            return getLanguageOptionsFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public int getLanguageOptionsCount() {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            return c18026z0 == null ? this.languageOptions_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public List<LanguageOptionProtobuf> getLanguageOptionsList() {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.languageOptions_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public LanguageOptionProtobufOrBuilder getLanguageOptionsOrBuilder(int i10) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            return c18026z0 == null ? this.languageOptions_.get(i10) : (LanguageOptionProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public List<? extends LanguageOptionProtobufOrBuilder> getLanguageOptionsOrBuilderList() {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.languageOptions_);
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public boolean hasAllowEmptySelection() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder
        public boolean hasDefaultLanguageOption() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRContentItemProto.internal_static_LanguageOptionGroupProtobuf_fieldAccessorTable;
            fVar.m23256c(LanguageOptionGroupProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeDefaultLanguageOption(LanguageOptionProtobuf languageOptionProtobuf) {
            LanguageOptionProtobuf languageOptionProtobuf2;
            C17934C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c17934c0 = this.defaultLanguageOptionBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(languageOptionProtobuf);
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
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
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
            C17934C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c17934c0 = this.defaultLanguageOptionBuilder_;
            if (c17934c0 == null) {
                languageOptionProtobuf.getClass();
                this.defaultLanguageOption_ = languageOptionProtobuf;
            } else {
                c17934c0.m23153i(languageOptionProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setLanguageOptions(int i10, LanguageOptionProtobuf languageOptionProtobuf) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, languageOptionProtobuf);
                return this;
            }
            languageOptionProtobuf.getClass();
            ensureLanguageOptionsIsMutable();
            this.languageOptions_.set(i10, languageOptionProtobuf);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.languageOptions_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public LanguageOptionGroupProtobuf build() {
            LanguageOptionGroupProtobuf languageOptionGroupProtobufBuildPartial = buildPartial();
            if (languageOptionGroupProtobufBuildPartial.isInitialized()) {
                return languageOptionGroupProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) languageOptionGroupProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public LanguageOptionGroupProtobuf buildPartial() {
            LanguageOptionGroupProtobuf languageOptionGroupProtobuf = new LanguageOptionGroupProtobuf(this);
            buildPartialRepeatedFields(languageOptionGroupProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(languageOptionGroupProtobuf);
            }
            onBuilt();
            return languageOptionGroupProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public LanguageOptionGroupProtobuf getDefaultInstanceForType() {
            return LanguageOptionGroupProtobuf.getDefaultInstance();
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

        public LanguageOptionProtobuf.Builder addLanguageOptionsBuilder(int i10) {
            return (LanguageOptionProtobuf.Builder) getLanguageOptionsFieldBuilder().m23994c(i10, LanguageOptionProtobuf.getDefaultInstance());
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
            this.allowEmptySelection_ = false;
            this.defaultLanguageOption_ = null;
            C17934C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c17934c0 = this.defaultLanguageOptionBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.defaultLanguageOptionBuilder_ = null;
            }
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            if (c18026z0 == null) {
                this.languageOptions_ = Collections.EMPTY_LIST;
            } else {
                this.languageOptions_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -5;
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.languageOptions_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        public Builder addLanguageOptions(int i10, LanguageOptionProtobuf languageOptionProtobuf) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            if (c18026z0 == null) {
                languageOptionProtobuf.getClass();
                ensureLanguageOptionsIsMutable();
                this.languageOptions_.add(i10, languageOptionProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, languageOptionProtobuf);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof LanguageOptionGroupProtobuf) {
                return mergeFrom((LanguageOptionGroupProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setDefaultLanguageOption(LanguageOptionProtobuf.Builder builder) {
            C17934C0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c17934c0 = this.defaultLanguageOptionBuilder_;
            if (c17934c0 == null) {
                this.defaultLanguageOption_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setLanguageOptions(int i10, LanguageOptionProtobuf.Builder builder) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            if (c18026z0 == null) {
                ensureLanguageOptionsIsMutable();
                this.languageOptions_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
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
                if (!this.languageOptionsBuilder_.f57985b.isEmpty()) {
                    this.languageOptionsBuilder_.m23993b(languageOptionGroupProtobuf.languageOptions_);
                } else {
                    this.languageOptionsBuilder_.f57984a = null;
                    this.languageOptionsBuilder_ = null;
                    this.languageOptions_ = languageOptionGroupProtobuf.languageOptions_;
                    this.bitField0_ &= -5;
                    this.languageOptionsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getLanguageOptionsFieldBuilder() : null;
                }
            }
            mo32335mergeUnknownFields(languageOptionGroupProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addLanguageOptions(LanguageOptionProtobuf.Builder builder) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            if (c18026z0 == null) {
                ensureLanguageOptionsIsMutable();
                this.languageOptions_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addLanguageOptions(int i10, LanguageOptionProtobuf.Builder builder) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
            if (c18026z0 == null) {
                ensureLanguageOptionsIsMutable();
                this.languageOptions_.add(i10, builder.build());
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
                            if (iMo23461F == 8) {
                                this.allowEmptySelection_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 18) {
                                abstractC17991i.mo23483w(getDefaultLanguageOptionFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 2;
                            } else if (iMo23461F != 26) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                LanguageOptionProtobuf languageOptionProtobuf = (LanguageOptionProtobuf) abstractC17991i.mo23482v(LanguageOptionProtobuf.PARSER, c18021x);
                                C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.languageOptionsBuilder_;
                                if (c18026z0 == null) {
                                    ensureLanguageOptionsIsMutable();
                                    this.languageOptions_.add(languageOptionProtobuf);
                                } else {
                                    c18026z0.m23997f(languageOptionProtobuf);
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

    public /* synthetic */ LanguageOptionGroupProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static LanguageOptionGroupProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRContentItemProto.internal_static_LanguageOptionGroupProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LanguageOptionGroupProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LanguageOptionGroupProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LanguageOptionGroupProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<LanguageOptionGroupProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<LanguageOptionGroupProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23559b = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23559b(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23559b += AbstractC17995k.m23572o(2, getDefaultLanguageOption());
        }
        for (int i11 = 0; i11 < this.languageOptions_.size(); i11++) {
            iM23559b += AbstractC17995k.m23572o(3, this.languageOptions_.get(i11));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23559b;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasAllowEmptySelection()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + C17949K.m23277b(getAllowEmptySelection());
        }
        if (hasDefaultLanguageOption()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getDefaultLanguageOption().hashCode();
        }
        if (getLanguageOptionsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getLanguageOptionsList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRContentItemProto.internal_static_LanguageOptionGroupProtobuf_fieldAccessorTable;
        fVar.m23256c(LanguageOptionGroupProtobuf.class, Builder.class);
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
        return new LanguageOptionGroupProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23602x(1, this.allowEmptySelection_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23588J(2, getDefaultLanguageOption());
        }
        for (int i10 = 0; i10 < this.languageOptions_.size(); i10++) {
            abstractC17995k.mo23588J(3, this.languageOptions_.get(i10));
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private LanguageOptionGroupProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.allowEmptySelection_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(LanguageOptionGroupProtobuf languageOptionGroupProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(languageOptionGroupProtobuf);
    }

    public static LanguageOptionGroupProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static LanguageOptionGroupProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (LanguageOptionGroupProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static LanguageOptionGroupProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public LanguageOptionGroupProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static LanguageOptionGroupProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private LanguageOptionGroupProtobuf() {
        this.allowEmptySelection_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.languageOptions_ = Collections.EMPTY_LIST;
    }

    public static LanguageOptionGroupProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static LanguageOptionGroupProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static LanguageOptionGroupProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (LanguageOptionGroupProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static LanguageOptionGroupProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (LanguageOptionGroupProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static LanguageOptionGroupProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (LanguageOptionGroupProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static LanguageOptionGroupProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (LanguageOptionGroupProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
