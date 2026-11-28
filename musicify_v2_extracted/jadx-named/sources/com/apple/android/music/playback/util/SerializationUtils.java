package com.apple.android.music.playback.util;

import ai.C8537n;
import bi.C10055G;
import bi.C10077p;
import bi.C10086y;
import ck.C10375a;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.ArtworkSerializer;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import dk.AbstractC18181i;
import dk.C18180h;
import dk.InterfaceC18177e;
import fk.C18554i0;
import fk.C18555j;
import fk.C18566o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0349b;
import p089E1.C0953M;
import p149Gj.C1731v;
import p449Vb.C7109N;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18810e;
import p660gk.C18812g;
import p660gk.C18818m;
import p660gk.C18824s;
import p660gk.C18828w;
import p660gk.C18830y;
import p660gk.C18831z;
import p660gk.InterfaceC18816k;
import p700ik.C19251e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\u00052\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001d\u0010\u0003R\u0014\u0010\u001e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m26487d2 = {"Lcom/apple/android/music/playback/util/SerializationUtils;", "", "<init>", "()V", "", "", "colors", "serializeArtworkJoeColors", "([Ljava/lang/String;)Ljava/lang/String;", "jsonString", "deserializeArtworkJoeColors", "(Ljava/lang/String;)[Ljava/lang/String;", "", "map", "serializeStringObjectMap", "(Ljava/util/Map;)Ljava/lang/String;", "deserializeStringObjectMap", "(Ljava/lang/String;)Ljava/util/Map;", "value", "Lgk/l;", "valueToJsonElement", "(Ljava/lang/Object;)Lgk/l;", "element", "jsonElementToValue", "(Lgk/l;)Ljava/lang/Object;", "convertToJsonElement", "Lgk/c;", "json", "Lgk/c;", "getJson$annotations", "TAG", "Ljava/lang/String;", "Lbk/c;", "nullableStringArraySerializer", "Lbk/c;", "AnySerializer", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SerializationUtils {
    public static final SerializationUtils INSTANCE = new SerializationUtils();
    private static final AbstractC18808c json = C18824s.m25077a(new C0349b(3));
    private static final String TAG = "SerializationUtils";
    private static final InterfaceC10091c<String[]> nullableStringArraySerializer = C10375a.m14870b(new C18554i0(C19965G.f64588a.mo26494b(String.class), C10375a.m14870b(C18566o0.f59891a)));

    private SerializationUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC18817l convertToJsonElement(Object value) {
        if (value == null) {
            return C18828w.INSTANCE;
        }
        if (value instanceof String) {
            return C18818m.m25061c((String) value);
        }
        if (value instanceof Number) {
            return C18818m.m25060b((Number) value);
        }
        if (value instanceof Boolean) {
            return C18818m.m25059a((Boolean) value);
        }
        if (value instanceof Artwork) {
            AbstractC18817l abstractC18817lM25052c = json.m25052c(ArtworkSerializer.INSTANCE, value);
            C18831z c18831z = new C18831z();
            C0953M.m1676q(c18831z, "__type", "Artwork");
            c18831z.m25080b(abstractC18817lM25052c, "data");
            return c18831z.m25079a();
        }
        if (value instanceof Gradient) {
            AbstractC18817l abstractC18817lM25052c2 = json.m25052c(Gradient.INSTANCE.serializer(), value);
            C18831z c18831z2 = new C18831z();
            C0953M.m1676q(c18831z2, "__type", "Gradient");
            c18831z2.m25080b(abstractC18817lM25052c2, "data");
            return c18831z2.m25079a();
        }
        if (value instanceof EditorialVideo) {
            AbstractC18817l abstractC18817lM25052c3 = json.m25052c(EditorialVideo.INSTANCE.serializer(), value);
            C18831z c18831z3 = new C18831z();
            C0953M.m1676q(c18831z3, "__type", "EditorialVideo");
            c18831z3.m25080b(abstractC18817lM25052c3, "data");
            return c18831z3.m25079a();
        }
        if (value instanceof Map) {
            C18831z c18831z4 = new C18831z();
            for (Map.Entry entry : ((Map) value).entrySet()) {
                Object key = entry.getKey();
                c18831z4.m25080b(INSTANCE.convertToJsonElement(entry.getValue()), String.valueOf(key));
            }
            return c18831z4.m25079a();
        }
        if (value instanceof List) {
            C18810e c18810e = new C18810e();
            Iterator it = ((Iterable) value).iterator();
            while (it.hasNext()) {
                c18810e.m25055a(INSTANCE.convertToJsonElement(it.next()));
            }
            return c18810e.m25056b();
        }
        if (!(value instanceof byte[])) {
            value.toString();
            return C18818m.m25061c(value.toString());
        }
        C18810e c18810e2 = new C18810e();
        for (byte b10 : (byte[]) value) {
            c18810e2.m25055a(INSTANCE.convertToJsonElement(Byte.valueOf(b10)));
        }
        return c18810e2.m25056b();
    }

    public static final String[] deserializeArtworkJoeColors(String jsonString) {
        if (jsonString == null || jsonString.length() == 0) {
            return null;
        }
        return (String[]) json.m25051b(nullableStringArraySerializer, jsonString);
    }

    public static final Map<String, Object> deserializeStringObjectMap(String jsonString) {
        if (jsonString == null || jsonString.length() == 0) {
            return null;
        }
        try {
            C18566o0 c18566o0 = C18566o0.f59891a;
            return (Map) json.m25051b(C10375a.m14869a(AnySerializer.INSTANCE), jsonString);
        } catch (Exception unused) {
            Object objM25054e = AbstractC18808c.f60459d.m25054e(jsonString);
            if (!(objM25054e instanceof C18830y)) {
                return C10086y.f36820a;
            }
            Map map = (Map) objM25054e;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C10055G.m14317n(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), INSTANCE.jsonElementToValue((AbstractC18817l) entry.getValue()));
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$1(C18812g Json) {
        C19981l.m26525g(Json, "$this$Json");
        Json.f60472c = true;
        Json.f60473d = true;
        C19251e c19251e = new C19251e();
        C19966H c19966h = C19965G.f64588a;
        c19251e.m25609b(c19966h.mo26494b(Artwork.class), ArtworkSerializer.INSTANCE);
        c19251e.m25609b(c19966h.mo26494b(Gradient.class), Gradient.INSTANCE.serializer());
        c19251e.m25609b(c19966h.mo26494b(EditorialVideo.class), EditorialVideo.INSTANCE.serializer());
        c19251e.m25609b(c19966h.mo26494b(byte[].class), C18555j.f59875c);
        Json.f60480k = c19251e.m25608a();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object jsonElementToValue(AbstractC18817l element) {
        Double dValueOf = null;
        if (element instanceof C18828w) {
            return null;
        }
        if (element instanceof AbstractC18803B) {
            AbstractC18803B abstractC18803B = (AbstractC18803B) element;
            if (abstractC18803B.mo25049f()) {
                return abstractC18803B.mo25048d();
            }
            if (C18818m.m25064f(abstractC18803B) != null) {
                return Boolean.valueOf(C18818m.m25063e(abstractC18803B));
            }
            if (C18818m.m25072n(abstractC18803B) != null) {
                return Long.valueOf(C18818m.m25071m(abstractC18803B));
            }
            String strMo25048d = abstractC18803B.mo25048d();
            C19981l.m26525g(strMo25048d, "<this>");
            try {
                if (C1731v.m2964n(strMo25048d)) {
                    dValueOf = Double.valueOf(Double.parseDouble(strMo25048d));
                }
            } catch (NumberFormatException unused) {
            }
            return dValueOf != null ? Double.valueOf(Double.parseDouble(abstractC18803B.mo25048d())) : abstractC18803B.mo25048d();
        }
        if (element instanceof C18809d) {
            Iterable iterable = (Iterable) element;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(INSTANCE.jsonElementToValue((AbstractC18817l) it.next()));
            }
            return arrayList;
        }
        if (!(element instanceof C18830y)) {
            throw new C8537n();
        }
        C18830y c18830y = (C18830y) element;
        AbstractC18817l abstractC18817l = (AbstractC18817l) c18830y.get("__type");
        String strMo25048d2 = abstractC18817l != null ? C18818m.m25070l(abstractC18817l).mo25048d() : null;
        if (strMo25048d2 == null) {
            Map map = (Map) element;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C10055G.m14317n(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), INSTANCE.jsonElementToValue((AbstractC18817l) entry.getValue()));
            }
            return linkedHashMap;
        }
        AbstractC18817l abstractC18817l2 = (AbstractC18817l) c18830y.get("data");
        if (abstractC18817l2 == null) {
            return null;
        }
        switch (strMo25048d2.hashCode()) {
            case -74930671:
                if (strMo25048d2.equals("ByteArray")) {
                    return json.m25050a(C18555j.f59875c, abstractC18817l2);
                }
                break;
            case 26579732:
                if (strMo25048d2.equals("EditorialVideo")) {
                    return json.m25050a(EditorialVideo.INSTANCE.serializer(), abstractC18817l2);
                }
                break;
            case 154295120:
                if (strMo25048d2.equals("Gradient")) {
                    return json.m25050a(Gradient.INSTANCE.serializer(), abstractC18817l2);
                }
                break;
            case 932704212:
                if (strMo25048d2.equals("Artwork")) {
                    return json.m25050a(ArtworkSerializer.INSTANCE, abstractC18817l2);
                }
                break;
        }
        Map map2 = (Map) element;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C10055G.m14317n(map2.size()));
        for (Map.Entry entry2 : map2.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), INSTANCE.jsonElementToValue((AbstractC18817l) entry2.getValue()));
        }
        return linkedHashMap2;
    }

    public static final String serializeArtworkJoeColors(String[] colors) {
        return json.m25053d(nullableStringArraySerializer, colors);
    }

    public static final String serializeStringObjectMap(Map<String, ? extends Object> map) {
        if (map == null) {
            return "";
        }
        try {
            C18566o0 c18566o0 = C18566o0.f59891a;
            return json.m25053d(C10375a.m14869a(AnySerializer.INSTANCE), map);
        } catch (Exception e10) {
            e10.toString();
            C18831z c18831z = new C18831z();
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                c18831z.m25080b(INSTANCE.convertToJsonElement(entry.getValue()), entry.getKey());
            }
            return c18831z.m25079a().toString();
        }
    }

    private final AbstractC18817l valueToJsonElement(Object value) {
        if (value == null) {
            return C18828w.INSTANCE;
        }
        if (value instanceof String) {
            return C18818m.m25061c((String) value);
        }
        if (value instanceof Number) {
            return C18818m.m25060b((Number) value);
        }
        if (value instanceof Boolean) {
            return C18818m.m25059a((Boolean) value);
        }
        boolean z10 = value instanceof Map;
        if (z10) {
            Map map = z10 ? (Map) value : null;
            if (map == null) {
                return C18828w.INSTANCE;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(C10055G.m14317n(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), INSTANCE.valueToJsonElement(entry.getValue()));
            }
            return new C18830y(linkedHashMap);
        }
        if (value instanceof Gradient) {
            AbstractC18817l abstractC18817lM25052c = json.m25052c(Gradient.INSTANCE.serializer(), value);
            C18831z c18831z = new C18831z();
            C0953M.m1676q(c18831z, "__type", "Gradient");
            c18831z.m25080b(abstractC18817lM25052c, "data");
            return c18831z.m25079a();
        }
        if (value instanceof Artwork) {
            try {
                AbstractC18817l abstractC18817lM25052c2 = json.m25052c(ArtworkSerializer.INSTANCE, value);
                C18831z c18831z2 = new C18831z();
                C0953M.m1676q(c18831z2, "__type", "Artwork");
                c18831z2.m25080b(abstractC18817lM25052c2, "data");
                return c18831z2.m25079a();
            } catch (Exception e10) {
                e10.toString();
                value.toString();
                return C18818m.m25061c(((Artwork) value).toString());
            }
        }
        if (value instanceof EditorialVideo) {
            try {
                AbstractC18817l abstractC18817lM25052c3 = json.m25052c(EditorialVideo.INSTANCE.serializer(), value);
                C18831z c18831z3 = new C18831z();
                C0953M.m1676q(c18831z3, "__type", "EditorialVideo");
                c18831z3.m25080b(abstractC18817lM25052c3, "data");
                return c18831z3.m25079a();
            } catch (Exception e11) {
                e11.toString();
                value.toString();
                return C18818m.m25061c(((EditorialVideo) value).toString());
            }
        }
        if (!(value instanceof List)) {
            value.toString();
            return C18818m.m25061c(value.toString());
        }
        Iterable iterable = (Iterable) value;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.valueToJsonElement(it.next()));
        }
        return new C18809d(arrayList);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;", "Lbk/c;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "getDescriptor$annotations", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class AnySerializer implements InterfaceC10091c<Object> {
        public static final AnySerializer INSTANCE = new AnySerializer();
        private static final InterfaceC18177e descriptor = C18180h.m24206c("Any", AbstractC18181i.a.f58486a, new InterfaceC18177e[0], new C7109N(4));

        private AnySerializer() {
        }

        @Override // p569bk.InterfaceC10090b
        public Object deserialize(InterfaceC18340c decoder) {
            C19981l.m26525g(decoder, "decoder");
            InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
            if (interfaceC18816k != null) {
                return SerializationUtils.INSTANCE.jsonElementToValue(interfaceC18816k.mo25057A());
            }
            throw new C10097i("Expected JsonDecoder");
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public void serialize(InterfaceC18341d encoder, Object value) {
            C19981l.m26525g(encoder, "encoder");
            if (value == null) {
                encoder.mo24116b0();
                return;
            }
            if (value instanceof Artwork) {
                AbstractC18817l abstractC18817lM25052c = SerializationUtils.json.m25052c(ArtworkSerializer.INSTANCE, value);
                C18831z c18831z = new C18831z();
                C0953M.m1676q(c18831z, "__type", "Artwork");
                c18831z.m25080b(abstractC18817lM25052c, "data");
                encoder.mo24454P(C18830y.Companion.serializer(), c18831z.m25079a());
                return;
            }
            if (value instanceof Gradient) {
                AbstractC18817l abstractC18817lM25052c2 = SerializationUtils.json.m25052c(Gradient.INSTANCE.serializer(), value);
                C18831z c18831z2 = new C18831z();
                C0953M.m1676q(c18831z2, "__type", "Gradient");
                c18831z2.m25080b(abstractC18817lM25052c2, "data");
                encoder.mo24454P(C18830y.Companion.serializer(), c18831z2.m25079a());
                return;
            }
            if (value instanceof EditorialVideo) {
                AbstractC18817l abstractC18817lM25052c3 = SerializationUtils.json.m25052c(EditorialVideo.INSTANCE.serializer(), value);
                C18831z c18831z3 = new C18831z();
                C0953M.m1676q(c18831z3, "__type", "EditorialVideo");
                c18831z3.m25080b(abstractC18817lM25052c3, "data");
                encoder.mo24454P(C18830y.Companion.serializer(), c18831z3.m25079a());
                return;
            }
            if (value instanceof Map) {
                C18831z c18831z4 = new C18831z();
                for (Map.Entry entry : ((Map) value).entrySet()) {
                    Object key = entry.getKey();
                    Object value2 = entry.getValue();
                    c18831z4.m25080b(SerializationUtils.INSTANCE.convertToJsonElement(value2), String.valueOf(key));
                }
                encoder.mo24454P(C18830y.Companion.serializer(), c18831z4.m25079a());
                return;
            }
            if (value instanceof List) {
                C18810e c18810e = new C18810e();
                Iterator it = ((Iterable) value).iterator();
                while (it.hasNext()) {
                    c18810e.m25055a(SerializationUtils.INSTANCE.convertToJsonElement(it.next()));
                }
                encoder.mo24454P(C18809d.Companion.serializer(), c18810e.m25056b());
                return;
            }
            if (value instanceof String) {
                encoder.mo3426D0((String) value);
                return;
            }
            if (value instanceof Number) {
                encoder.mo3455r(((Number) value).doubleValue());
            } else if (value instanceof Boolean) {
                encoder.mo3441h0(((Boolean) value).booleanValue());
            } else {
                encoder.mo3426D0(value.toString());
            }
        }

        public static /* synthetic */ void getDescriptor$annotations() {
        }
    }

    private static /* synthetic */ void getJson$annotations() {
    }
}
