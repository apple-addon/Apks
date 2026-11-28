package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4615i implements Iterator<InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53778a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4601g f53779b;

    public C4615i(C4601g c4601g) {
        this.f53779b = c4601g;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f53778a < this.f53779b.A();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ InterfaceC4671q next() {
        int i10 = this.f53778a;
        C4601g c4601g = this.f53779b;
        if (i10 >= c4601g.A()) {
            throw new NoSuchElementException(F9.c.a(this.f53778a, "Out of bounds index: "));
        }
        int i11 = this.f53778a;
        this.f53778a = i11 + 1;
        return c4601g.u(i11);
    }
}
