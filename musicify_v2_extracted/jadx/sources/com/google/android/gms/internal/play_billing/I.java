package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f53961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f53962b;

    public I(Object obj) {
        this.f53961a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f53962b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f53962b) {
            throw new NoSuchElementException();
        }
        this.f53962b = true;
        return this.f53961a;
    }
}
