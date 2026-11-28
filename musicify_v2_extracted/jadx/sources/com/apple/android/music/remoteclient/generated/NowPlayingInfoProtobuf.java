package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.apple.android.music.playback.BR;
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
public final class NowPlayingInfoProtobuf extends I implements NowPlayingInfoProtobufOrBuilder {
    public static final int ALBUM_FIELD_NUMBER = 1;
    public static final int ARTIST_FIELD_NUMBER = 2;
    public static final int ARTWORKDATADIGEST_FIELD_NUMBER = 16;
    public static final int DURATION_FIELD_NUMBER = 3;
    public static final int ELAPSEDTIME_FIELD_NUMBER = 4;
    public static final int ISADVERTISEMENT_FIELD_NUMBER = 18;
    public static final int ISALWAYSLIVE_FIELD_NUMBER = 17;
    public static final int ISEXPLICITTRACK_FIELD_NUMBER = 11;
    public static final int ISMUSICAPP_FIELD_NUMBER = 12;
    public static final int PLAYBACKRATE_FIELD_NUMBER = 5;
    public static final int RADIOSTATIONHASH_FIELD_NUMBER = 14;
    public static final int RADIOSTATIONIDENTIFIER_FIELD_NUMBER = 13;
    public static final int RADIOSTATIONNAME_FIELD_NUMBER = 15;
    public static final int REPEATMODE_FIELD_NUMBER = 6;
    public static final int SHUFFLEMODE_FIELD_NUMBER = 7;
    public static final int TIMESTAMP_FIELD_NUMBER = 8;
    public static final int TITLE_FIELD_NUMBER = 9;
    public static final int UNIQUEIDENTIFIER_FIELD_NUMBER = 10;
    private static final long serialVersionUID = 0;
    private volatile Object album_;
    private volatile Object artist_;
    private AbstractC4890h artworkDataDigest_;
    private int bitField0_;
    private double duration_;
    private double elapsedTime_;
    private boolean isAdvertisement_;
    private boolean isAlwaysLive_;
    private boolean isExplicitTrack_;
    private boolean isMusicApp_;
    private byte memoizedIsInitialized;
    private float playbackRate_;
    private volatile Object radioStationHash_;
    private long radioStationIdentifier_;
    private volatile Object radioStationName_;
    private int repeatMode_;
    private int shuffleMode_;
    private double timestamp_;
    private volatile Object title_;
    private long uniqueIdentifier_;
    private static final NowPlayingInfoProtobuf DEFAULT_INSTANCE = new NowPlayingInfoProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<NowPlayingInfoProtobuf> PARSER = new AbstractC4880c<NowPlayingInfoProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public NowPlayingInfoProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = NowPlayingInfoProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements NowPlayingInfoProtobufOrBuilder {
        private Object album_;
        private Object artist_;
        private AbstractC4890h artworkDataDigest_;
        private int bitField0_;
        private double duration_;
        private double elapsedTime_;
        private boolean isAdvertisement_;
        private boolean isAlwaysLive_;
        private boolean isExplicitTrack_;
        private boolean isMusicApp_;
        private float playbackRate_;
        private Object radioStationHash_;
        private long radioStationIdentifier_;
        private Object radioStationName_;
        private int repeatMode_;
        private int shuffleMode_;
        private double timestamp_;
        private Object title_;
        private long uniqueIdentifier_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(NowPlayingInfoProtobuf nowPlayingInfoProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                nowPlayingInfoProtobuf.album_ = this.album_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                nowPlayingInfoProtobuf.artist_ = this.artist_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                nowPlayingInfoProtobuf.duration_ = this.duration_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                nowPlayingInfoProtobuf.elapsedTime_ = this.elapsedTime_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                nowPlayingInfoProtobuf.playbackRate_ = this.playbackRate_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                nowPlayingInfoProtobuf.repeatMode_ = this.repeatMode_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                nowPlayingInfoProtobuf.shuffleMode_ = this.shuffleMode_;
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                nowPlayingInfoProtobuf.timestamp_ = this.timestamp_;
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                nowPlayingInfoProtobuf.title_ = this.title_;
                i10 |= 256;
            }
            if ((i11 & 512) != 0) {
                nowPlayingInfoProtobuf.uniqueIdentifier_ = this.uniqueIdentifier_;
                i10 |= 512;
            }
            if ((i11 & 1024) != 0) {
                nowPlayingInfoProtobuf.isExplicitTrack_ = this.isExplicitTrack_;
                i10 |= 1024;
            }
            if ((i11 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                nowPlayingInfoProtobuf.isMusicApp_ = this.isMusicApp_;
                i10 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & 4096) != 0) {
                nowPlayingInfoProtobuf.radioStationIdentifier_ = this.radioStationIdentifier_;
                i10 |= 4096;
            }
            if ((i11 & C.ROLE_FLAG_EASY_TO_READ) != 0) {
                nowPlayingInfoProtobuf.radioStationHash_ = this.radioStationHash_;
                i10 |= C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i11 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                nowPlayingInfoProtobuf.radioStationName_ = this.radioStationName_;
                i10 |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((i11 & 32768) != 0) {
                nowPlayingInfoProtobuf.artworkDataDigest_ = this.artworkDataDigest_;
                i10 |= 32768;
            }
            if ((i11 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                nowPlayingInfoProtobuf.isAlwaysLive_ = this.isAlwaysLive_;
                i10 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i11 & 131072) != 0) {
                nowPlayingInfoProtobuf.isAdvertisement_ = this.isAdvertisement_;
                i10 |= 131072;
            }
            nowPlayingInfoProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_descriptor;
        }

        public Builder clearAlbum() {
            this.album_ = NowPlayingInfoProtobuf.getDefaultInstance().getAlbum();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearArtist() {
            this.artist_ = NowPlayingInfoProtobuf.getDefaultInstance().getArtist();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearArtworkDataDigest() {
            this.bitField0_ &= -32769;
            this.artworkDataDigest_ = NowPlayingInfoProtobuf.getDefaultInstance().getArtworkDataDigest();
            onChanged();
            return this;
        }

        public Builder clearDuration() {
            this.bitField0_ &= -5;
            this.duration_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearElapsedTime() {
            this.bitField0_ &= -9;
            this.elapsedTime_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearIsAdvertisement() {
            this.bitField0_ &= -131073;
            this.isAdvertisement_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsAlwaysLive() {
            this.bitField0_ &= -65537;
            this.isAlwaysLive_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsExplicitTrack() {
            this.bitField0_ &= -1025;
            this.isExplicitTrack_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsMusicApp() {
            this.bitField0_ &= -2049;
            this.isMusicApp_ = false;
            onChanged();
            return this;
        }

        public Builder clearPlaybackRate() {
            this.bitField0_ &= -17;
            this.playbackRate_ = 0.0f;
            onChanged();
            return this;
        }

        public Builder clearRadioStationHash() {
            this.radioStationHash_ = NowPlayingInfoProtobuf.getDefaultInstance().getRadioStationHash();
            this.bitField0_ &= -8193;
            onChanged();
            return this;
        }

        public Builder clearRadioStationIdentifier() {
            this.bitField0_ &= -4097;
            this.radioStationIdentifier_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearRadioStationName() {
            this.radioStationName_ = NowPlayingInfoProtobuf.getDefaultInstance().getRadioStationName();
            this.bitField0_ &= -16385;
            onChanged();
            return this;
        }

        public Builder clearRepeatMode() {
            this.bitField0_ &= -33;
            this.repeatMode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearShuffleMode() {
            this.bitField0_ &= -65;
            this.shuffleMode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearTimestamp() {
            this.bitField0_ &= -129;
            this.timestamp_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearTitle() {
            this.title_ = NowPlayingInfoProtobuf.getDefaultInstance().getTitle();
            this.bitField0_ &= -257;
            onChanged();
            return this;
        }

        public Builder clearUniqueIdentifier() {
            this.bitField0_ &= -513;
            this.uniqueIdentifier_ = 0L;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public String getAlbum() {
            Object obj = this.album_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.album_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public AbstractC4890h getAlbumBytes() {
            Object obj = this.album_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.album_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public String getArtist() {
            Object obj = this.artist_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.artist_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public AbstractC4890h getArtistBytes() {
            Object obj = this.artist_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.artist_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public AbstractC4890h getArtworkDataDigest() {
            return this.artworkDataDigest_;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public double getDuration() {
            return this.duration_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public double getElapsedTime() {
            return this.elapsedTime_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean getIsAdvertisement() {
            return this.isAdvertisement_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean getIsAlwaysLive() {
            return this.isAlwaysLive_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean getIsExplicitTrack() {
            return this.isExplicitTrack_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean getIsMusicApp() {
            return this.isMusicApp_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public float getPlaybackRate() {
            return this.playbackRate_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public String getRadioStationHash() {
            Object obj = this.radioStationHash_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.radioStationHash_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public AbstractC4890h getRadioStationHashBytes() {
            Object obj = this.radioStationHash_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.radioStationHash_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public long getRadioStationIdentifier() {
            return this.radioStationIdentifier_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public String getRadioStationName() {
            Object obj = this.radioStationName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.radioStationName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public AbstractC4890h getRadioStationNameBytes() {
            Object obj = this.radioStationName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.radioStationName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public RepeatModeProtobuf getRepeatMode() {
            RepeatModeProtobuf repeatModeProtobufForNumber = RepeatModeProtobuf.forNumber(this.repeatMode_);
            return repeatModeProtobufForNumber == null ? RepeatModeProtobuf.RepeatModeProtobuf_Unknown : repeatModeProtobufForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public ShuffleModeProtobuf getShuffleMode() {
            ShuffleModeProtobuf shuffleModeProtobufForNumber = ShuffleModeProtobuf.forNumber(this.shuffleMode_);
            return shuffleModeProtobufForNumber == null ? ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown : shuffleModeProtobufForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public double getTimestamp() {
            return this.timestamp_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public String getTitle() {
            Object obj = this.title_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.title_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public AbstractC4890h getTitleBytes() {
            Object obj = this.title_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.title_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public long getUniqueIdentifier() {
            return this.uniqueIdentifier_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasAlbum() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasArtist() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasArtworkDataDigest() {
            return (this.bitField0_ & 32768) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasDuration() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasElapsedTime() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasIsAdvertisement() {
            return (this.bitField0_ & 131072) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasIsAlwaysLive() {
            return (this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasIsExplicitTrack() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasIsMusicApp() {
            return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasPlaybackRate() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasRadioStationHash() {
            return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasRadioStationIdentifier() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasRadioStationName() {
            return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasRepeatMode() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasShuffleMode() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasTimestamp() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasTitle() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasUniqueIdentifier() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_fieldAccessorTable;
            fVar.c(NowPlayingInfoProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setAlbum(String str) {
            str.getClass();
            this.album_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setAlbumBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.album_ = abstractC4890h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setArtist(String str) {
            str.getClass();
            this.artist_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setArtistBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.artist_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setArtworkDataDigest(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.artworkDataDigest_ = abstractC4890h;
            this.bitField0_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setDuration(double d10) {
            this.duration_ = d10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setElapsedTime(double d10) {
            this.elapsedTime_ = d10;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setIsAdvertisement(boolean z10) {
            this.isAdvertisement_ = z10;
            this.bitField0_ |= 131072;
            onChanged();
            return this;
        }

        public Builder setIsAlwaysLive(boolean z10) {
            this.isAlwaysLive_ = z10;
            this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setIsExplicitTrack(boolean z10) {
            this.isExplicitTrack_ = z10;
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setIsMusicApp(boolean z10) {
            this.isMusicApp_ = z10;
            this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setPlaybackRate(float f10) {
            this.playbackRate_ = f10;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setRadioStationHash(String str) {
            str.getClass();
            this.radioStationHash_ = str;
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setRadioStationHashBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.radioStationHash_ = abstractC4890h;
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setRadioStationIdentifier(long j10) {
            this.radioStationIdentifier_ = j10;
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setRadioStationName(String str) {
            str.getClass();
            this.radioStationName_ = str;
            this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setRadioStationNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.radioStationName_ = abstractC4890h;
            this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setRepeatMode(RepeatModeProtobuf repeatModeProtobuf) {
            repeatModeProtobuf.getClass();
            this.bitField0_ |= 32;
            this.repeatMode_ = repeatModeProtobuf.getNumber();
            onChanged();
            return this;
        }

        public Builder setShuffleMode(ShuffleModeProtobuf shuffleModeProtobuf) {
            shuffleModeProtobuf.getClass();
            this.bitField0_ |= 64;
            this.shuffleMode_ = shuffleModeProtobuf.getNumber();
            onChanged();
            return this;
        }

        public Builder setTimestamp(double d10) {
            this.timestamp_ = d10;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setTitle(String str) {
            str.getClass();
            this.title_ = str;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setTitleBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.title_ = abstractC4890h;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setUniqueIdentifier(long j10) {
            this.uniqueIdentifier_ = j10;
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.album_ = "";
            this.artist_ = "";
            this.repeatMode_ = 0;
            this.shuffleMode_ = 0;
            this.title_ = "";
            this.radioStationHash_ = "";
            this.radioStationName_ = "";
            this.artworkDataDigest_ = AbstractC4890h.f55854b;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public NowPlayingInfoProtobuf build() {
            NowPlayingInfoProtobuf nowPlayingInfoProtobufBuildPartial = buildPartial();
            if (nowPlayingInfoProtobufBuildPartial.isInitialized()) {
                return nowPlayingInfoProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) nowPlayingInfoProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public NowPlayingInfoProtobuf buildPartial() {
            NowPlayingInfoProtobuf nowPlayingInfoProtobuf = new NowPlayingInfoProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(nowPlayingInfoProtobuf);
            }
            onBuilt();
            return nowPlayingInfoProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public NowPlayingInfoProtobuf getDefaultInstanceForType() {
            return NowPlayingInfoProtobuf.getDefaultInstance();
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
            this.album_ = "";
            this.artist_ = "";
            this.duration_ = 0.0d;
            this.elapsedTime_ = 0.0d;
            this.playbackRate_ = 0.0f;
            this.repeatMode_ = 0;
            this.shuffleMode_ = 0;
            this.timestamp_ = 0.0d;
            this.title_ = "";
            this.uniqueIdentifier_ = 0L;
            this.isExplicitTrack_ = false;
            this.isMusicApp_ = false;
            this.radioStationIdentifier_ = 0L;
            this.radioStationHash_ = "";
            this.radioStationName_ = "";
            this.artworkDataDigest_ = AbstractC4890h.f55854b;
            this.isAlwaysLive_ = false;
            this.isAdvertisement_ = false;
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof NowPlayingInfoProtobuf) {
                return mergeFrom((NowPlayingInfoProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(NowPlayingInfoProtobuf nowPlayingInfoProtobuf) {
            if (nowPlayingInfoProtobuf == NowPlayingInfoProtobuf.getDefaultInstance()) {
                return this;
            }
            if (nowPlayingInfoProtobuf.hasAlbum()) {
                this.album_ = nowPlayingInfoProtobuf.album_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (nowPlayingInfoProtobuf.hasArtist()) {
                this.artist_ = nowPlayingInfoProtobuf.artist_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (nowPlayingInfoProtobuf.hasDuration()) {
                setDuration(nowPlayingInfoProtobuf.getDuration());
            }
            if (nowPlayingInfoProtobuf.hasElapsedTime()) {
                setElapsedTime(nowPlayingInfoProtobuf.getElapsedTime());
            }
            if (nowPlayingInfoProtobuf.hasPlaybackRate()) {
                setPlaybackRate(nowPlayingInfoProtobuf.getPlaybackRate());
            }
            if (nowPlayingInfoProtobuf.hasRepeatMode()) {
                setRepeatMode(nowPlayingInfoProtobuf.getRepeatMode());
            }
            if (nowPlayingInfoProtobuf.hasShuffleMode()) {
                setShuffleMode(nowPlayingInfoProtobuf.getShuffleMode());
            }
            if (nowPlayingInfoProtobuf.hasTimestamp()) {
                setTimestamp(nowPlayingInfoProtobuf.getTimestamp());
            }
            if (nowPlayingInfoProtobuf.hasTitle()) {
                this.title_ = nowPlayingInfoProtobuf.title_;
                this.bitField0_ |= 256;
                onChanged();
            }
            if (nowPlayingInfoProtobuf.hasUniqueIdentifier()) {
                setUniqueIdentifier(nowPlayingInfoProtobuf.getUniqueIdentifier());
            }
            if (nowPlayingInfoProtobuf.hasIsExplicitTrack()) {
                setIsExplicitTrack(nowPlayingInfoProtobuf.getIsExplicitTrack());
            }
            if (nowPlayingInfoProtobuf.hasIsMusicApp()) {
                setIsMusicApp(nowPlayingInfoProtobuf.getIsMusicApp());
            }
            if (nowPlayingInfoProtobuf.hasRadioStationIdentifier()) {
                setRadioStationIdentifier(nowPlayingInfoProtobuf.getRadioStationIdentifier());
            }
            if (nowPlayingInfoProtobuf.hasRadioStationHash()) {
                this.radioStationHash_ = nowPlayingInfoProtobuf.radioStationHash_;
                this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
                onChanged();
            }
            if (nowPlayingInfoProtobuf.hasRadioStationName()) {
                this.radioStationName_ = nowPlayingInfoProtobuf.radioStationName_;
                this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                onChanged();
            }
            if (nowPlayingInfoProtobuf.hasArtworkDataDigest()) {
                setArtworkDataDigest(nowPlayingInfoProtobuf.getArtworkDataDigest());
            }
            if (nowPlayingInfoProtobuf.hasIsAlwaysLive()) {
                setIsAlwaysLive(nowPlayingInfoProtobuf.getIsAlwaysLive());
            }
            if (nowPlayingInfoProtobuf.hasIsAdvertisement()) {
                setIsAdvertisement(nowPlayingInfoProtobuf.getIsAdvertisement());
            }
            mo30mergeUnknownFields(nowPlayingInfoProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.album_ = "";
            this.artist_ = "";
            this.repeatMode_ = 0;
            this.shuffleMode_ = 0;
            this.title_ = "";
            this.radioStationHash_ = "";
            this.radioStationName_ = "";
            this.artworkDataDigest_ = AbstractC4890h.f55854b;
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
                            case 10:
                                this.album_ = abstractC4892i.m();
                                this.bitField0_ |= 1;
                                continue;
                            case 18:
                                this.artist_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                                continue;
                            case 25:
                                this.duration_ = abstractC4892i.n();
                                this.bitField0_ |= 4;
                                continue;
                            case 33:
                                this.elapsedTime_ = abstractC4892i.n();
                                this.bitField0_ |= 8;
                                continue;
                            case 45:
                                this.playbackRate_ = abstractC4892i.r();
                                this.bitField0_ |= 16;
                                continue;
                            case 48:
                                int iO = abstractC4892i.o();
                                if (RepeatModeProtobuf.forNumber(iO) == null) {
                                    mergeUnknownVarintField(6, iO);
                                } else {
                                    this.repeatMode_ = iO;
                                    this.bitField0_ |= 32;
                                    continue;
                                }
                                break;
                            case 56:
                                int iO2 = abstractC4892i.o();
                                if (ShuffleModeProtobuf.forNumber(iO2) == null) {
                                    mergeUnknownVarintField(7, iO2);
                                } else {
                                    this.shuffleMode_ = iO2;
                                    this.bitField0_ |= 64;
                                    continue;
                                }
                                break;
                            case 65:
                                this.timestamp_ = abstractC4892i.n();
                                this.bitField0_ |= 128;
                                continue;
                            case 74:
                                this.title_ = abstractC4892i.m();
                                this.bitField0_ |= 256;
                                continue;
                            case 80:
                                this.uniqueIdentifier_ = abstractC4892i.H();
                                this.bitField0_ |= 512;
                                continue;
                            case 88:
                                this.isExplicitTrack_ = abstractC4892i.l();
                                this.bitField0_ |= 1024;
                                continue;
                            case 96:
                                this.isMusicApp_ = abstractC4892i.l();
                                this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case 104:
                                this.radioStationIdentifier_ = abstractC4892i.u();
                                this.bitField0_ |= 4096;
                                continue;
                            case 114:
                                this.radioStationHash_ = abstractC4892i.m();
                                this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 122:
                                this.radioStationName_ = abstractC4892i.m();
                                this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case 130:
                                this.artworkDataDigest_ = abstractC4892i.m();
                                this.bitField0_ |= 32768;
                                continue;
                            case BR.explanation /* 136 */:
                                this.isAlwaysLive_ = abstractC4892i.l();
                                this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                continue;
                            case 144:
                                this.isAdvertisement_ = abstractC4892i.l();
                                this.bitField0_ |= 131072;
                                continue;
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

    public /* synthetic */ NowPlayingInfoProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static NowPlayingInfoProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static NowPlayingInfoProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (NowPlayingInfoProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static NowPlayingInfoProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<NowPlayingInfoProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NowPlayingInfoProtobuf)) {
            return super.equals(obj);
        }
        NowPlayingInfoProtobuf nowPlayingInfoProtobuf = (NowPlayingInfoProtobuf) obj;
        if (hasAlbum() != nowPlayingInfoProtobuf.hasAlbum()) {
            return false;
        }
        if ((hasAlbum() && !getAlbum().equals(nowPlayingInfoProtobuf.getAlbum())) || hasArtist() != nowPlayingInfoProtobuf.hasArtist()) {
            return false;
        }
        if ((hasArtist() && !getArtist().equals(nowPlayingInfoProtobuf.getArtist())) || hasDuration() != nowPlayingInfoProtobuf.hasDuration()) {
            return false;
        }
        if ((hasDuration() && Double.doubleToLongBits(getDuration()) != Double.doubleToLongBits(nowPlayingInfoProtobuf.getDuration())) || hasElapsedTime() != nowPlayingInfoProtobuf.hasElapsedTime()) {
            return false;
        }
        if ((hasElapsedTime() && Double.doubleToLongBits(getElapsedTime()) != Double.doubleToLongBits(nowPlayingInfoProtobuf.getElapsedTime())) || hasPlaybackRate() != nowPlayingInfoProtobuf.hasPlaybackRate()) {
            return false;
        }
        if ((hasPlaybackRate() && Float.floatToIntBits(getPlaybackRate()) != Float.floatToIntBits(nowPlayingInfoProtobuf.getPlaybackRate())) || hasRepeatMode() != nowPlayingInfoProtobuf.hasRepeatMode()) {
            return false;
        }
        if ((hasRepeatMode() && this.repeatMode_ != nowPlayingInfoProtobuf.repeatMode_) || hasShuffleMode() != nowPlayingInfoProtobuf.hasShuffleMode()) {
            return false;
        }
        if ((hasShuffleMode() && this.shuffleMode_ != nowPlayingInfoProtobuf.shuffleMode_) || hasTimestamp() != nowPlayingInfoProtobuf.hasTimestamp()) {
            return false;
        }
        if ((hasTimestamp() && Double.doubleToLongBits(getTimestamp()) != Double.doubleToLongBits(nowPlayingInfoProtobuf.getTimestamp())) || hasTitle() != nowPlayingInfoProtobuf.hasTitle()) {
            return false;
        }
        if ((hasTitle() && !getTitle().equals(nowPlayingInfoProtobuf.getTitle())) || hasUniqueIdentifier() != nowPlayingInfoProtobuf.hasUniqueIdentifier()) {
            return false;
        }
        if ((hasUniqueIdentifier() && getUniqueIdentifier() != nowPlayingInfoProtobuf.getUniqueIdentifier()) || hasIsExplicitTrack() != nowPlayingInfoProtobuf.hasIsExplicitTrack()) {
            return false;
        }
        if ((hasIsExplicitTrack() && getIsExplicitTrack() != nowPlayingInfoProtobuf.getIsExplicitTrack()) || hasIsMusicApp() != nowPlayingInfoProtobuf.hasIsMusicApp()) {
            return false;
        }
        if ((hasIsMusicApp() && getIsMusicApp() != nowPlayingInfoProtobuf.getIsMusicApp()) || hasRadioStationIdentifier() != nowPlayingInfoProtobuf.hasRadioStationIdentifier()) {
            return false;
        }
        if ((hasRadioStationIdentifier() && getRadioStationIdentifier() != nowPlayingInfoProtobuf.getRadioStationIdentifier()) || hasRadioStationHash() != nowPlayingInfoProtobuf.hasRadioStationHash()) {
            return false;
        }
        if ((hasRadioStationHash() && !getRadioStationHash().equals(nowPlayingInfoProtobuf.getRadioStationHash())) || hasRadioStationName() != nowPlayingInfoProtobuf.hasRadioStationName()) {
            return false;
        }
        if ((hasRadioStationName() && !getRadioStationName().equals(nowPlayingInfoProtobuf.getRadioStationName())) || hasArtworkDataDigest() != nowPlayingInfoProtobuf.hasArtworkDataDigest()) {
            return false;
        }
        if ((hasArtworkDataDigest() && !getArtworkDataDigest().equals(nowPlayingInfoProtobuf.getArtworkDataDigest())) || hasIsAlwaysLive() != nowPlayingInfoProtobuf.hasIsAlwaysLive()) {
            return false;
        }
        if ((!hasIsAlwaysLive() || getIsAlwaysLive() == nowPlayingInfoProtobuf.getIsAlwaysLive()) && hasIsAdvertisement() == nowPlayingInfoProtobuf.hasIsAdvertisement()) {
            return (!hasIsAdvertisement() || getIsAdvertisement() == nowPlayingInfoProtobuf.getIsAdvertisement()) && getUnknownFields().equals(nowPlayingInfoProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public String getAlbum() {
        Object obj = this.album_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.album_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public AbstractC4890h getAlbumBytes() {
        Object obj = this.album_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.album_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public String getArtist() {
        Object obj = this.artist_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.artist_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public AbstractC4890h getArtistBytes() {
        Object obj = this.artist_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.artist_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public AbstractC4890h getArtworkDataDigest() {
        return this.artworkDataDigest_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public double getDuration() {
        return this.duration_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public double getElapsedTime() {
        return this.elapsedTime_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean getIsAdvertisement() {
        return this.isAdvertisement_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean getIsAlwaysLive() {
        return this.isAlwaysLive_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean getIsExplicitTrack() {
        return this.isExplicitTrack_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean getIsMusicApp() {
        return this.isMusicApp_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<NowPlayingInfoProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public float getPlaybackRate() {
        return this.playbackRate_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public String getRadioStationHash() {
        Object obj = this.radioStationHash_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.radioStationHash_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public AbstractC4890h getRadioStationHashBytes() {
        Object obj = this.radioStationHash_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.radioStationHash_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public long getRadioStationIdentifier() {
        return this.radioStationIdentifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public String getRadioStationName() {
        Object obj = this.radioStationName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.radioStationName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public AbstractC4890h getRadioStationNameBytes() {
        Object obj = this.radioStationName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.radioStationName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public RepeatModeProtobuf getRepeatMode() {
        RepeatModeProtobuf repeatModeProtobufForNumber = RepeatModeProtobuf.forNumber(this.repeatMode_);
        return repeatModeProtobufForNumber == null ? RepeatModeProtobuf.RepeatModeProtobuf_Unknown : repeatModeProtobufForNumber;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.album_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += I.computeStringSize(2, this.artist_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC4896k.e(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            iComputeStringSize += AbstractC4896k.e(4);
        }
        if ((this.bitField0_ & 16) != 0) {
            iComputeStringSize += AbstractC4896k.i(5);
        }
        if ((this.bitField0_ & 32) != 0) {
            iComputeStringSize += AbstractC4896k.f(6, this.repeatMode_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iComputeStringSize += AbstractC4896k.f(7, this.shuffleMode_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iComputeStringSize += AbstractC4896k.e(8);
        }
        if ((this.bitField0_ & 256) != 0) {
            iComputeStringSize += I.computeStringSize(9, this.title_);
        }
        if ((this.bitField0_ & 512) != 0) {
            iComputeStringSize += AbstractC4896k.t(10, this.uniqueIdentifier_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            iComputeStringSize += AbstractC4896k.b(11);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            iComputeStringSize += AbstractC4896k.b(12);
        }
        if ((this.bitField0_ & 4096) != 0) {
            iComputeStringSize += AbstractC4896k.m(13, this.radioStationIdentifier_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            iComputeStringSize += I.computeStringSize(14, this.radioStationHash_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            iComputeStringSize += I.computeStringSize(15, this.radioStationName_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            iComputeStringSize += AbstractC4896k.c(16, this.artworkDataDigest_);
        }
        if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            iComputeStringSize += AbstractC4896k.b(17);
        }
        if ((this.bitField0_ & 131072) != 0) {
            iComputeStringSize += AbstractC4896k.b(18);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public ShuffleModeProtobuf getShuffleMode() {
        ShuffleModeProtobuf shuffleModeProtobufForNumber = ShuffleModeProtobuf.forNumber(this.shuffleMode_);
        return shuffleModeProtobufForNumber == null ? ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown : shuffleModeProtobufForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public double getTimestamp() {
        return this.timestamp_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public String getTitle() {
        Object obj = this.title_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.title_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public AbstractC4890h getTitleBytes() {
        Object obj = this.title_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.title_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public long getUniqueIdentifier() {
        return this.uniqueIdentifier_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasAlbum() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasArtist() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasArtworkDataDigest() {
        return (this.bitField0_ & 32768) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasDuration() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasElapsedTime() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasIsAdvertisement() {
        return (this.bitField0_ & 131072) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasIsAlwaysLive() {
        return (this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasIsExplicitTrack() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasIsMusicApp() {
        return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasPlaybackRate() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasRadioStationHash() {
        return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasRadioStationIdentifier() {
        return (this.bitField0_ & 4096) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasRadioStationName() {
        return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasRepeatMode() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasShuffleMode() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasTimestamp() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasTitle() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasUniqueIdentifier() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasAlbum()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getAlbum().hashCode();
        }
        if (hasArtist()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getArtist().hashCode();
        }
        if (hasDuration()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + K.c(Double.doubleToLongBits(getDuration()));
        }
        if (hasElapsedTime()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + K.c(Double.doubleToLongBits(getElapsedTime()));
        }
        if (hasPlaybackRate()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + Float.floatToIntBits(getPlaybackRate());
        }
        if (hasRepeatMode()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + this.repeatMode_;
        }
        if (hasShuffleMode()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + this.shuffleMode_;
        }
        if (hasTimestamp()) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + K.c(Double.doubleToLongBits(getTimestamp()));
        }
        if (hasTitle()) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + getTitle().hashCode();
        }
        if (hasUniqueIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 10, 53) + K.c(getUniqueIdentifier());
        }
        if (hasIsExplicitTrack()) {
            iHashCode = b.a(iHashCode, 37, 11, 53) + K.b(getIsExplicitTrack());
        }
        if (hasIsMusicApp()) {
            iHashCode = b.a(iHashCode, 37, 12, 53) + K.b(getIsMusicApp());
        }
        if (hasRadioStationIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 13, 53) + K.c(getRadioStationIdentifier());
        }
        if (hasRadioStationHash()) {
            iHashCode = b.a(iHashCode, 37, 14, 53) + getRadioStationHash().hashCode();
        }
        if (hasRadioStationName()) {
            iHashCode = b.a(iHashCode, 37, 15, 53) + getRadioStationName().hashCode();
        }
        if (hasArtworkDataDigest()) {
            iHashCode = b.a(iHashCode, 37, 16, 53) + getArtworkDataDigest().hashCode();
        }
        if (hasIsAlwaysLive()) {
            iHashCode = b.a(iHashCode, 37, 17, 53) + K.b(getIsAlwaysLive());
        }
        if (hasIsAdvertisement()) {
            iHashCode = b.a(iHashCode, 37, 18, 53) + K.b(getIsAdvertisement());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_fieldAccessorTable;
        fVar.c(NowPlayingInfoProtobuf.class, Builder.class);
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
        return new NowPlayingInfoProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.album_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.artist_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.B(3, this.duration_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.B(4, this.elapsedTime_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.G(this.playbackRate_, 5);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC4896k.H(6, this.repeatMode_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC4896k.H(7, this.shuffleMode_);
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC4896k.B(8, this.timestamp_);
        }
        if ((this.bitField0_ & 256) != 0) {
            I.writeString(abstractC4896k, 9, this.title_);
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC4896k.T(10, this.uniqueIdentifier_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            abstractC4896k.x(11, this.isExplicitTrack_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            abstractC4896k.x(12, this.isMusicApp_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            abstractC4896k.T(13, this.radioStationIdentifier_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            I.writeString(abstractC4896k, 14, this.radioStationHash_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            I.writeString(abstractC4896k, 15, this.radioStationName_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            abstractC4896k.z(16, this.artworkDataDigest_);
        }
        if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            abstractC4896k.x(17, this.isAlwaysLive_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            abstractC4896k.x(18, this.isAdvertisement_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private NowPlayingInfoProtobuf(I.b<?> bVar) {
        super(bVar);
        this.album_ = "";
        this.artist_ = "";
        this.duration_ = 0.0d;
        this.elapsedTime_ = 0.0d;
        this.playbackRate_ = 0.0f;
        this.repeatMode_ = 0;
        this.shuffleMode_ = 0;
        this.timestamp_ = 0.0d;
        this.title_ = "";
        this.uniqueIdentifier_ = 0L;
        this.isExplicitTrack_ = false;
        this.isMusicApp_ = false;
        this.radioStationIdentifier_ = 0L;
        this.radioStationHash_ = "";
        this.radioStationName_ = "";
        this.artworkDataDigest_ = AbstractC4890h.f55854b;
        this.isAlwaysLive_ = false;
        this.isAdvertisement_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(NowPlayingInfoProtobuf nowPlayingInfoProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(nowPlayingInfoProtobuf);
    }

    public static NowPlayingInfoProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static NowPlayingInfoProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (NowPlayingInfoProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static NowPlayingInfoProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public NowPlayingInfoProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static NowPlayingInfoProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static NowPlayingInfoProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static NowPlayingInfoProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static NowPlayingInfoProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (NowPlayingInfoProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static NowPlayingInfoProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (NowPlayingInfoProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static NowPlayingInfoProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (NowPlayingInfoProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static NowPlayingInfoProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (NowPlayingInfoProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }

    private NowPlayingInfoProtobuf() {
        this.album_ = "";
        this.artist_ = "";
        this.duration_ = 0.0d;
        this.elapsedTime_ = 0.0d;
        this.playbackRate_ = 0.0f;
        this.repeatMode_ = 0;
        this.shuffleMode_ = 0;
        this.timestamp_ = 0.0d;
        this.title_ = "";
        this.uniqueIdentifier_ = 0L;
        this.isExplicitTrack_ = false;
        this.isMusicApp_ = false;
        this.radioStationIdentifier_ = 0L;
        this.radioStationHash_ = "";
        this.radioStationName_ = "";
        AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
        this.artworkDataDigest_ = c0647h;
        this.isAlwaysLive_ = false;
        this.isAdvertisement_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.album_ = "";
        this.artist_ = "";
        this.repeatMode_ = 0;
        this.shuffleMode_ = 0;
        this.title_ = "";
        this.radioStationHash_ = "";
        this.radioStationName_ = "";
        this.artworkDataDigest_ = c0647h;
    }
}
