package com.airbnb.epoxy;

import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f37512b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC3245w<?> f37513a;

    public static int a(AbstractC3245w<?> abstractC3245w) {
        int iN = abstractC3245w.n();
        if (iN != 0) {
            return iN;
        }
        Class<?> cls = abstractC3245w.getClass();
        HashMap map = f37512b;
        Integer numValueOf = (Integer) map.get(cls);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf((-map.size()) - 1);
            map.put(cls, numValueOf);
        }
        return numValueOf.intValue();
    }
}
