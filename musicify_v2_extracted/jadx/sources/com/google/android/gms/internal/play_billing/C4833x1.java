package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4833x1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f54177a;

    public C4833x1(Iterator it) {
        this.f54177a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f54177a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f54177a.next();
        return entry.getValue() instanceof C4837y1 ? new C4829w1(entry) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f54177a.remove();
    }
}
