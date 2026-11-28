package com.google.android.gms.internal.cast;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16790k1 extends AbstractC16880u1 {

    /* JADX INFO: renamed from: a */
    public final Object f54619a;

    /* JADX INFO: renamed from: b */
    public boolean f54620b;

    public C16790k1(Object obj) {
        this.f54619a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f54620b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f54620b) {
            throw new NoSuchElementException();
        }
        this.f54620b = true;
        return this.f54619a;
    }
}
