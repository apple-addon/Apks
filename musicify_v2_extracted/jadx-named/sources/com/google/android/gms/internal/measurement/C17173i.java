package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p118F9.C1357c;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17173i implements Iterator<InterfaceC17229q> {

    /* JADX INFO: renamed from: a */
    public int f55222a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17159g f55223b;

    public C17173i(C17159g c17159g) {
        this.f55223b = c17159g;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f55222a < this.f55223b.m21447A();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ InterfaceC17229q next() {
        int i10 = this.f55222a;
        C17159g c17159g = this.f55223b;
        if (i10 >= c17159g.m21447A()) {
            throw new NoSuchElementException(C1357c.m2282a(this.f55222a, "Out of bounds index: "));
        }
        int i11 = this.f55222a;
        this.f55222a = i11 + 1;
        return c17159g.m21463u(i11);
    }
}
