package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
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
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioRouteProtobuf extends AbstractC17945I implements AudioRouteProtobufOrBuilder {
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
    public static final InterfaceC18012s0<AudioRouteProtobuf> PARSER = new AbstractC17979c<AudioRouteProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public AudioRouteProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = AudioRouteProtobuf.newBuilder();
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
    public enum AudioRouteType implements C17949K.c {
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
        private static final C17949K.d<AudioRouteType> internalValueMap = new C17949K.d<AudioRouteType>() { // from class: com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AudioRouteType m32342findValueByNumber(int i10) {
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

        public static final C18007q.e getDescriptor() {
            return AudioRouteProtobuf.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<AudioRouteType> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static AudioRouteType valueOf(int i10) {
            return forNumber(i10);
        }

        public static AudioRouteType valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements AudioRouteProtobufOrBuilder {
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

        public static final C18007q.b getDescriptor() {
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_AudioRouteProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.name_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public AbstractC17989h getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.name_ = hVarM23436g;
            return hVarM23436g;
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRContentItemProto.internal_static_AudioRouteProtobuf_fieldAccessorTable;
            fVar.m23256c(AudioRouteProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public Builder setNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.name_ = abstractC17989h;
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

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.type_ = 0;
            this.name_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public AudioRouteProtobuf build() {
            AudioRouteProtobuf audioRouteProtobufBuildPartial = buildPartial();
            if (audioRouteProtobufBuildPartial.isInitialized()) {
                return audioRouteProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) audioRouteProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public AudioRouteProtobuf buildPartial() {
            AudioRouteProtobuf audioRouteProtobuf = new AudioRouteProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(audioRouteProtobuf);
            }
            onBuilt();
            return audioRouteProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public AudioRouteProtobuf getDefaultInstanceForType() {
            return AudioRouteProtobuf.getDefaultInstance();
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
            this.name_ = "";
            this.supportsSpatialization_ = false;
            this.spatializationEnabled_ = false;
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.type_ = 0;
            this.name_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof AudioRouteProtobuf) {
                return mergeFrom((AudioRouteProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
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
            mo32335mergeUnknownFields(audioRouteProtobuf.getUnknownFields());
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
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (AudioRouteType.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(1, iMo23475o);
                                } else {
                                    this.type_ = iMo23475o;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iMo23461F == 18) {
                                this.name_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F == 24) {
                                this.supportsSpatialization_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 4;
                            } else if (iMo23461F != 32) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.spatializationEnabled_ = abstractC17991i.mo23472l();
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

    public /* synthetic */ AudioRouteProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static AudioRouteProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRContentItemProto.internal_static_AudioRouteProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static AudioRouteProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (AudioRouteProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static AudioRouteProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<AudioRouteProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.name_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public AbstractC17989h getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.name_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<AudioRouteProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(2, this.name_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23563f += AbstractC17995k.m23559b(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23563f += AbstractC17995k.m23559b(4);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23563f;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.type_;
        }
        if (hasName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getName().hashCode();
        }
        if (hasSupportsSpatialization()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + C17949K.m23277b(getSupportsSpatialization());
        }
        if (hasSpatializationEnabled()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + C17949K.m23277b(getSpatializationEnabled());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRContentItemProto.internal_static_AudioRouteProtobuf_fieldAccessorTable;
        fVar.m23256c(AudioRouteProtobuf.class, Builder.class);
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
        return new AudioRouteProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.name_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23602x(3, this.supportsSpatialization_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23602x(4, this.spatializationEnabled_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private AudioRouteProtobuf(AbstractC17945I.b<?> bVar) {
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

    public static AudioRouteProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static AudioRouteProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (AudioRouteProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static AudioRouteProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public AudioRouteProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static AudioRouteProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static AudioRouteProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static AudioRouteProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static AudioRouteProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (AudioRouteProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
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

    public static AudioRouteProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (AudioRouteProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static AudioRouteProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (AudioRouteProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static AudioRouteProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (AudioRouteProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
