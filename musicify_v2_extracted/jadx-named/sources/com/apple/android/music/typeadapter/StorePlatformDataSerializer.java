package com.apple.android.music.typeadapter;

import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.BaseStorePlatformResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import dk.C18180h;
import dk.InterfaceC18177e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p569bk.C10094f;
import p569bk.InterfaceC10090b;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18830y;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;
import p700ik.C19249c;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0013\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m26487d2 = {"Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;", "Lbk/c;", "", "", "Lcom/apple/android/music/model/CollectionItemView;", "<init>", "()V", "Lgk/k;", "jsonDecoder", "Lgk/y;", "containerObject", "", "results", "", "parseContainerObject", "(Lgk/k;Lgk/y;Ljava/util/Map;)V", "resultsObject", "", "isProductResults", "parseResultsObject", "(Lgk/k;Lgk/y;Ljava/util/Map;Z)V", "Lek/d;", "encoder", "value", "serialize", "(Lek/d;Ljava/util/Map;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Map;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class StorePlatformDataSerializer implements InterfaceC10091c<Map<String, ? extends CollectionItemView>> {
    public static final StorePlatformDataSerializer INSTANCE = new StorePlatformDataSerializer();
    private static final InterfaceC18177e descriptor = C18180h.m24205b("StorePlatformData", new InterfaceC18177e[0]);

    private StorePlatformDataSerializer() {
    }

    private final void parseContainerObject(InterfaceC18816k jsonDecoder, C18830y containerObject, Map<String, CollectionItemView> results) {
        AbstractC18817l abstractC18817l = (AbstractC18817l) containerObject.get("results");
        if (abstractC18817l instanceof C18830y) {
            parseResultsObject(jsonDecoder, (C18830y) abstractC18817l, results, C1708A.m2849F(containerObject.toString(), "product", false));
        }
    }

    private final void parseResultsObject(InterfaceC18816k jsonDecoder, C18830y resultsObject, Map<String, CollectionItemView> results, boolean isProductResults) {
        for (Map.Entry<String, AbstractC18817l> entry : resultsObject.f60503a.entrySet()) {
            String key = entry.getKey();
            AbstractC18817l value = entry.getValue();
            try {
                AbstractC18808c abstractC18808cMo25058g = jsonDecoder.mo25058g();
                C19249c module = abstractC18808cMo25058g.f60461b;
                InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(CollectionItemView.class);
                C19981l.m26525g(module, "module");
                InterfaceC10090b interfaceC10090bMo24111Q0 = module.mo24111Q0(interfaceC23815dMo26494b, C10085x.f36819a);
                if (interfaceC10090bMo24111Q0 == null) {
                    interfaceC10090bMo24111Q0 = new C10094f(interfaceC23815dMo26494b);
                }
                CollectionItemView collectionItemView = (CollectionItemView) abstractC18808cMo25058g.m25050a(interfaceC10090bMo24111Q0, value);
                results.put(key, collectionItemView);
                if (isProductResults) {
                    results.put(BaseStorePlatformResponse.PRODUCT_KEY, collectionItemView);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10090b
    public Map<String, CollectionItemView> deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        AbstractC18817l abstractC18817lMo25057A = interfaceC18816k.mo25057A();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (abstractC18817lMo25057A instanceof C18830y) {
            C18830y c18830y = (C18830y) abstractC18817lMo25057A;
            if (c18830y.containsKey("results") || c18830y.containsKey(Relationship.WORKS_RELATIONSHIP_KEY)) {
                AbstractC18817l abstractC18817l = c18830y.containsKey("results") ? (AbstractC18817l) c18830y.get("results") : (AbstractC18817l) c18830y.get(Relationship.WORKS_RELATIONSHIP_KEY);
                if (abstractC18817l instanceof C18830y) {
                    parseResultsObject(interfaceC18816k, (C18830y) abstractC18817l, linkedHashMap, false);
                }
            } else {
                for (Map.Entry<String, AbstractC18817l> entry : c18830y.f60503a.entrySet()) {
                    String key = entry.getKey();
                    AbstractC18817l value = entry.getValue();
                    if (C1708A.m2849F(key, LookupType.LOCKUP, false) || C1708A.m2849F(key, "product", false) || C1708A.m2849F(key, "artist", false)) {
                        if (value instanceof C18830y) {
                            parseContainerObject(interfaceC18816k, (C18830y) value, linkedHashMap);
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, Map<String, ? extends CollectionItemView> value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
        if (interfaceC18821p == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        interfaceC18821p.mo25075E(new C18830y(C10086y.f36820a));
    }
}
