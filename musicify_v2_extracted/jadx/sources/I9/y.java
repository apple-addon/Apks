package I9;

import Gj.A;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import p042bi.J;
import p042bi.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K9.h f7547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f7548b;

    public y(MediaApiResponse mediaApiResponse, int i10) {
        mediaApiResponse = (i10 & 1) != 0 ? null : mediaApiResponse;
        K9.f.f10716a.getClass();
        K9.h hVarB = K9.f.b(mediaApiResponse, null, false);
        this.f7547a = hVarB;
        Objects.toString(hVarB);
        List<K9.g> listB = this.f7547a.f10723b.b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            Long l = ((K9.g) it.next()).f10720d;
            if (l != null) {
                arrayList.add(l);
            }
        }
        this.f7548b = arrayList;
    }

    public static void d(p298o8.b bVar) {
        Set setR0;
        Object obj = null;
        List listA = bVar.a(null);
        p298o8.h hVar = (p298o8.h) p042bi.v.d0(listA);
        Iterator it = p042bi.s.F(listA).iterator();
        while (true) {
            ListIterator<T> listIterator = ((J.a) it).f36218a;
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object objPrevious = listIterator.previous();
            p298o8.h hVar2 = (p298o8.h) objPrevious;
            String str = hVar2.f67093a;
            if (!hVar2.equals(hVar) && !A.F(hVar2.f67093a, "Rev", false)) {
                obj = objPrevious;
                break;
            }
        }
        p298o8.h hVar3 = (p298o8.h) obj;
        if (hVar3 != null) {
            Iterable iterable = hVar3.f67094b;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : iterable) {
                if (obj2 instanceof p298o8.a.C0786a) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((p298o8.a.C0786a) it2.next()).f67058a);
            }
            setR0 = p042bi.v.R0(arrayList2);
        } else {
            setR0 = z.f36260a;
        }
        List<K9.g> listB = bVar.b();
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(listB, 10));
        for (K9.g gVar : listB) {
            boolean zContains = setR0.contains(gVar.f10717a);
            MediaEntity mediaEntityShallowCopy = gVar.f10721e.shallowCopy();
            Attributes attributes = mediaEntityShallowCopy.getAttributes();
            if (attributes != null) {
                attributes.setHasSparkle(zContains);
            }
            arrayList3.add(new K9.g(gVar.f10717a, gVar.f10718b, gVar.f10719c, gVar.f10720d, mediaEntityShallowCopy));
        }
    }

    public final void a(K9.j selectedEntities) {
        p298o8.a.C0786a c0786a;
        MediaEntity mediaEntity;
        kotlin.jvm.internal.l.g(selectedEntities, "selectedEntities");
        LinkedHashMap<String, ArrayList<String>> linkedHashMap = selectedEntities.f10732b;
        HashMap map = selectedEntities.f10734d;
        LinkedHashMap<String, K9.j.a> linkedHashMap2 = selectedEntities.f10733c;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<String, ArrayList<String>> entry : linkedHashMap.entrySet()) {
            String key = entry.getKey();
            ArrayList<String> value = entry.getValue();
            MediaApiResponse mediaApiResponse = (MediaApiResponse) map.get(key);
            if (mediaApiResponse != null) {
                this.f7547a.f10727f.put(key, mediaApiResponse);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                K9.j.a aVar = linkedHashMap2.get((String) it.next());
                if (aVar == null || (mediaEntity = aVar.f10735a) == null) {
                    c0786a = null;
                } else {
                    String id2 = mediaEntity.getId();
                    if (id2 == null && (id2 = mediaEntity.getId()) == null && (id2 = mediaEntity.getUniversalCloudLibraryId()) == null) {
                        Long persistentId = mediaEntity.getPersistentId();
                        id2 = persistentId != null ? persistentId.toString() : null;
                        if (id2 == null) {
                            mediaEntity.toString();
                            arrayList.add(mediaEntity);
                            c0786a = null;
                        }
                    }
                    String str = id2;
                    String string = UUID.randomUUID().toString();
                    kotlin.jvm.internal.l.f(string, "toString(...)");
                    String string2 = UUID.randomUUID().toString();
                    kotlin.jvm.internal.l.f(string2, "toString(...)");
                    K9.g gVar = new K9.g(string, string2, str, mediaEntity.getPersistentId(), mediaEntity);
                    this.f7547a.f10724c.put(str, gVar);
                    c0786a = new p298o8.a.C0786a(string, string2, gVar, o8.f.c.f67086a, null);
                }
                if (c0786a != null) {
                    arrayList3.add(c0786a);
                }
            }
            p042bi.s.D(arrayList3, arrayList2);
        }
        if (!arrayList2.isEmpty()) {
            b(new p298o8.h(C3.J.b(System.nanoTime(), "Rev"), arrayList2), null);
        }
        selectedEntities.b().a();
        arrayList.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(p298o8.h hVar, p064ci.c cVar) {
        p064ci.b bVarI = Bd.c.i();
        if (cVar != null && !cVar.isEmpty()) {
            bVarI.add(new o8.a.f(cVar));
        }
        bVarI.addAll(hVar.f67094b);
        p064ci.b bVarD = Bd.c.d(bVarI);
        if (bVarD.isEmpty()) {
            return;
        }
        this.f7547a.f10723b.e(new p298o8.h<>(hVar.f67093a, bVarD));
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = bVarD.listIterator(0);
        while (true) {
            p064ci.b.C0454b c0454b = (p064ci.b.C0454b) listIterator;
            if (!c0454b.hasNext()) {
                break;
            }
            Object next = c0454b.next();
            if (next instanceof p298o8.a.C0786a) {
                arrayList.add(next);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            K9.g gVar = (K9.g) ((p298o8.a.C0786a) it.next()).f67060c;
            if (!this.f7547a.f10725d.containsKey(gVar.f10719c)) {
                Long l = gVar.f10720d;
                if (l == null || l.longValue() <= 0) {
                    gVar.toString();
                } else {
                    this.f7547a.f10725d.put(gVar.f10719c, l);
                }
            }
        }
        this.f7547a.f10723b.size();
        this.f7547a.f10725d.size();
        d(this.f7547a.f10723b);
    }

    public final ArrayList c() {
        List<K9.g> listB = this.f7547a.f10723b.b();
        ArrayList arrayList = new ArrayList();
        for (K9.g gVar : listB) {
            Long lI = Gj.r.i(gVar.f10720d);
            if (lI == null) {
                MediaEntity mediaEntity = gVar.f10721e;
                String id2 = mediaEntity.getId();
                lI = Gj.r.i(id2 != null ? (Long) this.f7547a.f10725d.get(id2) : null);
                if (lI == null) {
                    mediaEntity.getId();
                    mediaEntity.getPersistentId();
                    String id3 = mediaEntity.getId();
                    if (id3 != null) {
                    }
                    lI = null;
                }
            }
            if (lI != null) {
                arrayList.add(lI);
            }
        }
        arrayList.size();
        return arrayList;
    }

    public final String e(String str) {
        return this.f7547a.f10723b.getMetadata().get(str);
    }

    public final void f(int i10, int i11) {
        p298o8.f fVar;
        p298o8.f position;
        K9.g gVarD = this.f7547a.f10723b.d(i10);
        if (gVarD == null) {
            throw new IllegalStateException("Attempt to move an item that no longer exists!");
        }
        if (i10 >= i11) {
            i11--;
        }
        if (i11 >= 0) {
            K9.g gVarD2 = this.f7547a.f10723b.d(i11);
            if (gVarD2 != null) {
                String strF = this.f7547a.f10723b.f(gVarD2.f10717a);
                if (strF == null) {
                    return;
                } else {
                    position = new o8.f.a(strF);
                }
            } else {
                fVar = o8.f.c.f67086a;
            }
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            p298o8.b<K9.g> bVar = this.f7547a.f10723b;
            String revisionId = "Rev" + System.nanoTime();
            kotlin.jvm.internal.l.g(revisionId, "revisionId");
            String str = gVarD.f10717a;
            kotlin.jvm.internal.l.g(position, "position");
            bVar.e(new p298o8.h<>(revisionId, Bd.c.l(new o8.a.c(str, string, position, null, null))));
        }
        fVar = o8.f.b.f67085a;
        position = fVar;
        String string2 = UUID.randomUUID().toString();
        kotlin.jvm.internal.l.f(string2, "toString(...)");
        p298o8.b<K9.g> bVar2 = this.f7547a.f10723b;
        String revisionId2 = "Rev" + System.nanoTime();
        kotlin.jvm.internal.l.g(revisionId2, "revisionId");
        String str2 = gVarD.f10717a;
        kotlin.jvm.internal.l.g(position, "position");
        bVar2.e(new p298o8.h<>(revisionId2, Bd.c.l(new o8.a.c(str2, string2, position, null, null))));
    }

    public final int g() {
        return this.f7547a.f10723b.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            K9.g gVarD = this.f7547a.f10723b.d(((Number) it.next()).intValue());
            o8.a.d dVar = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (gVarD != null) {
                dVar = new o8.a.d(14, (Object) (objArr2 == true ? 1 : 0), gVarD.f10717a, (String) (objArr == true ? 1 : 0));
            }
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f7547a.f10723b.e(new p298o8.h<>(C3.J.b(System.nanoTime(), "Rev"), arrayList));
    }

    public final void i(p064ci.c cVar) {
        if (cVar.isEmpty()) {
            return;
        }
        p298o8.b<K9.g> bVar = this.f7547a.f10723b;
        String revisionId = "Rev" + System.nanoTime();
        kotlin.jvm.internal.l.g(revisionId, "revisionId");
        bVar.e(new p298o8.h<>(revisionId, Bd.c.l(new o8.a.f(cVar))));
    }
}
