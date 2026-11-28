package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16895v7 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f54791a;

    /* JADX INFO: renamed from: b */
    public boolean f54792b;

    /* JADX INFO: renamed from: c */
    public Iterator f54793c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16913x7 f54794d;

    public /* synthetic */ C16895v7(C16913x7 c16913x7) {
        Objects.requireNonNull(c16913x7);
        this.f54794d = c16913x7;
        this.f54791a = -1;
    }

    /* JADX INFO: renamed from: a */
    public final Iterator m20715a() {
        if (this.f54793c == null) {
            this.f54793c = this.f54794d.f54811c.entrySet().iterator();
        }
        return this.f54793c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f54791a + 1;
        C16913x7 c16913x7 = this.f54794d;
        if (i10 >= c16913x7.f54810b) {
            return !c16913x7.f54811c.isEmpty() && m20715a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.f54792b = true;
        int i10 = this.f54791a + 1;
        this.f54791a = i10;
        C16913x7 c16913x7 = this.f54794d;
        return i10 < c16913x7.f54810b ? (C16886u7) c16913x7.f54809a[i10] : (Map.Entry) m20715a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f54792b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f54792b = false;
        C16913x7 c16913x7 = this.f54794d;
        c16913x7.m20726i();
        int i10 = this.f54791a;
        if (i10 >= c16913x7.f54810b) {
            m20715a().remove();
        } else {
            this.f54791a = i10 - 1;
            c16913x7.m20724f(i10);
        }
    }
}
