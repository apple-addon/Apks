package com.apple.android.music.mediaapi.models.internals;

import ck.C10375a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiPage;
import dk.InterfaceC18177e;
import fk.C18515D;
import fk.C18550g0;
import fk.C18566o0;
import hk.C18992Z;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p053C9.C0584G;
import p089E1.C0953M;
import p569bk.C10094f;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18808c;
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
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;", "Lbk/c;", "", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Map;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/Map;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "getDescriptor$annotations", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RelationshipMapSerializer implements InterfaceC10091c<Map<String, ? extends Relationship>> {
    public static final RelationshipMapSerializer INSTANCE = new RelationshipMapSerializer();
    private static final InterfaceC18177e descriptor;

    static {
        C18566o0 c18566o0 = C18566o0.f59891a;
        C18550g0 keyDescriptor = C18566o0.f59892b;
        InterfaceC18177e valueDescriptor = Relationship.INSTANCE.serializer().getDescriptor();
        C19981l.m26525g(keyDescriptor, "keyDescriptor");
        C19981l.m26525g(valueDescriptor, "valueDescriptor");
        descriptor = new C18515D(keyDescriptor, valueDescriptor);
    }

    private RelationshipMapSerializer() {
    }

    private static final Unit serialize$lambda$14$lambda$13$lambda$12$lambda$10(Relationship relationship, AbstractC18808c abstractC18808c, C18810e putJsonArray) {
        C19981l.m26525g(putJsonArray, "$this$putJsonArray");
        MediaEntity[] entities = relationship.getEntities();
        if (entities != null) {
            for (MediaEntity mediaEntity : entities) {
                C10094f c10094f = new C10094f(C19965G.f64588a.mo26494b(MediaEntity.class));
                abstractC18808c.getClass();
                putJsonArray.m25055a(C18992Z.m25204a(abstractC18808c, mediaEntity, c10094f));
            }
        }
        return Unit.f64582a;
    }

    private static final Unit serialize$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7(String str, C18831z putJsonObject) {
        C19981l.m26525g(putJsonObject, "$this$putJsonObject");
        C0953M.m1676q(putJsonObject, "title", str);
        return Unit.f64582a;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [T, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, com.apple.android.music.mediaapi.models.MediaEntity[]] */
    @Override // p569bk.InterfaceC10090b
    public Map<String, Relationship> deserialize(InterfaceC18340c decoder) {
        String strMo25048d;
        String strMo25048d2;
        String str;
        String str2;
        String str3;
        Object objM25050a;
        MediaEntity mediaEntity;
        String strMo25048d3;
        String strMo25048d4;
        String strMo25048d5;
        C19981l.m26525g(decoder, "decoder");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new IllegalStateException("Expected JSON decoder");
        }
        AbstractC18808c abstractC18808cMo25058g = interfaceC18816k.mo25058g();
        Object objMo25057A = interfaceC18816k.mo25057A();
        if (objMo25057A instanceof C18830y) {
            for (Map.Entry entry : ((Map) objMo25057A).entrySet()) {
                String str4 = (String) entry.getKey();
                AbstractC18817l abstractC18817l = (AbstractC18817l) entry.getValue();
                if (abstractC18817l instanceof C18830y) {
                    C19964F c19964f = new C19964F();
                    c19964f.f64587a = new MediaEntity[0];
                    AbstractC18817l abstractC18817l2 = (AbstractC18817l) C18818m.m25069k(abstractC18817l).get("href");
                    if (abstractC18817l2 != null) {
                        AbstractC18803B abstractC18803BM25070l = C18818m.m25070l(abstractC18817l2);
                        strMo25048d = abstractC18803BM25070l instanceof C18828w ? null : abstractC18803BM25070l.mo25048d();
                    } else {
                        strMo25048d = null;
                    }
                    AbstractC18817l abstractC18817l3 = (AbstractC18817l) C18818m.m25069k(abstractC18817l).get("next");
                    if (abstractC18817l3 != null) {
                        AbstractC18803B abstractC18803BM25070l2 = C18818m.m25070l(abstractC18817l3);
                        strMo25048d2 = abstractC18803BM25070l2 instanceof C18828w ? null : abstractC18803BM25070l2.mo25048d();
                    } else {
                        strMo25048d2 = null;
                    }
                    AbstractC18817l abstractC18817l4 = (AbstractC18817l) C18818m.m25069k(abstractC18817l).get("attributes");
                    if (abstractC18817l4 != null) {
                        C18830y c18830yM25069k = C18818m.m25069k(abstractC18817l4);
                        AbstractC18817l abstractC18817l5 = (AbstractC18817l) c18830yM25069k.get("title");
                        if (abstractC18817l5 != null) {
                            AbstractC18803B abstractC18803BM25070l3 = C18818m.m25070l(abstractC18817l5);
                            if (abstractC18803BM25070l3 instanceof C18828w) {
                                strMo25048d3 = null;
                            } else {
                                strMo25048d3 = abstractC18803BM25070l3.mo25048d();
                            }
                        } else {
                            strMo25048d3 = null;
                        }
                        AbstractC18817l abstractC18817l6 = (AbstractC18817l) c18830yM25069k.get("shortTitle");
                        if (abstractC18817l6 != null) {
                            AbstractC18803B abstractC18803BM25070l4 = C18818m.m25070l(abstractC18817l6);
                            if (abstractC18803BM25070l4 instanceof C18828w) {
                                strMo25048d4 = null;
                            } else {
                                strMo25048d4 = abstractC18803BM25070l4.mo25048d();
                            }
                        } else {
                            strMo25048d4 = null;
                        }
                        AbstractC18817l abstractC18817l7 = (AbstractC18817l) c18830yM25069k.get("subtitle");
                        if (abstractC18817l7 != null) {
                            AbstractC18803B abstractC18803BM25070l5 = C18818m.m25070l(abstractC18817l7);
                            if (abstractC18803BM25070l5 instanceof C18828w) {
                                strMo25048d5 = null;
                            } else {
                                strMo25048d5 = abstractC18803BM25070l5.mo25048d();
                            }
                        } else {
                            strMo25048d5 = null;
                        }
                        str3 = strMo25048d5;
                        str2 = strMo25048d4;
                        str = strMo25048d3;
                    } else {
                        str = null;
                        str2 = null;
                        str3 = null;
                    }
                    AbstractC18817l abstractC18817l8 = (AbstractC18817l) C18818m.m25069k(abstractC18817l).get("data");
                    if (abstractC18817l8 != null) {
                        C18809d c18809dM25068j = C18818m.m25068j(abstractC18817l8);
                        ArrayList arrayList = new ArrayList();
                        for (AbstractC18817l abstractC18817l9 : c18809dM25068j.f60463a) {
                            try {
                                abstractC18808cMo25058g.getClass();
                                mediaEntity = (MediaEntity) abstractC18808cMo25058g.m25050a(MediaEntity.INSTANCE.serializer(), abstractC18817l9);
                            } catch (Exception unused) {
                                mediaEntity = null;
                            }
                            if (mediaEntity != null) {
                                arrayList.add(mediaEntity);
                            }
                        }
                        c19964f.f64587a = arrayList.toArray(new MediaEntity[0]);
                    }
                    AbstractC18817l abstractC18817l10 = (AbstractC18817l) C18818m.m25069k(abstractC18817l).get("meta");
                    if (abstractC18817l10 != null) {
                        try {
                            abstractC18808cMo25058g.getClass();
                            objM25050a = abstractC18808cMo25058g.m25050a(C10375a.m14870b(Meta.INSTANCE.serializer()), abstractC18817l10);
                            try {
                                Unit unit = Unit.f64582a;
                            } catch (Exception e10) {
                                e = e10;
                                e.getMessage();
                            }
                        } catch (Exception e11) {
                            e = e11;
                            objM25050a = null;
                        }
                    } else {
                        objM25050a = null;
                    }
                    MediaEntity[] mediaEntityArr = (MediaEntity[]) c19964f.f64587a;
                    linkedHashMap.put(str4, new Relationship(strMo25048d, strMo25048d2, str, str2, str3, mediaEntityArr, C0584G.m1150h(mediaEntityArr, null), (MediaApiPage) null, (Meta) objM25050a, (Attributes) null, 640, (C19976g) null));
                }
            }
        }
        return linkedHashMap;
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, Map<String, Relationship> value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
        if (interfaceC18821p == null) {
            throw new IllegalStateException("Expected JSON encoder");
        }
        AbstractC18808c abstractC18808cMo25076g = interfaceC18821p.mo25076g();
        C18831z c18831z = new C18831z();
        for (Map.Entry<String, Relationship> entry : value.entrySet()) {
            String key = entry.getKey();
            Relationship value2 = entry.getValue();
            C18831z c18831z2 = new C18831z();
            String href = value2.getHref();
            if (href != null) {
                C0953M.m1676q(c18831z2, "href", href);
            }
            String next = value2.getNext();
            if (next != null) {
                C0953M.m1676q(c18831z2, "next", next);
            }
            String title = value2.getTitle();
            if (title != null) {
                C18831z c18831z3 = new C18831z();
                serialize$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7(title, c18831z3);
                c18831z2.m25080b(c18831z3.m25079a(), "attributes");
            }
            C18810e c18810e = new C18810e();
            serialize$lambda$14$lambda$13$lambda$12$lambda$10(value2, abstractC18808cMo25076g, c18810e);
            c18831z2.m25080b(c18810e.m25056b(), "data");
            Meta meta = value2.getMeta();
            if (meta != null) {
                abstractC18808cMo25076g.getClass();
                c18831z2.m25080b(abstractC18808cMo25076g.m25052c(Meta.INSTANCE.serializer(), meta), "meta");
            }
            Unit unit = Unit.f64582a;
            c18831z.m25080b(c18831z2.m25079a(), key);
        }
        interfaceC18821p.mo25075E(c18831z.m25079a());
    }

    public static /* synthetic */ void getDescriptor$annotations() {
    }
}
