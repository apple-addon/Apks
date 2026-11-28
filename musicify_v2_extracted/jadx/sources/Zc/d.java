package Zc;

import Ic.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28323a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f28324b = new HashMap();

    /* JADX INFO: compiled from: MusicApp */
    public static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f28325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<R> f28326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final k<T, R> f28327c;

        public a(Class<T> cls, Class<R> cls2, k<T, R> kVar) {
            this.f28325a = cls;
            this.f28326b = cls2;
            this.f28327c = kVar;
        }
    }

    public final synchronized List<a<?, ?>> a(String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.f28323a.contains(str)) {
                this.f28323a.add(str);
            }
            arrayList = (List) this.f28324b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f28324b.put(str, arrayList);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized ArrayList b(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f28323a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f28324b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if ((aVar.f28325a.isAssignableFrom((Class<?>) cls) && cls2.isAssignableFrom(aVar.f28326b)) && !arrayList.contains(aVar.f28326b)) {
                        arrayList.add(aVar.f28326b);
                    }
                }
            }
        }
        return arrayList;
    }
}
