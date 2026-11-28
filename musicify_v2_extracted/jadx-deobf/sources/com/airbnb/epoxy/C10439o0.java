package com.airbnb.epoxy;

import java.util.HashMap;

/* JADX INFO: renamed from: com.airbnb.epoxy.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10439o0 {

    /* JADX INFO: renamed from: b */
    public static final HashMap f38100b = new HashMap();

    /* JADX INFO: renamed from: a */
    public AbstractC10469w<?> f38101a;

    /* JADX INFO: renamed from: a */
    public static int m14963a(AbstractC10469w<?> abstractC10469w) {
        int iMo14694n = abstractC10469w.mo14694n();
        if (iMo14694n != 0) {
            return iMo14694n;
        }
        Class<?> cls = abstractC10469w.getClass();
        HashMap map = f38100b;
        Integer numValueOf = (Integer) map.get(cls);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf((-map.size()) - 1);
            map.put(cls, numValueOf);
        }
        return numValueOf.intValue();
    }
}
