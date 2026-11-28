package p470Wc;

import java.util.ArrayList;

/* JADX INFO: renamed from: Wc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7467d {

    /* JADX INFO: renamed from: a */
    public final ArrayList f25328a = new ArrayList();

    /* JADX INFO: renamed from: Wc.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Z, R> {

        /* JADX INFO: renamed from: a */
        public final Class<Z> f25329a;

        /* JADX INFO: renamed from: b */
        public final Class<R> f25330b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC7466c<Z, R> f25331c;

        public a(Class<Z> cls, Class<R> cls2, InterfaceC7466c<Z, R> interfaceC7466c) {
            this.f25329a = cls;
            this.f25330b = cls2;
            this.f25331c = interfaceC7466c;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: a */
    public final synchronized ArrayList m9894a(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.f25328a) {
            if ((aVar.f25329a.isAssignableFrom((Class<?>) cls) && cls2.isAssignableFrom(aVar.f25330b)) && !arrayList.contains(aVar.f25330b)) {
                arrayList.add(aVar.f25330b);
            }
        }
        return arrayList;
    }
}
