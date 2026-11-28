package com.apple.android.music.playback.player;

import bi.C10049A;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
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
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p837qi.C22829a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0002\u0010\rJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;", "Lcom/google/android/exoplayer2/trackselection/TrackSelection$Factory;", "bandwidthFraction", "", "<init>", "(F)V", "createTrackSelections", "", "Lcom/google/android/exoplayer2/trackselection/TrackSelection;", "definitions", "Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;", "bandwidthMeter", "Lcom/google/android/exoplayer2/upstream/BandwidthMeter;", "([Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;Lcom/google/android/exoplayer2/upstream/BandwidthMeter;)[Lcom/google/android/exoplayer2/trackselection/TrackSelection;", "getTrackSelectionForDefinition", "Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection;", "definition", "usableBandwidth", "", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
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
        C19981l.m26524f(Arrays.toString(iArr), "toString(...)");
        Object obj = null;
        if (iArr == null || iArr.length == 0) {
            return null;
        }
        ArrayList<Format> arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(definition.group.getFormat(i10));
        }
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        for (Format format : arrayList) {
            C19981l.m26522d(format);
            arrayList2.add(MediaPlayerUtil.getAudioGroupIdFromFormat(format));
        }
        arrayList2.toString();
        List listM14418E0 = C10083v.m14418E0(C10083v.m14437T0(arrayList), new Comparator() { // from class: com.apple.android.music.playback.player.BandwidthFixedTrackSelectionFactory$getTrackSelectionForDefinition$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t9, T t10) {
                return C13017o.m16732g(Integer.valueOf(((Format) ((C10049A) t10).f36770b).bitrate), Integer.valueOf(((Format) ((C10049A) t9).f36770b).bitrate));
            }
        });
        for (Object obj2 : listM14418E0) {
            if (((Format) ((C10049A) obj2).f36770b).bitrate <= usableBandwidth) {
                obj = obj2;
                break;
            }
        }
        C10049A c10049a = (C10049A) obj;
        Objects.toString(c10049a);
        return new FixedTrackSelection(definition.group, definition.tracks[c10049a != null ? c10049a.f36769a : ((C10049A) C10083v.m14456l0(listM14418E0)).f36769a], definition.reason, definition.data);
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection.Factory
    public TrackSelection[] createTrackSelections(TrackSelection.Definition[] definitions, BandwidthMeter bandwidthMeter) {
        C19981l.m26525g(definitions, "definitions");
        C19981l.m26525g(bandwidthMeter, "bandwidthMeter");
        int iM29134b = C22829a.m29134b(bandwidthMeter.getBitrateEstimate() * this.bandwidthFraction);
        long bitrateEstimate = bandwidthMeter.getBitrateEstimate() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        TrackSelection[] trackSelectionArr = new TrackSelection[definitions.length];
        int length = definitions.length;
        for (int i10 = 0; i10 < length; i10++) {
            TrackSelection.Definition definition = definitions[i10];
            if (definition != null) {
                int[] tracks = definition.tracks;
                C19981l.m26524f(tracks, "tracks");
                if (tracks.length != 0) {
                    trackSelectionArr[i10] = getTrackSelectionForDefinition(definition, iM29134b);
                }
            }
        }
        return trackSelectionArr;
    }

    public BandwidthFixedTrackSelectionFactory(float f10) {
        this.bandwidthFraction = f10;
    }

    public /* synthetic */ BandwidthFixedTrackSelectionFactory(float f10, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? 0.7f : f10);
    }
}
