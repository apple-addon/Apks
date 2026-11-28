package N8;

import F.C1093a;
import J3.B;
import J3.C1366x;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1093a f13252a = new C1093a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f13253b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f13254c;

    public static void n(c cVar) {
        List<Map<String, Long>> list;
        if (cVar == null || (list = cVar.f13222k) == null || list.isEmpty()) {
            return;
        }
        Map map = (Map) C1366x.b(1, list);
        Object obj = map.get("s");
        long jLongValue = obj instanceof Long ? ((Long) obj).longValue() : 0L;
        if (jLongValue > 0) {
            map.put("d", Long.valueOf(System.currentTimeMillis() - jLongValue));
        }
    }

    public final void a(RecyclerView recyclerView) {
        ArrayList arrayList = this.f13253b;
        if (arrayList.contains(recyclerView)) {
            return;
        }
        arrayList.add(recyclerView);
    }

    public final void b(String str) {
        if (this.f13254c == null) {
            this.f13254c = new ArrayList();
        }
        this.f13254c.add(str);
    }

    public ArrayList c() {
        return new ArrayList();
    }

    public final c d(MediaEntity mediaEntity, String str) {
        String id2;
        if (mediaEntity == null) {
            return null;
        }
        if (str != null) {
            id2 = mediaEntity.getId() + str;
        } else {
            id2 = mediaEntity.getId();
        }
        return e(id2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c e(String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        return (c) this.f13252a.get(str);
    }

    public ArrayList f() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f13252a.values());
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(int i10, int i11, int i12, String str, String str2) {
        if (str == null) {
            return;
        }
        C1093a c1093a = this.f13252a;
        if (c1093a.containsKey(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i13 = c1093a.containsKey(str2) ? ((c) c1093a.get(str2)).f13213b : 0;
        if (i12 == 37) {
            str = "Profile_0";
        }
        int i14 = c1093a.f3590c + 1;
        Integer numValueOf = Integer.valueOf(i13);
        c cVar = new c();
        ArrayList arrayList = new ArrayList();
        cVar.f13217f = arrayList;
        cVar.f13212a = str;
        cVar.f13213b = i14;
        cVar.f13214c = String.valueOf(i11);
        cVar.f13216e = i10;
        arrayList.add(Long.valueOf(jCurrentTimeMillis));
        c.Companion.getClass();
        cVar.f13215d = c.C0128c.a(i12);
        cVar.f13218g = numValueOf;
        cVar.f13220i = null;
        cVar.f13221j = null;
        cVar.f13219h = null;
        cVar.f13229s = false;
        cVar.f13228r = false;
        c1093a.put(str, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(c cVar, String str) {
        String str2 = cVar.f13212a;
        if (str2 == null) {
            return;
        }
        if (str2.equals(Search2Hint.SEARCH_HINT_LIST_ITEM_ID)) {
            str2 = cVar.f13224n;
        }
        C1093a c1093a = this.f13252a;
        if (c1093a.containsKey(str2)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Integer numValueOf = c1093a.containsKey(str) ? Integer.valueOf(((c) c1093a.get(str)).f13213b) : null;
        cVar.f13217f.add(Long.valueOf(jCurrentTimeMillis));
        if (numValueOf != null) {
            cVar.f13218g = numValueOf;
        }
        cVar.f13213b = c1093a.f3590c + 1;
        c1093a.put(str2, cVar);
    }

    public final void i(MediaEntity mediaEntity, String str) {
        String id2;
        if (mediaEntity == null) {
            return;
        }
        if (str != null) {
            id2 = mediaEntity.getId() + str;
        } else {
            id2 = mediaEntity.getId();
        }
        c cVarE = e(id2);
        if (cVarE == null) {
            return;
        }
        n(cVarE);
    }

    public final void j(String str) {
        c cVarE;
        if (str == null || (cVarE = e(str)) == null) {
            return;
        }
        n(cVarE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(c cVar, String str) {
        Integer numValueOf;
        if (cVar.f13212a == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1093a c1093a = this.f13252a;
        if (c1093a.containsKey(str)) {
            c cVar2 = (c) c1093a.get(str);
            Objects.requireNonNull(cVar2);
            numValueOf = Integer.valueOf(cVar2.f13213b);
        } else {
            numValueOf = null;
        }
        cVar.f13217f.add(Long.valueOf(jCurrentTimeMillis));
        if (numValueOf != null) {
            cVar.f13218g = numValueOf;
        }
        String strA = str != null ? B.a(new StringBuilder(), cVar.f13212a, str) : cVar.f13212a;
        if (c1093a.containsKey(strA)) {
            c cVar3 = (c) c1093a.get(strA);
            cVar.f13213b = cVar3.f13213b;
            if (cVar.f13216e == -1) {
                cVar.f13216e = cVar3.f13216e;
            }
        } else {
            cVar.f13213b = c1093a.f3590c + 1;
        }
        c1093a.put(strA, cVar);
    }

    public final void l(String str) {
        ArrayList arrayList = this.f13254c;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(str);
    }

    public final void m(RecyclerView recyclerView) {
        ArrayList arrayList = this.f13253b;
        if (arrayList.contains(recyclerView)) {
            arrayList.remove(recyclerView);
        }
    }
}
