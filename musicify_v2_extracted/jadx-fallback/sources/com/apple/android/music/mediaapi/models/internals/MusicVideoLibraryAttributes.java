package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/MusicVideoLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;", "musicVideo", "Lcom/apple/android/music/model/MusicVideo;", "<init>", "(Lcom/apple/android/music/model/MusicVideo;)V", "persistentId", "", "(J)V", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicVideoLibraryAttributes extends com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes {
    public MusicVideoLibraryAttributes(long r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public MusicVideoLibraryAttributes(com.apple.android.music.model.MusicVideo r2) {
            r1 = this;
            java.lang.String r0 = "musicVideo"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            return
    }
}
