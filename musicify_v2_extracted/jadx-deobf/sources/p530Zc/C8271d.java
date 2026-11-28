package p530Zc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p183Ic.InterfaceC2366k;

/* JADX INFO: renamed from: Zc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8271d {

    /* JADX INFO: renamed from: a */
    public final ArrayList f28726a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final HashMap f28727b = new HashMap();

    /* JADX INFO: renamed from: Zc.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<T, R> {

        /* JADX INFO: renamed from: a */
        public final Class<T> f28728a;

        /* JADX INFO: renamed from: b */
        public final Class<R> f28729b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC2366k<T, R> f28730c;

        public a(Class<T> cls, Class<R> cls2, InterfaceC2366k<T, R> interfaceC2366k) {
            this.f28728a = cls;
            this.f28729b = cls2;
            this.f28730c = interfaceC2366k;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized List<a<?, ?>> m10808a(String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.f28726a.contains(str)) {
                this.f28726a.add(str);
            }
            arrayList = (List) this.f28727b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f28727b.put(str, arrayList);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: b */
    public final synchronized ArrayList m10809b(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f28726a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f28727b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if ((aVar.f28728a.isAssignableFrom((Class<?>) cls) && cls2.isAssignableFrom(aVar.f28729b)) && !arrayList.contains(aVar.f28729b)) {
                        arrayList.add(aVar.f28729b);
                    }
                }
            }
        }
        return arrayList;
    }
}
