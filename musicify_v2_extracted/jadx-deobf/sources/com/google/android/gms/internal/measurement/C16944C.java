package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16944C {

    /* JADX INFO: renamed from: a */
    public HashMap f54834a;

    /* JADX INFO: renamed from: b */
    public C17021N f54835b;

    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q m20744a(C17204m2 c17204m2, InterfaceC17229q interfaceC17229q) {
        C17294z1.m21761g(c17204m2);
        if (!(interfaceC17229q instanceof C17250t)) {
            return interfaceC17229q;
        }
        C17250t c17250t = (C17250t) interfaceC17229q;
        ArrayList<InterfaceC17229q> arrayList = c17250t.f55327b;
        HashMap map = this.f54834a;
        String str = c17250t.f55326a;
        return (map.containsKey(str) ? (AbstractC17285y) map.get(str) : this.f54835b).mo20737a(str, c17204m2, arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final void m20745b(AbstractC17285y abstractC17285y) {
        Iterator it = abstractC17285y.f55374a.iterator();
        while (it.hasNext()) {
            this.f54834a.put(((EnumC17062T) it.next()).toString(), abstractC17285y);
        }
    }
}
