package p793o8;

import ai.C8537n;
import bi.C10073l;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: renamed from: o8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21133e<T> implements InterfaceC21130b<T> {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f68749a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f68750b;

    /* JADX INFO: renamed from: c */
    public long f68751c = 0;

    /* JADX INFO: renamed from: d */
    public final ArrayList f68752d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f68753e;

    /* JADX INFO: renamed from: f */
    public final int f68754f;

    /* JADX INFO: renamed from: g */
    public int f68755g;

    /* JADX INFO: renamed from: h */
    public ArrayList f68756h;

    /* JADX INFO: renamed from: i */
    public ArrayList f68757i;

    public C21133e(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList, ArrayList arrayList2, int i10) {
        this.f68749a = linkedHashMap;
        this.f68750b = linkedHashMap2;
        this.f68752d = arrayList;
        this.f68753e = arrayList2;
        this.f68754f = i10;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: a */
    public final List<C21136h<T>> mo27836a(String str) {
        int iNextIndex;
        ArrayList arrayList = this.f68752d;
        if (str == null) {
            return C10083v.m14426M0(arrayList);
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (listIterator.hasPrevious()) {
            if (C19981l.m26521c(((C21136h) listIterator.previous()).f68767a, str)) {
                iNextIndex = listIterator.nextIndex();
                return iNextIndex == -1 ? C10085x.f36819a : C10083v.m14426M0(arrayList.subList(iNextIndex + 1, arrayList.size()));
            }
        }
        iNextIndex = -1;
        if (iNextIndex == -1) {
        }
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: b */
    public final List<T> mo27837b() {
        ArrayList arrayList = this.f68757i;
        if (arrayList != null) {
            return arrayList;
        }
        m27849n();
        ArrayList arrayList2 = this.f68757i;
        C19981l.m26522d(arrayList2);
        return arrayList2;
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: c */
    public final boolean mo27838c() {
        return !this.f68752d.isEmpty() && this.f68755g < this.f68754f;
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: d */
    public final T mo27839d(int i10) {
        ArrayList arrayList = this.f68757i;
        if (arrayList == null) {
            m27849n();
            arrayList = this.f68757i;
            C19981l.m26522d(arrayList);
        }
        if (i10 < 0 || i10 >= arrayList.size()) {
            return null;
        }
        return (T) arrayList.get(i10);
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: e */
    public final void mo27840e(C21136h<T> c21136h) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC21129a<T>> it = c21136h.f68768b.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(m27846k(it.next()));
            } catch (Exception e10) {
                Iterator it2 = C10083v.m14468x0(arrayList).iterator();
                while (it2.hasNext()) {
                    m27846k(((AbstractC21129a) it2.next()).mo27835a());
                }
                throw e10;
            }
        }
        this.f68752d.add(new C21136h(c21136h.f68767a, arrayList));
        this.f68755g = 0;
        this.f68753e.clear();
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: f */
    public final String mo27841f(String str) {
        return (String) this.f68750b.get(str);
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: g */
    public final boolean mo27842g() {
        return !this.f68753e.isEmpty();
    }

    @Override // p793o8.InterfaceC21130b
    public final Map<String, String> getMetadata() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = this.f68752d.iterator();
        while (it.hasNext()) {
            for (AbstractC21129a<T> abstractC21129a : ((C21136h) it.next()).f68768b) {
                if (abstractC21129a instanceof AbstractC21129a.f) {
                    linkedHashMap.putAll(((AbstractC21129a.f) abstractC21129a).f68748a);
                }
            }
        }
        return linkedHashMap;
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: h */
    public final void mo27843h() {
        ArrayList arrayList = this.f68753e;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("Nothing to redo");
        }
        C21136h c21136h = (C21136h) arrayList.remove(C10076o.m14389s(arrayList));
        ArrayList arrayList2 = new ArrayList();
        Iterator<AbstractC21129a<T>> it = c21136h.f68768b.iterator();
        while (it.hasNext()) {
            arrayList2.add(m27846k(it.next().mo27835a()));
        }
        this.f68752d.add(new C21136h(c21136h.f68767a, arrayList2));
        this.f68755g--;
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: i */
    public final void mo27844i() {
        if (!mo27838c()) {
            throw new IllegalStateException("Nothing to undo");
        }
        ArrayList arrayList = this.f68752d;
        C21136h c21136h = (C21136h) arrayList.remove(C10076o.m14389s(arrayList));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = C10083v.m14468x0(c21136h.f68768b).iterator();
        while (it.hasNext()) {
            arrayList2.add(0, m27846k(((AbstractC21129a) it.next()).mo27835a()));
        }
        this.f68753e.add(new C21136h(c21136h.f68767a, arrayList2));
        this.f68755g++;
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC21129a.a m27845j(AbstractC21129a.a aVar) {
        String str;
        String str2 = aVar.f68732a;
        LinkedHashMap linkedHashMap = this.f68750b;
        boolean zContainsKey = linkedHashMap.containsKey(str2);
        String id2 = aVar.f68732a;
        if (zContainsKey) {
            throw new IllegalArgumentException(C1364j.m2297c("ID '", id2, "' already exists").toString());
        }
        AbstractC21134f position = aVar.f68735d;
        String strM27850o = m27850o(position);
        if (strM27850o != null) {
            Object obj = linkedHashMap.get(strM27850o);
            C19981l.m26522d(obj);
            str = (String) obj;
        } else {
            str = null;
        }
        String str3 = str;
        long j10 = this.f68751c + 1;
        C19981l.m26525g(id2, "id");
        String positionUUID = aVar.f68733b;
        C19981l.m26525g(positionUUID, "positionUUID");
        this.f68749a.put(positionUUID, new C21135g(id2, positionUUID, aVar.f68734c, str3, false, j10));
        linkedHashMap.put(id2, positionUUID);
        this.f68751c = j10;
        ArrayList arrayList = this.f68756h;
        if (arrayList != null) {
            int iIndexOf = strM27850o != null ? arrayList.indexOf(strM27850o) + 1 : 0;
            arrayList.add(iIndexOf, id2);
            ArrayList arrayList2 = this.f68757i;
            if (arrayList2 != null) {
                arrayList2.add(iIndexOf, aVar.f68734c);
            }
        }
        C19981l.m26525g(position, "position");
        return new AbstractC21129a.a(id2, positionUUID, aVar.f68734c, position, positionUUID);
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC21129a<T> m27846k(AbstractC21129a<T> abstractC21129a) {
        String str;
        String str2;
        if (abstractC21129a instanceof AbstractC21129a.a) {
            return m27845j((AbstractC21129a.a) abstractC21129a);
        }
        if (abstractC21129a instanceof AbstractC21129a.d) {
            return m27847l((AbstractC21129a.d) abstractC21129a);
        }
        if (!(abstractC21129a instanceof AbstractC21129a.c)) {
            if (abstractC21129a instanceof AbstractC21129a.e) {
                AbstractC21129a.e eVar = (AbstractC21129a.e) abstractC21129a;
                ArrayList arrayListM27848m = m27848m();
                ArrayList arrayList = new ArrayList();
                Iterator it = C10083v.m14468x0(arrayListM27848m).iterator();
                while (it.hasNext()) {
                    String str3 = null;
                    arrayList.add(0, m27847l(new AbstractC21129a.d(14, str3, (String) it.next(), str3)));
                }
                eVar.getClass();
                return new AbstractC21129a.e(arrayList);
            }
            if (!(abstractC21129a instanceof AbstractC21129a.b)) {
                if (abstractC21129a instanceof AbstractC21129a.f) {
                    return abstractC21129a;
                }
                throw new C8537n();
            }
            AbstractC21129a.b bVar = (AbstractC21129a.b) abstractC21129a;
            Iterator<AbstractC21129a.d<T>> it2 = bVar.f68737a.iterator();
            while (it2.hasNext()) {
                m27845j((AbstractC21129a.a) it2.next().mo27835a());
            }
            return bVar;
        }
        AbstractC21129a.c cVar = (AbstractC21129a.c) abstractC21129a;
        String str4 = cVar.f68738a;
        LinkedHashMap linkedHashMap = this.f68750b;
        String str5 = (String) linkedHashMap.get(str4);
        String id2 = cVar.f68738a;
        if (str5 == null) {
            throw new IllegalArgumentException(C1364j.m2297c("ID '", id2, "' does not exist"));
        }
        LinkedHashMap linkedHashMap2 = this.f68749a;
        C21135g c21135g = (C21135g) linkedHashMap2.get(str5);
        if (c21135g == null) {
            throw new IllegalArgumentException(C1364j.m2297c("ID '", id2, "' does not exist"));
        }
        if (c21135g.f68765e) {
            throw new IllegalArgumentException(C1364j.m2297c("ID '", id2, "' does not exist").toString());
        }
        ArrayList arrayListM27848m2 = m27848m();
        int iIndexOf = arrayListM27848m2.indexOf(c21135g.f68761a);
        String str6 = iIndexOf > 0 ? (String) arrayListM27848m2.get(iIndexOf - 1) : null;
        if (str6 != null) {
            Object obj = linkedHashMap.get(str6);
            C19981l.m26522d(obj);
            str = (String) obj;
        } else {
            str = null;
        }
        AbstractC21134f position = cVar.f68740c;
        String strM27850o = m27850o(position);
        if (strM27850o == null) {
            str2 = null;
        } else {
            if (strM27850o.equals(id2)) {
                throw new IllegalArgumentException("Cannot move an item after itself");
            }
            Object obj2 = linkedHashMap.get(strM27850o);
            C19981l.m26522d(obj2);
            str2 = (String) obj2;
        }
        long j10 = this.f68751c + 1;
        for (Map.Entry entry : C10083v.m14426M0(linkedHashMap2.entrySet())) {
            String str7 = (String) entry.getKey();
            C21135g c21135g2 = (C21135g) entry.getValue();
            if (!C19981l.m26521c(str7, str5) && C19981l.m26521c(c21135g2.f68764d, str5)) {
                linkedHashMap2.put(str7, C21135g.m27851a(c21135g2, null, c21135g.f68764d, 0L, 55));
            }
        }
        linkedHashMap2.remove(str5);
        String str8 = cVar.f68739b;
        linkedHashMap2.put(str8, C21135g.m27851a(c21135g, str8, str2, j10, 21));
        String newPositionUUID = cVar.f68739b;
        linkedHashMap.put(id2, newPositionUUID);
        this.f68751c = j10;
        this.f68756h = null;
        this.f68757i = null;
        String previousPositionUUID = c21135g.f68762b;
        C19981l.m26525g(previousPositionUUID, "previousPositionUUID");
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(newPositionUUID, "newPositionUUID");
        C19981l.m26525g(position, "position");
        return new AbstractC21129a.c(id2, newPositionUUID, position, previousPositionUUID, str);
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC21129a.d m27847l(AbstractC21129a.d dVar) {
        int iIndexOf;
        String str = dVar.f68743a;
        LinkedHashMap linkedHashMap = this.f68750b;
        String str2 = (String) linkedHashMap.get(str);
        String id2 = dVar.f68743a;
        if (str2 == null) {
            throw new IllegalArgumentException(C1364j.m2297c("ID '", id2, "' does not exist"));
        }
        LinkedHashMap linkedHashMap2 = this.f68749a;
        C21135g c21135g = (C21135g) linkedHashMap2.get(str2);
        if (c21135g == null) {
            throw new IllegalArgumentException(C1364j.m2297c("ID '", id2, "' does not exist"));
        }
        if (c21135g.f68765e) {
            throw new IllegalArgumentException(C1364j.m2297c("ID '", id2, "' does not exist").toString());
        }
        ArrayList arrayListM27848m = m27848m();
        int iIndexOf2 = arrayListM27848m.indexOf(c21135g.f68761a);
        String str3 = null;
        String str4 = iIndexOf2 > 0 ? (String) arrayListM27848m.get(iIndexOf2 - 1) : null;
        if (str4 != null) {
            Object obj = linkedHashMap.get(str4);
            C19981l.m26522d(obj);
            str3 = (String) obj;
        }
        linkedHashMap2.put(str2, C21135g.m27851a(c21135g, null, null, 0L, 47));
        linkedHashMap.remove(id2);
        ArrayList arrayList = this.f68756h;
        if (arrayList != null && (iIndexOf = arrayList.indexOf(id2)) >= 0) {
            arrayList.remove(iIndexOf);
            ArrayList arrayList2 = this.f68757i;
            if (arrayList2 != null) {
                arrayList2.remove(iIndexOf);
            }
        }
        String positionUUID = c21135g.f68762b;
        C19981l.m26525g(positionUUID, "positionUUID");
        C19981l.m26525g(id2, "id");
        return new AbstractC21129a.d(id2, c21135g.f68763c, positionUUID, str3);
    }

    /* JADX INFO: renamed from: m */
    public final ArrayList m27848m() {
        ArrayList arrayList = this.f68756h;
        if (arrayList != null) {
            return arrayList;
        }
        m27849n();
        ArrayList arrayList2 = this.f68756h;
        C19981l.m26522d(arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: n */
    public final void m27849n() {
        if (this.f68756h != null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f68749a;
        Collection collectionValues = linkedHashMap.values();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (T t9 : collectionValues) {
            String str = ((C21135g) t9).f68764d;
            Object arrayList = linkedHashMap2.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap2.put(str, arrayList);
            }
            ((List) arrayList).add(t9);
        }
        ArrayList arrayList2 = new ArrayList();
        C10073l c10073l = new C10073l();
        List list = (List) linkedHashMap2.get(null);
        Collection collectionM14418E0 = list != null ? C10083v.m14418E0(list, new C21131c()) : C10085x.f36819a;
        if (!collectionM14418E0.isEmpty()) {
            c10073l.addLast(collectionM14418E0);
        }
        while (!c10073l.isEmpty()) {
            List list2 = (List) c10073l.removeLast();
            C21135g c21135g = (C21135g) C10083v.m14446b0(list2);
            if (list2.size() > 1) {
                c10073l.addLast(list2.subList(1, list2.size()));
            }
            arrayList2.add(c21135g.f68762b);
            List list3 = (List) linkedHashMap2.get(c21135g.f68762b);
            List listM14418E0 = list3 != null ? C10083v.m14418E0(list3, new C21132d()) : null;
            List list4 = listM14418E0;
            if (list4 != null && !list4.isEmpty()) {
                c10073l.addLast(listM14418E0);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C21135g c21135g2 = (C21135g) linkedHashMap.get((String) it.next());
            if (c21135g2 != null) {
                arrayList3.add(c21135g2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (!((C21135g) obj).f68765e) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList(C10077p.m14397A(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(((C21135g) it2.next()).f68761a);
        }
        this.f68756h = C10083v.m14428O0(arrayList5);
        ArrayList arrayList6 = new ArrayList(C10077p.m14397A(arrayList4, 10));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList6.add(((C21135g) it3.next()).f68763c);
        }
        this.f68757i = C10083v.m14428O0(arrayList6);
    }

    /* JADX INFO: renamed from: o */
    public final String m27850o(AbstractC21134f abstractC21134f) {
        if (abstractC21134f instanceof AbstractC21134f.b) {
            return null;
        }
        if (abstractC21134f instanceof AbstractC21134f.c) {
            return (String) C10083v.m14457m0(m27848m());
        }
        if (!(abstractC21134f instanceof AbstractC21134f.a)) {
            throw new C8537n();
        }
        AbstractC21134f.a aVar = (AbstractC21134f.a) abstractC21134f;
        C21135g c21135g = (C21135g) this.f68749a.get(aVar.f68758a);
        String str = aVar.f68758a;
        if (c21135g == null) {
            throw new IllegalArgumentException(C1364j.m2297c("positionUUID '", str, "' does not exist"));
        }
        if (c21135g.f68765e) {
            throw new IllegalArgumentException(C1364j.m2297c("positionUUID '", str, "' references a removed item").toString());
        }
        return c21135g.f68761a;
    }

    @Override // p793o8.InterfaceC21130b
    public final int size() {
        Collection collectionValues = this.f68749a.values();
        int i10 = 0;
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return 0;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            if (!((C21135g) it.next()).f68765e && (i10 = i10 + 1) < 0) {
                C10076o.m14395y();
                throw null;
            }
        }
        return i10;
    }

    public final String toString() {
        return "OrderedList(ids=" + m27848m() + ", size=" + size() + ")";
    }
}
