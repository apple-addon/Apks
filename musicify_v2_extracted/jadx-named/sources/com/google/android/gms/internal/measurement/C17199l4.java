package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17199l4 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f55252a = -1;

    /* JADX INFO: renamed from: b */
    public boolean f55253b;

    /* JADX INFO: renamed from: c */
    public Iterator f55254c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17164g4 f55255d;

    public C17199l4(C17164g4 c17164g4) {
        this.f55255d = c17164g4;
    }

    /* JADX INFO: renamed from: a */
    public final Iterator m21587a() {
        if (this.f55254c == null) {
            this.f55254c = this.f55255d.f55202c.entrySet().iterator();
        }
        return this.f55254c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f55252a + 1;
        C17164g4 c17164g4 = this.f55255d;
        return i10 < c17164g4.f55201b || (!c17164g4.f55202c.isEmpty() && m21587a().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.f55253b = true;
        int i10 = this.f55252a + 1;
        this.f55252a = i10;
        C17164g4 c17164g4 = this.f55255d;
        return i10 < c17164g4.f55201b ? (C17185j4) c17164g4.f55200a[i10] : (Map.Entry) m21587a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f55253b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f55253b = false;
        int i10 = C17164g4.f55199g;
        C17164g4 c17164g4 = this.f55255d;
        c17164g4.m21473j();
        int i11 = this.f55252a;
        if (i11 >= c17164g4.f55201b) {
            m21587a().remove();
        } else {
            this.f55252a = i11 - 1;
            c17164g4.m21469d(i11);
        }
    }
}
