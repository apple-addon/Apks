package com.apple.android.music.mediaapi.models.internals;

import bi.C10075n;
import dk.AbstractC18176d;
import dk.AbstractC18182j;
import dk.C18173a;
import dk.C18178f;
import dk.C18180h;
import dk.InterfaceC18177e;
import fk.C18543d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18810e;
import p660gk.C18818m;
import p660gk.C18828w;
import p660gk.C18830y;
import p660gk.C18831z;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0005\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;", "Lbk/c;", "", "Lcom/apple/android/music/mediaapi/models/internals/Preview;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/List;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/List;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "getDescriptor$annotations", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PreviewsSerializer implements InterfaceC10091c<List<? extends Preview>> {
    public static final PreviewsSerializer INSTANCE = new PreviewsSerializer();
    private static final InterfaceC18177e descriptor;

    static {
        InterfaceC18177e[] interfaceC18177eArr = new InterfaceC18177e[0];
        if (C1708A.m2860Q("Preview")) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        C18173a c18173a = new C18173a("Preview");
        descriptor$lambda$0(c18173a);
        descriptor = new C18543d(new C18178f("Preview", AbstractC18182j.a.f58488a, c18173a.f58453c.size(), C10075n.m14379m0(interfaceC18177eArr), c18173a));
    }

    private PreviewsSerializer() {
    }

    private static final Unit descriptor$lambda$0(C18173a buildClassSerialDescriptor) {
        C19981l.m26525g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        AbstractC18176d.i iVar = AbstractC18176d.i.f58471a;
        buildClassSerialDescriptor.m24194a("url", C18180h.m24204a("url", iVar), (12 & 8) == 0);
        buildClassSerialDescriptor.m24194a("hlsUrl", C18180h.m24204a("hlsUrl", iVar), (12 & 8) == 0);
        buildClassSerialDescriptor.m24194a("artwork", C18180h.m24205b("Artwork", new InterfaceC18177e[0]), (12 & 8) == 0);
        return Unit.f64582a;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10090b
    public List<Preview> deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new IllegalArgumentException("Error with deserialization of Previews");
        }
        ArrayList arrayList = new ArrayList();
        AbstractC18817l abstractC18817lMo25057A = interfaceC18816k.mo25057A();
        if (abstractC18817lMo25057A instanceof C18809d) {
            for (Object obj : ((C18809d) abstractC18817lMo25057A).f60463a) {
                if (obj instanceof C18830y) {
                    String strMo25048d = null;
                    String strMo25048d2 = null;
                    Object objM25050a = null;
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        String str = (String) entry.getKey();
                        AbstractC18817l abstractC18817l = (AbstractC18817l) entry.getValue();
                        int iHashCode = str.hashCode();
                        if (iHashCode != -1214284032) {
                            if (iHashCode != -731949068) {
                                if (iHashCode == 116079 && str.equals("url")) {
                                    AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l);
                                    strMo25048d = abstractC18803BM25070l instanceof C18828w ? null : abstractC18803BM25070l.mo25048d();
                                }
                            } else if (str.equals("artwork")) {
                                try {
                                    objM25050a = interfaceC18816k.mo25058g().m25050a(Artwork.INSTANCE.serializer(), abstractC18817l);
                                } catch (Exception unused) {
                                }
                            }
                        } else if (str.equals("hlsUrl")) {
                            AbstractC18803B abstractC18803BM25070l2 = C18818m.m25070l(abstractC18817l);
                            strMo25048d2 = abstractC18803BM25070l2 instanceof C18828w ? null : abstractC18803BM25070l2.mo25048d();
                        }
                    }
                    arrayList.add(new Preview(strMo25048d, strMo25048d2, (Artwork) objM25050a));
                }
            }
        }
        return arrayList;
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, List<Preview> value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
        if (interfaceC18821p == null) {
            throw new IllegalArgumentException("Error with serialization of Previews");
        }
        C18810e c18810e = new C18810e();
        for (Preview preview : value) {
            C18831z c18831z = new C18831z();
            String url = preview.getUrl();
            if (url != null) {
                c18831z.m25080b(C18818m.m25061c(url), "url");
            }
            String hlsUrl = preview.getHlsUrl();
            if (hlsUrl != null) {
                c18831z.m25080b(C18818m.m25061c(hlsUrl), "hlsUrl");
            }
            Artwork artwork = preview.getArtwork();
            if (artwork != null) {
                try {
                    c18831z.m25080b(interfaceC18821p.mo25076g().m25052c(Artwork.INSTANCE.serializer(), artwork), "artwork");
                } catch (Exception unused) {
                }
            }
            c18810e.m25055a(c18831z.m25079a());
        }
        interfaceC18821p.mo25075E(c18810e.m25056b());
    }

    public static /* synthetic */ void getDescriptor$annotations() {
    }
}
