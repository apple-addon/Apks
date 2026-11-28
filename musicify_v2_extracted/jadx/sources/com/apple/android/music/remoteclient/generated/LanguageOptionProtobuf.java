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
import com.google.protobuf.P;
import com.google.protobuf.Q;
import com.google.protobuf.w0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class LanguageOptionProtobuf extends I implements LanguageOptionProtobufOrBuilder {
    public static final int CHARACTERISTICS_FIELD_NUMBER = 3;
    public static final int DISPLAYNAME_FIELD_NUMBER = 4;
    public static final int IDENTIFIER_FIELD_NUMBER = 5;
    public static final int LANGUAGETAG_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private Q characteristics_;
    private volatile Object displayName_;
    private volatile Object identifier_;
    private volatile Object languageTag_;
    private byte memoizedIsInitialized;
    private int type_;
    private static final LanguageOptionProtobuf DEFAULT_INSTANCE = new LanguageOptionProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<LanguageOptionProtobuf> PARSER = new AbstractC4880c<LanguageOptionProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public LanguageOptionProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = LanguageOptionProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements LanguageOptionProtobufOrBuilder {
        private int bitField0_;
        private Q characteristics_;
        private Object displayName_;
        private Object identifier_;
        private Object languageTag_;
        private int type_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(LanguageOptionProtobuf languageOptionProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                languageOptionProtobuf.type_ = this.type_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                languageOptionProtobuf.languageTag_ = this.languageTag_;
                i10 |= 2;
            }
            if ((i11 & 8) != 0) {
                languageOptionProtobuf.displayName_ = this.displayName_;
                i10 |= 4;
            }
            if ((i11 & 16) != 0) {
                languageOptionProtobuf.identifier_ = this.identifier_;
                i10 |= 8;
            }
            languageOptionProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(LanguageOptionProtobuf languageOptionProtobuf) {
            if ((this.bitField0_ & 4) != 0) {
                this.characteristics_ = this.characteristics_.o();
                this.bitField0_ &= -5;
            }
            languageOptionProtobuf.characteristics_ = this.characteristics_;
        }

        private void ensureCharacteristicsIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.characteristics_ = new P(this.characteristics_);
                this.bitField0_ |= 4;
            }
        }

        public static final C4908q.b getDescriptor() {
            return MRContentItemProto.internal_static_LanguageOptionProtobuf_descriptor;
        }

        public Builder addAllCharacteristics(Iterable<String> iterable) {
            ensureCharacteristicsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.characteristics_);
            onChanged();
            return this;
        }

        public Builder addCharacteristics(String str) {
            str.getClass();
            ensureCharacteristicsIsMutable();
            this.characteristics_.add(str);
            onChanged();
            return this;
        }

        public Builder addCharacteristicsBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureCharacteristicsIsMutable();
            this.characteristics_.G(abstractC4890h);
            onChanged();
            return this;
        }

        public Builder clearCharacteristics() {
            this.characteristics_ = P.f55801c;
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearDisplayName() {
            this.displayName_ = LanguageOptionProtobuf.getDefaultInstance().getDisplayName();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearIdentifier() {
            this.identifier_ = LanguageOptionProtobuf.getDefaultInstance().getIdentifier();
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        public Builder clearLanguageTag() {
            this.languageTag_ = LanguageOptionProtobuf.getDefaultInstance().getLanguageTag();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= -2;
            this.type_ = 0;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public String getCharacteristics(int i10) {
            return this.characteristics_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public AbstractC4890h getCharacteristicsBytes(int i10) {
            return this.characteristics_.t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public int getCharacteristicsCount() {
            return this.characteristics_.size();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_LanguageOptionProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.displayName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public AbstractC4890h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.displayName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public String getIdentifier() {
            Object obj = this.identifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.identifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public AbstractC4890h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.identifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public String getLanguageTag() {
            Object obj = this.languageTag_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.languageTag_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public AbstractC4890h getLanguageTagBytes() {
            Object obj = this.languageTag_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.languageTag_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public int getType() {
            return this.type_;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public boolean hasDisplayName() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public boolean hasIdentifier() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public boolean hasLanguageTag() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public boolean hasType() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRContentItemProto.internal_static_LanguageOptionProtobuf_fieldAccessorTable;
            fVar.c(LanguageOptionProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setCharacteristics(int i10, String str) {
            str.getClass();
            ensureCharacteristicsIsMutable();
            this.characteristics_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setDisplayName(String str) {
            str.getClass();
            this.displayName_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setDisplayNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.displayName_ = abstractC4890h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setIdentifier(String str) {
            str.getClass();
            this.identifier_ = str;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.identifier_ = abstractC4890h;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setLanguageTag(String str) {
            str.getClass();
            this.languageTag_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setLanguageTagBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.languageTag_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setType(int i10) {
            this.type_ = i10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public w0 getCharacteristicsList() {
            return this.characteristics_.o();
        }

        private Builder() {
            this.languageTag_ = "";
            this.characteristics_ = P.f55801c;
            this.displayName_ = "";
            this.identifier_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public LanguageOptionProtobuf build() {
            LanguageOptionProtobuf languageOptionProtobufBuildPartial = buildPartial();
            if (languageOptionProtobufBuildPartial.isInitialized()) {
                return languageOptionProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) languageOptionProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public LanguageOptionProtobuf buildPartial() {
            LanguageOptionProtobuf languageOptionProtobuf = new LanguageOptionProtobuf(this);
            buildPartialRepeatedFields(languageOptionProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(languageOptionProtobuf);
            }
            onBuilt();
            return languageOptionProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public LanguageOptionProtobuf getDefaultInstanceForType() {
            return LanguageOptionProtobuf.getDefaultInstance();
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
            this.type_ = 0;
            this.languageTag_ = "";
            this.characteristics_ = P.f55801c;
            this.bitField0_ = 0;
            this.displayName_ = "";
            this.identifier_ = "";
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof LanguageOptionProtobuf) {
                return mergeFrom((LanguageOptionProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.languageTag_ = "";
            this.characteristics_ = P.f55801c;
            this.displayName_ = "";
            this.identifier_ = "";
        }

        public Builder mergeFrom(LanguageOptionProtobuf languageOptionProtobuf) {
            if (languageOptionProtobuf == LanguageOptionProtobuf.getDefaultInstance()) {
                return this;
            }
            if (languageOptionProtobuf.hasType()) {
                setType(languageOptionProtobuf.getType());
            }
            if (languageOptionProtobuf.hasLanguageTag()) {
                this.languageTag_ = languageOptionProtobuf.languageTag_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (!languageOptionProtobuf.characteristics_.isEmpty()) {
                if (this.characteristics_.isEmpty()) {
                    this.characteristics_ = languageOptionProtobuf.characteristics_;
                    this.bitField0_ &= -5;
                } else {
                    ensureCharacteristicsIsMutable();
                    this.characteristics_.addAll(languageOptionProtobuf.characteristics_);
                }
                onChanged();
            }
            if (languageOptionProtobuf.hasDisplayName()) {
                this.displayName_ = languageOptionProtobuf.displayName_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (languageOptionProtobuf.hasIdentifier()) {
                this.identifier_ = languageOptionProtobuf.identifier_;
                this.bitField0_ |= 16;
                onChanged();
            }
            mo30mergeUnknownFields(languageOptionProtobuf.getUnknownFields());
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
                                this.type_ = abstractC4892i.t();
                                this.bitField0_ |= 1;
                            } else if (iF == 18) {
                                this.languageTag_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF == 26) {
                                AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                ensureCharacteristicsIsMutable();
                                this.characteristics_.G(c0647hM);
                            } else if (iF == 34) {
                                this.displayName_ = abstractC4892i.m();
                                this.bitField0_ |= 8;
                            } else if (iF != 42) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.identifier_ = abstractC4892i.m();
                                this.bitField0_ |= 16;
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

    public /* synthetic */ LanguageOptionProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static LanguageOptionProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRContentItemProto.internal_static_LanguageOptionProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LanguageOptionProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LanguageOptionProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LanguageOptionProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<LanguageOptionProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LanguageOptionProtobuf)) {
            return super.equals(obj);
        }
        LanguageOptionProtobuf languageOptionProtobuf = (LanguageOptionProtobuf) obj;
        if (hasType() != languageOptionProtobuf.hasType()) {
            return false;
        }
        if ((hasType() && getType() != languageOptionProtobuf.getType()) || hasLanguageTag() != languageOptionProtobuf.hasLanguageTag()) {
            return false;
        }
        if ((hasLanguageTag() && !getLanguageTag().equals(languageOptionProtobuf.getLanguageTag())) || !getCharacteristicsList().equals(languageOptionProtobuf.getCharacteristicsList()) || hasDisplayName() != languageOptionProtobuf.hasDisplayName()) {
            return false;
        }
        if ((!hasDisplayName() || getDisplayName().equals(languageOptionProtobuf.getDisplayName())) && hasIdentifier() == languageOptionProtobuf.hasIdentifier()) {
            return (!hasIdentifier() || getIdentifier().equals(languageOptionProtobuf.getIdentifier())) && getUnknownFields().equals(languageOptionProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public String getCharacteristics(int i10) {
        return this.characteristics_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public AbstractC4890h getCharacteristicsBytes(int i10) {
        return this.characteristics_.t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public int getCharacteristicsCount() {
        return this.characteristics_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public String getDisplayName() {
        Object obj = this.displayName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.displayName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public AbstractC4890h getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.displayName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public String getIdentifier() {
        Object obj = this.identifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.identifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public AbstractC4890h getIdentifierBytes() {
        Object obj = this.identifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.identifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public String getLanguageTag() {
        Object obj = this.languageTag_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.languageTag_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public AbstractC4890h getLanguageTagBytes() {
        Object obj = this.languageTag_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.languageTag_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<LanguageOptionProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iK = (this.bitField0_ & 1) != 0 ? AbstractC4896k.k(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iK += I.computeStringSize(2, this.languageTag_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i11 = 0; i11 < this.characteristics_.size(); i11++) {
            iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.characteristics_.C(i11));
        }
        int size = getCharacteristicsList().size() + iK + iComputeStringSizeNoTag;
        if ((this.bitField0_ & 4) != 0) {
            size += I.computeStringSize(4, this.displayName_);
        }
        if ((this.bitField0_ & 8) != 0) {
            size += I.computeStringSize(5, this.identifier_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public int getType() {
        return this.type_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public boolean hasDisplayName() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public boolean hasIdentifier() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public boolean hasLanguageTag() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public boolean hasType() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasType()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getType();
        }
        if (hasLanguageTag()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getLanguageTag().hashCode();
        }
        if (getCharacteristicsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getCharacteristicsList().hashCode();
        }
        if (hasDisplayName()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getDisplayName().hashCode();
        }
        if (hasIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getIdentifier().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRContentItemProto.internal_static_LanguageOptionProtobuf_fieldAccessorTable;
        fVar.c(LanguageOptionProtobuf.class, Builder.class);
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
        return new LanguageOptionProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.languageTag_);
        }
        for (int i10 = 0; i10 < this.characteristics_.size(); i10++) {
            I.writeString(abstractC4896k, 3, this.characteristics_.C(i10));
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 4, this.displayName_);
        }
        if ((this.bitField0_ & 8) != 0) {
            I.writeString(abstractC4896k, 5, this.identifier_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private LanguageOptionProtobuf(I.b<?> bVar) {
        super(bVar);
        this.type_ = 0;
        this.languageTag_ = "";
        this.displayName_ = "";
        this.identifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(LanguageOptionProtobuf languageOptionProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(languageOptionProtobuf);
    }

    public static LanguageOptionProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public w0 getCharacteristicsList() {
        return this.characteristics_;
    }

    public static LanguageOptionProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (LanguageOptionProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static LanguageOptionProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public LanguageOptionProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static LanguageOptionProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static LanguageOptionProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static LanguageOptionProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static LanguageOptionProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (LanguageOptionProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    private LanguageOptionProtobuf() {
        this.type_ = 0;
        this.languageTag_ = "";
        this.displayName_ = "";
        this.identifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.languageTag_ = "";
        this.characteristics_ = P.f55801c;
        this.displayName_ = "";
        this.identifier_ = "";
    }

    public static LanguageOptionProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (LanguageOptionProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static LanguageOptionProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (LanguageOptionProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static LanguageOptionProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (LanguageOptionProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
