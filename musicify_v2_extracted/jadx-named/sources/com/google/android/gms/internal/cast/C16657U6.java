package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.U6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16657U6 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f54446a;

    public C16657U6(Iterator it) {
        this.f54446a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f54446a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f54446a.next();
        return entry.getValue() instanceof C16665V6 ? new C16649T6(entry) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f54446a.remove();
    }
}
