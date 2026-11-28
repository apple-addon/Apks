package com.apple.android.music.typeadapter;

import Gj.A;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.BaseStorePlatformResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import gk.AbstractC5005c;
import gk.k;
import gk.l;
import gk.p;
import gk.y;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import p042bi.x;
import p044bk.b;
import p044bk.c;
import p044bk.f;
import p088dk.e;
import p088dk.h;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0013\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;", "Lbk/c;", "", "", "Lcom/apple/android/music/model/CollectionItemView;", "<init>", "()V", "Lgk/k;", "jsonDecoder", "Lgk/y;", "containerObject", "", "results", "", "parseContainerObject", "(Lgk/k;Lgk/y;Ljava/util/Map;)V", "resultsObject", "", "isProductResults", "parseResultsObject", "(Lgk/k;Lgk/y;Ljava/util/Map;Z)V", "Lek/d;", "encoder", "value", "serialize", "(Lek/d;Ljava/util/Map;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Map;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StorePlatformDataSerializer implements c<Map<String, ? extends CollectionItemView>> {
    public static final StorePlatformDataSerializer INSTANCE = new StorePlatformDataSerializer();
    private static final e descriptor = h.b("StorePlatformData", new e[0]);

    private StorePlatformDataSerializer() {
    }

    private final void parseContainerObject(k jsonDecoder, y containerObject, Map<String, CollectionItemView> results) {
        l lVar = (l) containerObject.get("results");
        if (lVar instanceof y) {
            parseResultsObject(jsonDecoder, (y) lVar, results, A.F(containerObject.toString(), "product", false));
        }
    }

    private final void parseResultsObject(k jsonDecoder, y resultsObject, Map<String, CollectionItemView> results, boolean isProductResults) {
        for (Map.Entry<String, l> entry : resultsObject.f58943a.entrySet()) {
            String key = entry.getKey();
            l value = entry.getValue();
            try {
                AbstractC5005c abstractC5005cG = jsonDecoder.g();
                ik.c module = abstractC5005cG.f58901b;
                d dVarB = G.f62970a.b(CollectionItemView.class);
                kotlin.jvm.internal.l.g(module, "module");
                b bVarQ0 = module.Q0(dVarB, x.f36258a);
                if (bVarQ0 == null) {
                    bVarQ0 = new f(dVarB);
                }
                CollectionItemView collectionItemView = (CollectionItemView) abstractC5005cG.a(bVarQ0, value);
                results.put(key, collectionItemView);
                if (isProductResults) {
                    results.put(BaseStorePlatformResponse.PRODUCT_KEY, collectionItemView);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.b
    public Map<String, CollectionItemView> deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        l lVarA = kVar.A();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (lVarA instanceof y) {
            y yVar = (y) lVarA;
            if (yVar.containsKey("results") || yVar.containsKey(Relationship.WORKS_RELATIONSHIP_KEY)) {
                l lVar = yVar.containsKey("results") ? (l) yVar.get("results") : (l) yVar.get(Relationship.WORKS_RELATIONSHIP_KEY);
                if (lVar instanceof y) {
                    parseResultsObject(kVar, (y) lVar, linkedHashMap, false);
                }
            } else {
                for (Map.Entry<String, l> entry : yVar.f58943a.entrySet()) {
                    String key = entry.getKey();
                    l value = entry.getValue();
                    if (A.F(key, LookupType.LOCKUP, false) || A.F(key, "product", false) || A.F(key, "artist", false)) {
                        if (value instanceof y) {
                            parseContainerObject(kVar, (y) value, linkedHashMap);
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    @Override // p044bk.j
    public void serialize(ek.d encoder, Map<String, ? extends CollectionItemView> value) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        p pVar = encoder instanceof p ? (p) encoder : null;
        if (pVar == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        pVar.E(new y(p042bi.y.f36259a));
    }
}
