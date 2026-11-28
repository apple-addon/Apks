package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17364Q0 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f55460a = 0;

    /* JADX INFO: renamed from: b */
    public final int f55461b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC17379U0 f55462c;

    public C17364Q0(AbstractC17379U0 abstractC17379U0) {
        this.f55462c = abstractC17379U0;
        this.f55461b = abstractC17379U0.mo21926f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f55460a < this.f55461b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f55460a;
        if (i10 >= this.f55461b) {
            throw new NoSuchElementException();
        }
        this.f55460a = i10 + 1;
        return Byte.valueOf(this.f55462c.mo21924d(i10));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
