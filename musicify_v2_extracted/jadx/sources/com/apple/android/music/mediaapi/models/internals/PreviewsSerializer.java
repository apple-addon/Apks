package com.apple.android.music.mediaapi.models.internals;

import Gj.A;
import fk.C4961d;
import gk.B;
import gk.C5006d;
import gk.k;
import gk.m;
import gk.p;
import gk.w;
import gk.y;
import gk.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.n;
import p044bk.c;
import p088dk.a;
import p088dk.d;
import p088dk.e;
import p088dk.f;
import p088dk.h;
import p088dk.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0005\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;", "Lbk/c;", "", "Lcom/apple/android/music/mediaapi/models/internals/Preview;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/List;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/List;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "getDescriptor$annotations", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PreviewsSerializer implements c<List<? extends Preview>> {
    public static final PreviewsSerializer INSTANCE = new PreviewsSerializer();
    private static final e descriptor;

    static {
        e[] eVarArr = new e[0];
        if (A.Q("Preview")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        a aVar = new a("Preview");
        descriptor$lambda$0(aVar);
        descriptor = new C4961d(new f("Preview", j.a.f56976a, aVar.f56942c.size(), n.m0(eVarArr), aVar));
    }

    private PreviewsSerializer() {
    }

    private static final Unit descriptor$lambda$0(a buildClassSerialDescriptor) {
        l.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        d.i iVar = d.i.f56960a;
        buildClassSerialDescriptor.a("url", h.a("url", iVar), (12 & 8) == 0);
        buildClassSerialDescriptor.a("hlsUrl", h.a("hlsUrl", iVar), (12 & 8) == 0);
        buildClassSerialDescriptor.a("artwork", h.b("Artwork", new e[0]), (12 & 8) == 0);
        return Unit.f62964a;
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.b
    public List<Preview> deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            throw new IllegalArgumentException("Error with deserialization of Previews");
        }
        ArrayList arrayList = new ArrayList();
        gk.l lVarA = kVar.A();
        if (lVarA instanceof C5006d) {
            for (Object obj : ((C5006d) lVarA).f58903a) {
                if (obj instanceof y) {
                    String strD = null;
                    String strD2 = null;
                    Object objA = null;
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        String str = (String) entry.getKey();
                        gk.l lVar = (gk.l) entry.getValue();
                        int iHashCode = str.hashCode();
                        if (iHashCode != -1214284032) {
                            if (iHashCode != -731949068) {
                                if (iHashCode == 116079 && str.equals("url")) {
                                    B bL = m.l(lVar);
                                    strD = bL instanceof w ? null : bL.d();
                                }
                            } else if (str.equals("artwork")) {
                                try {
                                    objA = kVar.g().a(Artwork.INSTANCE.serializer(), lVar);
                                } catch (Exception unused) {
                                }
                            }
                        } else if (str.equals("hlsUrl")) {
                            B bL2 = m.l(lVar);
                            strD2 = bL2 instanceof w ? null : bL2.d();
                        }
                    }
                    arrayList.add(new Preview(strD, strD2, (Artwork) objA));
                }
            }
        }
        return arrayList;
    }

    @Override // p044bk.j
    public void serialize(ek.d encoder, List<Preview> value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        p pVar = encoder instanceof p ? (p) encoder : null;
        if (pVar == null) {
            throw new IllegalArgumentException("Error with serialization of Previews");
        }
        gk.e eVar = new gk.e();
        for (Preview preview : value) {
            z zVar = new z();
            String url = preview.getUrl();
            if (url != null) {
                zVar.b(m.c(url), "url");
            }
            String hlsUrl = preview.getHlsUrl();
            if (hlsUrl != null) {
                zVar.b(m.c(hlsUrl), "hlsUrl");
            }
            Artwork artwork = preview.getArtwork();
            if (artwork != null) {
                try {
                    zVar.b(pVar.g().c(Artwork.INSTANCE.serializer(), artwork), "artwork");
                } catch (Exception unused) {
                }
            }
            eVar.a(zVar.a());
        }
        pVar.E(eVar.b());
    }

    public static /* synthetic */ void getDescriptor$annotations() {
    }
}
