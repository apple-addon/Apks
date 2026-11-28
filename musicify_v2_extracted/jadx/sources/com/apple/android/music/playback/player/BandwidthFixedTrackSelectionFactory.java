package com.apple.android.music.playback.player;

import com.apple.android.music.playback.util.MediaPlayerUtil;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.trackselection.FixedTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p042bi.A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0002\u0010\rJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;", "Lcom/google/android/exoplayer2/trackselection/TrackSelection$Factory;", "bandwidthFraction", "", "<init>", "(F)V", "createTrackSelections", "", "Lcom/google/android/exoplayer2/trackselection/TrackSelection;", "definitions", "Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;", "bandwidthMeter", "Lcom/google/android/exoplayer2/upstream/BandwidthMeter;", "([Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;Lcom/google/android/exoplayer2/upstream/BandwidthMeter;)[Lcom/google/android/exoplayer2/trackselection/TrackSelection;", "getTrackSelectionForDefinition", "Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection;", "definition", "usableBandwidth", "", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BandwidthFixedTrackSelectionFactory implements TrackSelection.Factory {
    private static final String TAG = "BandwidthFixedTrackSelectionFactory";
    private final float bandwidthFraction;

    public BandwidthFixedTrackSelectionFactory() {
        this(0.0f, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final FixedTrackSelection getTrackSelectionForDefinition(TrackSelection.Definition definition, int usableBandwidth) {
        int[] iArr = definition.tracks;
        if (iArr.length == 1) {
            return new FixedTrackSelection(definition.group, iArr[0], definition.reason, definition.data);
        }
        kotlin.jvm.internal.l.f(Arrays.toString(iArr), "toString(...)");
        Object obj = null;
        if (iArr == null || iArr.length == 0) {
            return null;
        }
        ArrayList<Format> arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(definition.group.getFormat(i10));
        }
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
        for (Format format : arrayList) {
            kotlin.jvm.internal.l.d(format);
            arrayList2.add(MediaPlayerUtil.getAudioGroupIdFromFormat(format));
        }
        arrayList2.toString();
        List listE0 = p042bi.v.E0(p042bi.v.T0(arrayList), new Comparator() { // from class: com.apple.android.music.playback.player.BandwidthFixedTrackSelectionFactory$getTrackSelectionForDefinition$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t9, T t10) {
                return com.apple.android.music.library3.librarypin.o.g(Integer.valueOf(((Format) ((A) t10).f36209b).bitrate), Integer.valueOf(((Format) ((A) t9).f36209b).bitrate));
            }
        });
        for (Object obj2 : listE0) {
            if (((Format) ((A) obj2).f36209b).bitrate <= usableBandwidth) {
                obj = obj2;
                break;
            }
        }
        A a10 = (A) obj;
        Objects.toString(a10);
        return new FixedTrackSelection(definition.group, definition.tracks[a10 != null ? a10.f36208a : ((A) p042bi.v.l0(listE0)).f36208a], definition.reason, definition.data);
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection.Factory
    public TrackSelection[] createTrackSelections(TrackSelection.Definition[] definitions, BandwidthMeter bandwidthMeter) {
        kotlin.jvm.internal.l.g(definitions, "definitions");
        kotlin.jvm.internal.l.g(bandwidthMeter, "bandwidthMeter");
        int iB = p347qi.a.b(bandwidthMeter.getBitrateEstimate() * this.bandwidthFraction);
        long bitrateEstimate = bandwidthMeter.getBitrateEstimate() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        TrackSelection[] trackSelectionArr = new TrackSelection[definitions.length];
        int length = definitions.length;
        for (int i10 = 0; i10 < length; i10++) {
            TrackSelection.Definition definition = definitions[i10];
            if (definition != null) {
                int[] tracks = definition.tracks;
                kotlin.jvm.internal.l.f(tracks, "tracks");
                if (tracks.length != 0) {
                    trackSelectionArr[i10] = getTrackSelectionForDefinition(definition, iB);
                }
            }
        }
        return trackSelectionArr;
    }

    public BandwidthFixedTrackSelectionFactory(float f10) {
        this.bandwidthFraction = f10;
    }

    public /* synthetic */ BandwidthFixedTrackSelectionFactory(float f10, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? 0.7f : f10);
    }
}
