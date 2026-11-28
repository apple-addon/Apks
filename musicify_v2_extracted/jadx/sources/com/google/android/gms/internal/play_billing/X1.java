package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f54056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f54057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Z1 f54058d;

    public /* synthetic */ X1(Z1 z10) {
        Objects.requireNonNull(z10);
        this.f54058d = z10;
        this.f54055a = -1;
    }

    public final Iterator a() {
        if (this.f54057c == null) {
            this.f54057c = this.f54058d.f54067c.entrySet().iterator();
        }
        return this.f54057c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f54055a + 1;
        Z1 z10 = this.f54058d;
        if (i10 >= z10.f54066b) {
            return !z10.f54067c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f54056b = true;
        int i10 = this.f54055a + 1;
        this.f54055a = i10;
        Z1 z10 = this.f54058d;
        return i10 < z10.f54066b ? (W1) z10.f54065a[i10] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f54056b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f54056b = false;
        int i10 = Z1.f54064g;
        Z1 z10 = this.f54058d;
        z10.j();
        int i11 = this.f54055a;
        if (i11 >= z10.f54066b) {
            a().remove();
        } else {
            this.f54055a = i11 - 1;
            z10.h(i11);
        }
    }
}
