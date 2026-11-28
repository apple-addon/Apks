package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f53393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public N f53394b;

    public final InterfaceC4671q a(C4646m2 c4646m2, InterfaceC4671q interfaceC4671q) {
        C4735z1.g(c4646m2);
        if (!(interfaceC4671q instanceof C4691t)) {
            return interfaceC4671q;
        }
        C4691t c4691t = (C4691t) interfaceC4671q;
        ArrayList<InterfaceC4671q> arrayList = c4691t.f53882b;
        HashMap map = this.f53393a;
        String str = c4691t.f53881a;
        return (map.containsKey(str) ? (AbstractC4726y) map.get(str) : this.f53394b).a(str, c4646m2, arrayList);
    }

    public final void b(AbstractC4726y abstractC4726y) {
        Iterator it = abstractC4726y.f53929a.iterator();
        while (it.hasNext()) {
            this.f53393a.put(((T) it.next()).toString(), abstractC4726y);
        }
    }
}
