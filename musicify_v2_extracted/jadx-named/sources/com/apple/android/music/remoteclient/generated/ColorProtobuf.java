package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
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
public final class ColorProtobuf extends AbstractC17945I implements ColorProtobufOrBuilder {
    public static final int ALPHA_FIELD_NUMBER = 4;
    public static final int BLUE_FIELD_NUMBER = 3;
    public static final int GREEN_FIELD_NUMBER = 2;
    public static final int RED_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private float alpha_;
    private int bitField0_;
    private float blue_;
    private float green_;
    private byte memoizedIsInitialized;
    private float red_;
    private static final ColorProtobuf DEFAULT_INSTANCE = new ColorProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<ColorProtobuf> PARSER = new AbstractC17979c<ColorProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.ColorProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public ColorProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = ColorProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements ColorProtobufOrBuilder {
        private float alpha_;
        private int bitField0_;
        private float blue_;
        private float green_;
        private float red_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(ColorProtobuf colorProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                colorProtobuf.red_ = this.red_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                colorProtobuf.green_ = this.green_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                colorProtobuf.blue_ = this.blue_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                colorProtobuf.alpha_ = this.alpha_;
                i10 |= 8;
            }
            colorProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRColorProto.internal_static_ColorProtobuf_descriptor;
        }

        public Builder clearAlpha() {
            this.bitField0_ &= -9;
            this.alpha_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearBlue() {
            this.bitField0_ &= -5;
            this.blue_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearGreen() {
            this.bitField0_ &= -3;
            this.green_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearRed() {
            this.bitField0_ &= -2;
            this.red_ = 0.0f;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public float getAlpha() {
            return this.alpha_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public float getBlue() {
            return this.blue_;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRColorProto.internal_static_ColorProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public float getGreen() {
            return this.green_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public float getRed() {
            return this.red_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public boolean hasAlpha() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public boolean hasBlue() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public boolean hasGreen() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public boolean hasRed() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRColorProto.internal_static_ColorProtobuf_fieldAccessorTable;
            fVar.m23256c(ColorProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setAlpha(float f10) {
            this.alpha_ = f10;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setBlue(float f10) {
            this.blue_ = f10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setGreen(float f10) {
            this.green_ = f10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setRed(float f10) {
            this.red_ = f10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ColorProtobuf build() {
            ColorProtobuf colorProtobufBuildPartial = buildPartial();
            if (colorProtobufBuildPartial.isInitialized()) {
                return colorProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) colorProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ColorProtobuf buildPartial() {
            ColorProtobuf colorProtobuf = new ColorProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(colorProtobuf);
            }
            onBuilt();
            return colorProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ColorProtobuf getDefaultInstanceForType() {
            return ColorProtobuf.getDefaultInstance();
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

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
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
            this.red_ = 0.0f;
            this.green_ = 0.0f;
            this.blue_ = 0.0f;
            this.alpha_ = 0.0f;
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof ColorProtobuf) {
                return mergeFrom((ColorProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder mergeFrom(ColorProtobuf colorProtobuf) {
            if (colorProtobuf == ColorProtobuf.getDefaultInstance()) {
                return this;
            }
            if (colorProtobuf.hasRed()) {
                setRed(colorProtobuf.getRed());
            }
            if (colorProtobuf.hasGreen()) {
                setGreen(colorProtobuf.getGreen());
            }
            if (colorProtobuf.hasBlue()) {
                setBlue(colorProtobuf.getBlue());
            }
            if (colorProtobuf.hasAlpha()) {
                setAlpha(colorProtobuf.getAlpha());
            }
            mo32335mergeUnknownFields(colorProtobuf.getUnknownFields());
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
                                this.red_ = abstractC17991i.mo23478r();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 21) {
                                this.green_ = abstractC17991i.mo23478r();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F == 29) {
                                this.blue_ = abstractC17991i.mo23478r();
                                this.bitField0_ |= 4;
                            } else if (iMo23461F != 37) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.alpha_ = abstractC17991i.mo23478r();
                                this.bitField0_ |= 8;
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

    public /* synthetic */ ColorProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static ColorProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRColorProto.internal_static_ColorProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ColorProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ColorProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ColorProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<ColorProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ColorProtobuf)) {
            return super.equals(obj);
        }
        ColorProtobuf colorProtobuf = (ColorProtobuf) obj;
        if (hasRed() != colorProtobuf.hasRed()) {
            return false;
        }
        if ((hasRed() && Float.floatToIntBits(getRed()) != Float.floatToIntBits(colorProtobuf.getRed())) || hasGreen() != colorProtobuf.hasGreen()) {
            return false;
        }
        if ((hasGreen() && Float.floatToIntBits(getGreen()) != Float.floatToIntBits(colorProtobuf.getGreen())) || hasBlue() != colorProtobuf.hasBlue()) {
            return false;
        }
        if ((!hasBlue() || Float.floatToIntBits(getBlue()) == Float.floatToIntBits(colorProtobuf.getBlue())) && hasAlpha() == colorProtobuf.hasAlpha()) {
            return (!hasAlpha() || Float.floatToIntBits(getAlpha()) == Float.floatToIntBits(colorProtobuf.getAlpha())) && getUnknownFields().equals(colorProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public float getAlpha() {
        return this.alpha_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public float getBlue() {
        return this.blue_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public float getGreen() {
        return this.green_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<ColorProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public float getRed() {
        return this.red_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23566i = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23566i(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23566i += AbstractC17995k.m23566i(2);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23566i += AbstractC17995k.m23566i(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23566i += AbstractC17995k.m23566i(4);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23566i;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public boolean hasAlpha() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public boolean hasBlue() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public boolean hasGreen() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public boolean hasRed() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasRed()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + Float.floatToIntBits(getRed());
        }
        if (hasGreen()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + Float.floatToIntBits(getGreen());
        }
        if (hasBlue()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + Float.floatToIntBits(getBlue());
        }
        if (hasAlpha()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + Float.floatToIntBits(getAlpha());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRColorProto.internal_static_ColorProtobuf_fieldAccessorTable;
        fVar.m23256c(ColorProtobuf.class, Builder.class);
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
        return new ColorProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.m23585G(this.red_, 1);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.m23585G(this.green_, 2);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.m23585G(this.blue_, 3);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.m23585G(this.alpha_, 4);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private ColorProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.red_ = 0.0f;
        this.green_ = 0.0f;
        this.blue_ = 0.0f;
        this.alpha_ = 0.0f;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ColorProtobuf colorProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(colorProtobuf);
    }

    public static ColorProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static ColorProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ColorProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static ColorProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ColorProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ColorProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ColorProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ColorProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static ColorProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (ColorProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    private ColorProtobuf() {
        this.red_ = 0.0f;
        this.green_ = 0.0f;
        this.blue_ = 0.0f;
        this.alpha_ = 0.0f;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static ColorProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ColorProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static ColorProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (ColorProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static ColorProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (ColorProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
