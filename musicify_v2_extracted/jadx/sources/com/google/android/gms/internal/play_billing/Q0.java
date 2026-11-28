package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54015a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U0 f54017c;

    public Q0(U0 u9) {
        this.f54017c = u9;
        this.f54016b = u9.f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f54015a < this.f54016b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f54015a;
        if (i10 >= this.f54016b) {
            throw new NoSuchElementException();
        }
        this.f54015a = i10 + 1;
        return Byte.valueOf(this.f54017c.d(i10));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
