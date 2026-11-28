package com.apple.android.music.playback.util;

import Bc.b;
import E1.M;
import Gj.v;
import Vb.N;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.ArtworkSerializer;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import ek.d;
import fk.C4967j;
import fk.i0;
import fk.o0;
import gk.AbstractC5005c;
import gk.B;
import gk.C5006d;
import gk.e;
import gk.g;
import gk.k;
import gk.l;
import gk.m;
import gk.s;
import gk.w;
import gk.y;
import gk.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p020ai.n;
import p042bi.p;
import p044bk.c;
import p066ck.a;
import p088dk.h;
import p088dk.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\u00052\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001d\u0010\u0003R\u0014\u0010\u001e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/apple/android/music/playback/util/SerializationUtils;", "", "<init>", "()V", "", "", "colors", "serializeArtworkJoeColors", "([Ljava/lang/String;)Ljava/lang/String;", "jsonString", "deserializeArtworkJoeColors", "(Ljava/lang/String;)[Ljava/lang/String;", "", "map", "serializeStringObjectMap", "(Ljava/util/Map;)Ljava/lang/String;", "deserializeStringObjectMap", "(Ljava/lang/String;)Ljava/util/Map;", "value", "Lgk/l;", "valueToJsonElement", "(Ljava/lang/Object;)Lgk/l;", "element", "jsonElementToValue", "(Lgk/l;)Ljava/lang/Object;", "convertToJsonElement", "Lgk/c;", "json", "Lgk/c;", "getJson$annotations", "TAG", "Ljava/lang/String;", "Lbk/c;", "nullableStringArraySerializer", "Lbk/c;", "AnySerializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SerializationUtils {
    public static final SerializationUtils INSTANCE = new SerializationUtils();
    private static final AbstractC5005c json = s.a(new b(3));
    private static final String TAG = "SerializationUtils";
    private static final c<String[]> nullableStringArraySerializer = a.b(new i0(G.f62970a.b(String.class), a.b(o0.f58340a)));

    private SerializationUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l convertToJsonElement(Object value) {
        if (value == null) {
            return w.INSTANCE;
        }
        if (value instanceof String) {
            return m.c((String) value);
        }
        if (value instanceof Number) {
            return m.b((Number) value);
        }
        if (value instanceof Boolean) {
            return m.a((Boolean) value);
        }
        if (value instanceof Artwork) {
            l lVarC = json.c(ArtworkSerializer.INSTANCE, value);
            z zVar = new z();
            M.q(zVar, "__type", "Artwork");
            zVar.b(lVarC, "data");
            return zVar.a();
        }
        if (value instanceof Gradient) {
            l lVarC2 = json.c(Gradient.INSTANCE.serializer(), value);
            z zVar2 = new z();
            M.q(zVar2, "__type", "Gradient");
            zVar2.b(lVarC2, "data");
            return zVar2.a();
        }
        if (value instanceof EditorialVideo) {
            l lVarC3 = json.c(EditorialVideo.INSTANCE.serializer(), value);
            z zVar3 = new z();
            M.q(zVar3, "__type", "EditorialVideo");
            zVar3.b(lVarC3, "data");
            return zVar3.a();
        }
        if (value instanceof Map) {
            z zVar4 = new z();
            for (Map.Entry entry : ((Map) value).entrySet()) {
                Object key = entry.getKey();
                zVar4.b(INSTANCE.convertToJsonElement(entry.getValue()), String.valueOf(key));
            }
            return zVar4.a();
        }
        if (value instanceof List) {
            e eVar = new e();
            Iterator it = ((Iterable) value).iterator();
            while (it.hasNext()) {
                eVar.a(INSTANCE.convertToJsonElement(it.next()));
            }
            return eVar.b();
        }
        if (!(value instanceof byte[])) {
            value.toString();
            return m.c(value.toString());
        }
        e eVar2 = new e();
        for (byte b10 : (byte[]) value) {
            eVar2.a(INSTANCE.convertToJsonElement(Byte.valueOf(b10)));
        }
        return eVar2.b();
    }

    public static final String[] deserializeArtworkJoeColors(String jsonString) {
        if (jsonString == null || jsonString.length() == 0) {
            return null;
        }
        return (String[]) json.b(nullableStringArraySerializer, jsonString);
    }

    public static final Map<String, Object> deserializeStringObjectMap(String jsonString) {
        if (jsonString == null || jsonString.length() == 0) {
            return null;
        }
        try {
            o0 o0Var = o0.f58340a;
            return (Map) json.b(a.a(AnySerializer.INSTANCE), jsonString);
        } catch (Exception unused) {
            Object objE = AbstractC5005c.f58899d.e(jsonString);
            if (!(objE instanceof y)) {
                return p042bi.y.f36259a;
            }
            Map map = (Map) objE;
            LinkedHashMap linkedHashMap = new LinkedHashMap(p042bi.G.n(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), INSTANCE.jsonElementToValue((l) entry.getValue()));
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$1(g Json) {
        kotlin.jvm.internal.l.g(Json, "$this$Json");
        Json.f58912c = true;
        Json.f58913d = true;
        ik.e eVar = new ik.e();
        H h3 = G.f62970a;
        eVar.b(h3.b(Artwork.class), ArtworkSerializer.INSTANCE);
        eVar.b(h3.b(Gradient.class), Gradient.INSTANCE.serializer());
        eVar.b(h3.b(EditorialVideo.class), EditorialVideo.INSTANCE.serializer());
        eVar.b(h3.b(byte[].class), C4967j.f58324c);
        Json.f58920k = eVar.a();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object jsonElementToValue(l element) {
        Double dValueOf = null;
        if (element instanceof w) {
            return null;
        }
        if (element instanceof B) {
            B b10 = (B) element;
            if (b10.f()) {
                return b10.d();
            }
            if (m.f(b10) != null) {
                return Boolean.valueOf(m.e(b10));
            }
            if (m.n(b10) != null) {
                return Long.valueOf(m.m(b10));
            }
            String strD = b10.d();
            kotlin.jvm.internal.l.g(strD, "<this>");
            try {
                if (v.n(strD)) {
                    dValueOf = Double.valueOf(Double.parseDouble(strD));
                }
            } catch (NumberFormatException unused) {
            }
            return dValueOf != null ? Double.valueOf(Double.parseDouble(b10.d())) : b10.d();
        }
        if (element instanceof C5006d) {
            Iterable iterable = (Iterable) element;
            ArrayList arrayList = new ArrayList(p.A(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(INSTANCE.jsonElementToValue((l) it.next()));
            }
            return arrayList;
        }
        if (!(element instanceof y)) {
            throw new n();
        }
        y yVar = (y) element;
        l lVar = (l) yVar.get("__type");
        String strD2 = lVar != null ? m.l(lVar).d() : null;
        if (strD2 == null) {
            Map map = (Map) element;
            LinkedHashMap linkedHashMap = new LinkedHashMap(p042bi.G.n(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), INSTANCE.jsonElementToValue((l) entry.getValue()));
            }
            return linkedHashMap;
        }
        l lVar2 = (l) yVar.get("data");
        if (lVar2 == null) {
            return null;
        }
        switch (strD2.hashCode()) {
            case -74930671:
                if (strD2.equals("ByteArray")) {
                    return json.a(C4967j.f58324c, lVar2);
                }
                break;
            case 26579732:
                if (strD2.equals("EditorialVideo")) {
                    return json.a(EditorialVideo.INSTANCE.serializer(), lVar2);
                }
                break;
            case 154295120:
                if (strD2.equals("Gradient")) {
                    return json.a(Gradient.INSTANCE.serializer(), lVar2);
                }
                break;
            case 932704212:
                if (strD2.equals("Artwork")) {
                    return json.a(ArtworkSerializer.INSTANCE, lVar2);
                }
                break;
        }
        Map map2 = (Map) element;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(p042bi.G.n(map2.size()));
        for (Map.Entry entry2 : map2.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), INSTANCE.jsonElementToValue((l) entry2.getValue()));
        }
        return linkedHashMap2;
    }

    public static final String serializeArtworkJoeColors(String[] colors) {
        return json.d(nullableStringArraySerializer, colors);
    }

    public static final String serializeStringObjectMap(Map<String, ? extends Object> map) {
        if (map == null) {
            return "";
        }
        try {
            o0 o0Var = o0.f58340a;
            return json.d(a.a(AnySerializer.INSTANCE), map);
        } catch (Exception e10) {
            e10.toString();
            z zVar = new z();
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                zVar.b(INSTANCE.convertToJsonElement(entry.getValue()), entry.getKey());
            }
            return zVar.a().toString();
        }
    }

    private final l valueToJsonElement(Object value) {
        if (value == null) {
            return w.INSTANCE;
        }
        if (value instanceof String) {
            return m.c((String) value);
        }
        if (value instanceof Number) {
            return m.b((Number) value);
        }
        if (value instanceof Boolean) {
            return m.a((Boolean) value);
        }
        boolean z10 = value instanceof Map;
        if (z10) {
            Map map = z10 ? (Map) value : null;
            if (map == null) {
                return w.INSTANCE;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(p042bi.G.n(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), INSTANCE.valueToJsonElement(entry.getValue()));
            }
            return new y(linkedHashMap);
        }
        if (value instanceof Gradient) {
            l lVarC = json.c(Gradient.INSTANCE.serializer(), value);
            z zVar = new z();
            M.q(zVar, "__type", "Gradient");
            zVar.b(lVarC, "data");
            return zVar.a();
        }
        if (value instanceof Artwork) {
            try {
                l lVarC2 = json.c(ArtworkSerializer.INSTANCE, value);
                z zVar2 = new z();
                M.q(zVar2, "__type", "Artwork");
                zVar2.b(lVarC2, "data");
                return zVar2.a();
            } catch (Exception e10) {
                e10.toString();
                value.toString();
                return m.c(((Artwork) value).toString());
            }
        }
        if (value instanceof EditorialVideo) {
            try {
                l lVarC3 = json.c(EditorialVideo.INSTANCE.serializer(), value);
                z zVar3 = new z();
                M.q(zVar3, "__type", "EditorialVideo");
                zVar3.b(lVarC3, "data");
                return zVar3.a();
            } catch (Exception e11) {
                e11.toString();
                value.toString();
                return m.c(((EditorialVideo) value).toString());
            }
        }
        if (!(value instanceof List)) {
            value.toString();
            return m.c(value.toString());
        }
        Iterable iterable = (Iterable) value;
        ArrayList arrayList = new ArrayList(p.A(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.valueToJsonElement(it.next()));
        }
        return new C5006d(arrayList);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;", "Lbk/c;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "getDescriptor$annotations", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnySerializer implements c<Object> {
        public static final AnySerializer INSTANCE = new AnySerializer();
        private static final p088dk.e descriptor = h.c("Any", i.a.f56974a, new p088dk.e[0], new N(4));

        private AnySerializer() {
        }

        @Override // p044bk.b
        public Object deserialize(ek.c decoder) {
            kotlin.jvm.internal.l.g(decoder, "decoder");
            k kVar = decoder instanceof k ? (k) decoder : null;
            if (kVar != null) {
                return SerializationUtils.INSTANCE.jsonElementToValue(kVar.A());
            }
            throw new p044bk.i("Expected JsonDecoder");
        }

        @Override // p044bk.j, p044bk.b
        public p088dk.e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public void serialize(d encoder, Object value) {
            kotlin.jvm.internal.l.g(encoder, "encoder");
            if (value == null) {
                encoder.b0();
                return;
            }
            if (value instanceof Artwork) {
                l lVarC = SerializationUtils.json.c(ArtworkSerializer.INSTANCE, value);
                z zVar = new z();
                M.q(zVar, "__type", "Artwork");
                zVar.b(lVarC, "data");
                encoder.P(y.Companion.serializer(), zVar.a());
                return;
            }
            if (value instanceof Gradient) {
                l lVarC2 = SerializationUtils.json.c(Gradient.INSTANCE.serializer(), value);
                z zVar2 = new z();
                M.q(zVar2, "__type", "Gradient");
                zVar2.b(lVarC2, "data");
                encoder.P(y.Companion.serializer(), zVar2.a());
                return;
            }
            if (value instanceof EditorialVideo) {
                l lVarC3 = SerializationUtils.json.c(EditorialVideo.INSTANCE.serializer(), value);
                z zVar3 = new z();
                M.q(zVar3, "__type", "EditorialVideo");
                zVar3.b(lVarC3, "data");
                encoder.P(y.Companion.serializer(), zVar3.a());
                return;
            }
            if (value instanceof Map) {
                z zVar4 = new z();
                for (Map.Entry entry : ((Map) value).entrySet()) {
                    Object key = entry.getKey();
                    Object value2 = entry.getValue();
                    zVar4.b(SerializationUtils.INSTANCE.convertToJsonElement(value2), String.valueOf(key));
                }
                encoder.P(y.Companion.serializer(), zVar4.a());
                return;
            }
            if (value instanceof List) {
                e eVar = new e();
                Iterator it = ((Iterable) value).iterator();
                while (it.hasNext()) {
                    eVar.a(SerializationUtils.INSTANCE.convertToJsonElement(it.next()));
                }
                encoder.P(C5006d.Companion.serializer(), eVar.b());
                return;
            }
            if (value instanceof String) {
                encoder.D0((String) value);
                return;
            }
            if (value instanceof Number) {
                encoder.r(((Number) value).doubleValue());
            } else if (value instanceof Boolean) {
                encoder.h0(((Boolean) value).booleanValue());
            } else {
                encoder.D0(value.toString());
            }
        }

        public static /* synthetic */ void getDescriptor$annotations() {
        }
    }

    private static /* synthetic */ void getJson$annotations() {
    }
}
