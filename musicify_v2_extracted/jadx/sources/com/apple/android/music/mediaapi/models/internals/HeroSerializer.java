package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.playback.model.GetTracksResponseConstants;
import ek.d;
import fk.j0;
import gk.C5006d;
import gk.k;
import gk.y;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p044bk.c;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "delegate", "Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HeroSerializer implements c<Artwork> {
    public static final HeroSerializer INSTANCE = new HeroSerializer();
    private static final c<Artwork> delegate;
    private static final e descriptor;

    static {
        c<Artwork> cVarSerializer = Artwork.INSTANCE.serializer();
        delegate = cVarSerializer;
        e descriptor2 = cVarSerializer.getDescriptor();
        l.g(descriptor2, "<this>");
        if (!descriptor2.b()) {
            descriptor2 = new j0(descriptor2);
        }
        descriptor = descriptor2;
    }

    private HeroSerializer() {
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p044bk.b
    public Artwork deserialize(ek.c decoder) {
        gk.l lVar;
        gk.l lVar2;
        l.g(decoder, "decoder");
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar != null) {
            gk.l lVarA = kVar.A();
            if (lVarA instanceof y) {
                if (((Map) lVarA).containsKey("url")) {
                    return (Artwork) kVar.g().a(delegate, lVarA);
                }
            } else if (lVarA instanceof C5006d) {
                for (gk.l lVar3 : ((C5006d) lVarA).f58903a) {
                    if ((lVar3 instanceof y) && (lVar = (gk.l) ((y) lVar3).get(GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) != null && (lVar instanceof C5006d)) {
                        for (gk.l lVar4 : ((C5006d) lVar).f58903a) {
                            if ((lVar4 instanceof y) && (lVar2 = (gk.l) ((y) lVar4).get("artwork")) != null && (lVar2 instanceof y)) {
                                return (Artwork) kVar.g().a(delegate, lVar2);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // p044bk.j
    public void serialize(d encoder, Artwork value) {
        l.g(encoder, "encoder");
        if (value == null) {
            encoder.b0();
        } else {
            delegate.serialize(encoder, value);
        }
    }
}
