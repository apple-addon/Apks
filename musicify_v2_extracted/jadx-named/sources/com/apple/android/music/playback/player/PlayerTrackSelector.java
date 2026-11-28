package com.apple.android.music.playback.player;

import android.annotation.SuppressLint;
import android.util.Pair;
import com.apple.android.music.playback.model.DolbyAtmosState;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.apple.android.music.playback.renderer.SVAudioRendererV2;
import com.apple.android.music.playback.util.MediaPlayerUtil;
import com.apple.android.music.util.AudioDeviceCapabilities;
import com.google.android.exoplayer2.AudioFadeControl;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.audio.AudioCapabilities;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Predicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import p138G8.C1588i;
import p138G8.C1590k;
import p138G8.C1591l;
import p155H4.C1893a;
import p196J4.C2553C3;
import p196J4.C2605N0;
import p196J4.C2638U;
import p196J4.C2663Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerTrackSelector extends DefaultTrackSelector {
    private static final int FORMAT_HIGH_BITRATE_LIMIT = 600000;
    private static final int FORMAT_SUPPORT_MASK = 7;
    public static final String SECURITY_LEVEL_PROPERTY_KEY = "securityLevel";
    private static final String TAG = "PlayerTrackSelector";
    public static final String WIDEVINE_L3 = "L3";
    private final AudioCapabilities audioCapabilities;
    private final AudioFadeControl fadeControl;
    private MediaPlayer player;
    private final MediaPlayerContext playerContext;
    private PlaybackQueueManager queueManager;
    private final Renderer[] renderers;
    private HashMap<Long, Format> targetedTrackFormat;

    /* JADX INFO: compiled from: MusicApp */
    public static final class FormatScore implements Comparable<FormatScore> {
        private static final int CODEC_AAC = 1;
        private static final int CODEC_ALAC = 2;
        private static final int CODEC_EAC3_JOC = 3;
        private static final int CODEC_UNKNOWN = 0;
        private final int bitDepth;
        private final int bitrate;
        private final int channelCount;
        private final int codecScore;
        private final int sampleRate;

        public FormatScore(Format format) {
            if (PlayerTrackSelector.isAac(format)) {
                this.codecScore = 1;
            } else if (PlayerTrackSelector.isAlac(format)) {
                this.codecScore = 2;
            } else if (PlayerTrackSelector.isEac3joc(format)) {
                this.codecScore = 3;
            } else {
                this.codecScore = 0;
            }
            this.channelCount = format.channelCount;
            this.sampleRate = format.sampleRate;
            this.bitrate = format.bitrate;
            this.bitDepth = format.bitDepth;
        }

        private static int compareInts(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i11 > i10 ? -1 : 0;
        }

        @Override // java.lang.Comparable
        public int compareTo(FormatScore formatScore) {
            int i10 = this.codecScore;
            int i11 = formatScore.codecScore;
            if (i10 != i11) {
                return compareInts(i10, i11);
            }
            int i12 = this.channelCount;
            int i13 = formatScore.channelCount;
            if (i12 != i13) {
                return compareInts(i12, i13);
            }
            int i14 = this.sampleRate;
            int i15 = formatScore.sampleRate;
            if (i14 != i15) {
                return compareInts(i14, i15);
            }
            int i16 = this.bitrate;
            int i17 = formatScore.bitrate;
            if (i16 != i17) {
                return compareInts(i16, i17);
            }
            int i18 = this.bitDepth;
            int i19 = formatScore.bitDepth;
            if (i18 != i19) {
                return compareInts(i18, i19);
            }
            return 0;
        }
    }

    public PlayerTrackSelector(MediaPlayerContext mediaPlayerContext, AudioFadeControl audioFadeControl, Renderer[] rendererArr, AudioCapabilities audioCapabilities) {
        super(mediaPlayerContext.getApplicationContext(), buildAdaptiveTrackSelectionFactory(mediaPlayerContext));
        this.targetedTrackFormat = new HashMap<>();
        this.playerContext = mediaPlayerContext;
        this.fadeControl = audioFadeControl;
        this.renderers = rendererArr;
        this.player = null;
        this.queueManager = null;
        this.audioCapabilities = audioCapabilities;
    }

    private static TrackSelection.Factory buildAdaptiveTrackSelectionFactory(MediaPlayerContext mediaPlayerContext) {
        return MediaPlaybackPreferences.getInstance().isAdaptiveVariantSelectionEnabled() ? new AdaptiveTrackSelection.Factory() : new BandwidthFixedTrackSelectionFactory();
    }

    private boolean containsVariant(TrackGroup trackGroup, Predicate<Format> predicate) {
        for (int i10 = 0; i10 < trackGroup.length; i10++) {
            if (predicate.evaluate(trackGroup.getFormat(i10))) {
                return true;
            }
        }
        return false;
    }

    private ArrayList<Integer> getAacAdaptiveVariants(TrackGroup trackGroup, int[] iArr, DefaultTrackSelector.Parameters parameters) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        C1893a c1893a = new C1893a();
        C2553C3 c2553c3 = new C2553C3(this.playerContext.getPreferredVariant(false) >= 1);
        if (containsVariant(trackGroup, c1893a)) {
            arrayList = selectVariants(trackGroup, iArr, parameters, c2553c3);
        }
        arrayList.size();
        return arrayList;
    }

    private PlayerMediaItem getCurrentItem(MediaSource.MediaPeriodId mediaPeriodId) {
        PlayerQueueItem itemAtIndex;
        Object obj = mediaPeriodId.periodUid;
        if (obj == null) {
            return null;
        }
        try {
            int iIndexOfId = this.queueManager.indexOfId(((Long) obj).longValue());
            if (iIndexOfId < 0 || iIndexOfId >= this.queueManager.getItemCount() || (itemAtIndex = this.queueManager.getItemAtIndex(iIndexOfId)) == null) {
                return null;
            }
            return itemAtIndex.getItem();
        } catch (Exception e10) {
            e10.toString();
            return null;
        }
    }

    private Predicate<Format> getDolbyAudioPredicate(TrackGroup trackGroup) {
        boolean zIsHighBitrateAtmosEnabled = this.playerContext.isHighBitrateAtmosEnabled();
        boolean zContainsVariant = containsVariant(trackGroup, new C1588i(this, 5));
        boolean zContainsVariant2 = containsVariant(trackGroup, new C2638U(this));
        if (isDolbyAtmosEnabled() && zContainsVariant) {
            return zIsHighBitrateAtmosEnabled ? new C1588i(this, 5) : new C1590k(this);
        }
        if (isDolbyAudioEnabled() && zContainsVariant2) {
            return new C2638U(this);
        }
        return null;
    }

    private ArrayList<Integer> getDownloadedAdaptiveVariants(final TrackGroup trackGroup, final int[] iArr, final DefaultTrackSelector.Parameters parameters) {
        ArrayList<Integer> arrayListSelectVariants = selectVariants(trackGroup, iArr, parameters, new Predicate() { // from class: com.apple.android.music.playback.player.u
            @Override // com.google.android.exoplayer2.util.Predicate
            public final boolean evaluate(Object obj) {
                return this.f47045a.lambda$getDownloadedAdaptiveVariants$0(trackGroup, iArr, parameters, (Format) obj);
            }
        });
        arrayListSelectVariants.size();
        return arrayListSelectVariants;
    }

    private ArrayList<Integer> getForcedVariantSelections(TrackGroup trackGroup, int[] iArr, DefaultTrackSelector.Parameters parameters) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        Set<String> forceSelectedTrackVariants = this.playerContext.getForceSelectedTrackVariants();
        String.join(", ", forceSelectedTrackVariants);
        if (!this.playerContext.isForceTrackSelectionEnabled() || forceSelectedTrackVariants.isEmpty()) {
            return arrayList;
        }
        ArrayList<Integer> arrayListSelectVariants = selectVariants(trackGroup, iArr, parameters, new C2605N0(forceSelectedTrackVariants, 9));
        arrayListSelectVariants.size();
        return arrayListSelectVariants;
    }

    @SuppressLint({"WrongConstant"})
    public static int getFormatSupport(int i10) {
        return i10 & 7;
    }

    private ArrayList<Integer> getLosslessAdaptiveVariants(TrackGroup trackGroup, int[] iArr, DefaultTrackSelector.Parameters parameters) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        int preferredVariant = this.playerContext.getPreferredVariant(false);
        boolean z10 = preferredVariant == 2 || preferredVariant == 3;
        final boolean z11 = preferredVariant == 3;
        if (!z10) {
            return arrayList;
        }
        Predicate<Format> predicate = new Predicate() { // from class: com.apple.android.music.playback.player.v
            @Override // com.google.android.exoplayer2.util.Predicate
            public final boolean evaluate(Object obj) {
                return PlayerTrackSelector.lambda$getLosslessAdaptiveVariants$3(z11, (Format) obj);
            }
        };
        if (containsVariant(trackGroup, predicate)) {
            arrayList = selectVariants(trackGroup, iArr, parameters, new C2663Z(predicate, 6));
        }
        arrayList.size();
        return arrayList;
    }

    private ArrayList<Integer> getSpatialAudioAdaptiveTracks(TrackGroup trackGroup, int[] iArr, DefaultTrackSelector.Parameters parameters) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        Predicate<Format> dolbyAudioPredicate = getDolbyAudioPredicate(trackGroup);
        if (dolbyAudioPredicate != null) {
            arrayList = selectVariants(trackGroup, iArr, parameters, new C1591l(dolbyAudioPredicate, 5));
        }
        arrayList.size();
        return arrayList;
    }

    private int getTargetTrackIndex(TrackGroup trackGroup, ArrayList<Integer> arrayList) {
        Iterator<Integer> it = arrayList.iterator();
        FormatScore formatScore = null;
        int i10 = -1;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            FormatScore formatScore2 = new FormatScore(trackGroup.getFormat(iIntValue));
            if (formatScore == null || formatScore2.compareTo(formatScore) > 0) {
                i10 = iIntValue;
                formatScore = formatScore2;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isAac(Format format) {
        String audioGroupIdFromFormat = MediaPlayerUtil.getAudioGroupIdFromFormat(format);
        if (audioGroupIdFromFormat == null || !(audioGroupIdFromFormat.contains("downmix") || audioGroupIdFromFormat.contains("binaural"))) {
            return AudioCodec.AUDIO_CODEC_AAC_LC.equals(format.codecs) || AudioCodec.AUDIO_CODEC_HE_AAC.equals(format.codecs) || MimeTypes.AUDIO_AAC.equals(format.sampleMimeType);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isAlac(Format format) {
        return AudioCodec.AUDIO_CODEC_ALAC.equals(format.codecs);
    }

    private static boolean isBinaural(Format format) {
        String audioGroupIdFromFormat = MediaPlayerUtil.getAudioGroupIdFromFormat(format);
        if (audioGroupIdFromFormat == null) {
            return false;
        }
        return audioGroupIdFromFormat.contains("binaural");
    }

    private boolean isDolbyAtmosEnabled() {
        if (AudioDeviceCapabilities.isDolbyAtmosAvailable(this.audioCapabilities)) {
            return isSpatialAudioSettingEnabled();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDolbyAtmosStream(Format format) {
        if (format == null) {
            return false;
        }
        return MimeTypes.AUDIO_E_AC3_JOC.equals(format.sampleMimeType);
    }

    private boolean isDolbyAudioEnabled() {
        AudioCapabilities audioCapabilities = this.audioCapabilities;
        boolean zM19268b = AudioDeviceCapabilities.m19268b(MimeTypes.AUDIO_E_AC3, audioCapabilities);
        if (AudioDeviceCapabilities.m19268b(MimeTypes.AUDIO_AC3, audioCapabilities) && zM19268b) {
            return isSpatialAudioSettingEnabled();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDolbyAudioStream(Format format) {
        if (format == null) {
            return false;
        }
        return MimeTypes.AUDIO_AC3.equals(format.sampleMimeType) || MimeTypes.AUDIO_E_AC3.equals(format.sampleMimeType);
    }

    private static boolean isDownmix(Format format) {
        String audioGroupIdFromFormat = MediaPlayerUtil.getAudioGroupIdFromFormat(format);
        if (audioGroupIdFromFormat == null) {
            return false;
        }
        return audioGroupIdFromFormat.contains("downmix");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isEac3joc(Format format) {
        return AudioCodec.AUDIO_CODEC_EAC3_JOC.equals(format.codecs);
    }

    private boolean isSpatialAudioSettingEnabled() {
        DolbyAtmosState dolbyAtmosState = this.playerContext.getDolbyAtmosState();
        Objects.toString(dolbyAtmosState);
        return DolbyAtmosState.ALWAYS_ON == dolbyAtmosState || DolbyAtmosState.AUTOMATIC == dolbyAtmosState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getAacAdaptiveVariants$5(boolean z10, Format format) {
        if (!isAac(format)) {
            return false;
        }
        if (format.bitrate >= 256000) {
            return z10;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getDolbyAudioPredicate$2(Format format) {
        return isDolbyAtmosStream(format) && format.bitrate < FORMAT_HIGH_BITRATE_LIMIT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getDownloadedAdaptiveVariants$0(TrackGroup trackGroup, int[] iArr, DefaultTrackSelector.Parameters parameters, Format format) {
        boolean z10 = (isDolbyAtmosStream(format) && this.playerContext.isAtmosEnabled()) || (isAlac(format) && getSpatialAudioAdaptiveTracks(trackGroup, iArr, parameters).isEmpty() && this.playerContext.isLosslessEnabled()) || isAac(format);
        Objects.toString(format);
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getForcedVariantSelections$6(Set set, Format format) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String audioGroupIdFromFormat = MediaPlayerUtil.getAudioGroupIdFromFormat(format);
            if (audioGroupIdFromFormat != null && audioGroupIdFromFormat.endsWith(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getLosslessAdaptiveVariants$3(boolean z10, Format format) {
        if (!isAlac(format)) {
            return false;
        }
        if (format.sampleRate > 48000) {
            return z10;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getLosslessAdaptiveVariants$4(Predicate predicate, Format format) {
        return predicate.evaluate(format) || isAac(format);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getSpatialAudioAdaptiveTracks$1(Predicate predicate, Format format) {
        return predicate.evaluate(format) || isDownmix(format);
    }

    private Pair<TrackSelection.Definition, DefaultTrackSelector.AudioTrackScore> selectAudioTrackWithSettings(TrackGroupArray trackGroupArray, int[][] iArr, DefaultTrackSelector.Parameters parameters, MediaSource.MediaPeriodId mediaPeriodId) {
        int i10 = trackGroupArray.length;
        Objects.toString(mediaPeriodId == null ? "null" : mediaPeriodId.periodUid);
        PlayerMediaItem currentItem = getCurrentItem(mediaPeriodId);
        if (currentItem != null) {
            if (currentItem.getType() == 1) {
                currentItem.getPlaybackStoreId();
                currentItem.getTitle();
                currentItem.getArtistName();
                boolean z10 = currentItem.getDownloadMediaAssetType() == 2;
                ArrayList<Integer> arrayList = new ArrayList<>();
                for (int i11 = 0; i11 < trackGroupArray.length; i11++) {
                    TrackGroup trackGroup = trackGroupArray.get(i11);
                    int[] iArr2 = iArr[i11];
                    int i12 = trackGroup.length;
                    if (z10) {
                        arrayList = getDownloadedAdaptiveVariants(trackGroup, iArr2, parameters);
                    }
                    if (arrayList.isEmpty() && this.playerContext.isAtmosEnabled()) {
                        arrayList = getSpatialAudioAdaptiveTracks(trackGroup, iArr2, parameters);
                    }
                    if (arrayList.isEmpty() && this.playerContext.isLosslessEnabled()) {
                        arrayList = getLosslessAdaptiveVariants(trackGroup, iArr2, parameters);
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = getAacAdaptiveVariants(trackGroup, iArr2, parameters);
                    }
                    if (!arrayList.isEmpty()) {
                        int targetTrackIndex = getTargetTrackIndex(trackGroup, arrayList);
                        Format format = trackGroup.getFormat(targetTrackIndex);
                        this.targetedTrackFormat.put(Long.valueOf(parseLong(currentItem.getSubscriptionStoreId())), format);
                        currentItem.getSubscriptionStoreId();
                        currentItem.getTitle();
                        Objects.toString(format);
                        MediaPlayerUtil.getAudioGroupIdFromFormat(format);
                        DefaultTrackSelector.AudioTrackScore audioTrackScore = new DefaultTrackSelector.AudioTrackScore(format, parameters, iArr2[targetTrackIndex]);
                        if (!this.playerContext.isBitStreamSwitchingEnabled()) {
                            arrayList.clear();
                            arrayList.add(Integer.valueOf(targetTrackIndex));
                        }
                        int[] iArr3 = new int[arrayList.size()];
                        for (int i13 = 0; i13 < arrayList.size(); i13++) {
                            iArr3[i13] = arrayList.get(i13).intValue();
                        }
                        Objects.toString(format);
                        return Pair.create(new TrackSelection.Definition(trackGroupArray.get(i11), iArr3), (DefaultTrackSelector.AudioTrackScore) Assertions.checkNotNull(audioTrackScore));
                    }
                }
            }
        }
        return null;
    }

    private ArrayList<Integer> selectVariants(TrackGroup trackGroup, int[] iArr, DefaultTrackSelector.Parameters parameters, Predicate<Format> predicate) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < trackGroup.length; i10++) {
            DefaultTrackSelector.isSupported(iArr[i10], parameters.exceedRendererCapabilitiesIfNecessary);
            Format format = trackGroup.getFormat(i10);
            if (new DefaultTrackSelector.AudioTrackScore(format, parameters, iArr[i10]).isWithinConstraints || parameters.exceedAudioConstraintsIfNecessary) {
                if (predicate == null) {
                    arrayList.add(Integer.valueOf(i10));
                } else if (predicate.evaluate(format)) {
                    Objects.toString(format);
                    arrayList.add(Integer.valueOf(i10));
                }
            }
        }
        return arrayList;
    }

    private boolean shouldCrossFadeToNextItem() {
        int repeatMode;
        PlayerQueueItem currentItem;
        this.player.getPlaybackState();
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null || this.queueManager == null || (repeatMode = mediaPlayer.getRepeatMode()) == 1 || ((this.queueManager.getItemCount() == 1 && repeatMode == 2) || (currentItem = this.player.getCurrentItem()) == null)) {
            return false;
        }
        currentItem.getItem();
        int iIndexOfId = this.queueManager.indexOfId(currentItem.getPlaybackQueueId());
        if (iIndexOfId == -1) {
            return false;
        }
        PlayerQueueItem itemAtIndex = this.queueManager.getItemAtIndex(this.queueManager.nextItemIndexForIndex(iIndexOfId));
        if (itemAtIndex == null) {
            return false;
        }
        PlayerMediaItem item = currentItem.getItem();
        if (item.getType() != 1) {
            item.getType();
            return false;
        }
        PlayerMediaItem item2 = itemAtIndex.getItem();
        if (item2.getType() == 1) {
            return !PlayerAudioFadeControl.areSequentialItems(item, item2);
        }
        item2.getType();
        return false;
    }

    @Override // com.google.android.exoplayer2.trackselection.MappingTrackSelector
    public int findRenderer(RendererCapabilities[] rendererCapabilitiesArr, TrackGroup trackGroup, int[] iArr, boolean z10) throws ExoPlaybackException {
        int length = rendererCapabilitiesArr.length;
        boolean zShouldCrossFadeToNextItem = this.fadeControl.isCrossFadeEnabled() ? shouldCrossFadeToNextItem() : false;
        boolean zIsDolbyAtmosEnabled = isDolbyAtmosEnabled();
        boolean zIsDolbyAudioEnabled = isDolbyAudioEnabled();
        this.fadeControl.isCrossFadeEnabled();
        this.fadeControl.getCrossFadeState();
        int i10 = 0;
        boolean z11 = true;
        for (int i11 = 0; i11 < rendererCapabilitiesArr.length; i11++) {
            RendererCapabilities rendererCapabilities = rendererCapabilitiesArr[i11];
            Renderer renderer = this.renderers[i11];
            rendererCapabilities.getClass();
            if (renderer instanceof SVAudioRendererV2) {
                ((SVAudioRendererV2) renderer).name();
            }
            renderer.getState();
            int iMax = 0;
            for (int i12 = 0; i12 < trackGroup.length; i12++) {
                Format format = trackGroup.getFormat(i12);
                int formatSupport = getFormatSupport(rendererCapabilities.supportsFormat(trackGroup.getFormat(i12)));
                if (((zIsDolbyAtmosEnabled && isDolbyAtmosStream(format)) || (zIsDolbyAudioEnabled && isDolbyAudioStream(format))) && formatSupport == 4) {
                    formatSupport++;
                }
                iMax = Math.max(iMax, formatSupport);
                String str = trackGroup.getFormat(i12).sampleMimeType;
                MediaPlayerUtil.getAudioGroupIdFromFormat(trackGroup.getFormat(i12));
            }
            boolean z12 = iArr[i11] == 0;
            boolean z13 = renderer.getState() == 0;
            if ((iMax > i10 || (iMax == i10 && z10 && !z11 && z12)) && (!zShouldCrossFadeToNextItem || z13)) {
                z11 = z12;
                length = i11;
                i10 = iMax;
            }
        }
        return length;
    }

    public Format getTargetTrackFormat(long j10) {
        if (this.targetedTrackFormat.containsKey(Long.valueOf(j10))) {
            return this.targetedTrackFormat.get(Long.valueOf(j10));
        }
        return null;
    }

    public long parseLong(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector
    public Pair<TrackSelection.Definition, DefaultTrackSelector.AudioTrackScore> selectAudioTrack(TrackGroupArray trackGroupArray, int[][] iArr, int i10, DefaultTrackSelector.Parameters parameters, boolean z10, MediaSource.MediaPeriodId mediaPeriodId) throws ExoPlaybackException {
        Pair<TrackSelection.Definition, DefaultTrackSelector.AudioTrackScore> pairSelectAudioTrackWithSettings = selectAudioTrackWithSettings(trackGroupArray, iArr, parameters, mediaPeriodId);
        return pairSelectAudioTrackWithSettings != null ? pairSelectAudioTrackWithSettings : super.selectAudioTrack(trackGroupArray, iArr, i10, parameters, false, mediaPeriodId);
    }

    public void setMediaPlayer(MediaPlayer mediaPlayer) {
        this.player = mediaPlayer;
    }

    public void setQueueManager(PlaybackQueueManager playbackQueueManager) {
        this.queueManager = playbackQueueManager;
    }
}
