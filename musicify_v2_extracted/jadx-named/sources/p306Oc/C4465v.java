package p306Oc;

import com.bumptech.glide.C16272h;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p183Ic.C2364i;
import p642fd.C18455a;

/* JADX INFO: renamed from: Oc.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4465v {

    /* JADX INFO: renamed from: e */
    public static final c f15178e = new c();

    /* JADX INFO: renamed from: f */
    public static final a f15179f = new a();

    /* JADX INFO: renamed from: a */
    public final ArrayList f15180a;

    /* JADX INFO: renamed from: b */
    public final c f15181b;

    /* JADX INFO: renamed from: c */
    public final HashSet f15182c;

    /* JADX INFO: renamed from: d */
    public final C18455a.c f15183d;

    /* JADX INFO: renamed from: Oc.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC4461r<Object, Object> {
        @Override // p306Oc.InterfaceC4461r
        /* JADX INFO: renamed from: a */
        public final boolean mo6759a(Object obj) {
            return false;
        }

        @Override // p306Oc.InterfaceC4461r
        /* JADX INFO: renamed from: b */
        public final InterfaceC4461r.a<Object> mo6760b(Object obj, int i10, int i11, C2364i c2364i) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Oc.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<Model, Data> {

        /* JADX INFO: renamed from: a */
        public final Class<Model> f15184a;

        /* JADX INFO: renamed from: b */
        public final Class<Data> f15185b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC4462s<? extends Model, ? extends Data> f15186c;

        public b(Class<Model> cls, Class<Data> cls2, InterfaceC4462s<? extends Model, ? extends Data> interfaceC4462s) {
            this.f15184a = cls;
            this.f15185b = cls2;
            this.f15186c = interfaceC4462s;
        }
    }

    /* JADX INFO: renamed from: Oc.v$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    public C4465v(C18455a.c cVar) {
        c cVar2 = f15178e;
        this.f15180a = new ArrayList();
        this.f15182c = new HashSet();
        this.f15183d = cVar;
        this.f15181b = cVar2;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized <Model, Data> void m6791a(Class<Model> cls, Class<Data> cls2, InterfaceC4462s<? extends Model, ? extends Data> interfaceC4462s) {
        b bVar = new b(cls, cls2, interfaceC4462s);
        ArrayList arrayList = this.f15180a;
        arrayList.add(arrayList.size(), bVar);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized <Model, Data> InterfaceC4461r<Model, Data> m6792b(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f15180a.iterator();
            boolean z10 = false;
            while (true) {
                boolean z11 = true;
                if (!it.hasNext()) {
                    break;
                }
                b bVar = (b) it.next();
                if (this.f15182c.contains(bVar)) {
                    z10 = true;
                } else {
                    if (!bVar.f15184a.isAssignableFrom(cls) || !bVar.f15185b.isAssignableFrom(cls2)) {
                        z11 = false;
                    }
                    if (z11) {
                        this.f15182c.add(bVar);
                        arrayList.add(bVar.f15186c.mo6762c(this));
                        this.f15182c.remove(bVar);
                    }
                }
            }
            if (arrayList.size() > 1) {
                c cVar = this.f15181b;
                C18455a.c cVar2 = this.f15183d;
                cVar.getClass();
                return new C4464u(arrayList, cVar2);
            }
            if (arrayList.size() == 1) {
                return (InterfaceC4461r) arrayList.get(0);
            }
            if (z10) {
                return f15179f;
            }
            throw new C16272h.c("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th2) {
            this.f15182c.clear();
            throw th2;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: c */
    public final synchronized ArrayList m6793c(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.f15180a) {
                if (!this.f15182c.contains(bVar) && bVar.f15184a.isAssignableFrom((Class<?>) cls)) {
                    this.f15182c.add(bVar);
                    arrayList.add(bVar.f15186c.mo6762c(this));
                    this.f15182c.remove(bVar);
                }
            }
        } catch (Throwable th2) {
            this.f15182c.clear();
            throw th2;
        }
        return arrayList;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: d */
    public final synchronized ArrayList m6794d(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.f15180a) {
            if (!arrayList.contains(bVar.f15185b) && bVar.f15184a.isAssignableFrom((Class<?>) cls)) {
                arrayList.add(bVar.f15185b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized ArrayList m6795e() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f15180a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f15184a.isAssignableFrom(C4453j.class) && bVar.f15185b.isAssignableFrom(InputStream.class)) {
                it.remove();
                arrayList.add(bVar.f15186c);
            }
        }
        return arrayList;
    }
}
