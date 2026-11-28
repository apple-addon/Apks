package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.X1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17392X1 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f55500a;

    /* JADX INFO: renamed from: b */
    public boolean f55501b;

    /* JADX INFO: renamed from: c */
    public Iterator f55502c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17400Z1 f55503d;

    public /* synthetic */ C17392X1(C17400Z1 c17400z1) {
        Objects.requireNonNull(c17400z1);
        this.f55503d = c17400z1;
        this.f55500a = -1;
    }

    /* JADX INFO: renamed from: a */
    public final Iterator m21989a() {
        if (this.f55502c == null) {
            this.f55502c = this.f55503d.f55512c.entrySet().iterator();
        }
        return this.f55502c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f55500a + 1;
        C17400Z1 c17400z1 = this.f55503d;
        if (i10 >= c17400z1.f55511b) {
            return !c17400z1.f55512c.isEmpty() && m21989a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f55501b = true;
        int i10 = this.f55500a + 1;
        this.f55500a = i10;
        C17400Z1 c17400z1 = this.f55503d;
        return i10 < c17400z1.f55511b ? (C17388W1) c17400z1.f55510a[i10] : (Map.Entry) m21989a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f55501b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f55501b = false;
        int i10 = C17400Z1.f55509g;
        C17400Z1 c17400z1 = this.f55503d;
        c17400z1.m22025j();
        int i11 = this.f55500a;
        if (i11 >= c17400z1.f55511b) {
            m21989a().remove();
        } else {
            this.f55500a = i11 - 1;
            c17400z1.m22023h(i11);
        }
    }
}
