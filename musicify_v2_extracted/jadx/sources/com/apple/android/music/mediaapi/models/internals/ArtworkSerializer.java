package com.apple.android.music.mediaapi.models.internals;

import gk.D;
import gk.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;", "Lgk/D;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "<init>", "()V", "Lgk/l;", "element", "transformDeserialize", "(Lgk/l;)Lgk/l;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtworkSerializer extends D<Artwork> {
    public static final ArtworkSerializer INSTANCE = new ArtworkSerializer();

    private ArtworkSerializer() {
        super(Artwork.INSTANCE.serializer());
    }

    @Override // gk.D
    public l transformDeserialize(l element) {
        kotlin.jvm.internal.l.g(element, "element");
        return element;
    }
}
