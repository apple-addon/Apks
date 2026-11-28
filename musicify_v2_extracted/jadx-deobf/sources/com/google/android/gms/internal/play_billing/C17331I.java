package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17331I extends AbstractC17370S {

    /* JADX INFO: renamed from: a */
    public final Object f55406a;

    /* JADX INFO: renamed from: b */
    public boolean f55407b;

    public C17331I(Object obj) {
        this.f55406a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f55407b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f55407b) {
            throw new NoSuchElementException();
        }
        this.f55407b = true;
        return this.f55406a;
    }
}
