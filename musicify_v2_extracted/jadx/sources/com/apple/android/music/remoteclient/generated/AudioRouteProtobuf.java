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
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioRouteProtobuf extends I implements AudioRouteProtobufOrBuilder {
    public static final int NAME_FIELD_NUMBER = 2;
    public static final int SPATIALIZATIONENABLED_FIELD_NUMBER = 4;
    public static final int SUPPORTSSPATIALIZATION_FIELD_NUMBER = 3;
    public static final int TYPE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private boolean spatializationEnabled_;
    private boolean supportsSpatialization_;
    private int type_;
    private static final AudioRouteProtobuf DEFAULT_INSTANCE = new AudioRouteProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<AudioRouteProtobuf> PARSER = new AbstractC4880c<AudioRouteProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public AudioRouteProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = AudioRouteProtobuf.newBuilder();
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
    public enum AudioRouteType implements K.c {
        AudioRouteType_Unknown(0),
        AudioRouteType_DeviceSpeaker(1),
        AudioRouteType_LineOut(2),
        AudioRouteType_Headphones(3),
        AudioRouteType_BluetoothHeadphones(4),
        AudioRouteType_BluetoothSpeaker(5),
        AudioRouteType_USBAudio(6),
        AudioRouteType_CarAudio(7),
        AudioRouteType_HDMI(8),
        AudioRouteType_AirPlay(9);

        public static final int AudioRouteType_AirPlay_VALUE = 9;
        public static final int AudioRouteType_BluetoothHeadphones_VALUE = 4;
        public static final int AudioRouteType_BluetoothSpeaker_VALUE = 5;
        public static final int AudioRouteType_CarAudio_VALUE = 7;
        public static final int AudioRouteType_DeviceSpeaker_VALUE = 1;
        public static final int AudioRouteType_HDMI_VALUE = 8;
        public static final int AudioRouteType_Headphones_VALUE = 3;
        public static final int AudioRouteType_LineOut_VALUE = 2;
        public static final int AudioRouteType_USBAudio_VALUE = 6;
        public static final int AudioRouteType_Unknown_VALUE = 0;
        private final int value;
        private static final K.d<AudioRouteType> internalValueMap = new K.d<AudioRouteType>() { // from class: com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AudioRouteType m37findValueByNumber(int i10) {
                return AudioRouteType.forNumber(i10);
            }
        };
        private static final AudioRouteType[] VALUES = values();

        AudioRouteType(int i10) {
            this.value = i10;
        }

        public static AudioRouteType forNumber(int i10) {
            switch (i10) {
                case 0:
                    return AudioRouteType_Unknown;
                case 1:
                    return AudioRouteType_DeviceSpeaker;
                case 2:
                    return AudioRouteType_LineOut;
                case 3:
                    return AudioRouteType_Headphones;
                case 4:
                    return AudioRouteType_BluetoothHeadphones;
                case 5:
                    return AudioRouteType_BluetoothSpeaker;
                case 6:
                    return AudioRouteType_USBAudio;
                case 7:
                    return AudioRouteType_CarAudio;
                case 8:
                    return AudioRouteType_HDMI;
                case 9:
                    return AudioRouteType_AirPlay;
                default:
                    return null;
            }
        }

        public static final C4908q.e getDescriptor() {
            return AudioRouteProtobuf.getDescriptor().r().get(0);
        }

        public static K.d<AudioRouteType> internalGetValueMap() {
            return internalValueMap;
        }

        public final C4908q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
            return this.value;
        }

        public final C4908q.f getValueDescriptor() {
            return getDescriptor().q().get(ordinal());
        }

        @Deprecated
        public static AudioRouteType valueOf(int i10) {
            return forNumber(i10);
        }

        public static AudioRouteType valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements AudioRouteProtobufOrBuilder {
        private int bitField0_;
        private Object name_;
        private boolean spatializationEnabled_;
        private boolean supportsSpatialization_;
        private int type_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(AudioRouteProtobuf audioRouteProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                audioRouteProtobuf.type_ = this.type_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                audioRouteProtobuf.name_ = this.name_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                audioRouteProtobuf.supportsSpatialization_ = this.supportsSpatialization_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                audioRouteProtobuf.spatializationEnabled_ = this.spatializationEnabled_;
                i10 |= 8;
            }
            audioRouteProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRContentItemProto.internal_static_AudioRouteProtobuf_descriptor;
        }

        public Builder clearName() {
            this.name_ = AudioRouteProtobuf.getDefaultInstance().getName();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearSpatializationEnabled() {
            this.bitField0_ &= -9;
            this.spatializationEnabled_ = false;
            onChanged();
            return this;
        }

        public Builder clearSupportsSpatialization() {
            this.bitField0_ &= -5;
            this.supportsSpatialization_ = false;
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= -2;
            this.type_ = 0;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_AudioRouteProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.name_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public AbstractC4890h getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.name_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public boolean getSpatializationEnabled() {
            return this.spatializationEnabled_;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public boolean getSupportsSpatialization() {
            return this.supportsSpatialization_;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public AudioRouteType getType() {
            AudioRouteType audioRouteTypeForNumber = AudioRouteType.forNumber(this.type_);
            return audioRouteTypeForNumber == null ? AudioRouteType.AudioRouteType_Unknown : audioRouteTypeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public boolean hasName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public boolean hasSpatializationEnabled() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public boolean hasSupportsSpatialization() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public boolean hasType() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRContentItemProto.internal_static_AudioRouteProtobuf_fieldAccessorTable;
            fVar.c(AudioRouteProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setName(String str) {
            str.getClass();
            this.name_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.name_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setSpatializationEnabled(boolean z10) {
            this.spatializationEnabled_ = z10;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setSupportsSpatialization(boolean z10) {
            this.supportsSpatialization_ = z10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setType(AudioRouteType audioRouteType) {
            audioRouteType.getClass();
            this.bitField0_ |= 1;
            this.type_ = audioRouteType.getNumber();
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.type_ = 0;
            this.name_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public AudioRouteProtobuf build() {
            AudioRouteProtobuf audioRouteProtobufBuildPartial = buildPartial();
            if (audioRouteProtobufBuildPartial.isInitialized()) {
                return audioRouteProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) audioRouteProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public AudioRouteProtobuf buildPartial() {
            AudioRouteProtobuf audioRouteProtobuf = new AudioRouteProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(audioRouteProtobuf);
            }
            onBuilt();
            return audioRouteProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public AudioRouteProtobuf getDefaultInstanceForType() {
            return AudioRouteProtobuf.getDefaultInstance();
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
            this.name_ = "";
            this.supportsSpatialization_ = false;
            this.spatializationEnabled_ = false;
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.type_ = 0;
            this.name_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof AudioRouteProtobuf) {
                return mergeFrom((AudioRouteProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(AudioRouteProtobuf audioRouteProtobuf) {
            if (audioRouteProtobuf == AudioRouteProtobuf.getDefaultInstance()) {
                return this;
            }
            if (audioRouteProtobuf.hasType()) {
                setType(audioRouteProtobuf.getType());
            }
            if (audioRouteProtobuf.hasName()) {
                this.name_ = audioRouteProtobuf.name_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (audioRouteProtobuf.hasSupportsSpatialization()) {
                setSupportsSpatialization(audioRouteProtobuf.getSupportsSpatialization());
            }
            if (audioRouteProtobuf.hasSpatializationEnabled()) {
                setSpatializationEnabled(audioRouteProtobuf.getSpatializationEnabled());
            }
            mo30mergeUnknownFields(audioRouteProtobuf.getUnknownFields());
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
                                int iO = abstractC4892i.o();
                                if (AudioRouteType.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.type_ = iO;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iF == 18) {
                                this.name_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF == 24) {
                                this.supportsSpatialization_ = abstractC4892i.l();
                                this.bitField0_ |= 4;
                            } else if (iF != 32) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.spatializationEnabled_ = abstractC4892i.l();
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

    public /* synthetic */ AudioRouteProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static AudioRouteProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRContentItemProto.internal_static_AudioRouteProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static AudioRouteProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (AudioRouteProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static AudioRouteProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<AudioRouteProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AudioRouteProtobuf)) {
            return super.equals(obj);
        }
        AudioRouteProtobuf audioRouteProtobuf = (AudioRouteProtobuf) obj;
        if (hasType() != audioRouteProtobuf.hasType()) {
            return false;
        }
        if ((hasType() && this.type_ != audioRouteProtobuf.type_) || hasName() != audioRouteProtobuf.hasName()) {
            return false;
        }
        if ((hasName() && !getName().equals(audioRouteProtobuf.getName())) || hasSupportsSpatialization() != audioRouteProtobuf.hasSupportsSpatialization()) {
            return false;
        }
        if ((!hasSupportsSpatialization() || getSupportsSpatialization() == audioRouteProtobuf.getSupportsSpatialization()) && hasSpatializationEnabled() == audioRouteProtobuf.hasSpatializationEnabled()) {
            return (!hasSpatializationEnabled() || getSpatializationEnabled() == audioRouteProtobuf.getSpatializationEnabled()) && getUnknownFields().equals(audioRouteProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.name_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public AbstractC4890h getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.name_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<AudioRouteProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iF += I.computeStringSize(2, this.name_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iF += AbstractC4896k.b(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            iF += AbstractC4896k.b(4);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iF;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public boolean getSpatializationEnabled() {
        return this.spatializationEnabled_;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public boolean getSupportsSpatialization() {
        return this.supportsSpatialization_;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public AudioRouteType getType() {
        AudioRouteType audioRouteTypeForNumber = AudioRouteType.forNumber(this.type_);
        return audioRouteTypeForNumber == null ? AudioRouteType.AudioRouteType_Unknown : audioRouteTypeForNumber;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public boolean hasName() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public boolean hasSpatializationEnabled() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public boolean hasSupportsSpatialization() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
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
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.type_;
        }
        if (hasName()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getName().hashCode();
        }
        if (hasSupportsSpatialization()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + K.b(getSupportsSpatialization());
        }
        if (hasSpatializationEnabled()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + K.b(getSpatializationEnabled());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRContentItemProto.internal_static_AudioRouteProtobuf_fieldAccessorTable;
        fVar.c(AudioRouteProtobuf.class, Builder.class);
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
        return new AudioRouteProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.name_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.x(3, this.supportsSpatialization_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.x(4, this.spatializationEnabled_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private AudioRouteProtobuf(I.b<?> bVar) {
        super(bVar);
        this.type_ = 0;
        this.name_ = "";
        this.supportsSpatialization_ = false;
        this.spatializationEnabled_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(AudioRouteProtobuf audioRouteProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(audioRouteProtobuf);
    }

    public static AudioRouteProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static AudioRouteProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (AudioRouteProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static AudioRouteProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public AudioRouteProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static AudioRouteProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static AudioRouteProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static AudioRouteProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static AudioRouteProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (AudioRouteProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    private AudioRouteProtobuf() {
        this.type_ = 0;
        this.name_ = "";
        this.supportsSpatialization_ = false;
        this.spatializationEnabled_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = 0;
        this.name_ = "";
    }

    public static AudioRouteProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (AudioRouteProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static AudioRouteProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (AudioRouteProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static AudioRouteProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (AudioRouteProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
