package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.playback.C13449BR;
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
public final class NowPlayingInfoProtobuf extends AbstractC17945I implements NowPlayingInfoProtobufOrBuilder {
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
    private AbstractC17989h artworkDataDigest_;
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
    public static final InterfaceC18012s0<NowPlayingInfoProtobuf> PARSER = new AbstractC17979c<NowPlayingInfoProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public NowPlayingInfoProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = NowPlayingInfoProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements NowPlayingInfoProtobufOrBuilder {
        private Object album_;
        private Object artist_;
        private AbstractC17989h artworkDataDigest_;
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
            if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                nowPlayingInfoProtobuf.isMusicApp_ = this.isMusicApp_;
                i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & 4096) != 0) {
                nowPlayingInfoProtobuf.radioStationIdentifier_ = this.radioStationIdentifier_;
                i10 |= 4096;
            }
            if ((i11 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                nowPlayingInfoProtobuf.radioStationHash_ = this.radioStationHash_;
                i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i11 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                nowPlayingInfoProtobuf.radioStationName_ = this.radioStationName_;
                i10 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((i11 & 32768) != 0) {
                nowPlayingInfoProtobuf.artworkDataDigest_ = this.artworkDataDigest_;
                i10 |= 32768;
            }
            if ((i11 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                nowPlayingInfoProtobuf.isAlwaysLive_ = this.isAlwaysLive_;
                i10 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i11 & 131072) != 0) {
                nowPlayingInfoProtobuf.isAdvertisement_ = this.isAdvertisement_;
                i10 |= 131072;
            }
            nowPlayingInfoProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.album_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public AbstractC17989h getAlbumBytes() {
            Object obj = this.album_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.album_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public String getArtist() {
            Object obj = this.artist_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.artist_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public AbstractC17989h getArtistBytes() {
            Object obj = this.artist_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.artist_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public AbstractC17989h getArtworkDataDigest() {
            return this.artworkDataDigest_;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.radioStationHash_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public AbstractC17989h getRadioStationHashBytes() {
            Object obj = this.radioStationHash_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.radioStationHash_ = hVarM23436g;
            return hVarM23436g;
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.radioStationName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public AbstractC17989h getRadioStationNameBytes() {
            Object obj = this.radioStationName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.radioStationName_ = hVarM23436g;
            return hVarM23436g;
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.title_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public AbstractC17989h getTitleBytes() {
            Object obj = this.title_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.title_ = hVarM23436g;
            return hVarM23436g;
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
            return (this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasIsExplicitTrack() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasIsMusicApp() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasPlaybackRate() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasRadioStationHash() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasRadioStationIdentifier() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasRadioStationName() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_fieldAccessorTable;
            fVar.m23256c(NowPlayingInfoProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public Builder setAlbumBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.album_ = abstractC17989h;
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

        public Builder setArtistBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.artist_ = abstractC17989h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setArtworkDataDigest(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.artworkDataDigest_ = abstractC17989h;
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
            this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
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
            this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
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
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setRadioStationHashBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.radioStationHash_ = abstractC17989h;
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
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
            this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setRadioStationNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.radioStationName_ = abstractC17989h;
            this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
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

        public Builder setTitleBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.title_ = abstractC17989h;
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

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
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
            this.artworkDataDigest_ = AbstractC17989h.f57332b;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public NowPlayingInfoProtobuf build() {
            NowPlayingInfoProtobuf nowPlayingInfoProtobufBuildPartial = buildPartial();
            if (nowPlayingInfoProtobufBuildPartial.isInitialized()) {
                return nowPlayingInfoProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) nowPlayingInfoProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public NowPlayingInfoProtobuf buildPartial() {
            NowPlayingInfoProtobuf nowPlayingInfoProtobuf = new NowPlayingInfoProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(nowPlayingInfoProtobuf);
            }
            onBuilt();
            return nowPlayingInfoProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public NowPlayingInfoProtobuf getDefaultInstanceForType() {
            return NowPlayingInfoProtobuf.getDefaultInstance();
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
            this.artworkDataDigest_ = AbstractC17989h.f57332b;
            this.isAlwaysLive_ = false;
            this.isAdvertisement_ = false;
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof NowPlayingInfoProtobuf) {
                return mergeFrom((NowPlayingInfoProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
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
                this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
                onChanged();
            }
            if (nowPlayingInfoProtobuf.hasRadioStationName()) {
                this.radioStationName_ = nowPlayingInfoProtobuf.radioStationName_;
                this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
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
            mo32335mergeUnknownFields(nowPlayingInfoProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.album_ = "";
            this.artist_ = "";
            this.repeatMode_ = 0;
            this.shuffleMode_ = 0;
            this.title_ = "";
            this.radioStationHash_ = "";
            this.radioStationName_ = "";
            this.artworkDataDigest_ = AbstractC17989h.f57332b;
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
                            case 10:
                                this.album_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1;
                                continue;
                            case 18:
                                this.artist_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                                continue;
                            case 25:
                                this.duration_ = abstractC17991i.mo23474n();
                                this.bitField0_ |= 4;
                                continue;
                            case 33:
                                this.elapsedTime_ = abstractC17991i.mo23474n();
                                this.bitField0_ |= 8;
                                continue;
                            case 45:
                                this.playbackRate_ = abstractC17991i.mo23478r();
                                this.bitField0_ |= 16;
                                continue;
                            case 48:
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (RepeatModeProtobuf.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(6, iMo23475o);
                                } else {
                                    this.repeatMode_ = iMo23475o;
                                    this.bitField0_ |= 32;
                                    continue;
                                }
                                break;
                            case 56:
                                int iMo23475o2 = abstractC17991i.mo23475o();
                                if (ShuffleModeProtobuf.forNumber(iMo23475o2) == null) {
                                    mergeUnknownVarintField(7, iMo23475o2);
                                } else {
                                    this.shuffleMode_ = iMo23475o2;
                                    this.bitField0_ |= 64;
                                    continue;
                                }
                                break;
                            case 65:
                                this.timestamp_ = abstractC17991i.mo23474n();
                                this.bitField0_ |= 128;
                                continue;
                            case 74:
                                this.title_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 256;
                                continue;
                            case 80:
                                this.uniqueIdentifier_ = abstractC17991i.mo23463H();
                                this.bitField0_ |= 512;
                                continue;
                            case 88:
                                this.isExplicitTrack_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 1024;
                                continue;
                            case 96:
                                this.isMusicApp_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case 104:
                                this.radioStationIdentifier_ = abstractC17991i.mo23481u();
                                this.bitField0_ |= 4096;
                                continue;
                            case 114:
                                this.radioStationHash_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 122:
                                this.radioStationName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case 130:
                                this.artworkDataDigest_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 32768;
                                continue;
                            case C13449BR.explanation /* 136 */:
                                this.isAlwaysLive_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                continue;
                            case 144:
                                this.isAdvertisement_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 131072;
                                continue;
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

    public /* synthetic */ NowPlayingInfoProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static NowPlayingInfoProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static NowPlayingInfoProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (NowPlayingInfoProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static NowPlayingInfoProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<NowPlayingInfoProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.album_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public AbstractC17989h getAlbumBytes() {
        Object obj = this.album_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.album_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public String getArtist() {
        Object obj = this.artist_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.artist_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public AbstractC17989h getArtistBytes() {
        Object obj = this.artist_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.artist_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public AbstractC17989h getArtworkDataDigest() {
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<NowPlayingInfoProtobuf> getParserForType() {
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.radioStationHash_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public AbstractC17989h getRadioStationHashBytes() {
        Object obj = this.radioStationHash_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.radioStationHash_ = hVarM23436g;
        return hVarM23436g;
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.radioStationName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public AbstractC17989h getRadioStationNameBytes() {
        Object obj = this.radioStationName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.radioStationName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public RepeatModeProtobuf getRepeatMode() {
        RepeatModeProtobuf repeatModeProtobufForNumber = RepeatModeProtobuf.forNumber(this.repeatMode_);
        return repeatModeProtobufForNumber == null ? RepeatModeProtobuf.RepeatModeProtobuf_Unknown : repeatModeProtobufForNumber;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.album_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(2, this.artist_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC17995k.m23562e(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            iComputeStringSize += AbstractC17995k.m23562e(4);
        }
        if ((this.bitField0_ & 16) != 0) {
            iComputeStringSize += AbstractC17995k.m23566i(5);
        }
        if ((this.bitField0_ & 32) != 0) {
            iComputeStringSize += AbstractC17995k.m23563f(6, this.repeatMode_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iComputeStringSize += AbstractC17995k.m23563f(7, this.shuffleMode_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iComputeStringSize += AbstractC17995k.m23562e(8);
        }
        if ((this.bitField0_ & 256) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(9, this.title_);
        }
        if ((this.bitField0_ & 512) != 0) {
            iComputeStringSize += AbstractC17995k.m23577t(10, this.uniqueIdentifier_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            iComputeStringSize += AbstractC17995k.m23559b(11);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            iComputeStringSize += AbstractC17995k.m23559b(12);
        }
        if ((this.bitField0_ & 4096) != 0) {
            iComputeStringSize += AbstractC17995k.m23570m(13, this.radioStationIdentifier_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(14, this.radioStationHash_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(15, this.radioStationName_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            iComputeStringSize += AbstractC17995k.m23560c(16, this.artworkDataDigest_);
        }
        if ((this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            iComputeStringSize += AbstractC17995k.m23559b(17);
        }
        if ((this.bitField0_ & 131072) != 0) {
            iComputeStringSize += AbstractC17995k.m23559b(18);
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.title_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public AbstractC17989h getTitleBytes() {
        Object obj = this.title_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.title_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public long getUniqueIdentifier() {
        return this.uniqueIdentifier_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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
        return (this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasIsExplicitTrack() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasIsMusicApp() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasPlaybackRate() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasRadioStationHash() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasRadioStationIdentifier() {
        return (this.bitField0_ & 4096) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasRadioStationName() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasAlbum()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getAlbum().hashCode();
        }
        if (hasArtist()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getArtist().hashCode();
        }
        if (hasDuration()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + C17949K.m23278c(Double.doubleToLongBits(getDuration()));
        }
        if (hasElapsedTime()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + C17949K.m23278c(Double.doubleToLongBits(getElapsedTime()));
        }
        if (hasPlaybackRate()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + Float.floatToIntBits(getPlaybackRate());
        }
        if (hasRepeatMode()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + this.repeatMode_;
        }
        if (hasShuffleMode()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + this.shuffleMode_;
        }
        if (hasTimestamp()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + C17949K.m23278c(Double.doubleToLongBits(getTimestamp()));
        }
        if (hasTitle()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + getTitle().hashCode();
        }
        if (hasUniqueIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 10, 53) + C17949K.m23278c(getUniqueIdentifier());
        }
        if (hasIsExplicitTrack()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 11, 53) + C17949K.m23277b(getIsExplicitTrack());
        }
        if (hasIsMusicApp()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 12, 53) + C17949K.m23277b(getIsMusicApp());
        }
        if (hasRadioStationIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 13, 53) + C17949K.m23278c(getRadioStationIdentifier());
        }
        if (hasRadioStationHash()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 14, 53) + getRadioStationHash().hashCode();
        }
        if (hasRadioStationName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 15, 53) + getRadioStationName().hashCode();
        }
        if (hasArtworkDataDigest()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 16, 53) + getArtworkDataDigest().hashCode();
        }
        if (hasIsAlwaysLive()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 17, 53) + C17949K.m23277b(getIsAlwaysLive());
        }
        if (hasIsAdvertisement()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 18, 53) + C17949K.m23277b(getIsAdvertisement());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_fieldAccessorTable;
        fVar.m23256c(NowPlayingInfoProtobuf.class, Builder.class);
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
        return new NowPlayingInfoProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 1, this.album_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.artist_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.m23580B(3, this.duration_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.m23580B(4, this.elapsedTime_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.m23585G(this.playbackRate_, 5);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC17995k.mo23586H(6, this.repeatMode_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC17995k.mo23586H(7, this.shuffleMode_);
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC17995k.m23580B(8, this.timestamp_);
        }
        if ((this.bitField0_ & 256) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 9, this.title_);
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC17995k.mo23598T(10, this.uniqueIdentifier_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            abstractC17995k.mo23602x(11, this.isExplicitTrack_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            abstractC17995k.mo23602x(12, this.isMusicApp_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            abstractC17995k.mo23598T(13, this.radioStationIdentifier_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 14, this.radioStationHash_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 15, this.radioStationName_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            abstractC17995k.mo23604z(16, this.artworkDataDigest_);
        }
        if ((this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            abstractC17995k.mo23602x(17, this.isAlwaysLive_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            abstractC17995k.mo23602x(18, this.isAdvertisement_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private NowPlayingInfoProtobuf(AbstractC17945I.b<?> bVar) {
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
        this.artworkDataDigest_ = AbstractC17989h.f57332b;
        this.isAlwaysLive_ = false;
        this.isAdvertisement_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(NowPlayingInfoProtobuf nowPlayingInfoProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(nowPlayingInfoProtobuf);
    }

    public static NowPlayingInfoProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static NowPlayingInfoProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (NowPlayingInfoProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static NowPlayingInfoProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public NowPlayingInfoProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static NowPlayingInfoProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static NowPlayingInfoProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static NowPlayingInfoProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static NowPlayingInfoProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (NowPlayingInfoProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static NowPlayingInfoProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (NowPlayingInfoProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static NowPlayingInfoProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (NowPlayingInfoProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static NowPlayingInfoProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (NowPlayingInfoProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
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
        AbstractC17989h.h hVar = AbstractC17989h.f57332b;
        this.artworkDataDigest_ = hVar;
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
        this.artworkDataDigest_ = hVar;
    }
}
