package p222K9;

import bi.C10055G;
import bi.C10056H;
import bi.C10077p;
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
import kotlin.jvm.internal.C19981l;
import p093E5.C1001c;
import p102Ee.C1074f;
import p118F9.C1362h;
import p170I.C2084W;

/* JADX INFO: renamed from: K9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3253j {

    /* JADX INFO: renamed from: a */
    public final C1074f f10853a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap<String, ArrayList<String>> f10854b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap<String, a> f10855c = new LinkedHashMap<>();

    /* JADX INFO: renamed from: d */
    public final HashMap f10856d = new HashMap();

    /* JADX INFO: renamed from: K9.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final MediaEntity f10857a;

        /* JADX INFO: renamed from: b */
        public final long f10858b;

        /* JADX INFO: renamed from: c */
        public final int f10859c;

        /* JADX INFO: renamed from: d */
        public final int f10860d;

        public a(MediaEntity mediaEntity, long j10, int i10, int i11) {
            this.f10857a = mediaEntity;
            this.f10858b = j10;
            this.f10859c = i10;
            this.f10860d = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f10857a, aVar.f10857a) && this.f10858b == aVar.f10858b && this.f10859c == aVar.f10859c && this.f10860d == aVar.f10860d;
        }

        public final int hashCode() {
            MediaEntity mediaEntity = this.f10857a;
            return Integer.hashCode(this.f10860d) + C2084W.m3470a(this.f10859c, C1362h.m2292b((mediaEntity == null ? 0 : mediaEntity.hashCode()) * 31, 31, this.f10858b), 31);
        }

        public final String toString() {
            return "SelectedItem(entity=" + this.f10857a + ", persistentId=" + this.f10858b + ", insertIndex=" + this.f10859c + ", refCount=" + this.f10860d + ")";
        }
    }

    public C3253j(C1074f c1074f) {
        this.f10853a = c1074f;
    }

    /* JADX INFO: renamed from: a */
    public final void m5105a() {
        this.f10854b.clear();
        this.f10855c.clear();
        this.f10856d.clear();
    }

    /* JADX INFO: renamed from: b */
    public final C3252i m5106b() {
        C3246c c3246c = new C3246c(0);
        LinkedHashMap<String, a> linkedHashMap = this.f10855c;
        Set<Map.Entry<String, a>> setEntrySet = linkedHashMap.entrySet();
        C19981l.m26524f(setEntrySet, "<get-entries>(...)");
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (((a) ((Map.Entry) obj).getValue()).f10859c != -1) {
                arrayList.add(obj);
            }
        }
        int iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList, 10));
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM14317n);
        for (Map.Entry entry : arrayList) {
            Pair pair = new Pair(entry.getKey(), Integer.valueOf(((a) entry.getValue()).f10859c));
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
        LinkedHashMap<String, ArrayList<String>> linkedHashMap3 = this.f10854b;
        linkedHashMap3.values().size();
        linkedHashMap2.size();
        Collection<ArrayList<String>> collectionValues = linkedHashMap3.values();
        C19981l.m26524f(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ArrayList<String> arrayList2 = (ArrayList) it.next();
            C19981l.m26522d(arrayList2);
            for (String id2 : arrayList2) {
                Integer num = (Integer) linkedHashMap2.get(id2);
                int iIntValue = num != null ? num.intValue() : -1;
                C19981l.m26525g(id2, "id");
                ArrayList arrayList3 = (ArrayList) c3246c.f10828a;
                arrayList3.size();
                if (arrayList3.isEmpty() || iIntValue >= arrayList3.size() || iIntValue < 0) {
                    arrayList3.add(id2);
                } else {
                    arrayList3.add(iIntValue, id2);
                }
                ArrayList arrayList4 = (ArrayList) c3246c.f10829b;
                long j10 = C1001c.f3200b;
                C1001c.f3200b = j10 + 1;
                arrayList4.add(Long.valueOf(j10));
                LinkedHashMap linkedHashMap4 = (LinkedHashMap) c3246c.f10830c;
                Long l = (Long) linkedHashMap4.get(id2);
                linkedHashMap4.put(id2, l != null ? Long.valueOf(l.longValue() + 1) : 1L);
            }
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        HashMap map = new HashMap();
        for (Map.Entry<String, a> entry2 : linkedHashMap.entrySet()) {
            String key = entry2.getKey();
            a value = entry2.getValue();
            MediaEntity mediaEntity = value.f10857a;
            if (mediaEntity != null) {
                linkedHashMap5.put(key, mediaEntity);
            }
            long j11 = value.f10858b;
            if (j11 > 0) {
                map.put(key, Long.valueOf(j11));
            }
        }
        LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(this.f10856d);
        new ArrayList();
        C3252i c3252i = new C3252i();
        c3252i.f10850a = c3246c;
        c3252i.f10851b = map;
        c3252i.f10852c = linkedHashMapM14321B;
        new ArrayList();
        new ArrayList();
        new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        return c3252i;
    }

    /* JADX INFO: renamed from: c */
    public final void m5107c(String str, String str2, long j10, MediaEntity mediaEntity, int i10) {
        LinkedHashMap<String, ArrayList<String>> linkedHashMap = this.f10854b;
        ArrayList<String> arrayList = linkedHashMap.get(str2);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            linkedHashMap.put(str2, arrayList);
        }
        arrayList.add(str);
        LinkedHashMap<String, a> linkedHashMap2 = this.f10855c;
        a aVar = linkedHashMap2.get(str);
        if (aVar == null) {
            linkedHashMap2.put(str, new a(mediaEntity, j10, i10, 1));
            return;
        }
        if (mediaEntity == null) {
            mediaEntity = aVar.f10857a;
        }
        MediaEntity mediaEntity2 = mediaEntity;
        if (j10 <= 0) {
            j10 = aVar.f10858b;
        }
        long j11 = j10;
        if (i10 == -1) {
            i10 = aVar.f10859c;
        }
        linkedHashMap2.put(str, new a(mediaEntity2, j11, i10, aVar.f10860d + 1));
    }

    /* JADX INFO: renamed from: d */
    public final void m5108d(C3251h playlistEditSessionData, List<String> list) {
        C19981l.m26525g(playlistEditSessionData, "playlistEditSessionData");
        if (list == null) {
            list = playlistEditSessionData.m5102a();
        }
        for (String str : list) {
            String str2 = playlistEditSessionData.f10844a;
            String str3 = str2 == null ? str : str2;
            Long l = (Long) playlistEditSessionData.f10847d.get(str);
            long jLongValue = l != null ? l.longValue() : 0L;
            C3250g c3250g = (C3250g) playlistEditSessionData.f10846c.get(str);
            C3253j c3253j = this;
            c3253j.m5107c(str, str3, jLongValue, c3250g != null ? c3250g.f10843e : null, -1);
            this = c3253j;
        }
        this.f10856d.putAll(playlistEditSessionData.f10849f);
    }

    /* JADX INFO: renamed from: e */
    public final void m5109e(String str, String str2) {
        ArrayList<String> arrayList = this.f10854b.get(str2);
        C1074f c1074f = this.f10853a;
        if (arrayList == null || arrayList.isEmpty()) {
            if (c1074f != null) {
                C1074f.m1792b(c1074f, "remove , list of songs is null or empty", null, 14);
                return;
            }
            return;
        }
        if (!arrayList.remove(str)) {
            if (c1074f != null) {
                C1074f.m1792b(c1074f, "remove, cannot find the id specified in the list", null, 14);
                return;
            }
            return;
        }
        LinkedHashMap<String, a> linkedHashMap = this.f10855c;
        a aVar = linkedHashMap.get(str);
        if (aVar == null) {
            if (c1074f != null) {
                C1074f.m1792b(c1074f, "remove, item not found for id " + str, null, 14);
                return;
            }
            return;
        }
        int i10 = aVar.f10860d - 1;
        if (i10 <= 0) {
            linkedHashMap.remove(str);
            return;
        }
        linkedHashMap.put(str, new a(aVar.f10857a, aVar.f10858b, aVar.f10859c, i10));
    }
}
