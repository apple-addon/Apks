package com.apple.mediaservices.amskit.bindings;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aY\u0010\t\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\u0004\b\u0002\u0010\u0004*\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00010\u0007H\u0080\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;", "Vector", "Lorg/bytedeco/javacpp/Pointer;", "NativeItem", "Item", "", "list", "Lkotlin/Function1;", "map", "withMappedList", "(Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;Ljava/util/Collection;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class IMutableNativeVectorKt {
    public static final <Vector extends IMutableNativeVector<NativeItem>, NativeItem extends Pointer, Item> Vector withMappedList(Vector vector, Collection<? extends Item> list, InterfaceC21233l<? super Item, ? extends NativeItem> map) {
        C19981l.m26525g(vector, "<this>");
        C19981l.m26525g(list, "list");
        C19981l.m26525g(map, "map");
        vector.reserve(list.size());
        Iterator<? extends Item> it = list.iterator();
        while (it.hasNext()) {
            vector.pushBack(map.invoke(it.next()));
        }
        return vector;
    }
}
