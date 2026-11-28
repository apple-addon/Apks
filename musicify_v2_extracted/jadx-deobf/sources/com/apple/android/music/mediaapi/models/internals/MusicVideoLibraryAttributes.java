package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.model.MusicVideo;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/MusicVideoLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;", "musicVideo", "Lcom/apple/android/music/model/MusicVideo;", "<init>", "(Lcom/apple/android/music/model/MusicVideo;)V", "persistentId", "", "(J)V", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MusicVideoLibraryAttributes extends ItemLibraryAttributes {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicVideoLibraryAttributes(MusicVideo musicVideo) {
        super(musicVideo);
        C19981l.m26525g(musicVideo, "musicVideo");
    }

    public MusicVideoLibraryAttributes(long j10) {
        super(j10);
    }
}
