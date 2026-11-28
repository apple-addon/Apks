package p282N8;

import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p108F.C1199a;
import p195J3.C2446B;
import p195J3.C2533x;

/* JADX INFO: renamed from: N8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3932d {

    /* JADX INFO: renamed from: a */
    public final C1199a f13421a = new C1199a();

    /* JADX INFO: renamed from: b */
    public final ArrayList f13422b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public ArrayList f13423c;

    /* JADX INFO: renamed from: n */
    public static void m6027n(C3931c c3931c) {
        List<Map<String, Long>> list;
        if (c3931c == null || (list = c3931c.f13389k) == null || list.isEmpty()) {
            return;
        }
        Map map = (Map) C2533x.m4042b(1, list);
        Object obj = map.get("s");
        long jLongValue = obj instanceof Long ? ((Long) obj).longValue() : 0L;
        if (jLongValue > 0) {
            map.put("d", Long.valueOf(System.currentTimeMillis() - jLongValue));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6028a(RecyclerView recyclerView) {
        ArrayList arrayList = this.f13422b;
        if (arrayList.contains(recyclerView)) {
            return;
        }
        arrayList.add(recyclerView);
    }

    /* JADX INFO: renamed from: b */
    public final void m6029b(String str) {
        if (this.f13423c == null) {
            this.f13423c = new ArrayList();
        }
        this.f13423c.add(str);
    }

    /* JADX INFO: renamed from: c */
    public ArrayList mo6030c() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: d */
    public final C3931c m6031d(MediaEntity mediaEntity, String str) {
        String id2;
        if (mediaEntity == null) {
            return null;
        }
        if (str != null) {
            id2 = mediaEntity.getId() + str;
        } else {
            id2 = mediaEntity.getId();
        }
        return m6032e(id2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final C3931c m6032e(String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        return (C3931c) this.f13421a.get(str);
    }

    /* JADX INFO: renamed from: f */
    public ArrayList mo6033f() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f13421a.values());
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final void m6034g(int i10, int i11, int i12, String str, String str2) {
        if (str == null) {
            return;
        }
        C1199a c1199a = this.f13421a;
        if (c1199a.containsKey(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i13 = c1199a.containsKey(str2) ? ((C3931c) c1199a.get(str2)).f13380b : 0;
        if (i12 == 37) {
            str = "Profile_0";
        }
        int i14 = c1199a.f3600c + 1;
        Integer numValueOf = Integer.valueOf(i13);
        C3931c c3931c = new C3931c();
        ArrayList arrayList = new ArrayList();
        c3931c.f13384f = arrayList;
        c3931c.f13379a = str;
        c3931c.f13380b = i14;
        c3931c.f13381c = String.valueOf(i11);
        c3931c.f13383e = i10;
        arrayList.add(Long.valueOf(jCurrentTimeMillis));
        C3931c.Companion.getClass();
        c3931c.f13382d = C3931c.c.m6024a(i12);
        c3931c.f13385g = numValueOf;
        c3931c.f13387i = null;
        c3931c.f13388j = null;
        c3931c.f13386h = null;
        c3931c.f13397s = false;
        c3931c.f13396r = false;
        c1199a.put(str, c3931c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final void m6035h(C3931c c3931c, String str) {
        String str2 = c3931c.f13379a;
        if (str2 == null) {
            return;
        }
        if (str2.equals(Search2Hint.SEARCH_HINT_LIST_ITEM_ID)) {
            str2 = c3931c.f13392n;
        }
        C1199a c1199a = this.f13421a;
        if (c1199a.containsKey(str2)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Integer numValueOf = c1199a.containsKey(str) ? Integer.valueOf(((C3931c) c1199a.get(str)).f13380b) : null;
        c3931c.f13384f.add(Long.valueOf(jCurrentTimeMillis));
        if (numValueOf != null) {
            c3931c.f13385g = numValueOf;
        }
        c3931c.f13380b = c1199a.f3600c + 1;
        c1199a.put(str2, c3931c);
    }

    /* JADX INFO: renamed from: i */
    public final void m6036i(MediaEntity mediaEntity, String str) {
        String id2;
        if (mediaEntity == null) {
            return;
        }
        if (str != null) {
            id2 = mediaEntity.getId() + str;
        } else {
            id2 = mediaEntity.getId();
        }
        C3931c c3931cM6032e = m6032e(id2);
        if (c3931cM6032e == null) {
            return;
        }
        m6027n(c3931cM6032e);
    }

    /* JADX INFO: renamed from: j */
    public final void m6037j(String str) {
        C3931c c3931cM6032e;
        if (str == null || (c3931cM6032e = m6032e(str)) == null) {
            return;
        }
        m6027n(c3931cM6032e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final void m6038k(C3931c c3931c, String str) {
        Integer numValueOf;
        if (c3931c.f13379a == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1199a c1199a = this.f13421a;
        if (c1199a.containsKey(str)) {
            C3931c c3931c2 = (C3931c) c1199a.get(str);
            Objects.requireNonNull(c3931c2);
            numValueOf = Integer.valueOf(c3931c2.f13380b);
        } else {
            numValueOf = null;
        }
        c3931c.f13384f.add(Long.valueOf(jCurrentTimeMillis));
        if (numValueOf != null) {
            c3931c.f13385g = numValueOf;
        }
        String strM3847a = str != null ? C2446B.m3847a(new StringBuilder(), c3931c.f13379a, str) : c3931c.f13379a;
        if (c1199a.containsKey(strM3847a)) {
            C3931c c3931c3 = (C3931c) c1199a.get(strM3847a);
            c3931c.f13380b = c3931c3.f13380b;
            if (c3931c.f13383e == -1) {
                c3931c.f13383e = c3931c3.f13383e;
            }
        } else {
            c3931c.f13380b = c1199a.f3600c + 1;
        }
        c1199a.put(strM3847a, c3931c);
    }

    /* JADX INFO: renamed from: l */
    public final void m6039l(String str) {
        ArrayList arrayList = this.f13423c;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(str);
    }

    /* JADX INFO: renamed from: m */
    public final void m6040m(RecyclerView recyclerView) {
        ArrayList arrayList = this.f13422b;
        if (arrayList.contains(recyclerView)) {
            arrayList.remove(recyclerView);
        }
    }
}
