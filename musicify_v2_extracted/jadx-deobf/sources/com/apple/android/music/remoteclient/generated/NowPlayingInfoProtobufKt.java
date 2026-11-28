package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.protobuf.AbstractC17989h;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NowPlayingInfoProtobufKt {
    public static final NowPlayingInfoProtobufKt INSTANCE = new NowPlayingInfoProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u007f2\u00020\u0001:\u0001\u007fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u000bJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000eJ\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u000bJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\r\u0010!\u001a\u00020\t¢\u0006\u0004\b!\u0010\u000bJ\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u000eJ\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u000bJ\r\u0010$\u001a\u00020\f¢\u0006\u0004\b$\u0010\u000eJ\r\u0010%\u001a\u00020\t¢\u0006\u0004\b%\u0010\u000bJ\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010\u000eJ\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\u000bJ\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u000eJ\r\u0010)\u001a\u00020\t¢\u0006\u0004\b)\u0010\u000bJ\r\u0010*\u001a\u00020\f¢\u0006\u0004\b*\u0010\u000eJ\r\u0010+\u001a\u00020\t¢\u0006\u0004\b+\u0010\u000bJ\r\u0010,\u001a\u00020\f¢\u0006\u0004\b,\u0010\u000eJ\r\u0010-\u001a\u00020\t¢\u0006\u0004\b-\u0010\u000bJ\r\u0010.\u001a\u00020\f¢\u0006\u0004\b.\u0010\u000eJ\r\u0010/\u001a\u00020\t¢\u0006\u0004\b/\u0010\u000bJ\r\u00100\u001a\u00020\f¢\u0006\u0004\b0\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R$\u00108\u001a\u0002022\u0006\u00103\u001a\u0002028G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010;\u001a\u0002022\u0006\u00103\u001a\u0002028G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u00105\"\u0004\b:\u00107R$\u0010A\u001a\u00020<2\u0006\u00103\u001a\u00020<8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010D\u001a\u00020<2\u0006\u00103\u001a\u00020<8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010>\"\u0004\bC\u0010@R$\u0010J\u001a\u00020E2\u0006\u00103\u001a\u00020E8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010P\u001a\u00020K2\u0006\u00103\u001a\u00020K8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010V\u001a\u00020Q2\u0006\u00103\u001a\u00020Q8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010Y\u001a\u00020<2\u0006\u00103\u001a\u00020<8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bW\u0010>\"\u0004\bX\u0010@R$\u0010\\\u001a\u0002022\u0006\u00103\u001a\u0002028G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bZ\u00105\"\u0004\b[\u00107R$\u0010b\u001a\u00020]2\u0006\u00103\u001a\u00020]8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010f\u001a\u00020\f2\u0006\u00103\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bc\u0010\u000e\"\u0004\bd\u0010eR$\u0010i\u001a\u00020\f2\u0006\u00103\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bg\u0010\u000e\"\u0004\bh\u0010eR$\u0010l\u001a\u00020]2\u0006\u00103\u001a\u00020]8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bj\u0010_\"\u0004\bk\u0010aR$\u0010o\u001a\u0002022\u0006\u00103\u001a\u0002028G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u00105\"\u0004\bn\u00107R$\u0010r\u001a\u0002022\u0006\u00103\u001a\u0002028G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bp\u00105\"\u0004\bq\u00107R$\u0010x\u001a\u00020s2\u0006\u00103\u001a\u00020s8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR$\u0010{\u001a\u00020\f2\u0006\u00103\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\by\u0010\u000e\"\u0004\bz\u0010eR$\u0010~\u001a\u00020\f2\u0006\u00103\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b|\u0010\u000e\"\u0004\b}\u0010e¨\u0006\u0080\u0001"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;", "", "clearAlbum", "()V", "", "hasAlbum", "()Z", "clearArtist", "hasArtist", "clearDuration", "hasDuration", "clearElapsedTime", "hasElapsedTime", "clearPlaybackRate", "hasPlaybackRate", "clearRepeatMode", "hasRepeatMode", "clearShuffleMode", "hasShuffleMode", "clearTimestamp", "hasTimestamp", "clearTitle", Artwork.ImageTrait.HAS_TITLE, "clearUniqueIdentifier", "hasUniqueIdentifier", "clearIsExplicitTrack", "hasIsExplicitTrack", "clearIsMusicApp", "hasIsMusicApp", "clearRadioStationIdentifier", "hasRadioStationIdentifier", "clearRadioStationHash", "hasRadioStationHash", "clearRadioStationName", "hasRadioStationName", "clearArtworkDataDigest", "hasArtworkDataDigest", "clearIsAlwaysLive", "hasIsAlwaysLive", "clearIsAdvertisement", "hasIsAdvertisement", "Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;", "", "value", "getAlbum", "()Ljava/lang/String;", "setAlbum", "(Ljava/lang/String;)V", Relationship.ALBUM_RELATIONSHIP_KEY, "getArtist", "setArtist", "artist", "", "getDuration", "()D", "setDuration", "(D)V", "duration", "getElapsedTime", "setElapsedTime", "elapsedTime", "", "getPlaybackRate", "()F", "setPlaybackRate", "(F)V", "playbackRate", "Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;", "getRepeatMode", "()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;", "setRepeatMode", "(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)V", "repeatMode", "Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;", "getShuffleMode", "()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;", "setShuffleMode", "(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)V", "shuffleMode", "getTimestamp", "setTimestamp", "timestamp", "getTitle", "setTitle", "title", "", "getUniqueIdentifier", "()J", "setUniqueIdentifier", "(J)V", "uniqueIdentifier", "getIsExplicitTrack", "setIsExplicitTrack", "(Z)V", "isExplicitTrack", "getIsMusicApp", "setIsMusicApp", "isMusicApp", "getRadioStationIdentifier", "setRadioStationIdentifier", "radioStationIdentifier", "getRadioStationHash", "setRadioStationHash", "radioStationHash", "getRadioStationName", "setRadioStationName", "radioStationName", "Lcom/google/protobuf/h;", "getArtworkDataDigest", "()Lcom/google/protobuf/h;", "setArtworkDataDigest", "(Lcom/google/protobuf/h;)V", "artworkDataDigest", "getIsAlwaysLive", "setIsAlwaysLive", "isAlwaysLive", "getIsAdvertisement", "setIsAdvertisement", "isAdvertisement", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final NowPlayingInfoProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(NowPlayingInfoProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(NowPlayingInfoProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ NowPlayingInfoProtobuf _build() {
            NowPlayingInfoProtobuf nowPlayingInfoProtobufBuild = this._builder.build();
            C19981l.m26524f(nowPlayingInfoProtobufBuild, "build(...)");
            return nowPlayingInfoProtobufBuild;
        }

        public final void clearAlbum() {
            this._builder.clearAlbum();
        }

        public final void clearArtist() {
            this._builder.clearArtist();
        }

        public final void clearArtworkDataDigest() {
            this._builder.clearArtworkDataDigest();
        }

        public final void clearDuration() {
            this._builder.clearDuration();
        }

        public final void clearElapsedTime() {
            this._builder.clearElapsedTime();
        }

        public final void clearIsAdvertisement() {
            this._builder.clearIsAdvertisement();
        }

        public final void clearIsAlwaysLive() {
            this._builder.clearIsAlwaysLive();
        }

        public final void clearIsExplicitTrack() {
            this._builder.clearIsExplicitTrack();
        }

        public final void clearIsMusicApp() {
            this._builder.clearIsMusicApp();
        }

        public final void clearPlaybackRate() {
            this._builder.clearPlaybackRate();
        }

        public final void clearRadioStationHash() {
            this._builder.clearRadioStationHash();
        }

        public final void clearRadioStationIdentifier() {
            this._builder.clearRadioStationIdentifier();
        }

        public final void clearRadioStationName() {
            this._builder.clearRadioStationName();
        }

        public final void clearRepeatMode() {
            this._builder.clearRepeatMode();
        }

        public final void clearShuffleMode() {
            this._builder.clearShuffleMode();
        }

        public final void clearTimestamp() {
            this._builder.clearTimestamp();
        }

        public final void clearTitle() {
            this._builder.clearTitle();
        }

        public final void clearUniqueIdentifier() {
            this._builder.clearUniqueIdentifier();
        }

        public final String getAlbum() {
            String album = this._builder.getAlbum();
            C19981l.m26524f(album, "getAlbum(...)");
            return album;
        }

        public final String getArtist() {
            String artist = this._builder.getArtist();
            C19981l.m26524f(artist, "getArtist(...)");
            return artist;
        }

        public final AbstractC17989h getArtworkDataDigest() {
            AbstractC17989h artworkDataDigest = this._builder.getArtworkDataDigest();
            C19981l.m26524f(artworkDataDigest, "getArtworkDataDigest(...)");
            return artworkDataDigest;
        }

        public final double getDuration() {
            return this._builder.getDuration();
        }

        public final double getElapsedTime() {
            return this._builder.getElapsedTime();
        }

        public final boolean getIsAdvertisement() {
            return this._builder.getIsAdvertisement();
        }

        public final boolean getIsAlwaysLive() {
            return this._builder.getIsAlwaysLive();
        }

        public final boolean getIsExplicitTrack() {
            return this._builder.getIsExplicitTrack();
        }

        public final boolean getIsMusicApp() {
            return this._builder.getIsMusicApp();
        }

        public final float getPlaybackRate() {
            return this._builder.getPlaybackRate();
        }

        public final String getRadioStationHash() {
            String radioStationHash = this._builder.getRadioStationHash();
            C19981l.m26524f(radioStationHash, "getRadioStationHash(...)");
            return radioStationHash;
        }

        public final long getRadioStationIdentifier() {
            return this._builder.getRadioStationIdentifier();
        }

        public final String getRadioStationName() {
            String radioStationName = this._builder.getRadioStationName();
            C19981l.m26524f(radioStationName, "getRadioStationName(...)");
            return radioStationName;
        }

        public final RepeatModeProtobuf getRepeatMode() {
            RepeatModeProtobuf repeatMode = this._builder.getRepeatMode();
            C19981l.m26524f(repeatMode, "getRepeatMode(...)");
            return repeatMode;
        }

        public final ShuffleModeProtobuf getShuffleMode() {
            ShuffleModeProtobuf shuffleMode = this._builder.getShuffleMode();
            C19981l.m26524f(shuffleMode, "getShuffleMode(...)");
            return shuffleMode;
        }

        public final double getTimestamp() {
            return this._builder.getTimestamp();
        }

        public final String getTitle() {
            String title = this._builder.getTitle();
            C19981l.m26524f(title, "getTitle(...)");
            return title;
        }

        public final long getUniqueIdentifier() {
            return this._builder.getUniqueIdentifier();
        }

        public final boolean hasAlbum() {
            return this._builder.hasAlbum();
        }

        public final boolean hasArtist() {
            return this._builder.hasArtist();
        }

        public final boolean hasArtworkDataDigest() {
            return this._builder.hasArtworkDataDigest();
        }

        public final boolean hasDuration() {
            return this._builder.hasDuration();
        }

        public final boolean hasElapsedTime() {
            return this._builder.hasElapsedTime();
        }

        public final boolean hasIsAdvertisement() {
            return this._builder.hasIsAdvertisement();
        }

        public final boolean hasIsAlwaysLive() {
            return this._builder.hasIsAlwaysLive();
        }

        public final boolean hasIsExplicitTrack() {
            return this._builder.hasIsExplicitTrack();
        }

        public final boolean hasIsMusicApp() {
            return this._builder.hasIsMusicApp();
        }

        public final boolean hasPlaybackRate() {
            return this._builder.hasPlaybackRate();
        }

        public final boolean hasRadioStationHash() {
            return this._builder.hasRadioStationHash();
        }

        public final boolean hasRadioStationIdentifier() {
            return this._builder.hasRadioStationIdentifier();
        }

        public final boolean hasRadioStationName() {
            return this._builder.hasRadioStationName();
        }

        public final boolean hasRepeatMode() {
            return this._builder.hasRepeatMode();
        }

        public final boolean hasShuffleMode() {
            return this._builder.hasShuffleMode();
        }

        public final boolean hasTimestamp() {
            return this._builder.hasTimestamp();
        }

        public final boolean hasTitle() {
            return this._builder.hasTitle();
        }

        public final boolean hasUniqueIdentifier() {
            return this._builder.hasUniqueIdentifier();
        }

        public final void setAlbum(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setAlbum(value);
        }

        public final void setArtist(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setArtist(value);
        }

        public final void setArtworkDataDigest(AbstractC17989h value) {
            C19981l.m26525g(value, "value");
            this._builder.setArtworkDataDigest(value);
        }

        public final void setDuration(double d10) {
            this._builder.setDuration(d10);
        }

        public final void setElapsedTime(double d10) {
            this._builder.setElapsedTime(d10);
        }

        public final void setIsAdvertisement(boolean z10) {
            this._builder.setIsAdvertisement(z10);
        }

        public final void setIsAlwaysLive(boolean z10) {
            this._builder.setIsAlwaysLive(z10);
        }

        public final void setIsExplicitTrack(boolean z10) {
            this._builder.setIsExplicitTrack(z10);
        }

        public final void setIsMusicApp(boolean z10) {
            this._builder.setIsMusicApp(z10);
        }

        public final void setPlaybackRate(float f10) {
            this._builder.setPlaybackRate(f10);
        }

        public final void setRadioStationHash(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setRadioStationHash(value);
        }

        public final void setRadioStationIdentifier(long j10) {
            this._builder.setRadioStationIdentifier(j10);
        }

        public final void setRadioStationName(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setRadioStationName(value);
        }

        public final void setRepeatMode(RepeatModeProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setRepeatMode(value);
        }

        public final void setShuffleMode(ShuffleModeProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setShuffleMode(value);
        }

        public final void setTimestamp(double d10) {
            this._builder.setTimestamp(d10);
        }

        public final void setTitle(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setTitle(value);
        }

        public final void setUniqueIdentifier(long j10) {
            this._builder.setUniqueIdentifier(j10);
        }

        private Dsl(NowPlayingInfoProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private NowPlayingInfoProtobufKt() {
    }
}
