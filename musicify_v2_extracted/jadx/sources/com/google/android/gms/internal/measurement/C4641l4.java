package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4641l4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53808a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f53809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f53810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4606g4 f53811d;

    public C4641l4(C4606g4 c4606g4) {
        this.f53811d = c4606g4;
    }

    public final Iterator a() {
        if (this.f53810c == null) {
            this.f53810c = this.f53811d.f53758c.entrySet().iterator();
        }
        return this.f53810c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f53808a + 1;
        C4606g4 c4606g4 = this.f53811d;
        return i10 < c4606g4.f53757b || (!c4606g4.f53758c.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.f53809b = true;
        int i10 = this.f53808a + 1;
        this.f53808a = i10;
        C4606g4 c4606g4 = this.f53811d;
        return i10 < c4606g4.f53757b ? (C4627j4) c4606g4.f53756a[i10] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f53809b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f53809b = false;
        int i10 = C4606g4.f53755g;
        C4606g4 c4606g4 = this.f53811d;
        c4606g4.j();
        int i11 = this.f53808a;
        if (i11 >= c4606g4.f53757b) {
            a().remove();
        } else {
            this.f53808a = i11 - 1;
            c4606g4.d(i11);
        }
    }
}
