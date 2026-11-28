package com.apple.android.music.remoteclient.generated;

import com.google.android.exoplayer2.C16311C;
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
public final class AudioFormatProtobuf extends AbstractC17945I implements AudioFormatProtobufOrBuilder {
    public static final int AUDIOCHANNELLAYOUTDESCRIPTION_FIELD_NUMBER = 9;
    public static final int BITDEPTH_FIELD_NUMBER = 4;
    public static final int BITRATE_FIELD_NUMBER = 2;
    public static final int CHANNELLAYOUT_FIELD_NUMBER = 8;
    public static final int CODEC_FIELD_NUMBER = 5;
    public static final int GROUPID_FIELD_NUMBER = 10;
    public static final int MULTICHANNEL_FIELD_NUMBER = 7;
    public static final int RENDERINGMODE_FIELD_NUMBER = 12;
    public static final int SAMPLERATE_FIELD_NUMBER = 3;
    public static final int SPATIALIZED_FIELD_NUMBER = 6;
    public static final int STABLEVARIANTID_FIELD_NUMBER = 11;
    public static final int TIER_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private volatile Object audioChannelLayoutDescription_;
    private long bitDepth_;
    private int bitField0_;
    private long bitrate_;
    private int channelLayout_;
    private int codec_;
    private volatile Object groupID_;
    private byte memoizedIsInitialized;
    private boolean multiChannel_;
    private int renderingMode_;
    private long sampleRate_;
    private boolean spatialized_;
    private volatile Object stableVariantID_;
    private int tier_;
    private static final AudioFormatProtobuf DEFAULT_INSTANCE = new AudioFormatProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<AudioFormatProtobuf> PARSER = new AbstractC17979c<AudioFormatProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public AudioFormatProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = AudioFormatProtobuf.newBuilder();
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
    public enum AudioFormatRenderingMode implements C17949K.c {
        Unknown(0),
        MonoStereo(1),
        Surround(2),
        SpatialAudio(3),
        DolbyAudio(4),
        DolbyAtmos(5);

        public static final int DolbyAtmos_VALUE = 5;
        public static final int DolbyAudio_VALUE = 4;
        public static final int MonoStereo_VALUE = 1;
        public static final int SpatialAudio_VALUE = 3;
        public static final int Surround_VALUE = 2;
        public static final int Unknown_VALUE = 0;
        private final int value;
        private static final C17949K.d<AudioFormatRenderingMode> internalValueMap = new C17949K.d<AudioFormatRenderingMode>() { // from class: com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AudioFormatRenderingMode m32339findValueByNumber(int i10) {
                return AudioFormatRenderingMode.forNumber(i10);
            }
        };
        private static final AudioFormatRenderingMode[] VALUES = values();

        AudioFormatRenderingMode(int i10) {
            this.value = i10;
        }

        public static AudioFormatRenderingMode forNumber(int i10) {
            if (i10 == 0) {
                return Unknown;
            }
            if (i10 == 1) {
                return MonoStereo;
            }
            if (i10 == 2) {
                return Surround;
            }
            if (i10 == 3) {
                return SpatialAudio;
            }
            if (i10 == 4) {
                return DolbyAudio;
            }
            if (i10 != 5) {
                return null;
            }
            return DolbyAtmos;
        }

        public static final C18007q.e getDescriptor() {
            return AudioFormatProtobuf.getDescriptor().m23947r().get(1);
        }

