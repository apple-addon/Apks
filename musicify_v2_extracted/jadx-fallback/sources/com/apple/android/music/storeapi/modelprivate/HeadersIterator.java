package com.apple.android.music.storeapi.modelprivate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B!\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0012H\u0096\u0002J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0096\u0002R#\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/HeadersIterator;", "", "Lkotlin/Pair;", "", "", "headers", "", "<init>", "(Ljava/util/List;)V", "getHeaders", "()Ljava/util/List;", "currentIndex", "", "getCurrentIndex", "()I", "setCurrentIndex", "(I)V", "hasNext", "", "next", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HeadersIterator implements java.util.Iterator<kotlin.Pair<? extends java.lang.String, ? extends java.lang.Object>>, p328pi.a {
    private int currentIndex;
    private final java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> headers;

    public HeadersIterator(java.util.List<? extends kotlin.Pair<java.lang.String, ? extends java.lang.Object>> r2) {
            r1 = this;
            java.lang.String r0 = "headers"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.headers = r2
            return
    }

    public final int getCurrentIndex() {
            r0 = this;
            int r0 = r0.currentIndex
            return r0
    }

    public final java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> getHeaders() {
            r0 = this;
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r0 = r0.headers
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r1 = this;
            int r0 = r1.currentIndex
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r1 = r1.headers
            int r1 = r1.size()
            if (r0 >= r1) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ kotlin.Pair<? extends java.lang.String, ? extends java.lang.Object> next() {
            r0 = this;
            kotlin.Pair r0 = r0.next2()
            return r0
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
    public kotlin.Pair<? extends java.lang.String, ? extends java.lang.Object> next2() {
            r3 = this;
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Object>> r0 = r3.headers
            int r1 = r3.currentIndex
            int r2 = r1 + 1
            r3.currentIndex = r2
            java.lang.Object r3 = r0.get(r1)
            kotlin.Pair r3 = (kotlin.Pair) r3
            return r3
    }

    @Override // java.util.Iterator
    public void remove() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    public final void setCurrentIndex(int r1) {
            r0 = this;
            r0.currentIndex = r1
            return
    }
}
