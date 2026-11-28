package com.apple.android.music.mediaapi.models.internals;

import gk.C5006d;
import gk.D;
import gk.l;
import gk.w;
import gk.y;
import gk.z;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/UberArtworkSerializer;", "Lgk/D;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "<init>", "()V", "Lgk/l;", "element", "transformDeserialize", "(Lgk/l;)Lgk/l;", "transformSerialize", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UberArtworkSerializer extends D<Artwork> {
    public static final UberArtworkSerializer INSTANCE = new UberArtworkSerializer();

    private UberArtworkSerializer() {
        super(Artwork.INSTANCE.serializer());
    }

    @Override // gk.D
    public l transformDeserialize(l element) {
        kotlin.jvm.internal.l.g(element, "element");
        boolean z10 = element instanceof y;
        if (!z10 && !(element instanceof C5006d)) {
            return w.INSTANCE;
        }
        if (z10) {
            l lVar = (l) ((y) element).get("masterArt");
            return lVar == null ? w.INSTANCE : lVar;
        }
        if (element instanceof C5006d) {
            for (l lVar2 : ((C5006d) element).f58903a) {
                if (lVar2 instanceof y) {
                    y yVar = (y) lVar2;
                    if (yVar.containsKey("masterArt")) {
                        l lVar3 = (l) yVar.get("masterArt");
                        return lVar3 == null ? w.INSTANCE : lVar3;
                    }
                }
            }
        }
        return w.INSTANCE;
    }

    @Override // gk.D
    public l transformSerialize(l element) {
        kotlin.jvm.internal.l.g(element, "element");
        z zVar = new z();
        zVar.b(element, "masterArt");
        return zVar.a();
    }
}
