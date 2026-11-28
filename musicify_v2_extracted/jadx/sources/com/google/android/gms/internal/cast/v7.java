package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v7 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f53351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f53352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x7 f53353d;

    public /* synthetic */ v7(x7 x7Var) {
        Objects.requireNonNull(x7Var);
        this.f53353d = x7Var;
        this.f53350a = -1;
    }

    public final Iterator a() {
        if (this.f53352c == null) {
            this.f53352c = this.f53353d.f53370c.entrySet().iterator();
        }
        return this.f53352c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f53350a + 1;
        x7 x7Var = this.f53353d;
        if (i10 >= x7Var.f53369b) {
            return !x7Var.f53370c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.f53351b = true;
        int i10 = this.f53350a + 1;
        this.f53350a = i10;
        x7 x7Var = this.f53353d;
        return i10 < x7Var.f53369b ? (u7) x7Var.f53368a[i10] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f53351b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f53351b = false;
        x7 x7Var = this.f53353d;
        x7Var.i();
        int i10 = this.f53350a;
        if (i10 >= x7Var.f53369b) {
            a().remove();
        } else {
            this.f53350a = i10 - 1;
            x7Var.f(i10);
        }
    }
}
