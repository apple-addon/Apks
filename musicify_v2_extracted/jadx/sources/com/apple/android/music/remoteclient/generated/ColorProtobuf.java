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
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ColorProtobuf extends I implements ColorProtobufOrBuilder {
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
    public static final InterfaceC4912s0<ColorProtobuf> PARSER = new AbstractC4880c<ColorProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.ColorProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public ColorProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = ColorProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements ColorProtobufOrBuilder {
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

        public static final C4908q.b getDescriptor() {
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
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

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRColorProto.internal_static_ColorProtobuf_fieldAccessorTable;
            fVar.c(ColorProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public ColorProtobuf build() {
            ColorProtobuf colorProtobufBuildPartial = buildPartial();
            if (colorProtobufBuildPartial.isInitialized()) {
                return colorProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) colorProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public ColorProtobuf buildPartial() {
            ColorProtobuf colorProtobuf = new ColorProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(colorProtobuf);
            }
            onBuilt();
            return colorProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ColorProtobuf getDefaultInstanceForType() {
            return ColorProtobuf.getDefaultInstance();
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

        private Builder(I.c cVar) {
            super(cVar);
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
            this.red_ = 0.0f;
            this.green_ = 0.0f;
            this.blue_ = 0.0f;
            this.alpha_ = 0.0f;
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof ColorProtobuf) {
                return mergeFrom((ColorProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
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
            mo30mergeUnknownFields(colorProtobuf.getUnknownFields());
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
                            if (iF == 13) {
                                this.red_ = abstractC4892i.r();
                                this.bitField0_ |= 1;
                            } else if (iF == 21) {
                                this.green_ = abstractC4892i.r();
                                this.bitField0_ |= 2;
                            } else if (iF == 29) {
                                this.blue_ = abstractC4892i.r();
                                this.bitField0_ |= 4;
                            } else if (iF != 37) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.alpha_ = abstractC4892i.r();
                                this.bitField0_ |= 8;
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

    public /* synthetic */ ColorProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static ColorProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRColorProto.internal_static_ColorProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ColorProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ColorProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ColorProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<ColorProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<ColorProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public float getRed() {
        return this.red_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int i11 = (this.bitField0_ & 1) != 0 ? AbstractC4896k.i(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            i11 += AbstractC4896k.i(2);
        }
        if ((this.bitField0_ & 4) != 0) {
            i11 += AbstractC4896k.i(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            i11 += AbstractC4896k.i(4);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + i11;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasRed()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + Float.floatToIntBits(getRed());
        }
        if (hasGreen()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + Float.floatToIntBits(getGreen());
        }
        if (hasBlue()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + Float.floatToIntBits(getBlue());
        }
        if (hasAlpha()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + Float.floatToIntBits(getAlpha());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRColorProto.internal_static_ColorProtobuf_fieldAccessorTable;
        fVar.c(ColorProtobuf.class, Builder.class);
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
        return new ColorProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.G(this.red_, 1);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.G(this.green_, 2);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.G(this.blue_, 3);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.G(this.alpha_, 4);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private ColorProtobuf(I.b<?> bVar) {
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

    public static ColorProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static ColorProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (ColorProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static ColorProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ColorProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ColorProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ColorProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ColorProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static ColorProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (ColorProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    private ColorProtobuf() {
        this.red_ = 0.0f;
        this.green_ = 0.0f;
        this.blue_ = 0.0f;
        this.alpha_ = 0.0f;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static ColorProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (ColorProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static ColorProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (ColorProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static ColorProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (ColorProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
