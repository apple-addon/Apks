package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17135d {

    /* JADX INFO: renamed from: a */
    public C17143e f55151a;

    /* JADX INFO: renamed from: b */
    public C17143e f55152b;

    /* JADX INFO: renamed from: c */
    public ArrayList f55153c;

    public final Object clone() throws CloneNotSupportedException {
        C17143e c17143e = (C17143e) this.f55151a.clone();
        C17135d c17135d = new C17135d();
        c17135d.f55151a = c17143e;
        c17135d.f55152b = (C17143e) c17143e.clone();
        c17135d.f55153c = new ArrayList();
        Iterator it = this.f55153c.iterator();
        while (it.hasNext()) {
            c17135d.f55153c.add((C17143e) ((C17143e) it.next()).clone());
        }
        return c17135d;
    }
}