        public static C17949K.d<AudioFormatRenderingMode> internalGetValueMap() {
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
        public static AudioFormatRenderingMode valueOf(int i10) {
            return forNumber(i10);
        }

        public static AudioFormatRenderingMode valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum AudioFormatTier implements C17949K.c {
        LowBandwidthStereo(0),
        HighQualityStereo(1),
        Lossless(2),
        HighResolutionLossless(3),
        Spatial(4);

        public static final int HighQualityStereo_VALUE = 1;
        public static final int HighResolutionLossless_VALUE = 3;
        public static final int Lossless_VALUE = 2;
        public static final int LowBandwidthStereo_VALUE = 0;
        public static final int Spatial_VALUE = 4;
        private final int value;
        private static final C17949K.d<AudioFormatTier> internalValueMap = new C17949K.d<AudioFormatTier>() { // from class: com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AudioFormatTier m32340findValueByNumber(int i10) {
                return AudioFormatTier.forNumber(i10);
            }
        };
        private static final AudioFormatTier[] VALUES = values();

        AudioFormatTier(int i10) {
            this.value = i10;
        }

        public static AudioFormatTier forNumber(int i10) {
            if (i10 == 0) {
                return LowBandwidthStereo;
            }
            if (i10 == 1) {
                return HighQualityStereo;
            }
            if (i10 == 2) {
                return Lossless;
            }
            if (i10 == 3) {
                return HighResolutionLossless;
            }
            if (i10 != 4) {
                return null;
            }
            return Spatial;
        }

        public static final C18007q.e getDescriptor() {
            return AudioFormatProtobuf.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<AudioFormatTier> internalGetValueMap() {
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
        public static AudioFormatTier valueOf(int i10) {
            return forNumber(i10);
        }

        public static AudioFormatTier valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements AudioFormatProtobufOrBuilder {
        private Object audioChannelLayoutDescription_;
        private long bitDepth_;
        private int bitField0_;
        private long bitrate_;
        private int channelLayout_;
        private int codec_;
        private Object groupID_;
        private boolean multiChannel_;
        private int renderingMode_;
        private long sampleRate_;
        private boolean spatialized_;
        private Object stableVariantID_;
        private int tier_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(AudioFormatProtobuf audioFormatProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                audioFormatProtobuf.tier_ = this.tier_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                audioFormatProtobuf.bitrate_ = this.bitrate_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                audioFormatProtobuf.sampleRate_ = this.sampleRate_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                audioFormatProtobuf.bitDepth_ = this.bitDepth_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                audioFormatProtobuf.codec_ = this.codec_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                audioFormatProtobuf.spatialized_ = this.spatialized_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                audioFormatProtobuf.multiChannel_ = this.multiChannel_;
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                audioFormatProtobuf.channelLayout_ = this.channelLayout_;
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                audioFormatProtobuf.audioChannelLayoutDescription_ = this.audioChannelLayoutDescription_;
                i10 |= 256;
            }
            if ((i11 & 512) != 0) {
                audioFormatProtobuf.groupID_ = this.groupID_;
                i10 |= 512;
            }
            if ((i11 & 1024) != 0) {
                audioFormatProtobuf.stableVariantID_ = this.stableVariantID_;
                i10 |= 1024;
            }
            if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                audioFormatProtobuf.renderingMode_ = this.renderingMode_;
                i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            audioFormatProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRContentItemProto.internal_static_AudioFormatProtobuf_descriptor;
        }

        public Builder clearAudioChannelLayoutDescription() {
            this.audioChannelLayoutDescription_ = AudioFormatProtobuf.getDefaultInstance().getAudioChannelLayoutDescription();
            this.bitField0_ &= -257;
            onChanged();
            return this;
        }

        public Builder clearBitDepth() {
            this.bitField0_ &= -9;
            this.bitDepth_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearBitrate() {
            this.bitField0_ &= -3;
            this.bitrate_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearChannelLayout() {
            this.bitField0_ &= -129;
            this.channelLayout_ = 0;
            onChanged();
            return this;
        }

        public Builder clearCodec() {
            this.bitField0_ &= -17;
            this.codec_ = 0;
            onChanged();
            return this;
        }

        public Builder clearGroupID() {
            this.groupID_ = AudioFormatProtobuf.getDefaultInstance().getGroupID();
            this.bitField0_ &= -513;
            onChanged();
            return this;
        }

        public Builder clearMultiChannel() {
            this.bitField0_ &= -65;
            this.multiChannel_ = false;
            onChanged();
            return this;
        }

        public Builder clearRenderingMode() {
            this.bitField0_ &= -2049;
            this.renderingMode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearSampleRate() {
            this.bitField0_ &= -5;
            this.sampleRate_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearSpatialized() {
            this.bitField0_ &= -33;
            this.spatialized_ = false;
            onChanged();
            return this;
        }

        public Builder clearStableVariantID() {
            this.stableVariantID_ = AudioFormatProtobuf.getDefaultInstance().getStableVariantID();
            this.bitField0_ &= -1025;
            onChanged();
            return this;
        }

        public Builder clearTier() {
            this.bitField0_ &= -2;
            this.tier_ = 0;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public String getAudioChannelLayoutDescription() {
            Object obj = this.audioChannelLayoutDescription_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.audioChannelLayoutDescription_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public AbstractC17989h getAudioChannelLayoutDescriptionBytes() {
            Object obj = this.audioChannelLayoutDescription_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.audioChannelLayoutDescription_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public long getBitDepth() {
            return this.bitDepth_;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public long getBitrate() {
            return this.bitrate_;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public int getChannelLayout() {
            return this.channelLayout_;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public int getCodec() {
            return this.codec_;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_AudioFormatProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public String getGroupID() {
            Object obj = this.groupID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.groupID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public AbstractC17989h getGroupIDBytes() {
            Object obj = this.groupID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.groupID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean getMultiChannel() {
            return this.multiChannel_;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public AudioFormatRenderingMode getRenderingMode() {
            AudioFormatRenderingMode audioFormatRenderingModeForNumber = AudioFormatRenderingMode.forNumber(this.renderingMode_);
            return audioFormatRenderingModeForNumber == null ? AudioFormatRenderingMode.Unknown : audioFormatRenderingModeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public long getSampleRate() {
            return this.sampleRate_;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean getSpatialized() {
            return this.spatialized_;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public String getStableVariantID() {
            Object obj = this.stableVariantID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.stableVariantID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public AbstractC17989h getStableVariantIDBytes() {
            Object obj = this.stableVariantID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.stableVariantID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public AudioFormatTier getTier() {
            AudioFormatTier audioFormatTierForNumber = AudioFormatTier.forNumber(this.tier_);
            return audioFormatTierForNumber == null ? AudioFormatTier.LowBandwidthStereo : audioFormatTierForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasAudioChannelLayoutDescription() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasBitDepth() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasBitrate() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasChannelLayout() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasCodec() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasGroupID() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasMultiChannel() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasRenderingMode() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasSampleRate() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasSpatialized() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasStableVariantID() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public boolean hasTier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRContentItemProto.internal_static_AudioFormatProtobuf_fieldAccessorTable;
            fVar.m23256c(AudioFormatProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setAudioChannelLayoutDescription(String str) {
            str.getClass();
            this.audioChannelLayoutDescription_ = str;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setAudioChannelLayoutDescriptionBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.audioChannelLayoutDescription_ = abstractC17989h;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setBitDepth(long j10) {
            this.bitDepth_ = j10;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setBitrate(long j10) {
            this.bitrate_ = j10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setChannelLayout(int i10) {
            this.channelLayout_ = i10;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setCodec(int i10) {
            this.codec_ = i10;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setGroupID(String str) {
            str.getClass();
            this.groupID_ = str;
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setGroupIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.groupID_ = abstractC17989h;
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setMultiChannel(boolean z10) {
            this.multiChannel_ = z10;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setRenderingMode(AudioFormatRenderingMode audioFormatRenderingMode) {
            audioFormatRenderingMode.getClass();
            this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            this.renderingMode_ = audioFormatRenderingMode.getNumber();
            onChanged();
            return this;
        }

        public Builder setSampleRate(long j10) {
            this.sampleRate_ = j10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setSpatialized(boolean z10) {
            this.spatialized_ = z10;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setStableVariantID(String str) {
            str.getClass();
            this.stableVariantID_ = str;
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setStableVariantIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.stableVariantID_ = abstractC17989h;
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setTier(AudioFormatTier audioFormatTier) {
            audioFormatTier.getClass();
            this.bitField0_ |= 1;
            this.tier_ = audioFormatTier.getNumber();
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.tier_ = 0;
            this.audioChannelLayoutDescription_ = "";
            this.groupID_ = "";
            this.stableVariantID_ = "";
            this.renderingMode_ = 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public AudioFormatProtobuf build() {
            AudioFormatProtobuf audioFormatProtobufBuildPartial = buildPartial();
            if (audioFormatProtobufBuildPartial.isInitialized()) {
                return audioFormatProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) audioFormatProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public AudioFormatProtobuf buildPartial() {
            AudioFormatProtobuf audioFormatProtobuf = new AudioFormatProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(audioFormatProtobuf);
            }
            onBuilt();
            return audioFormatProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public AudioFormatProtobuf getDefaultInstanceForType() {
            return AudioFormatProtobuf.getDefaultInstance();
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
            this.tier_ = 0;
            this.bitrate_ = 0L;
            this.sampleRate_ = 0L;
            this.bitDepth_ = 0L;
            this.codec_ = 0;
            this.spatialized_ = false;
            this.multiChannel_ = false;
            this.channelLayout_ = 0;
            this.audioChannelLayoutDescription_ = "";
            this.groupID_ = "";
            this.stableVariantID_ = "";
            this.renderingMode_ = 0;
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof AudioFormatProtobuf) {
                return mergeFrom((AudioFormatProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.tier_ = 0;
            this.audioChannelLayoutDescription_ = "";
            this.groupID_ = "";
            this.stableVariantID_ = "";
            this.renderingMode_ = 0;
        }

        public Builder mergeFrom(AudioFormatProtobuf audioFormatProtobuf) {
            if (audioFormatProtobuf == AudioFormatProtobuf.getDefaultInstance()) {
                return this;
            }
            if (audioFormatProtobuf.hasTier()) {
                setTier(audioFormatProtobuf.getTier());
            }
            if (audioFormatProtobuf.hasBitrate()) {
                setBitrate(audioFormatProtobuf.getBitrate());
            }
            if (audioFormatProtobuf.hasSampleRate()) {
                setSampleRate(audioFormatProtobuf.getSampleRate());
            }
            if (audioFormatProtobuf.hasBitDepth()) {
                setBitDepth(audioFormatProtobuf.getBitDepth());
            }
            if (audioFormatProtobuf.hasCodec()) {
                setCodec(audioFormatProtobuf.getCodec());
            }
            if (audioFormatProtobuf.hasSpatialized()) {
                setSpatialized(audioFormatProtobuf.getSpatialized());
            }
            if (audioFormatProtobuf.hasMultiChannel()) {
                setMultiChannel(audioFormatProtobuf.getMultiChannel());
            }
            if (audioFormatProtobuf.hasChannelLayout()) {
                setChannelLayout(audioFormatProtobuf.getChannelLayout());
            }
            if (audioFormatProtobuf.hasAudioChannelLayoutDescription()) {
                this.audioChannelLayoutDescription_ = audioFormatProtobuf.audioChannelLayoutDescription_;
                this.bitField0_ |= 256;
                onChanged();
            }
            if (audioFormatProtobuf.hasGroupID()) {
                this.groupID_ = audioFormatProtobuf.groupID_;
                this.bitField0_ |= 512;
                onChanged();
            }
            if (audioFormatProtobuf.hasStableVariantID()) {
                this.stableVariantID_ = audioFormatProtobuf.stableVariantID_;
                this.bitField0_ |= 1024;
                onChanged();
            }
            if (audioFormatProtobuf.hasRenderingMode()) {
                setRenderingMode(audioFormatProtobuf.getRenderingMode());
            }
            mo32335mergeUnknownFields(audioFormatProtobuf.getUnknownFields());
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
                        switch (iMo23461F) {
                            case 0:
                                break;
                            case 8:
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (AudioFormatTier.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(1, iMo23475o);
                                } else {
                                    this.tier_ = iMo23475o;
                                    this.bitField0_ |= 1;
                                    continue;
                                }
                                break;
                            case 16:
                                this.bitrate_ = abstractC17991i.mo23481u();
                                this.bitField0_ |= 2;
                                continue;
                            case 24:
                                this.sampleRate_ = abstractC17991i.mo23481u();
                                this.bitField0_ |= 4;
                                continue;
                            case 32:
                                this.bitDepth_ = abstractC17991i.mo23481u();
                                this.bitField0_ |= 8;
                                continue;
                            case 40:
                                this.codec_ = abstractC17991i.mo23462G();
                                this.bitField0_ |= 16;
                                continue;
                            case 48:
                                this.spatialized_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 32;
                                continue;
                            case 56:
                                this.multiChannel_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 64;
                                continue;
                            case 64:
                                this.channelLayout_ = abstractC17991i.mo23462G();
                                this.bitField0_ |= 128;
                                continue;
                            case 74:
                                this.audioChannelLayoutDescription_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 256;
                                continue;
                            case 82:
                                this.groupID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 512;
                                continue;
                            case 90:
                                this.stableVariantID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1024;
                                continue;
                            case 96:
                                int iMo23475o2 = abstractC17991i.mo23475o();
                                if (AudioFormatRenderingMode.forNumber(iMo23475o2) == null) {
                                    mergeUnknownVarintField(12, iMo23475o2);
                                } else {
                                    this.renderingMode_ = iMo23475o2;
                                    this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                    continue;
                                }
                                break;
                            default:
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                    break;
                                }
                                break;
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

    public /* synthetic */ AudioFormatProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static AudioFormatProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRContentItemProto.internal_static_AudioFormatProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static AudioFormatProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (AudioFormatProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static AudioFormatProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<AudioFormatProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AudioFormatProtobuf)) {
            return super.equals(obj);
        }
        AudioFormatProtobuf audioFormatProtobuf = (AudioFormatProtobuf) obj;
        if (hasTier() != audioFormatProtobuf.hasTier()) {
            return false;
        }
        if ((hasTier() && this.tier_ != audioFormatProtobuf.tier_) || hasBitrate() != audioFormatProtobuf.hasBitrate()) {
            return false;
        }
        if ((hasBitrate() && getBitrate() != audioFormatProtobuf.getBitrate()) || hasSampleRate() != audioFormatProtobuf.hasSampleRate()) {
            return false;
        }
        if ((hasSampleRate() && getSampleRate() != audioFormatProtobuf.getSampleRate()) || hasBitDepth() != audioFormatProtobuf.hasBitDepth()) {
            return false;
        }
        if ((hasBitDepth() && getBitDepth() != audioFormatProtobuf.getBitDepth()) || hasCodec() != audioFormatProtobuf.hasCodec()) {
            return false;
        }
        if ((hasCodec() && getCodec() != audioFormatProtobuf.getCodec()) || hasSpatialized() != audioFormatProtobuf.hasSpatialized()) {
            return false;
        }
        if ((hasSpatialized() && getSpatialized() != audioFormatProtobuf.getSpatialized()) || hasMultiChannel() != audioFormatProtobuf.hasMultiChannel()) {
            return false;
        }
        if ((hasMultiChannel() && getMultiChannel() != audioFormatProtobuf.getMultiChannel()) || hasChannelLayout() != audioFormatProtobuf.hasChannelLayout()) {
            return false;
        }
        if ((hasChannelLayout() && getChannelLayout() != audioFormatProtobuf.getChannelLayout()) || hasAudioChannelLayoutDescription() != audioFormatProtobuf.hasAudioChannelLayoutDescription()) {
            return false;
        }
        if ((hasAudioChannelLayoutDescription() && !getAudioChannelLayoutDescription().equals(audioFormatProtobuf.getAudioChannelLayoutDescription())) || hasGroupID() != audioFormatProtobuf.hasGroupID()) {
            return false;
        }
        if ((hasGroupID() && !getGroupID().equals(audioFormatProtobuf.getGroupID())) || hasStableVariantID() != audioFormatProtobuf.hasStableVariantID()) {
            return false;
        }
        if ((!hasStableVariantID() || getStableVariantID().equals(audioFormatProtobuf.getStableVariantID())) && hasRenderingMode() == audioFormatProtobuf.hasRenderingMode()) {
            return (!hasRenderingMode() || this.renderingMode_ == audioFormatProtobuf.renderingMode_) && getUnknownFields().equals(audioFormatProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public String getAudioChannelLayoutDescription() {
        Object obj = this.audioChannelLayoutDescription_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.audioChannelLayoutDescription_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public AbstractC17989h getAudioChannelLayoutDescriptionBytes() {
        Object obj = this.audioChannelLayoutDescription_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.audioChannelLayoutDescription_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public long getBitDepth() {
        return this.bitDepth_;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public long getBitrate() {
        return this.bitrate_;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public int getChannelLayout() {
        return this.channelLayout_;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public int getCodec() {
        return this.codec_;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public String getGroupID() {
        Object obj = this.groupID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.groupID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public AbstractC17989h getGroupIDBytes() {
        Object obj = this.groupID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.groupID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean getMultiChannel() {
        return this.multiChannel_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<AudioFormatProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public AudioFormatRenderingMode getRenderingMode() {
        AudioFormatRenderingMode audioFormatRenderingModeForNumber = AudioFormatRenderingMode.forNumber(this.renderingMode_);
        return audioFormatRenderingModeForNumber == null ? AudioFormatRenderingMode.Unknown : audioFormatRenderingModeForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public long getSampleRate() {
        return this.sampleRate_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.tier_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23563f += AbstractC17995k.m23570m(2, this.bitrate_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23563f += AbstractC17995k.m23570m(3, this.sampleRate_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23563f += AbstractC17995k.m23570m(4, this.bitDepth_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23563f += AbstractC17995k.m23575r(5, this.codec_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM23563f += AbstractC17995k.m23559b(6);
        }
        if ((this.bitField0_ & 64) != 0) {
            iM23563f += AbstractC17995k.m23559b(7);
        }
        if ((this.bitField0_ & 128) != 0) {
            iM23563f += AbstractC17995k.m23575r(8, this.channelLayout_);
        }
        if ((this.bitField0_ & 256) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(9, this.audioChannelLayoutDescription_);
        }
        if ((this.bitField0_ & 512) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(10, this.groupID_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(11, this.stableVariantID_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            iM23563f += AbstractC17995k.m23563f(12, this.renderingMode_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23563f;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean getSpatialized() {
        return this.spatialized_;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public String getStableVariantID() {
        Object obj = this.stableVariantID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.stableVariantID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public AbstractC17989h getStableVariantIDBytes() {
        Object obj = this.stableVariantID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.stableVariantID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public AudioFormatTier getTier() {
        AudioFormatTier audioFormatTierForNumber = AudioFormatTier.forNumber(this.tier_);
        return audioFormatTierForNumber == null ? AudioFormatTier.LowBandwidthStereo : audioFormatTierForNumber;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasAudioChannelLayoutDescription() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasBitDepth() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasBitrate() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasChannelLayout() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasCodec() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasGroupID() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasMultiChannel() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasRenderingMode() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasSampleRate() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasSpatialized() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasStableVariantID() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean hasTier() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasTier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.tier_;
        }
        if (hasBitrate()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + C17949K.m23278c(getBitrate());
        }
        if (hasSampleRate()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + C17949K.m23278c(getSampleRate());
        }
        if (hasBitDepth()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + C17949K.m23278c(getBitDepth());
        }
        if (hasCodec()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getCodec();
        }
        if (hasSpatialized()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + C17949K.m23277b(getSpatialized());
        }
        if (hasMultiChannel()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + C17949K.m23277b(getMultiChannel());
        }
        if (hasChannelLayout()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getChannelLayout();
        }
        if (hasAudioChannelLayoutDescription()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + getAudioChannelLayoutDescription().hashCode();
        }
        if (hasGroupID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 10, 53) + getGroupID().hashCode();
        }
        if (hasStableVariantID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 11, 53) + getStableVariantID().hashCode();
        }
        if (hasRenderingMode()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 12, 53) + this.renderingMode_;
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRContentItemProto.internal_static_AudioFormatProtobuf_fieldAccessorTable;
        fVar.m23256c(AudioFormatProtobuf.class, Builder.class);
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
        return new AudioFormatProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.tier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23598T(2, this.bitrate_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23598T(3, this.sampleRate_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23598T(4, this.bitDepth_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23596R(5, this.codec_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC17995k.mo23602x(6, this.spatialized_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC17995k.mo23602x(7, this.multiChannel_);
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC17995k.mo23596R(8, this.channelLayout_);
        }
        if ((this.bitField0_ & 256) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 9, this.audioChannelLayoutDescription_);
        }
        if ((this.bitField0_ & 512) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 10, this.groupID_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 11, this.stableVariantID_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            abstractC17995k.mo23586H(12, this.renderingMode_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private AudioFormatProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.tier_ = 0;
        this.bitrate_ = 0L;
        this.sampleRate_ = 0L;
        this.bitDepth_ = 0L;
        this.codec_ = 0;
        this.spatialized_ = false;
        this.multiChannel_ = false;
        this.channelLayout_ = 0;
        this.audioChannelLayoutDescription_ = "";
        this.groupID_ = "";
        this.stableVariantID_ = "";
        this.renderingMode_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(AudioFormatProtobuf audioFormatProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(audioFormatProtobuf);
    }

    public static AudioFormatProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static AudioFormatProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (AudioFormatProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static AudioFormatProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public AudioFormatProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static AudioFormatProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static AudioFormatProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static AudioFormatProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static AudioFormatProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (AudioFormatProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static AudioFormatProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (AudioFormatProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static AudioFormatProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (AudioFormatProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static AudioFormatProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (AudioFormatProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }

    private AudioFormatProtobuf() {
        this.tier_ = 0;
        this.bitrate_ = 0L;
        this.sampleRate_ = 0L;
        this.bitDepth_ = 0L;
        this.codec_ = 0;
        this.spatialized_ = false;
        this.multiChannel_ = false;
        this.channelLayout_ = 0;
        this.audioChannelLayoutDescription_ = "";
        this.groupID_ = "";
        this.stableVariantID_ = "";
        this.renderingMode_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.tier_ = 0;
        this.audioChannelLayoutDescription_ = "";
        this.groupID_ = "";
        this.stableVariantID_ = "";
        this.renderingMode_ = 0;
    }
}
