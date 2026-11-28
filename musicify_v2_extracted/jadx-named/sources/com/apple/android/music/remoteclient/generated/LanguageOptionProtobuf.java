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
import com.google.protobuf.C17959P;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.InterfaceC17961Q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import com.google.protobuf.InterfaceC18020w0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class LanguageOptionProtobuf extends AbstractC17945I implements LanguageOptionProtobufOrBuilder {
    public static final int CHARACTERISTICS_FIELD_NUMBER = 3;
    public static final int DISPLAYNAME_FIELD_NUMBER = 4;
    public static final int IDENTIFIER_FIELD_NUMBER = 5;
    public static final int LANGUAGETAG_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private InterfaceC17961Q characteristics_;
    private volatile Object displayName_;
    private volatile Object identifier_;
    private volatile Object languageTag_;
    private byte memoizedIsInitialized;
    private int type_;
    private static final LanguageOptionProtobuf DEFAULT_INSTANCE = new LanguageOptionProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<LanguageOptionProtobuf> PARSER = new AbstractC17979c<LanguageOptionProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public LanguageOptionProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = LanguageOptionProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements LanguageOptionProtobufOrBuilder {
        private int bitField0_;
        private InterfaceC17961Q characteristics_;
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
                this.characteristics_ = this.characteristics_.mo23338o();
                this.bitField0_ &= -5;
            }
            languageOptionProtobuf.characteristics_ = this.characteristics_;
        }

        private void ensureCharacteristicsIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.characteristics_ = new C17959P(this.characteristics_);
                this.bitField0_ |= 4;
            }
        }

        public static final C18007q.b getDescriptor() {
            return MRContentItemProto.internal_static_LanguageOptionProtobuf_descriptor;
        }

        public Builder addAllCharacteristics(Iterable<String> iterable) {
            ensureCharacteristicsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.characteristics_);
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

        public Builder addCharacteristicsBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureCharacteristicsIsMutable();
            this.characteristics_.mo23336G(abstractC17989h);
            onChanged();
            return this;
        }

        public Builder clearCharacteristics() {
            this.characteristics_ = C17959P.f57279c;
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
        public AbstractC17989h getCharacteristicsBytes(int i10) {
            return this.characteristics_.mo23339t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public int getCharacteristicsCount() {
            return this.characteristics_.size();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_LanguageOptionProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.displayName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public AbstractC17989h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.displayName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public String getIdentifier() {
            Object obj = this.identifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.identifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public AbstractC17989h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.identifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public String getLanguageTag() {
            Object obj = this.languageTag_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.languageTag_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public AbstractC17989h getLanguageTagBytes() {
            Object obj = this.languageTag_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.languageTag_ = hVarM23436g;
            return hVarM23436g;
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRContentItemProto.internal_static_LanguageOptionProtobuf_fieldAccessorTable;
            fVar.m23256c(LanguageOptionProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public Builder setDisplayNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.displayName_ = abstractC17989h;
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

        public Builder setIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.identifier_ = abstractC17989h;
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

        public Builder setLanguageTagBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.languageTag_ = abstractC17989h;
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

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public InterfaceC18020w0 getCharacteristicsList() {
            return this.characteristics_.mo23338o();
        }

        private Builder() {
            this.languageTag_ = "";
            this.characteristics_ = C17959P.f57279c;
            this.displayName_ = "";
            this.identifier_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public LanguageOptionProtobuf build() {
            LanguageOptionProtobuf languageOptionProtobufBuildPartial = buildPartial();
            if (languageOptionProtobufBuildPartial.isInitialized()) {
                return languageOptionProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) languageOptionProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public LanguageOptionProtobuf buildPartial() {
            LanguageOptionProtobuf languageOptionProtobuf = new LanguageOptionProtobuf(this);
            buildPartialRepeatedFields(languageOptionProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(languageOptionProtobuf);
            }
            onBuilt();
            return languageOptionProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public LanguageOptionProtobuf getDefaultInstanceForType() {
            return LanguageOptionProtobuf.getDefaultInstance();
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
            this.type_ = 0;
            this.languageTag_ = "";
            this.characteristics_ = C17959P.f57279c;
            this.bitField0_ = 0;
            this.displayName_ = "";
            this.identifier_ = "";
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof LanguageOptionProtobuf) {
                return mergeFrom((LanguageOptionProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.languageTag_ = "";
            this.characteristics_ = C17959P.f57279c;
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
            mo32335mergeUnknownFields(languageOptionProtobuf.getUnknownFields());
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
                            if (iMo23461F == 8) {
                                this.type_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 18) {
                                this.languageTag_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F == 26) {
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                ensureCharacteristicsIsMutable();
                                this.characteristics_.mo23336G(hVarMo23473m);
                            } else if (iMo23461F == 34) {
                                this.displayName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8;
                            } else if (iMo23461F != 42) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.identifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 16;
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

    public /* synthetic */ LanguageOptionProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static LanguageOptionProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRContentItemProto.internal_static_LanguageOptionProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LanguageOptionProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LanguageOptionProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LanguageOptionProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<LanguageOptionProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
    public AbstractC17989h getCharacteristicsBytes(int i10) {
        return this.characteristics_.mo23339t(i10);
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.displayName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public AbstractC17989h getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.displayName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public String getIdentifier() {
        Object obj = this.identifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.identifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public AbstractC17989h getIdentifierBytes() {
        Object obj = this.identifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.identifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public String getLanguageTag() {
        Object obj = this.languageTag_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.languageTag_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public AbstractC17989h getLanguageTagBytes() {
        Object obj = this.languageTag_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.languageTag_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<LanguageOptionProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23568k = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23568k(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23568k += AbstractC17945I.computeStringSize(2, this.languageTag_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i11 = 0; i11 < this.characteristics_.size(); i11++) {
            iComputeStringSizeNoTag += AbstractC17945I.computeStringSizeNoTag(this.characteristics_.mo23335C(i11));
        }
        int size = getCharacteristicsList().size() + iM23568k + iComputeStringSizeNoTag;
        if ((this.bitField0_ & 4) != 0) {
            size += AbstractC17945I.computeStringSize(4, this.displayName_);
        }
        if ((this.bitField0_ & 8) != 0) {
            size += AbstractC17945I.computeStringSize(5, this.identifier_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public int getType() {
        return this.type_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getType();
        }
        if (hasLanguageTag()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getLanguageTag().hashCode();
        }
        if (getCharacteristicsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getCharacteristicsList().hashCode();
        }
        if (hasDisplayName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getDisplayName().hashCode();
        }
        if (hasIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getIdentifier().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRContentItemProto.internal_static_LanguageOptionProtobuf_fieldAccessorTable;
        fVar.m23256c(LanguageOptionProtobuf.class, Builder.class);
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
        return new LanguageOptionProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.languageTag_);
        }
        for (int i10 = 0; i10 < this.characteristics_.size(); i10++) {
            AbstractC17945I.writeString(abstractC17995k, 3, this.characteristics_.mo23335C(i10));
        }
        if ((this.bitField0_ & 4) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 4, this.displayName_);
        }
        if ((this.bitField0_ & 8) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 5, this.identifier_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private LanguageOptionProtobuf(AbstractC17945I.b<?> bVar) {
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

    public static LanguageOptionProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public InterfaceC18020w0 getCharacteristicsList() {
        return this.characteristics_;
    }

    public static LanguageOptionProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (LanguageOptionProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static LanguageOptionProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public LanguageOptionProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static LanguageOptionProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static LanguageOptionProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static LanguageOptionProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static LanguageOptionProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (LanguageOptionProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    private LanguageOptionProtobuf() {
        this.type_ = 0;
        this.languageTag_ = "";
        this.displayName_ = "";
        this.identifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.languageTag_ = "";
        this.characteristics_ = C17959P.f57279c;
        this.displayName_ = "";
        this.identifier_ = "";
    }

    public static LanguageOptionProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (LanguageOptionProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static LanguageOptionProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (LanguageOptionProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static LanguageOptionProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (LanguageOptionProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
