package com.apple.android.music.storeapi.stores;

import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.BagKey;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4123r;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0003R\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R4\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;", "", "<init>", "()V", "Lcom/apple/android/music/storeapi/modelprivate/BagKey;", "bagKey", "LNj/r;", "Lcom/apple/android/music/storeapi/model/Bag;", "bagForKey", "(Lcom/apple/android/music/storeapi/modelprivate/BagKey;)LNj/r;", "bag", "", "cacheBag", "(LNj/r;Lcom/apple/android/music/storeapi/modelprivate/BagKey;)V", "remove", "(Lcom/apple/android/music/storeapi/modelprivate/BagKey;)V", "clear", "dump", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/ConcurrentHashMap;", "bags", "Ljava/util/concurrent/ConcurrentHashMap;", "getBags", "()Ljava/util/concurrent/ConcurrentHashMap;", "setBags", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "Type", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BagInMemoryStore {
    private final String TAG = "BagInMemoryStore";
    private ConcurrentHashMap<BagKey, InterfaceC4123r<Bag>> bags = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Prod", "Sandbox", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Type {
        Prod,
        Sandbox;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public final InterfaceC4123r<Bag> bagForKey(BagKey bagKey) {
        boolean zM26521c;
        C19981l.m26525g(bagKey, "bagKey");
        bagKey.toString();
        dump();
        ArrayList arrayList = new ArrayList();
        InterfaceC4123r<Bag> interfaceC4123r = null;
        for (Map.Entry<BagKey, InterfaceC4123r<Bag>> entry : this.bags.entrySet()) {
            BagKey key = entry.getKey();
            InterfaceC4123r<Bag> value = entry.getValue();
            if (!value.mo6136z()) {
                zM26521c = C19981l.m26521c(key, bagKey);
            } else if (value.mo6133e0()) {
                arrayList.add(key);
            } else {
                zM26521c = value.m6170c().equals(bagKey);
                if (zM26521c && interfaceC4123r != null) {
                    interfaceC4123r = null;
                }
            }
            if (zM26521c && interfaceC4123r == null) {
                interfaceC4123r = value;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.bags.remove((BagKey) it.next());
        }
        return interfaceC4123r;
    }

    public final void cacheBag(InterfaceC4123r<Bag> bag, BagKey bagKey) {
        C19981l.m26525g(bag, "bag");
        C19981l.m26525g(bagKey, "bagKey");
        bagKey.toString();
        bag.toString();
        this.bags.put(bagKey, bag);
    }

    public final void clear() {
        this.bags.clear();
    }

    public final void dump() {
        this.bags.size();
        for (Map.Entry<BagKey, InterfaceC4123r<Bag>> entry : this.bags.entrySet()) {
            BagKey key = entry.getKey();
            InterfaceC4123r<Bag> value = entry.getValue();
            Objects.toString(key);
            Objects.toString(value);
        }
    }

    public final ConcurrentHashMap<BagKey, InterfaceC4123r<Bag>> getBags() {
        return this.bags;
    }

    public final void remove(BagKey bagKey) {
        C19981l.m26525g(bagKey, "bagKey");
        this.bags.remove(bagKey);
    }

    public final void setBags(ConcurrentHashMap<BagKey, InterfaceC4123r<Bag>> concurrentHashMap) {
        C19981l.m26525g(concurrentHashMap, "<set-?>");
        this.bags = concurrentHashMap;
    }
}
