package p898ud;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: ud.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23495j implements Iterable<C23493h> {

    /* JADX INFO: renamed from: a */
    public LinkedHashMap f78534a;

    @Override // java.lang.Iterable
    public final Iterator<C23493h> iterator() {
        LinkedHashMap linkedHashMap = this.f78534a;
        return linkedHashMap == null ? Collections.emptyIterator() : linkedHashMap.values().iterator();
    }
}
