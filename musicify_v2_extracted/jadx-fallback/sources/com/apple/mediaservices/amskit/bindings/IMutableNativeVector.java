package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016\u0082\u0001\u0003\r\u000e\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;", "T", "Lcom/apple/mediaservices/amskit/bindings/INativeVector;", "reserve", "", "i", "", "pushBack", "dialogAction", "(Ljava/lang/Object;)V", "add", "list", "", "Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;", "Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;", "Lcom/apple/mediaservices/amskit/bindings/TimePointAnyMapPairVector;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IMutableNativeVector<T> extends com.apple.mediaservices.amskit.bindings.INativeVector<T> {
    default void add(java.util.List<? extends T> r5) {
            r4 = this;
            java.lang.String r0 = "list"
            kotlin.jvm.internal.l.g(r5, r0)
            long r0 = r4.size()
            int r2 = r5.size()
            long r2 = (long) r2
            long r0 = r0 + r2
            r4.reserve(r0)
            java.util.Iterator r5 = r5.iterator()
        L16:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L24
            java.lang.Object r0 = r5.next()
            r4.pushBack(r0)
            goto L16
        L24:
            return
    }

    void pushBack(T r1);

    void reserve(long r1);
}
