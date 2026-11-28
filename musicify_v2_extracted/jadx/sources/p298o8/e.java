package p298o8;

import F9.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.C3148l;
import p042bi.o;
import p042bi.p;
import p042bi.v;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e<T> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f67075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f67076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f67077c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f67078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f67079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f67080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f67081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f67082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f67083i;

    public e(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList, ArrayList arrayList2, int i10) {
        this.f67075a = linkedHashMap;
        this.f67076b = linkedHashMap2;
        this.f67078d = arrayList;
        this.f67079e = arrayList2;
        this.f67080f = i10;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    @Override // p298o8.b
    public final List<h<T>> a(String str) {
        int iNextIndex;
        ArrayList arrayList = this.f67078d;
        if (str == null) {
            return v.M0(arrayList);
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (listIterator.hasPrevious()) {
            if (l.c(((h) listIterator.previous()).f67093a, str)) {
                iNextIndex = listIterator.nextIndex();
                return iNextIndex == -1 ? x.f36258a : v.M0(arrayList.subList(iNextIndex + 1, arrayList.size()));
            }
        }
        iNextIndex = -1;
        if (iNextIndex == -1) {
        }
    }

    @Override // p298o8.b
    public final List<T> b() {
        ArrayList arrayList = this.f67083i;
        if (arrayList != null) {
            return arrayList;
        }
        n();
        ArrayList arrayList2 = this.f67083i;
        l.d(arrayList2);
        return arrayList2;
    }

    @Override // p298o8.b
    public final boolean c() {
        return !this.f67078d.isEmpty() && this.f67081g < this.f67080f;
    }

    @Override // p298o8.b
    public final T d(int i10) {
        ArrayList arrayList = this.f67083i;
        if (arrayList == null) {
            n();
            arrayList = this.f67083i;
            l.d(arrayList);
        }
        if (i10 < 0 || i10 >= arrayList.size()) {
            return null;
        }
        return (T) arrayList.get(i10);
    }

    @Override // p298o8.b
    public final void e(h<T> hVar) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator<a<T>> it = hVar.f67094b.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(k(it.next()));
            } catch (Exception e10) {
                Iterator it2 = v.x0(arrayList).iterator();
                while (it2.hasNext()) {
                    k(((a) it2.next()).a());
                }
                throw e10;
            }
        }
        this.f67078d.add(new h(hVar.f67093a, arrayList));
        this.f67081g = 0;
        this.f67079e.clear();
    }

    @Override // p298o8.b
    public final String f(String str) {
        return (String) this.f67076b.get(str);
    }

    @Override // p298o8.b
    public final boolean g() {
        return !this.f67079e.isEmpty();
    }

    @Override // p298o8.b
    public final Map<String, String> getMetadata() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = this.f67078d.iterator();
        while (it.hasNext()) {
            for (a<T> aVar : ((h) it.next()).f67094b) {
                if (aVar instanceof a.f) {
                    linkedHashMap.putAll(((a.f) aVar).f67074a);
                }
            }
        }
        return linkedHashMap;
    }

    @Override // p298o8.b
    public final void h() {
        ArrayList arrayList = this.f67079e;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("Nothing to redo");
        }
        h hVar = (h) arrayList.remove(o.s(arrayList));
        ArrayList arrayList2 = new ArrayList();
        Iterator<a<T>> it = hVar.f67094b.iterator();
        while (it.hasNext()) {
            arrayList2.add(k(it.next().a()));
        }
        this.f67078d.add(new h(hVar.f67093a, arrayList2));
        this.f67081g--;
    }

    @Override // p298o8.b
    public final void i() {
        if (!c()) {
            throw new IllegalStateException("Nothing to undo");
        }
        ArrayList arrayList = this.f67078d;
        h hVar = (h) arrayList.remove(o.s(arrayList));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = v.x0(hVar.f67094b).iterator();
        while (it.hasNext()) {
            arrayList2.add(0, k(((a) it.next()).a()));
        }
        this.f67079e.add(new h(hVar.f67093a, arrayList2));
        this.f67081g++;
    }

    public final a.C0786a j(a.C0786a c0786a) {
        String str;
        String str2 = c0786a.f67058a;
        LinkedHashMap linkedHashMap = this.f67076b;
        boolean zContainsKey = linkedHashMap.containsKey(str2);
        String id2 = c0786a.f67058a;
        if (zContainsKey) {
            throw new IllegalArgumentException(j.c("ID '", id2, "' already exists").toString());
        }
        f position = c0786a.f67061d;
        String strO = o(position);
        if (strO != null) {
            Object obj = linkedHashMap.get(strO);
            l.d(obj);
            str = (String) obj;
        } else {
            str = null;
        }
        String str3 = str;
        long j10 = this.f67077c + 1;
        l.g(id2, "id");
        String positionUUID = c0786a.f67059b;
        l.g(positionUUID, "positionUUID");
        this.f67075a.put(positionUUID, new g(id2, positionUUID, c0786a.f67060c, str3, false, j10));
        linkedHashMap.put(id2, positionUUID);
        this.f67077c = j10;
        ArrayList arrayList = this.f67082h;
        if (arrayList != null) {
            int iIndexOf = strO != null ? arrayList.indexOf(strO) + 1 : 0;
            arrayList.add(iIndexOf, id2);
            ArrayList arrayList2 = this.f67083i;
            if (arrayList2 != null) {
                arrayList2.add(iIndexOf, c0786a.f67060c);
            }
        }
        l.g(position, "position");
        return new a.C0786a(id2, positionUUID, c0786a.f67060c, position, positionUUID);
    }

    public final a<T> k(a<T> aVar) {
        String str;
        String str2;
        if (aVar instanceof a.C0786a) {
            return j((a.C0786a) aVar);
        }
        if (aVar instanceof a.d) {
            return l((a.d) aVar);
        }
        if (!(aVar instanceof a.c)) {
            if (aVar instanceof a.e) {
                a.e eVar = (a.e) aVar;
                ArrayList arrayListM = m();
                ArrayList arrayList = new ArrayList();
                Iterator it = v.x0(arrayListM).iterator();
                while (it.hasNext()) {
                    String str3 = null;
                    arrayList.add(0, l(new a.d(14, str3, (String) it.next(), str3)));
                }
                eVar.getClass();
                return new a.e(arrayList);
            }
            if (!(aVar instanceof a.b)) {
                if (aVar instanceof a.f) {
                    return aVar;
                }
                throw new n();
            }
            a.b bVar = (a.b) aVar;
            Iterator<a.d<T>> it2 = bVar.f67063a.iterator();
            while (it2.hasNext()) {
                j((a.C0786a) it2.next().a());
            }
            return bVar;
        }
        a.c cVar = (a.c) aVar;
        String str4 = cVar.f67064a;
        LinkedHashMap linkedHashMap = this.f67076b;
        String str5 = (String) linkedHashMap.get(str4);
        String id2 = cVar.f67064a;
        if (str5 == null) {
            throw new IllegalArgumentException(j.c("ID '", id2, "' does not exist"));
        }
        LinkedHashMap linkedHashMap2 = this.f67075a;
        g gVar = (g) linkedHashMap2.get(str5);
        if (gVar == null) {
            throw new IllegalArgumentException(j.c("ID '", id2, "' does not exist"));
        }
        if (gVar.f67091e) {
            throw new IllegalArgumentException(j.c("ID '", id2, "' does not exist").toString());
        }
        ArrayList arrayListM2 = m();
        int iIndexOf = arrayListM2.indexOf(gVar.f67087a);
        String str6 = iIndexOf > 0 ? (String) arrayListM2.get(iIndexOf - 1) : null;
        if (str6 != null) {
            Object obj = linkedHashMap.get(str6);
            l.d(obj);
            str = (String) obj;
        } else {
            str = null;
        }
        f position = cVar.f67066c;
        String strO = o(position);
        if (strO == null) {
            str2 = null;
        } else {
            if (strO.equals(id2)) {
                throw new IllegalArgumentException("Cannot move an item after itself");
            }
            Object obj2 = linkedHashMap.get(strO);
            l.d(obj2);
            str2 = (String) obj2;
        }
        long j10 = this.f67077c + 1;
        for (Map.Entry entry : v.M0(linkedHashMap2.entrySet())) {
            String str7 = (String) entry.getKey();
            g gVar2 = (g) entry.getValue();
            if (!l.c(str7, str5) && l.c(gVar2.f67090d, str5)) {
                linkedHashMap2.put(str7, g.a(gVar2, null, gVar.f67090d, 0L, 55));
            }
        }
        linkedHashMap2.remove(str5);
        String str8 = cVar.f67065b;
        linkedHashMap2.put(str8, g.a(gVar, str8, str2, j10, 21));
        String newPositionUUID = cVar.f67065b;
        linkedHashMap.put(id2, newPositionUUID);
        this.f67077c = j10;
        this.f67082h = null;
        this.f67083i = null;
        String previousPositionUUID = gVar.f67088b;
        l.g(previousPositionUUID, "previousPositionUUID");
        l.g(id2, "id");
        l.g(newPositionUUID, "newPositionUUID");
        l.g(position, "position");
        return new a.c(id2, newPositionUUID, position, previousPositionUUID, str);
    }

    public final a.d l(a.d dVar) {
        int iIndexOf;
        String str = dVar.f67069a;
        LinkedHashMap linkedHashMap = this.f67076b;
        String str2 = (String) linkedHashMap.get(str);
        String id2 = dVar.f67069a;
        if (str2 == null) {
            throw new IllegalArgumentException(j.c("ID '", id2, "' does not exist"));
        }
        LinkedHashMap linkedHashMap2 = this.f67075a;
        g gVar = (g) linkedHashMap2.get(str2);
        if (gVar == null) {
            throw new IllegalArgumentException(j.c("ID '", id2, "' does not exist"));
        }
        if (gVar.f67091e) {
            throw new IllegalArgumentException(j.c("ID '", id2, "' does not exist").toString());
        }
        ArrayList arrayListM = m();
        int iIndexOf2 = arrayListM.indexOf(gVar.f67087a);
        String str3 = null;
        String str4 = iIndexOf2 > 0 ? (String) arrayListM.get(iIndexOf2 - 1) : null;
        if (str4 != null) {
            Object obj = linkedHashMap.get(str4);
            l.d(obj);
            str3 = (String) obj;
        }
        linkedHashMap2.put(str2, g.a(gVar, null, null, 0L, 47));
        linkedHashMap.remove(id2);
        ArrayList arrayList = this.f67082h;
        if (arrayList != null && (iIndexOf = arrayList.indexOf(id2)) >= 0) {
            arrayList.remove(iIndexOf);
            ArrayList arrayList2 = this.f67083i;
            if (arrayList2 != null) {
                arrayList2.remove(iIndexOf);
            }
        }
        String positionUUID = gVar.f67088b;
        l.g(positionUUID, "positionUUID");
        l.g(id2, "id");
        return new a.d(id2, gVar.f67089c, positionUUID, str3);
    }

    public final ArrayList m() {
        ArrayList arrayList = this.f67082h;
        if (arrayList != null) {
            return arrayList;
        }
        n();
        ArrayList arrayList2 = this.f67082h;
        l.d(arrayList2);
        return arrayList2;
    }

    public final void n() {
        if (this.f67082h != null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f67075a;
        Collection collectionValues = linkedHashMap.values();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (T t9 : collectionValues) {
            String str = ((g) t9).f67090d;
            Object arrayList = linkedHashMap2.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap2.put(str, arrayList);
            }
            ((List) arrayList).add(t9);
        }
        ArrayList arrayList2 = new ArrayList();
        C3148l c3148l = new C3148l();
        List list = (List) linkedHashMap2.get(null);
        Collection collectionE0 = list != null ? v.E0(list, new c()) : x.f36258a;
        if (!collectionE0.isEmpty()) {
            c3148l.addLast(collectionE0);
        }
        while (!c3148l.isEmpty()) {
            List list2 = (List) c3148l.removeLast();
            g gVar = (g) v.b0(list2);
            if (list2.size() > 1) {
                c3148l.addLast(list2.subList(1, list2.size()));
            }
            arrayList2.add(gVar.f67088b);
            List list3 = (List) linkedHashMap2.get(gVar.f67088b);
            List listE0 = list3 != null ? v.E0(list3, new d()) : null;
            List list4 = listE0;
            if (list4 != null && !list4.isEmpty()) {
                c3148l.addLast(listE0);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            g gVar2 = (g) linkedHashMap.get((String) it.next());
            if (gVar2 != null) {
                arrayList3.add(gVar2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (!((g) obj).f67091e) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList(p.A(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(((g) it2.next()).f67087a);
        }
        this.f67082h = v.O0(arrayList5);
        ArrayList arrayList6 = new ArrayList(p.A(arrayList4, 10));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList6.add(((g) it3.next()).f67089c);
        }
        this.f67083i = v.O0(arrayList6);
    }

    public final String o(f fVar) {
        if (fVar instanceof f.b) {
            return null;
        }
        if (fVar instanceof f.c) {
            return (String) v.m0(m());
        }
        if (!(fVar instanceof f.a)) {
            throw new n();
        }
        f.a aVar = (f.a) fVar;
        g gVar = (g) this.f67075a.get(aVar.f67084a);
        String str = aVar.f67084a;
        if (gVar == null) {
            throw new IllegalArgumentException(j.c("positionUUID '", str, "' does not exist"));
        }
        if (gVar.f67091e) {
            throw new IllegalArgumentException(j.c("positionUUID '", str, "' references a removed item").toString());
        }
        return gVar.f67087a;
    }

    @Override // p298o8.b
    public final int size() {
        Collection collectionValues = this.f67075a.values();
        int i10 = 0;
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return 0;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            if (!((g) it.next()).f67091e && (i10 = i10 + 1) < 0) {
                o.y();
                throw null;
            }
        }
        return i10;
    }

    public final String toString() {
        return "OrderedList(ids=" + m() + ", size=" + size() + ")";
    }
}
