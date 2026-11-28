package com.apple.android.music.playback.util;

import bi.C10083v;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/playback/util/MediaPlayerUtil;", "", "<init>", "()V", "TAG", "", "dumpTrackSelections", "", "trackSelector", "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;", "trackSelections", "Lcom/google/android/exoplayer2/trackselection/TrackSelectionArray;", "getTrackStatusString", "enabled", "", "printMetadata", TtmlNode.TAG_METADATA, "Lcom/google/android/exoplayer2/metadata/Metadata;", "getAdaptiveSupportString", "trackCount", "", "adaptiveSupport", "getFormatSupportString", "formatSupport", "getAudioGroupIdFromFormat", "format", "Lcom/google/android/exoplayer2/Format;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaPlayerUtil {
    public static final MediaPlayerUtil INSTANCE = new MediaPlayerUtil();
    private static final String TAG = "PlayerUtil";

    private MediaPlayerUtil() {
    }

    private final String getAdaptiveSupportString(int trackCount, int adaptiveSupport) {
        if (trackCount < 2) {
            return "N/A";
        }
        if (adaptiveSupport == 0) {
            return "NO";
        }
        if (adaptiveSupport == 8) {
            return "YES_NOT_SEAMLESS";
        }
        if (adaptiveSupport == 16) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    public static final String getAudioGroupIdFromFormat(Format format) {
        C19981l.m26525g(format, "format");
        com.google.android.exoplayer2.metadata.Metadata metadata = format.metadata;
        if (metadata != null && metadata.length() == 0) {
            return null;
        }
        com.google.android.exoplayer2.metadata.Metadata metadata2 = format.metadata;
        com.google.android.exoplayer2.metadata.Metadata.Entry entry = metadata2 != null ? metadata2.get(0) : null;
        HlsTrackMetadataEntry hlsTrackMetadataEntry = entry instanceof HlsTrackMetadataEntry ? (HlsTrackMetadataEntry) entry : null;
        if (hlsTrackMetadataEntry == null) {
            return null;
        }
        List<HlsTrackMetadataEntry.VariantInfo> list = hlsTrackMetadataEntry.variantInfos;
        C19981l.m26522d(list);
        HlsTrackMetadataEntry.VariantInfo variantInfo = (HlsTrackMetadataEntry.VariantInfo) C10083v.m14448d0(list);
        if (variantInfo != null) {
            return variantInfo.audioGroupId;
        }
        return null;
    }

    private final String getFormatSupportString(int formatSupport) {
        if (formatSupport == 0) {
            return "NO";
        }
        if (formatSupport == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (formatSupport == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (formatSupport == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (formatSupport == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    private final String getTrackStatusString(boolean enabled) {
        return enabled ? "[X]" : "[ ]";
    }

    private final void printMetadata(com.google.android.exoplayer2.metadata.Metadata metadata) {
        int length = metadata.length();
        for (int i10 = 0; i10 < length; i10++) {
            Objects.toString(metadata.get(i10));
        }
    }

    public final void dumpTrackSelections(DefaultTrackSelector trackSelector, TrackSelectionArray trackSelections) {
        C19981l.m26525g(trackSelector, "trackSelector");
        C19981l.m26525g(trackSelections, "trackSelections");
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = trackSelector.getCurrentMappedTrackInfo();
        if (currentMappedTrackInfo == null) {
            return;
        }
        int rendererCount = currentMappedTrackInfo.getRendererCount();
        for (int i10 = 0; i10 < rendererCount; i10++) {
            TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i10);
            TrackSelection trackSelection = trackSelections.get(i10);
            int i11 = trackGroups.length;
            if (i11 > 0) {
                for (int i12 = 0; i12 < i11; i12++) {
                    TrackGroup trackGroup = trackGroups.get(i12);
                    getAdaptiveSupportString(trackGroup.length, currentMappedTrackInfo.getAdaptiveSupport(i10, i12, false));
                    int i13 = trackGroup.length;
                    for (int i14 = 0; i14 < i13; i14++) {
                        getTrackStatusString((trackSelection == null || trackSelection.getTrackGroup() != trackGroup || trackSelection.indexOf(i14) == -1) ? false : true);
                        getFormatSupportString(currentMappedTrackInfo.getTrackSupport(i10, i12, i14));
                        Format format = trackGroup.getFormat(i14);
                        C19981l.m26522d(format);
                        getAudioGroupIdFromFormat(format);
                        Format.toLogString(format);
                    }
                }
                if (trackSelection != null) {
                    int length = trackSelection.length();
                    for (int i15 = 0; i15 < length; i15++) {
                        com.google.android.exoplayer2.metadata.Metadata metadata = trackSelection.getFormat(i15).metadata;
                        if (metadata != null) {
                            printMetadata(metadata);
                            break;
                        }
                    }
                }
            }
        }
    }
}
