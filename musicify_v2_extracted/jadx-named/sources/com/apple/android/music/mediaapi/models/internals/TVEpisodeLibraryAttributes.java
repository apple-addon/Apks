package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.model.TvEpisode;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/TVEpisodeLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;", "tvEpisode", "Lcom/apple/android/music/model/TvEpisode;", "<init>", "(Lcom/apple/android/music/model/TvEpisode;)V", "persistentId", "", "(J)V", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class TVEpisodeLibraryAttributes extends ItemLibraryAttributes {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TVEpisodeLibraryAttributes(TvEpisode tvEpisode) {
        super(tvEpisode);
        C19981l.m26525g(tvEpisode, "tvEpisode");
    }

    public TVEpisodeLibraryAttributes(long j10) {
        super(j10);
    }
}
