package com.apple.android.music.mediaapi.models.internals;

import E1.M;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiPage;
import ek.d;
import fk.D;
import fk.g0;
import fk.o0;
import gk.AbstractC5005c;
import gk.B;
import gk.C5006d;
import gk.k;
import gk.m;
import gk.p;
import gk.w;
import gk.y;
import gk.z;
import hk.Z;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p044bk.c;
import p044bk.f;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;", "Lbk/c;", "", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Map;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/Map;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "getDescriptor$annotations", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RelationshipMapSerializer implements c<Map<String, ? extends Relationship>> {
    public static final RelationshipMapSerializer INSTANCE = new RelationshipMapSerializer();
    private static final e descriptor;

    static {
        o0 o0Var = o0.f58340a;
        g0 keyDescriptor = o0.f58341b;
        e valueDescriptor = Relationship.INSTANCE.serializer().getDescriptor();
        l.g(keyDescriptor, "keyDescriptor");
        l.g(valueDescriptor, "valueDescriptor");
        descriptor = new D(keyDescriptor, valueDescriptor);
    }

    private RelationshipMapSerializer() {
    }

    private static final Unit serialize$lambda$14$lambda$13$lambda$12$lambda$10(Relationship relationship, AbstractC5005c abstractC5005c, gk.e putJsonArray) {
        l.g(putJsonArray, "$this$putJsonArray");
        MediaEntity[] entities = relationship.getEntities();
        if (entities != null) {
            for (MediaEntity mediaEntity : entities) {
                f fVar = new f(G.f62970a.b(MediaEntity.class));
                abstractC5005c.getClass();
                putJsonArray.a(Z.a(abstractC5005c, mediaEntity, fVar));
            }
        }
        return Unit.f62964a;
    }

    private static final Unit serialize$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7(String str, z putJsonObject) {
        l.g(putJsonObject, "$this$putJsonObject");
        M.q(putJsonObject, "title", str);
        return Unit.f62964a;
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [T, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, com.apple.android.music.mediaapi.models.MediaEntity[]] */
    @Override // p044bk.b
    public Map<String, Relationship> deserialize(ek.c decoder) {
        String strD;
        String strD2;
        String str;
        String str2;
        String str3;
        Object objA;
        MediaEntity mediaEntity;
        String strD3;
        String strD4;
        String strD5;
        l.g(decoder, "decoder");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            throw new IllegalStateException("Expected JSON decoder");
        }
        AbstractC5005c abstractC5005cG = kVar.g();
        Object objA2 = kVar.A();
        if (objA2 instanceof y) {
            for (Map.Entry entry : ((Map) objA2).entrySet()) {
                String str4 = (String) entry.getKey();
                gk.l lVar = (gk.l) entry.getValue();
                if (lVar instanceof y) {
                    F f10 = new F();
                    f10.f62969a = new MediaEntity[0];
                    gk.l lVar2 = (gk.l) m.k(lVar).get("href");
                    if (lVar2 != null) {
                        B bL = m.l(lVar2);
                        strD = bL instanceof w ? null : bL.d();
                    } else {
                        strD = null;
                    }
                    gk.l lVar3 = (gk.l) m.k(lVar).get("next");
                    if (lVar3 != null) {
                        B bL2 = m.l(lVar3);
                        strD2 = bL2 instanceof w ? null : bL2.d();
                    } else {
                        strD2 = null;
                    }
                    gk.l lVar4 = (gk.l) m.k(lVar).get("attributes");
                    if (lVar4 != null) {
                        y yVarK = m.k(lVar4);
                        gk.l lVar5 = (gk.l) yVarK.get("title");
                        if (lVar5 != null) {
                            B bL3 = m.l(lVar5);
                            if (bL3 instanceof w) {
                                strD3 = null;
                            } else {
                                strD3 = bL3.d();
                            }
                        } else {
                            strD3 = null;
                        }
                        gk.l lVar6 = (gk.l) yVarK.get("shortTitle");
                        if (lVar6 != null) {
                            B bL4 = m.l(lVar6);
                            if (bL4 instanceof w) {
                                strD4 = null;
                            } else {
                                strD4 = bL4.d();
                            }
                        } else {
                            strD4 = null;
                        }
                        gk.l lVar7 = (gk.l) yVarK.get("subtitle");
                        if (lVar7 != null) {
                            B bL5 = m.l(lVar7);
                            if (bL5 instanceof w) {
                                strD5 = null;
                            } else {
                                strD5 = bL5.d();
                            }
                        } else {
                            strD5 = null;
                        }
                        str3 = strD5;
                        str2 = strD4;
                        str = strD3;
                    } else {
                        str = null;
                        str2 = null;
                        str3 = null;
                    }
                    gk.l lVar8 = (gk.l) m.k(lVar).get("data");
                    if (lVar8 != null) {
                        C5006d c5006dJ = m.j(lVar8);
                        ArrayList arrayList = new ArrayList();
                        for (gk.l lVar9 : c5006dJ.f58903a) {
                            try {
                                abstractC5005cG.getClass();
                                mediaEntity = (MediaEntity) abstractC5005cG.a(MediaEntity.INSTANCE.serializer(), lVar9);
                            } catch (Exception unused) {
                                mediaEntity = null;
                            }
                            if (mediaEntity != null) {
                                arrayList.add(mediaEntity);
                            }
                        }
                        f10.f62969a = arrayList.toArray(new MediaEntity[0]);
                    }
                    gk.l lVar10 = (gk.l) m.k(lVar).get("meta");
                    if (lVar10 != null) {
                        try {
                            abstractC5005cG.getClass();
                            objA = abstractC5005cG.a(a.b(Meta.INSTANCE.serializer()), lVar10);
                            try {
                                Unit unit = Unit.f62964a;
                            } catch (Exception e10) {
                                e = e10;
                                e.getMessage();
                            }
                        } catch (Exception e11) {
                            e = e11;
                            objA = null;
                        }
                    } else {
                        objA = null;
                    }
                    MediaEntity[] mediaEntityArr = (MediaEntity[]) f10.f62969a;
                    linkedHashMap.put(str4, new Relationship(strD, strD2, str, str2, str3, mediaEntityArr, C9.G.h(mediaEntityArr, null), (MediaApiPage) null, (Meta) objA, (Attributes) null, 640, (C5263g) null));
                }
            }
        }
        return linkedHashMap;
    }

    @Override // p044bk.j
    public void serialize(d encoder, Map<String, Relationship> value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        p pVar = encoder instanceof p ? (p) encoder : null;
        if (pVar == null) {
            throw new IllegalStateException("Expected JSON encoder");
        }
        AbstractC5005c abstractC5005cG = pVar.g();
        z zVar = new z();
        for (Map.Entry<String, Relationship> entry : value.entrySet()) {
            String key = entry.getKey();
            Relationship value2 = entry.getValue();
            z zVar2 = new z();
            String href = value2.getHref();
            if (href != null) {
                M.q(zVar2, "href", href);
            }
            String next = value2.getNext();
            if (next != null) {
                M.q(zVar2, "next", next);
            }
            String title = value2.getTitle();
            if (title != null) {
                z zVar3 = new z();
                serialize$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7(title, zVar3);
                zVar2.b(zVar3.a(), "attributes");
            }
            gk.e eVar = new gk.e();
            serialize$lambda$14$lambda$13$lambda$12$lambda$10(value2, abstractC5005cG, eVar);
            zVar2.b(eVar.b(), "data");
            Meta meta = value2.getMeta();
            if (meta != null) {
                abstractC5005cG.getClass();
                zVar2.b(abstractC5005cG.c(Meta.INSTANCE.serializer(), meta), "meta");
            }
            Unit unit = Unit.f62964a;
            zVar.b(zVar2.a(), key);
        }
        pVar.E(zVar.a());
    }

    public static /* synthetic */ void getDescriptor$annotations() {
    }
}
