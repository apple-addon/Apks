package com.bumptech.glide;

import com.bumptech.glide.integration.okhttp3.C16275b;
import com.bumptech.glide.load.data.C16287f;
import com.bumptech.glide.load.data.InterfaceC16286e;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p183Ic.InterfaceC2359d;
import p183Ic.InterfaceC2366k;
import p183Ic.InterfaceC2367l;
import p205Jd.C2865c;
import p306Oc.C4453j;
import p306Oc.C4463t;
import p306Oc.C4465v;
import p306Oc.InterfaceC4461r;
import p306Oc.InterfaceC4462s;
import p315P0.C4569o;
import p470Wc.C7467d;
import p470Wc.InterfaceC7466c;
import p530Zc.C8268a;
import p530Zc.C8269b;
import p530Zc.C8270c;
import p530Zc.C8271d;
import p530Zc.C8272e;
import p642fd.C18455a;
import p642fd.C18456b;
import p642fd.C18457c;
import p922w2.C24289d;

/* JADX INFO: renamed from: com.bumptech.glide.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16272h {

    /* JADX INFO: renamed from: a */
    public final C4463t f53794a;

    /* JADX INFO: renamed from: b */
    public final C8268a f53795b;

    /* JADX INFO: renamed from: c */
    public final C8271d f53796c;

    /* JADX INFO: renamed from: d */
    public final C8272e f53797d;

    /* JADX INFO: renamed from: e */
    public final C16287f f53798e;

    /* JADX INFO: renamed from: f */
    public final C7467d f53799f;

    /* JADX INFO: renamed from: g */
    public final C2865c f53800g;

    /* JADX INFO: renamed from: h */
    public final C8270c f53801h = new C8270c();

    /* JADX INFO: renamed from: i */
    public final C8269b f53802i = new C8269b();

    /* JADX INFO: renamed from: j */
    public final C18455a.c f53803j;

    /* JADX INFO: renamed from: com.bumptech.glide.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends RuntimeException {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends a {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends a {
        public d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends a {
    }

    public C16272h() {
        C18455a.c cVar = new C18455a.c(new C24289d(20), new C18456b(), new C18457c());
        this.f53803j = cVar;
        this.f53794a = new C4463t(cVar);
        this.f53795b = new C8268a();
        this.f53796c = new C8271d();
        this.f53797d = new C8272e();
        this.f53798e = new C16287f();
        this.f53799f = new C7467d();
        this.f53800g = new C2865c();
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        C8271d c8271d = this.f53796c;
        synchronized (c8271d) {
            try {
                ArrayList<String> arrayList2 = new ArrayList(c8271d.f28726a);
                c8271d.f28726a.clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    c8271d.f28726a.add((String) it2.next());
                }
                for (String str : arrayList2) {
                    if (!arrayList.contains(str)) {
                        c8271d.f28726a.add(str);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m20097a(Class cls, InterfaceC2359d interfaceC2359d) {
        C8268a c8268a = this.f53795b;
        synchronized (c8268a) {
            c8268a.f28718a.add(new C8268a.a(cls, interfaceC2359d));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m20098b(Class cls, InterfaceC2367l interfaceC2367l) {
        C8272e c8272e = this.f53797d;
        synchronized (c8272e) {
            c8272e.f28731a.add(new C8272e.a(cls, interfaceC2367l));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m20099c(Class cls, Class cls2, InterfaceC4462s interfaceC4462s) {
        C4463t c4463t = this.f53794a;
        synchronized (c4463t) {
            c4463t.f15165a.m6791a(cls, cls2, interfaceC4462s);
            c4463t.f15166b.f15167a.clear();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m20100d(String str, Class cls, Class cls2, InterfaceC2366k interfaceC2366k) {
        C8271d c8271d = this.f53796c;
        synchronized (c8271d) {
            c8271d.m10808a(str).add(new C8271d.a<>(cls, cls2, interfaceC2366k));
        }
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m20101e() {
        ArrayList arrayList;
        C2865c c2865c = this.f53800g;
        synchronized (c2865c) {
            arrayList = (ArrayList) c2865c.f9433a;
        }
        if (arrayList.isEmpty()) {
            throw new b("Failed to find image header parser.");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final <Model> List<InterfaceC4461r<Model, ?>> m20102f(Model model) {
        List<InterfaceC4461r<Model, ?>> listUnmodifiableList;
        C4463t c4463t = this.f53794a;
        c4463t.getClass();
        Class<?> cls = model.getClass();
        synchronized (c4463t) {
            C4463t.a.C26003a c26003a = (C4463t.a.C26003a) c4463t.f15166b.f15167a.get(cls);
            listUnmodifiableList = c26003a == null ? null : c26003a.f15168a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(c4463t.f15165a.m6793c(cls));
                if (((C4463t.a.C26003a) c4463t.f15166b.f15167a.put(cls, new C4463t.a.C26003a(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new c("Failed to find any ModelLoaders registered for model class: " + model.getClass());
        }
        int size = listUnmodifiableList.size();
        List<InterfaceC4461r<Model, ?>> arrayList = Collections.EMPTY_LIST;
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC4461r<Model, ?> interfaceC4461r = listUnmodifiableList.get(i10);
            if (interfaceC4461r.mo6759a(model)) {
                if (z10) {
                    arrayList = new ArrayList<>(size - i10);
                    z10 = false;
                }
                arrayList.add(interfaceC4461r);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new c("Found ModelLoaders for model class: " + listUnmodifiableList + ", but none that handle this specific model instance: " + model);
    }

    /* JADX INFO: renamed from: g */
    public final <X> InterfaceC16286e<X> m20103g(X x10) {
        InterfaceC16286e<X> interfaceC16286eMo8461b;
        C16287f c16287f = this.f53798e;
        synchronized (c16287f) {
            try {
                C4569o.m6866g(x10);
                InterfaceC16286e.a aVar = (InterfaceC16286e.a) c16287f.f53851a.get(x10.getClass());
                if (aVar == null) {
                    for (InterfaceC16286e.a aVar2 : c16287f.f53851a.values()) {
                        if (aVar2.mo8460a().isAssignableFrom(x10.getClass())) {
                            aVar = aVar2;
                            break;
                        }
                    }
                }
                if (aVar == null) {
                    aVar = C16287f.f53850b;
                }
                interfaceC16286eMo8461b = aVar.mo8461b(x10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC16286eMo8461b;
    }

    /* JADX INFO: renamed from: h */
    public final void m20104h(InterfaceC16286e.a aVar) {
        C16287f c16287f = this.f53798e;
        synchronized (c16287f) {
            c16287f.f53851a.put(aVar.mo8460a(), aVar);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m20105i(Class cls, Class cls2, InterfaceC7466c interfaceC7466c) {
        C7467d c7467d = this.f53799f;
        synchronized (c7467d) {
            c7467d.f25328a.add(new C7467d.a(cls, cls2, interfaceC7466c));
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m20106j(C16275b.a aVar) {
        ArrayList arrayListM6795e;
        C4463t c4463t = this.f53794a;
        synchronized (c4463t) {
            C4465v c4465v = c4463t.f15165a;
            synchronized (c4465v) {
                arrayListM6795e = c4465v.m6795e();
                c4465v.m6791a(C4453j.class, InputStream.class, aVar);
            }
            Iterator it = arrayListM6795e.iterator();
            while (it.hasNext()) {
                ((InterfaceC4462s) it.next()).getClass();
            }
            c4463t.f15166b.f15167a.clear();
        }
    }
}
