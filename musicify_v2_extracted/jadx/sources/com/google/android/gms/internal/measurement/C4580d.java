package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4580d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4587e f53707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4587e f53708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f53709c;

    public final Object clone() throws CloneNotSupportedException {
        C4587e c4587e = (C4587e) this.f53707a.clone();
        C4580d c4580d = new C4580d();
        c4580d.f53707a = c4587e;
        c4580d.f53708b = (C4587e) c4587e.clone();
        c4580d.f53709c = new ArrayList();
        Iterator it = this.f53709c.iterator();
        while (it.hasNext()) {
            c4580d.f53709c.add((C4587e) ((C4587e) it.next()).clone());
        }
        return c4580d;
    }
}
