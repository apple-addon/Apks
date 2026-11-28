package com.apple.android.music.mediaapi.models.internals;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p660gk.AbstractC18805D;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18828w;
import p660gk.C18830y;
import p660gk.C18831z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/UberArtworkSerializer;", "Lgk/D;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "<init>", "()V", "Lgk/l;", "element", "transformDeserialize", "(Lgk/l;)Lgk/l;", "transformSerialize", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UberArtworkSerializer extends AbstractC18805D<Artwork> {
    public static final UberArtworkSerializer INSTANCE = new UberArtworkSerializer();

    private UberArtworkSerializer() {
        super(Artwork.INSTANCE.serializer());
    }

    @Override // p660gk.AbstractC18805D
    public AbstractC18817l transformDeserialize(AbstractC18817l element) {
        C19981l.m26525g(element, "element");
        boolean z10 = element instanceof C18830y;
        if (!z10 && !(element instanceof C18809d)) {
            return C18828w.INSTANCE;
        }
        if (z10) {
            AbstractC18817l abstractC18817l = (AbstractC18817l) ((C18830y) element).get("masterArt");
            return abstractC18817l == null ? C18828w.INSTANCE : abstractC18817l;
        }
        if (element instanceof C18809d) {
            for (AbstractC18817l abstractC18817l2 : ((C18809d) element).f60463a) {
                if (abstractC18817l2 instanceof C18830y) {
                    C18830y c18830y = (C18830y) abstractC18817l2;
                    if (c18830y.containsKey("masterArt")) {
                        AbstractC18817l abstractC18817l3 = (AbstractC18817l) c18830y.get("masterArt");
                        return abstractC18817l3 == null ? C18828w.INSTANCE : abstractC18817l3;
                    }
                }
            }
        }
        return C18828w.INSTANCE;
    }

    @Override // p660gk.AbstractC18805D
    public AbstractC18817l transformSerialize(AbstractC18817l element) {
        C19981l.m26525g(element, "element");
        C18831z c18831z = new C18831z();
        c18831z.m25080b(element, "masterArt");
        return c18831z.m25079a();
    }
}
