package com.bumptech.glide;

import Oc.r;
import Oc.s;
import Oc.t;
import Oc.v;
import P0.o;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f52379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zc.a f52380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Zc.d f52381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zc.e f52382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.load.data.f f52383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Wc.d f52384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Jd.c f52385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Zc.c f52386h = new Zc.c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Zc.b f52387i = new Zc.b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final fd.a.c f52388j;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends RuntimeException {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends a {
        public d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends a {
    }

    public h() {
        fd.a.c cVar = new fd.a.c(new p448w2.d(20), new p124fd.b(), new p124fd.c());
        this.f52388j = cVar;
        this.f52379a = new t(cVar);
        this.f52380b = new Zc.a();
        this.f52381c = new Zc.d();
        this.f52382d = new Zc.e();
        this.f52383e = new com.bumptech.glide.load.data.f();
        this.f52384f = new Wc.d();
        this.f52385g = new Jd.c();
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        Zc.d dVar = this.f52381c;
        synchronized (dVar) {
            try {
                ArrayList<String> arrayList2 = new ArrayList(dVar.f28323a);
                dVar.f28323a.clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    dVar.f28323a.add((String) it2.next());
                }
                for (String str : arrayList2) {
                    if (!arrayList.contains(str)) {
                        dVar.f28323a.add(str);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void a(Class cls, Ic.d dVar) {
        Zc.a aVar = this.f52380b;
        synchronized (aVar) {
            aVar.f28315a.add(new Zc.a.C0320a(cls, dVar));
        }
    }

    public final void b(Class cls, Ic.l lVar) {
        Zc.e eVar = this.f52382d;
        synchronized (eVar) {
            eVar.f28328a.add(new Zc.e.a(cls, lVar));
        }
    }

    public final void c(Class cls, Class cls2, s sVar) {
        t tVar = this.f52379a;
        synchronized (tVar) {
            tVar.f14976a.a(cls, cls2, sVar);
            tVar.f14977b.f14978a.clear();
        }
    }

    public final void d(String str, Class cls, Class cls2, Ic.k kVar) {
        Zc.d dVar = this.f52381c;
        synchronized (dVar) {
            dVar.a(str).add(new Zc.d.a<>(cls, cls2, kVar));
        }
    }

    public final ArrayList e() {
        ArrayList arrayList;
        Jd.c cVar = this.f52385g;
        synchronized (cVar) {
            arrayList = (ArrayList) cVar.f9321a;
        }
        if (arrayList.isEmpty()) {
            throw new b("Failed to find image header parser.");
        }
        return arrayList;
    }

    public final <Model> List<r<Model, ?>> f(Model model) {
        List<r<Model, ?>> listUnmodifiableList;
        t tVar = this.f52379a;
        tVar.getClass();
        Class<?> cls = model.getClass();
        synchronized (tVar) {
            t.a.C0156a c0156a = (t.a.C0156a) tVar.f14977b.f14978a.get(cls);
            listUnmodifiableList = c0156a == null ? null : c0156a.f14979a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(tVar.f14976a.c(cls));
                if (((t.a.C0156a) tVar.f14977b.f14978a.put(cls, new t.a.C0156a(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new c("Failed to find any ModelLoaders registered for model class: " + model.getClass());
        }
        int size = listUnmodifiableList.size();
        List<r<Model, ?>> arrayList = Collections.EMPTY_LIST;
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            r<Model, ?> rVar = listUnmodifiableList.get(i10);
            if (rVar.a(model)) {
                if (z10) {
                    arrayList = new ArrayList<>(size - i10);
                    z10 = false;
                }
                arrayList.add(rVar);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new c("Found ModelLoaders for model class: " + listUnmodifiableList + ", but none that handle this specific model instance: " + model);
    }

    public final <X> com.bumptech.glide.load.data.e<X> g(X x10) {
        com.bumptech.glide.load.data.e<X> eVarB;
        com.bumptech.glide.load.data.f fVar = this.f52383e;
        synchronized (fVar) {
            try {
                o.g(x10);
                com.bumptech.glide.load.data.e.a aVar = (com.bumptech.glide.load.data.e.a) fVar.f52435a.get(x10.getClass());
                if (aVar == null) {
                    for (com.bumptech.glide.load.data.e.a aVar2 : fVar.f52435a.values()) {
                        if (aVar2.a().isAssignableFrom(x10.getClass())) {
                            aVar = aVar2;
                            break;
                        }
                    }
                }
                if (aVar == null) {
                    aVar = com.bumptech.glide.load.data.f.f52434b;
                }
                eVarB = aVar.b(x10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVarB;
    }

    public final void h(com.bumptech.glide.load.data.e.a aVar) {
        com.bumptech.glide.load.data.f fVar = this.f52383e;
        synchronized (fVar) {
            fVar.f52435a.put(aVar.a(), aVar);
        }
    }

    public final void i(Class cls, Class cls2, Wc.c cVar) {
        Wc.d dVar = this.f52384f;
        synchronized (dVar) {
            dVar.f24993a.add(new Wc.d.a(cls, cls2, cVar));
        }
    }

    public final void j(com.bumptech.glide.integration.okhttp3.b.a aVar) {
        ArrayList arrayListE;
        t tVar = this.f52379a;
        synchronized (tVar) {
            v vVar = tVar.f14976a;
            synchronized (vVar) {
                arrayListE = vVar.e();
                vVar.a(Oc.j.class, InputStream.class, aVar);
            }
            Iterator it = arrayListE.iterator();
            while (it.hasNext()) {
                ((s) it.next()).getClass();
            }
            tVar.f14977b.f14978a.clear();
        }
    }
}
