package K9;

import I.W;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.G;
import p042bi.H;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ee.f f10731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap<String, ArrayList<String>> f10732b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap<String, a> f10733c = new LinkedHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f10734d = new HashMap();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaEntity f10735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f10738d;

        public a(MediaEntity mediaEntity, long j10, int i10, int i11) {
            this.f10735a = mediaEntity;
            this.f10736b = j10;
            this.f10737c = i10;
            this.f10738d = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f10735a, aVar.f10735a) && this.f10736b == aVar.f10736b && this.f10737c == aVar.f10737c && this.f10738d == aVar.f10738d;
        }

        public final int hashCode() {
            MediaEntity mediaEntity = this.f10735a;
            return Integer.hashCode(this.f10738d) + W.a(this.f10737c, F9.h.b((mediaEntity == null ? 0 : mediaEntity.hashCode()) * 31, 31, this.f10736b), 31);
        }

        public final String toString() {
            return "SelectedItem(entity=" + this.f10735a + ", persistentId=" + this.f10736b + ", insertIndex=" + this.f10737c + ", refCount=" + this.f10738d + ")";
        }
    }

    public j(Ee.f fVar) {
        this.f10731a = fVar;
    }

    public final void a() {
        this.f10732b.clear();
        this.f10733c.clear();
        this.f10734d.clear();
    }

    public final i b() {
        c cVar = new c(0);
        LinkedHashMap<String, a> linkedHashMap = this.f10733c;
        Set<Map.Entry<String, a>> setEntrySet = linkedHashMap.entrySet();
        l.f(setEntrySet, "<get-entries>(...)");
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (((a) ((Map.Entry) obj).getValue()).f10737c != -1) {
                arrayList.add(obj);
            }
        }
        int iN = G.n(p.A(arrayList, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iN);
        for (Map.Entry entry : arrayList) {
            Pair pair = new Pair(entry.getKey(), Integer.valueOf(((a) entry.getValue()).f10737c));
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
        LinkedHashMap<String, ArrayList<String>> linkedHashMap3 = this.f10732b;
        linkedHashMap3.values().size();
        linkedHashMap2.size();
        Collection<ArrayList<String>> collectionValues = linkedHashMap3.values();
        l.f(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ArrayList<String> arrayList2 = (ArrayList) it.next();
            l.d(arrayList2);
            for (String id2 : arrayList2) {
                Integer num = (Integer) linkedHashMap2.get(id2);
                int iIntValue = num != null ? num.intValue() : -1;
                l.g(id2, "id");
                ArrayList arrayList3 = (ArrayList) cVar.f10706a;
                arrayList3.size();
                if (arrayList3.isEmpty() || iIntValue >= arrayList3.size() || iIntValue < 0) {
                    arrayList3.add(id2);
                } else {
                    arrayList3.add(iIntValue, id2);
                }
                ArrayList arrayList4 = (ArrayList) cVar.f10707b;
                long j10 = E5.c.f3195b;
                E5.c.f3195b = j10 + 1;
                arrayList4.add(Long.valueOf(j10));
                LinkedHashMap linkedHashMap4 = (LinkedHashMap) cVar.f10708c;
                Long l = (Long) linkedHashMap4.get(id2);
                linkedHashMap4.put(id2, l != null ? Long.valueOf(l.longValue() + 1) : 1L);
            }
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        HashMap map = new HashMap();
        for (Map.Entry<String, a> entry2 : linkedHashMap.entrySet()) {
            String key = entry2.getKey();
            a value = entry2.getValue();
            MediaEntity mediaEntity = value.f10735a;
            if (mediaEntity != null) {
                linkedHashMap5.put(key, mediaEntity);
            }
            long j11 = value.f10736b;
            if (j11 > 0) {
                map.put(key, Long.valueOf(j11));
            }
        }
        LinkedHashMap linkedHashMapB = H.B(this.f10734d);
        new ArrayList();
        i iVar = new i();
        iVar.f10728a = cVar;
        iVar.f10729b = map;
        iVar.f10730c = linkedHashMapB;
        new ArrayList();
        new ArrayList();
        new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        return iVar;
    }

    public final void c(String str, String str2, long j10, MediaEntity mediaEntity, int i10) {
        LinkedHashMap<String, ArrayList<String>> linkedHashMap = this.f10732b;
        ArrayList<String> arrayList = linkedHashMap.get(str2);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            linkedHashMap.put(str2, arrayList);
        }
        arrayList.add(str);
        LinkedHashMap<String, a> linkedHashMap2 = this.f10733c;
        a aVar = linkedHashMap2.get(str);
        if (aVar == null) {
            linkedHashMap2.put(str, new a(mediaEntity, j10, i10, 1));
            return;
        }
        if (mediaEntity == null) {
            mediaEntity = aVar.f10735a;
        }
        MediaEntity mediaEntity2 = mediaEntity;
        if (j10 <= 0) {
            j10 = aVar.f10736b;
        }
        long j11 = j10;
        if (i10 == -1) {
            i10 = aVar.f10737c;
        }
        linkedHashMap2.put(str, new a(mediaEntity2, j11, i10, aVar.f10738d + 1));
    }

    public final void d(h playlistEditSessionData, List<String> list) {
        l.g(playlistEditSessionData, "playlistEditSessionData");
        if (list == null) {
            list = playlistEditSessionData.a();
        }
        for (String str : list) {
            String str2 = playlistEditSessionData.f10722a;
            String str3 = str2 == null ? str : str2;
            Long l = (Long) playlistEditSessionData.f10725d.get(str);
            long jLongValue = l != null ? l.longValue() : 0L;
            g gVar = (g) playlistEditSessionData.f10724c.get(str);
            j jVar = this;
            jVar.c(str, str3, jLongValue, gVar != null ? gVar.f10721e : null, -1);
            this = jVar;
        }
        this.f10734d.putAll(playlistEditSessionData.f10727f);
    }

    public final void e(String str, String str2) {
        ArrayList<String> arrayList = this.f10732b.get(str2);
        Ee.f fVar = this.f10731a;
        if (arrayList == null || arrayList.isEmpty()) {
            if (fVar != null) {
                Ee.f.b(fVar, "remove , list of songs is null or empty", null, 14);
                return;
            }
            return;
        }
        if (!arrayList.remove(str)) {
            if (fVar != null) {
                Ee.f.b(fVar, "remove, cannot find the id specified in the list", null, 14);
                return;
            }
            return;
        }
        LinkedHashMap<String, a> linkedHashMap = this.f10733c;
        a aVar = linkedHashMap.get(str);
        if (aVar == null) {
            if (fVar != null) {
                Ee.f.b(fVar, "remove, item not found for id " + str, null, 14);
                return;
            }
            return;
        }
        int i10 = aVar.f10738d - 1;
        if (i10 <= 0) {
            linkedHashMap.remove(str);
            return;
        }
        linkedHashMap.put(str, new a(aVar.f10735a, aVar.f10736b, aVar.f10737c, i10));
    }
}
