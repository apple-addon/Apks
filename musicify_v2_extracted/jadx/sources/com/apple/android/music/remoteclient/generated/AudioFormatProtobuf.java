package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.android.exoplayer2.C;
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
public final class AudioFormatProtobuf extends I implements AudioFormatProtobufOrBuilder {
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
    public static final InterfaceC4912s0<AudioFormatProtobuf> PARSER = new AbstractC4880c<AudioFormatProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public AudioFormatProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = AudioFormatProtobuf.newBuilder();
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
    public enum AudioFormatRenderingMode implements K.c {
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
        private static final K.d<AudioFormatRenderingMode> internalValueMap = new K.d<AudioFormatRenderingMode>() { // from class: com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatRenderingMode.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AudioFormatRenderingMode m34findValueByNumber(int i10) {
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

        public static final C4908q.e getDescriptor() {
            return AudioFormatProtobuf.getDescriptor().r().get(1);
        }

        public static K.d<AudioFormatRenderingMode> internalGetValueMap() {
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
        public static AudioFormatRenderingMode valueOf(int i10) {
            return forNumber(i10);
        }

        public static AudioFormatRenderingMode valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum AudioFormatTier implements K.c {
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
        private static final K.d<AudioFormatTier> internalValueMap = new K.d<AudioFormatTier>() { // from class: com.apple.android.music.remoteclient.generated.AudioFormatProtobuf.AudioFormatTier.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AudioFormatTier m35findValueByNumber(int i10) {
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

        public static final C4908q.e getDescriptor() {
            return AudioFormatProtobuf.getDescriptor().r().get(0);
        }

        public static K.d<AudioFormatTier> internalGetValueMap() {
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
        public static AudioFormatTier valueOf(int i10) {
            return forNumber(i10);
        }

        public static AudioFormatTier valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements AudioFormatProtobufOrBuilder {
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
            if ((i11 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                audioFormatProtobuf.renderingMode_ = this.renderingMode_;
                i10 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            audioFormatProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.audioChannelLayoutDescription_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public AbstractC4890h getAudioChannelLayoutDescriptionBytes() {
            Object obj = this.audioChannelLayoutDescription_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.audioChannelLayoutDescription_ = c0647hG;
            return c0647hG;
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_AudioFormatProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public String getGroupID() {
            Object obj = this.groupID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.groupID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public AbstractC4890h getGroupIDBytes() {
            Object obj = this.groupID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.groupID_ = c0647hG;
            return c0647hG;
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.stableVariantID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
        public AbstractC4890h getStableVariantIDBytes() {
            Object obj = this.stableVariantID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.stableVariantID_ = c0647hG;
            return c0647hG;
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
            return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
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

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRContentItemProto.internal_static_AudioFormatProtobuf_fieldAccessorTable;
            fVar.c(AudioFormatProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public Builder setAudioChannelLayoutDescriptionBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.audioChannelLayoutDescription_ = abstractC4890h;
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

        public Builder setGroupIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.groupID_ = abstractC4890h;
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
            this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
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

        public Builder setStableVariantIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.stableVariantID_ = abstractC4890h;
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

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.tier_ = 0;
            this.audioChannelLayoutDescription_ = "";
            this.groupID_ = "";
            this.stableVariantID_ = "";
            this.renderingMode_ = 0;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public AudioFormatProtobuf build() {
            AudioFormatProtobuf audioFormatProtobufBuildPartial = buildPartial();
            if (audioFormatProtobufBuildPartial.isInitialized()) {
                return audioFormatProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) audioFormatProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public AudioFormatProtobuf buildPartial() {
            AudioFormatProtobuf audioFormatProtobuf = new AudioFormatProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(audioFormatProtobuf);
            }
            onBuilt();
            return audioFormatProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public AudioFormatProtobuf getDefaultInstanceForType() {
            return AudioFormatProtobuf.getDefaultInstance();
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof AudioFormatProtobuf) {
                return mergeFrom((AudioFormatProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        private Builder(I.c cVar) {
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
            mo30mergeUnknownFields(audioFormatProtobuf.getUnknownFields());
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
                        switch (iF) {
                            case 0:
                                break;
                            case 8:
                                int iO = abstractC4892i.o();
                                if (AudioFormatTier.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.tier_ = iO;
                                    this.bitField0_ |= 1;
                                    continue;
                                }
                                break;
                            case 16:
                                this.bitrate_ = abstractC4892i.u();
                                this.bitField0_ |= 2;
                                continue;
                            case 24:
                                this.sampleRate_ = abstractC4892i.u();
                                this.bitField0_ |= 4;
                                continue;
                            case 32:
                                this.bitDepth_ = abstractC4892i.u();
                                this.bitField0_ |= 8;
                                continue;
                            case 40:
                                this.codec_ = abstractC4892i.G();
                                this.bitField0_ |= 16;
                                continue;
                            case 48:
                                this.spatialized_ = abstractC4892i.l();
                                this.bitField0_ |= 32;
                                continue;
                            case 56:
                                this.multiChannel_ = abstractC4892i.l();
                                this.bitField0_ |= 64;
                                continue;
                            case 64:
                                this.channelLayout_ = abstractC4892i.G();
                                this.bitField0_ |= 128;
                                continue;
                            case 74:
                                this.audioChannelLayoutDescription_ = abstractC4892i.m();
                                this.bitField0_ |= 256;
                                continue;
                            case 82:
                                this.groupID_ = abstractC4892i.m();
                                this.bitField0_ |= 512;
                                continue;
                            case 90:
                                this.stableVariantID_ = abstractC4892i.m();
                                this.bitField0_ |= 1024;
                                continue;
                            case 96:
                                int iO2 = abstractC4892i.o();
                                if (AudioFormatRenderingMode.forNumber(iO2) == null) {
                                    mergeUnknownVarintField(12, iO2);
                                } else {
                                    this.renderingMode_ = iO2;
                                    this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                    continue;
                                }
                                break;
                            default:
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    break;
                                }
                                break;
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

    public /* synthetic */ AudioFormatProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static AudioFormatProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRContentItemProto.internal_static_AudioFormatProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static AudioFormatProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (AudioFormatProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static AudioFormatProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<AudioFormatProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.audioChannelLayoutDescription_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public AbstractC4890h getAudioChannelLayoutDescriptionBytes() {
        Object obj = this.audioChannelLayoutDescription_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.audioChannelLayoutDescription_ = c0647hG;
        return c0647hG;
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.groupID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public AbstractC4890h getGroupIDBytes() {
        Object obj = this.groupID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.groupID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public boolean getMultiChannel() {
        return this.multiChannel_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<AudioFormatProtobuf> getParserForType() {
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

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.tier_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iF += AbstractC4896k.m(2, this.bitrate_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iF += AbstractC4896k.m(3, this.sampleRate_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iF += AbstractC4896k.m(4, this.bitDepth_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iF += AbstractC4896k.r(5, this.codec_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iF += AbstractC4896k.b(6);
        }
        if ((this.bitField0_ & 64) != 0) {
            iF += AbstractC4896k.b(7);
        }
        if ((this.bitField0_ & 128) != 0) {
            iF += AbstractC4896k.r(8, this.channelLayout_);
        }
        if ((this.bitField0_ & 256) != 0) {
            iF += I.computeStringSize(9, this.audioChannelLayoutDescription_);
        }
        if ((this.bitField0_ & 512) != 0) {
            iF += I.computeStringSize(10, this.groupID_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            iF += I.computeStringSize(11, this.stableVariantID_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            iF += AbstractC4896k.f(12, this.renderingMode_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iF;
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.stableVariantID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public AbstractC4890h getStableVariantIDBytes() {
        Object obj = this.stableVariantID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.stableVariantID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioFormatProtobufOrBuilder
    public AudioFormatTier getTier() {
        AudioFormatTier audioFormatTierForNumber = AudioFormatTier.forNumber(this.tier_);
        return audioFormatTierForNumber == null ? AudioFormatTier.LowBandwidthStereo : audioFormatTierForNumber;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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
        return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasTier()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.tier_;
        }
        if (hasBitrate()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + K.c(getBitrate());
        }
        if (hasSampleRate()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + K.c(getSampleRate());
        }
        if (hasBitDepth()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + K.c(getBitDepth());
        }
        if (hasCodec()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getCodec();
        }
        if (hasSpatialized()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + K.b(getSpatialized());
        }
        if (hasMultiChannel()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + K.b(getMultiChannel());
        }
        if (hasChannelLayout()) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getChannelLayout();
        }
        if (hasAudioChannelLayoutDescription()) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + getAudioChannelLayoutDescription().hashCode();
        }
        if (hasGroupID()) {
            iHashCode = b.a(iHashCode, 37, 10, 53) + getGroupID().hashCode();
        }
        if (hasStableVariantID()) {
            iHashCode = b.a(iHashCode, 37, 11, 53) + getStableVariantID().hashCode();
        }
        if (hasRenderingMode()) {
            iHashCode = b.a(iHashCode, 37, 12, 53) + this.renderingMode_;
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRContentItemProto.internal_static_AudioFormatProtobuf_fieldAccessorTable;
        fVar.c(AudioFormatProtobuf.class, Builder.class);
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
        return new AudioFormatProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.tier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.T(2, this.bitrate_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.T(3, this.sampleRate_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.T(4, this.bitDepth_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.R(5, this.codec_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC4896k.x(6, this.spatialized_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC4896k.x(7, this.multiChannel_);
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC4896k.R(8, this.channelLayout_);
        }
        if ((this.bitField0_ & 256) != 0) {
            I.writeString(abstractC4896k, 9, this.audioChannelLayoutDescription_);
        }
        if ((this.bitField0_ & 512) != 0) {
            I.writeString(abstractC4896k, 10, this.groupID_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            I.writeString(abstractC4896k, 11, this.stableVariantID_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            abstractC4896k.H(12, this.renderingMode_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private AudioFormatProtobuf(I.b<?> bVar) {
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

    public static AudioFormatProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static AudioFormatProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (AudioFormatProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static AudioFormatProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public AudioFormatProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static AudioFormatProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static AudioFormatProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static AudioFormatProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static AudioFormatProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (AudioFormatProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static AudioFormatProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (AudioFormatProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static AudioFormatProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (AudioFormatProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static AudioFormatProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (AudioFormatProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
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
