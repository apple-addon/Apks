package p422ud;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Iterable<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f76782a;

    @Override // java.lang.Iterable
    public final Iterator<h> iterator() {
        LinkedHashMap linkedHashMap = this.f76782a;
        return linkedHashMap == null ? Collections.emptyIterator() : linkedHashMap.values().iterator();
    }
}
