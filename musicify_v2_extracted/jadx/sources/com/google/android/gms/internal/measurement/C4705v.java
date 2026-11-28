package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4705v implements Iterator<InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53899a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4684s f53900b;

    public C4705v(C4684s c4684s) {
        this.f53900b = c4684s;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f53899a < this.f53900b.f53873a.length();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ InterfaceC4671q next() {
        if (this.f53899a >= this.f53900b.f53873a.length()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f53899a;
        this.f53899a = i10 + 1;
        return new C4684s(String.valueOf(i10));
    }
}
