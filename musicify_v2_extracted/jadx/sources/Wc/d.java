package Wc;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f24993a = new ArrayList();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Z, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<Z> f24994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<R> f24995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c<Z, R> f24996c;

        public a(Class<Z> cls, Class<R> cls2, c<Z, R> cVar) {
            this.f24994a = cls;
            this.f24995b = cls2;
            this.f24996c = cVar;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized ArrayList a(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.f24993a) {
            if ((aVar.f24994a.isAssignableFrom((Class<?>) cls) && cls2.isAssignableFrom(aVar.f24995b)) && !arrayList.contains(aVar.f24995b)) {
                arrayList.add(aVar.f24995b);
            }
        }
        return arrayList;
    }
}
