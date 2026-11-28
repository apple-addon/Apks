package Oc;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f14989e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f14990f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f14991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f14992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f14993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fd.a.c f14994d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements r<Object, Object> {
        @Override // Oc.r
        public final boolean a(Object obj) {
            return false;
        }

        @Override // Oc.r
        public final r.a<Object> b(Object obj, int i10, int i11, Ic.i iVar) {
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<Model> f14995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<Data> f14996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s<? extends Model, ? extends Data> f14997c;

        public b(Class<Model> cls, Class<Data> cls2, s<? extends Model, ? extends Data> sVar) {
            this.f14995a = cls;
            this.f14996b = cls2;
            this.f14997c = sVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    public v(fd.a.c cVar) {
        c cVar2 = f14989e;
        this.f14991a = new ArrayList();
        this.f14993c = new HashSet();
        this.f14994d = cVar;
        this.f14992b = cVar2;
    }

    public final synchronized <Model, Data> void a(Class<Model> cls, Class<Data> cls2, s<? extends Model, ? extends Data> sVar) {
        b bVar = new b(cls, cls2, sVar);
        ArrayList arrayList = this.f14991a;
        arrayList.add(arrayList.size(), bVar);
    }

    public final synchronized <Model, Data> r<Model, Data> b(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f14991a.iterator();
            boolean z10 = false;
            while (true) {
                boolean z11 = true;
                if (!it.hasNext()) {
                    break;
                }
                b bVar = (b) it.next();
                if (this.f14993c.contains(bVar)) {
                    z10 = true;
                } else {
                    if (!bVar.f14995a.isAssignableFrom(cls) || !bVar.f14996b.isAssignableFrom(cls2)) {
                        z11 = false;
                    }
                    if (z11) {
                        this.f14993c.add(bVar);
                        arrayList.add(bVar.f14997c.c(this));
                        this.f14993c.remove(bVar);
                    }
                }
            }
            if (arrayList.size() > 1) {
                c cVar = this.f14992b;
                fd.a.c cVar2 = this.f14994d;
                cVar.getClass();
                return new u(arrayList, cVar2);
            }
            if (arrayList.size() == 1) {
                return (r) arrayList.get(0);
            }
            if (z10) {
                return f14990f;
            }
            throw new com.bumptech.glide.h.c("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th2) {
            this.f14993c.clear();
            throw th2;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized ArrayList c(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.f14991a) {
                if (!this.f14993c.contains(bVar) && bVar.f14995a.isAssignableFrom((Class<?>) cls)) {
                    this.f14993c.add(bVar);
                    arrayList.add(bVar.f14997c.c(this));
                    this.f14993c.remove(bVar);
                }
            }
        } catch (Throwable th2) {
            this.f14993c.clear();
            throw th2;
        }
        return arrayList;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized ArrayList d(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.f14991a) {
            if (!arrayList.contains(bVar.f14996b) && bVar.f14995a.isAssignableFrom((Class<?>) cls)) {
                arrayList.add(bVar.f14996b);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList e() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f14991a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f14995a.isAssignableFrom(j.class) && bVar.f14996b.isAssignableFrom(InputStream.class)) {
                it.remove();
                arrayList.add(bVar.f14997c);
            }
        }
        return arrayList;
    }
}
