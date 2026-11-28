package com.apple.mediaservices.amskit.bindings;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016\u0082\u0001\u0003\r\u000e\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;", "T", "Lcom/apple/mediaservices/amskit/bindings/INativeVector;", "reserve", "", "i", "", "pushBack", "dialogAction", "(Ljava/lang/Object;)V", "add", "list", "", "Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;", "Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;", "Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IMutableNativeVector<T> extends INativeVector<T> {
    default void add(List<? extends T> list) {
        C19981l.m26525g(list, "list");
        reserve(size() + ((long) list.size()));
        Iterator<? extends T> it = list.iterator();
        while (it.hasNext()) {
            pushBack(it.next());
        }
    }

    void pushBack(T dialogAction);

    void reserve(long i10);
}
