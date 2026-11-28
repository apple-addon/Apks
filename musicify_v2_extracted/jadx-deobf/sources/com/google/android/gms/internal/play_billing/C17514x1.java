package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17514x1 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f55622a;

    public C17514x1(Iterator it) {
        this.f55622a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f55622a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f55622a.next();
        return entry.getValue() instanceof C17518y1 ? new C17510w1(entry) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f55622a.remove();
    }
}
