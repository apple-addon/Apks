package com.apple.android.music.storeapi.modelprivate;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B!\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0012H\u0096\u0002J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0096\u0002R#\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/HeadersIterator;", "", "Lkotlin/Pair;", "", "", "headers", "", "<init>", "(Ljava/util/List;)V", "getHeaders", "()Ljava/util/List;", "currentIndex", "", "getCurrentIndex", "()I", "setCurrentIndex", "(I)V", "hasNext", "", "next", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HeadersIterator implements Iterator<Pair<? extends String, ? extends Object>>, InterfaceC21665a {
    private int currentIndex;
    private final List<Pair<String, Object>> headers;

    /* JADX WARN: Multi-variable type inference failed */
    public HeadersIterator(List<? extends Pair<String, ? extends Object>> headers) {
        C19981l.m26525g(headers, "headers");
        this.headers = headers;
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final List<Pair<String, Object>> getHeaders() {
        return this.headers;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.currentIndex < this.headers.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setCurrentIndex(int i10) {
        this.currentIndex = i10;
    }

    @Override // java.util.Iterator
    public Pair<? extends String, ? extends Object> next() {
        List<Pair<String, Object>> list = this.headers;
        int i10 = this.currentIndex;
        this.currentIndex = i10 + 1;
        return list.get(i10);
    }
}
