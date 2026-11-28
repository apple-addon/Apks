package com.apple.android.music.storeapi.modelprivate;

import bi.C10083v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p377S.C5649z1;
import p803oi.InterfaceC21233l;
import p819pi.InterfaceC21665a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u001e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0006B#\b\u0016\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b0\u0007¢\u0006\u0004\b\u0005\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0006J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0016\u001a\u00020\u000e2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00140\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0016\u001a\u00020\u000e2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u0016\u001a\u00020\u000e2\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\b¢\u0006\u0004\b\u0016\u0010\u001aJ\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u001cJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010 \u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b \u0010!J-\u0010$\u001a\u00020\u000e2\u001e\u0010#\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u000e0\"¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\bH\u0007¢\u0006\u0004\b(\u0010)J\"\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020*H\u0096\u0002¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0003H\u0016¢\u0006\u0004\b1\u00102R4\u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u0010)\"\u0004\b7\u0010\u001a¨\u00068"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Headers;", "", "Lkotlin/Pair;", "", "", "<init>", "()V", "Ljava/util/TreeMap;", "", "treeMap", "(Ljava/util/TreeMap;)V", "", "count", "()I", "", "clear", "key", "remove", "(Ljava/lang/String;)V", "", "", "map", "putAll", "(Ljava/util/Map;)V", "putAllSingle", "list", "(Ljava/util/List;)V", "additionalHeaders", "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V", "get", "(Ljava/lang/String;)Ljava/lang/String;", "value", "set", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lkotlin/Function1;", "block", "forEach", "(Loi/l;)V", "headersWithKey", "(Ljava/lang/String;)Ljava/util/List;", "getEntries", "()Ljava/util/List;", "", "iterator", "()Ljava/util/Iterator;", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "", "headers", "Ljava/util/List;", "getHeaders$StoreApi_musicRelease", "setHeaders$StoreApi_musicRelease", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Headers implements Iterable<Pair<? extends String, ? extends Object>>, InterfaceC21665a {
    private List<Pair<String, Object>> headers;

    public Headers() {
        this.headers = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toString$lambda$6(Pair it) {
        C19981l.m26525g(it, "it");
        return it.getFirst() + "=" + it.getSecond();
    }

    public final void clear() {
        this.headers.clear();
    }

    public final int count() {
        return this.headers.size();
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof Headers)) {
            return false;
        }
        Headers headers = (Headers) other;
        if (headers.headers.size() != this.headers.size()) {
            return false;
        }
        return headers.headers.containsAll(this.headers);
    }

    public final void forEach(InterfaceC21233l<? super Pair<String, ? extends Object>, Unit> block) {
        C19981l.m26525g(block, "block");
        int size = this.headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            block.invoke(this.headers.get(i10));
        }
    }

    public final String get(String key) {
        Object next;
        C19981l.m26525g(key, "key");
        Iterator<T> it = this.headers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (C1732w.m2975t((String) ((Pair) next).getFirst(), key) != 0);
        Pair pair = (Pair) next;
        Object second = pair != null ? pair.getSecond() : null;
        if (second instanceof String) {
            return (String) second;
        }
        return null;
    }

    public final List<Pair<String, Object>> getEntries() {
        return C10083v.m14426M0(this.headers);
    }

    public final List<Pair<String, Object>> getHeaders$StoreApi_musicRelease() {
        return this.headers;
    }

    public final List<Pair<String, Object>> headersWithKey(String key) {
        C19981l.m26525g(key, "key");
        List<Pair<String, Object>> list = this.headers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (C1732w.m2975t((String) ((Pair) obj).getFirst(), key) == 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // java.lang.Iterable
    public Iterator<Pair<? extends String, ? extends Object>> iterator() {
        return new HeadersIterator(this.headers);
    }

    public final void putAll(Map<String, ? extends Collection<? extends Object>> map) {
        C19981l.m26525g(map, "map");
        for (Map.Entry<String, ? extends Collection<? extends Object>> entry : map.entrySet()) {
            String key = entry.getKey();
            Iterator<? extends Object> it = entry.getValue().iterator();
            while (it.hasNext()) {
                this.headers.add(new Pair<>(key, it.next()));
            }
        }
    }

    public final void putAllSingle(Map<String, String> map) {
        C19981l.m26525g(map, "map");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.headers.add(new Pair<>(entry.getKey(), entry.getValue()));
        }
    }

    public final void remove(String key) {
        Object next;
        C19981l.m26525g(key, "key");
        Iterator<T> it = this.headers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (C1732w.m2975t((String) ((Pair) next).getFirst(), key) != 0);
        Pair pair = (Pair) next;
        if (pair != null) {
            this.headers.remove(pair);
        }
    }

    public final void set(String key, Object value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        Iterator<Pair<String, Object>> it = this.headers.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (C1732w.m2975t(it.next().getFirst(), key) == 0) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            this.headers.add(new Pair<>(key, value));
        } else {
            this.headers.set(i10, new Pair<>(key, value));
        }
    }

    public final void setHeaders$StoreApi_musicRelease(List<Pair<String, Object>> list) {
        C19981l.m26525g(list, "<set-?>");
        this.headers = list;
    }

    public String toString() {
        String strM14454j0 = C10083v.m14454j0(this.headers, null, null, null, new C5649z1(6), 31);
        return this.headers.size() + " [" + strM14454j0 + "]";
    }

    public Headers(TreeMap<String, List<Object>> treeMap) {
        C19981l.m26525g(treeMap, "treeMap");
        this.headers = new ArrayList();
        for (Map.Entry<String, List<Object>> entry : treeMap.entrySet()) {
            String key = entry.getKey();
            Iterator<Object> it = entry.getValue().iterator();
            while (it.hasNext()) {
                this.headers.add(new Pair<>(key, it.next()));
            }
        }
    }

    public final void putAll(List<? extends Pair<String, ? extends Object>> list) {
        C19981l.m26525g(list, "list");
        Iterator<? extends Pair<String, ? extends Object>> it = list.iterator();
        while (it.hasNext()) {
            this.headers.add(it.next());
        }
    }

    public final void putAll(Headers additionalHeaders) {
        C19981l.m26525g(additionalHeaders, "additionalHeaders");
        Iterator<Pair<? extends String, ? extends Object>> it = additionalHeaders.iterator();
        while (it.hasNext()) {
            this.headers.add((Pair<String, Object>) it.next());
        }
    }
}
