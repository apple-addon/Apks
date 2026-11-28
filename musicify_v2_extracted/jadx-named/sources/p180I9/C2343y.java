package p180I9;

import bi.C10058J;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10087z;
import ci.C10359b;
import ci.C10360c;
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
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p047C3.C0496J;
import p149Gj.C1708A;
import p149Gj.C1727r;
import p222K9.C3249f;
import p222K9.C3250g;
import p222K9.C3251h;
import p222K9.C3253j;
import p793o8.AbstractC21129a;
import p793o8.AbstractC21134f;
import p793o8.C21136h;
import p793o8.InterfaceC21130b;

/* JADX INFO: renamed from: I9.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C2343y {

    /* JADX INFO: renamed from: a */
    public C3251h f7627a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f7628b;

    public C2343y(MediaApiResponse mediaApiResponse, int i10) {
        mediaApiResponse = (i10 & 1) != 0 ? null : mediaApiResponse;
        C3249f.f10838a.getClass();
        C3251h c3251hM5101b = C3249f.m5101b(mediaApiResponse, null, false);
        this.f7627a = c3251hM5101b;
        Objects.toString(c3251hM5101b);
        List<C3250g> listMo27837b = this.f7627a.f10845b.mo27837b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo27837b.iterator();
        while (it.hasNext()) {
            Long l = ((C3250g) it.next()).f10842d;
            if (l != null) {
                arrayList.add(l);
            }
        }
        this.f7628b = arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static void m3702d(InterfaceC21130b interfaceC21130b) {
        Set setM14433R0;
        Object obj = null;
        List listMo27836a = interfaceC21130b.mo27836a(null);
        C21136h c21136h = (C21136h) C10083v.m14448d0(listMo27836a);
        Iterator it = C10080s.m14402F(listMo27836a).iterator();
        while (true) {
            ListIterator<T> listIterator = ((C10058J.a) it).f36779a;
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object objPrevious = listIterator.previous();
            C21136h c21136h2 = (C21136h) objPrevious;
            String str = c21136h2.f68767a;
            if (!c21136h2.equals(c21136h) && !C1708A.m2849F(c21136h2.f68767a, "Rev", false)) {
                obj = objPrevious;
                break;
            }
        }
        C21136h c21136h3 = (C21136h) obj;
        if (c21136h3 != null) {
            Iterable iterable = c21136h3.f68768b;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : iterable) {
                if (obj2 instanceof AbstractC21129a.a) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((AbstractC21129a.a) it2.next()).f68732a);
            }
            setM14433R0 = C10083v.m14433R0(arrayList2);
        } else {
            setM14433R0 = C10087z.f36821a;
        }
        List<C3250g> listMo27837b = interfaceC21130b.mo27837b();
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(listMo27837b, 10));
        for (C3250g c3250g : listMo27837b) {
            boolean zContains = setM14433R0.contains(c3250g.f10839a);
            MediaEntity mediaEntityShallowCopy = c3250g.f10843e.shallowCopy();
            Attributes attributes = mediaEntityShallowCopy.getAttributes();
            if (attributes != null) {
                attributes.setHasSparkle(zContains);
            }
            arrayList3.add(new C3250g(c3250g.f10839a, c3250g.f10840b, c3250g.f10841c, c3250g.f10842d, mediaEntityShallowCopy));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3703a(C3253j selectedEntities) {
        AbstractC21129a.a aVar;
        MediaEntity mediaEntity;
        C19981l.m26525g(selectedEntities, "selectedEntities");
        LinkedHashMap<String, ArrayList<String>> linkedHashMap = selectedEntities.f10854b;
        HashMap map = selectedEntities.f10856d;
        LinkedHashMap<String, C3253j.a> linkedHashMap2 = selectedEntities.f10855c;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<String, ArrayList<String>> entry : linkedHashMap.entrySet()) {
            String key = entry.getKey();
            ArrayList<String> value = entry.getValue();
            MediaApiResponse mediaApiResponse = (MediaApiResponse) map.get(key);
            if (mediaApiResponse != null) {
                this.f7627a.f10849f.put(key, mediaApiResponse);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                C3253j.a aVar2 = linkedHashMap2.get((String) it.next());
                if (aVar2 == null || (mediaEntity = aVar2.f10857a) == null) {
                    aVar = null;
                } else {
                    String id2 = mediaEntity.getId();
                    if (id2 == null && (id2 = mediaEntity.getId()) == null && (id2 = mediaEntity.getUniversalCloudLibraryId()) == null) {
                        Long persistentId = mediaEntity.getPersistentId();
                        id2 = persistentId != null ? persistentId.toString() : null;
                        if (id2 == null) {
                            mediaEntity.toString();
                            arrayList.add(mediaEntity);
                            aVar = null;
                        }
                    }
                    String str = id2;
                    String string = UUID.randomUUID().toString();
                    C19981l.m26524f(string, "toString(...)");
                    String string2 = UUID.randomUUID().toString();
                    C19981l.m26524f(string2, "toString(...)");
                    C3250g c3250g = new C3250g(string, string2, str, mediaEntity.getPersistentId(), mediaEntity);
                    this.f7627a.f10846c.put(str, c3250g);
                    aVar = new AbstractC21129a.a(string, string2, c3250g, AbstractC21134f.c.f68760a, null);
                }
                if (aVar != null) {
                    arrayList3.add(aVar);
                }
            }
            C10080s.m14400D(arrayList3, arrayList2);
        }
        if (!arrayList2.isEmpty()) {
            m3704b(new C21136h(C0496J.m865b(System.nanoTime(), "Rev"), arrayList2), null);
        }
        selectedEntities.m5106b().m5103a();
        arrayList.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m3704b(C21136h c21136h, C10360c c10360c) {
        C10359b c10359bM565i = C0354c.m565i();
        if (c10360c != null && !c10360c.isEmpty()) {
            c10359bM565i.add(new AbstractC21129a.f(c10360c));
        }
        c10359bM565i.addAll(c21136h.f68768b);
        C10359b c10359bM560d = C0354c.m560d(c10359bM565i);
        if (c10359bM560d.isEmpty()) {
            return;
        }
        this.f7627a.f10845b.mo27840e(new C21136h<>(c21136h.f68767a, c10359bM560d));
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = c10359bM560d.listIterator(0);
        while (true) {
            C10359b.b bVar = (C10359b.b) listIterator;
            if (!bVar.hasNext()) {
                break;
            }
            Object next = bVar.next();
            if (next instanceof AbstractC21129a.a) {
                arrayList.add(next);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C3250g c3250g = (C3250g) ((AbstractC21129a.a) it.next()).f68734c;
            if (!this.f7627a.f10847d.containsKey(c3250g.f10841c)) {
                Long l = c3250g.f10842d;
                if (l == null || l.longValue() <= 0) {
                    c3250g.toString();
                } else {
                    this.f7627a.f10847d.put(c3250g.f10841c, l);
                }
            }
        }
        this.f7627a.f10845b.size();
        this.f7627a.f10847d.size();
        m3702d(this.f7627a.f10845b);
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m3705c() {
        List<C3250g> listMo27837b = this.f7627a.f10845b.mo27837b();
        ArrayList arrayList = new ArrayList();
        for (C3250g c3250g : listMo27837b) {
            Long lM2959i = C1727r.m2959i(c3250g.f10842d);
            if (lM2959i == null) {
                MediaEntity mediaEntity = c3250g.f10843e;
                String id2 = mediaEntity.getId();
                lM2959i = C1727r.m2959i(id2 != null ? (Long) this.f7627a.f10847d.get(id2) : null);
                if (lM2959i == null) {
                    mediaEntity.getId();
                    mediaEntity.getPersistentId();
                    String id3 = mediaEntity.getId();
                    if (id3 != null) {
                    }
                    lM2959i = null;
                }
            }
            if (lM2959i != null) {
                arrayList.add(lM2959i);
            }
        }
        arrayList.size();
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final String m3706e(String str) {
        return this.f7627a.f10845b.getMetadata().get(str);
    }

    /* JADX INFO: renamed from: f */
    public final void m3707f(int i10, int i11) {
        AbstractC21134f abstractC21134f;
        AbstractC21134f position;
        C3250g c3250gMo27839d = this.f7627a.f10845b.mo27839d(i10);
        if (c3250gMo27839d == null) {
            throw new IllegalStateException("Attempt to move an item that no longer exists!");
        }
        if (i10 >= i11) {
            i11--;
        }
        if (i11 >= 0) {
            C3250g c3250gMo27839d2 = this.f7627a.f10845b.mo27839d(i11);
            if (c3250gMo27839d2 != null) {
                String strMo27841f = this.f7627a.f10845b.mo27841f(c3250gMo27839d2.f10839a);
                if (strMo27841f == null) {
                    return;
                } else {
                    position = new AbstractC21134f.a(strMo27841f);
                }
            } else {
                abstractC21134f = AbstractC21134f.c.f68760a;
            }
            String string = UUID.randomUUID().toString();
            C19981l.m26524f(string, "toString(...)");
            InterfaceC21130b<C3250g> interfaceC21130b = this.f7627a.f10845b;
            String revisionId = "Rev" + System.nanoTime();
            C19981l.m26525g(revisionId, "revisionId");
            String str = c3250gMo27839d.f10839a;
            C19981l.m26525g(position, "position");
            interfaceC21130b.mo27840e(new C21136h<>(revisionId, C0354c.m568l(new AbstractC21129a.c(str, string, position, null, null))));
        }
        abstractC21134f = AbstractC21134f.b.f68759a;
        position = abstractC21134f;
        String string2 = UUID.randomUUID().toString();
        C19981l.m26524f(string2, "toString(...)");
        InterfaceC21130b<C3250g> interfaceC21130b2 = this.f7627a.f10845b;
        String revisionId2 = "Rev" + System.nanoTime();
        C19981l.m26525g(revisionId2, "revisionId");
        String str2 = c3250gMo27839d.f10839a;
        C19981l.m26525g(position, "position");
        interfaceC21130b2.mo27840e(new C21136h<>(revisionId2, C0354c.m568l(new AbstractC21129a.c(str2, string2, position, null, null))));
    }

    /* JADX INFO: renamed from: g */
    public final int m3708g() {
        return this.f7627a.f10845b.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final void m3709h(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C3250g c3250gMo27839d = this.f7627a.f10845b.mo27839d(((Number) it.next()).intValue());
            AbstractC21129a.d dVar = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (c3250gMo27839d != null) {
                dVar = new AbstractC21129a.d(14, (Object) (objArr2 == true ? 1 : 0), c3250gMo27839d.f10839a, (String) (objArr == true ? 1 : 0));
            }
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f7627a.f10845b.mo27840e(new C21136h<>(C0496J.m865b(System.nanoTime(), "Rev"), arrayList));
    }

    /* JADX INFO: renamed from: i */
    public final void m3710i(C10360c c10360c) {
        if (c10360c.isEmpty()) {
            return;
        }
        InterfaceC21130b<C3250g> interfaceC21130b = this.f7627a.f10845b;
        String revisionId = "Rev" + System.nanoTime();
        C19981l.m26525g(revisionId, "revisionId");
        interfaceC21130b.mo27840e(new C21136h<>(revisionId, C0354c.m568l(new AbstractC21129a.f(c10360c))));
    }
}
