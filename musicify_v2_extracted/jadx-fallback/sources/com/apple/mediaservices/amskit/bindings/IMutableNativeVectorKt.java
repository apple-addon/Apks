package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aY\u0010\t\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\u0004\b\u0002\u0010\u0004*\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00010\u0007H\u0080\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;", "Vector", "Lorg/bytedeco/javacpp/Pointer;", "NativeItem", "Item", "", "list", "Lkotlin/Function1;", "map", "withMappedList", "(Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;Ljava/util/Collection;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IMutableNativeVectorKt {
    public static final <Vector extends com.apple.mediaservices.amskit.bindings.IMutableNativeVector<NativeItem>, NativeItem extends org.bytedeco.javacpp.Pointer, Item> Vector withMappedList(Vector r2, java.util.Collection<? extends Item> r3, p308oi.l<? super Item, ? extends NativeItem> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "list"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r3.size()
            long r0 = (long) r0
            r2.reserve(r0)
            java.util.Iterator r3 = r3.iterator()
        L1b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r3.next()
            java.lang.Object r0 = r4.invoke(r0)
            r2.pushBack(r0)
            goto L1b
        L2d:
            return r2
    }
}
