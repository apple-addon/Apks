package Kc;

import F.C1093a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w implements h, com.bumptech.glide.load.data.d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i<?> f10939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10941d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ic.f f10942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<Oc.r<File, ?>> f10943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Oc.r.a<?> f10945h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public File f10946j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public x f10947k;

    public w(i iVar, j jVar) {
        this.f10939b = iVar;
        this.f10938a = jVar;
    }

    @Override // Kc.h
    public final boolean b() {
        List list;
        ArrayList arrayListD;
        ArrayList arrayListA = this.f10939b.a();
        boolean z10 = false;
        if (!arrayListA.isEmpty()) {
            i<?> iVar = this.f10939b;
            com.bumptech.glide.h hVarA = iVar.f10785c.a();
            Class<?> cls = iVar.f10786d.getClass();
            Class<?> cls2 = iVar.f10789g;
            Class<?> cls3 = iVar.f10793k;
            Zc.c cVar = hVarA.f52386h;
            p103ed.k kVar = (p103ed.k) ((AtomicReference) cVar.f28321a).getAndSet(null);
            if (kVar == null) {
                kVar = new p103ed.k(cls, cls2, cls3);
            } else {
                kVar.f57239a = cls;
                kVar.f57240b = cls2;
                kVar.f57241c = cls3;
            }
            synchronized (((C1093a) cVar.f28322b)) {
                list = (List) ((C1093a) cVar.f28322b).get(kVar);
            }
            ((AtomicReference) cVar.f28321a).set(kVar);
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                Oc.t tVar = hVarA.f52379a;
                synchronized (tVar) {
                    arrayListD = tVar.f14976a.d(cls);
                }
                Iterator it = arrayListD.iterator();
                while (it.hasNext()) {
                    for (Class cls4 : hVarA.f52381c.b((Class) it.next(), cls2)) {
                        if (!hVarA.f52384f.a(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                            arrayList.add(cls4);
                        }
                    }
                }
                Zc.c cVar2 = hVarA.f52386h;
                List listUnmodifiableList = Collections.unmodifiableList(arrayList);
                synchronized (((C1093a) cVar2.f28322b)) {
                    ((C1093a) cVar2.f28322b).put(new p103ed.k(cls, cls2, cls3), listUnmodifiableList);
                }
                list2 = arrayList;
            }
            if (!list2.isEmpty()) {
                while (true) {
                    List<Oc.r<File, ?>> list3 = this.f10943f;
                    if (list3 != null && this.f10944g < list3.size()) {
                        this.f10945h = null;
                        while (!z10 && this.f10944g < this.f10943f.size()) {
                            List<Oc.r<File, ?>> list4 = this.f10943f;
                            int i10 = this.f10944g;
                            this.f10944g = i10 + 1;
                            Oc.r<File, ?> rVar = list4.get(i10);
                            File file = this.f10946j;
                            i<?> iVar2 = this.f10939b;
                            this.f10945h = rVar.b(file, iVar2.f10787e, iVar2.f10788f, iVar2.f10791i);
                            if (this.f10945h != null && this.f10939b.c(this.f10945h.f14975c.a()) != null) {
                                this.f10945h.f14975c.e(this.f10939b.f10796o, this);
                                z10 = true;
                            }
                        }
                        return z10;
                    }
                    int i11 = this.f10941d + 1;
                    this.f10941d = i11;
                    if (i11 >= list2.size()) {
                        int i12 = this.f10940c + 1;
                        this.f10940c = i12;
                        if (i12 >= arrayListA.size()) {
                            break;
                        }
                        this.f10941d = 0;
                    }
                    Ic.f fVar = (Ic.f) arrayListA.get(this.f10940c);
                    Class cls5 = (Class) list2.get(this.f10941d);
                    Ic.m<Z> mVarE = this.f10939b.e(cls5);
                    i<?> iVar3 = this.f10939b;
                    this.f10947k = new x(iVar3.f10785c.f52367a, fVar, iVar3.f10795n, iVar3.f10787e, iVar3.f10788f, mVarE, cls5, iVar3.f10791i);
                    File fileB = iVar3.f10790h.a().b(this.f10947k);
                    this.f10946j = fileB;
                    if (fileB != null) {
                        this.f10942e = fVar;
                        this.f10943f = this.f10939b.f10785c.a().f(fileB);
                        this.f10944g = 0;
                    }
                }
            } else if (!File.class.equals(this.f10939b.f10793k)) {
                throw new IllegalStateException("Failed to find any load path from " + this.f10939b.f10786d.getClass() + " to " + this.f10939b.f10793k);
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void c(Exception exc) {
        this.f10938a.g(this.f10947k, exc, this.f10945h.f14975c, Ic.a.RESOURCE_DISK_CACHE);
    }

    @Override // Kc.h
    public final void cancel() {
        Oc.r.a<?> aVar = this.f10945h;
        if (aVar != null) {
            aVar.f14975c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void f(Object obj) {
        this.f10938a.a(this.f10942e, obj, this.f10945h.f14975c, Ic.a.RESOURCE_DISK_CACHE, this.f10947k);
    }
}
