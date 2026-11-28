package p521Z3;

import be.C10007q;
import com.google.android.gms.internal.cast.C16726d0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p399T1.C6265c;
import p452Ve.InterfaceC7197g;
import p512Yf.C7993c;

/* JADX INFO: renamed from: Z3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8194h implements InterfaceC7197g {

    /* JADX INFO: renamed from: a */
    public final Object f28477a;

    /* JADX INFO: renamed from: a */
    public void m10723a(C8193g c8193g) {
        long[] jArr = c8193g.f28475e;
        if (jArr.length > 0) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f28477a;
            if (linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
                return;
            }
            linkedHashMap.put(Long.valueOf(c8193g.f28475e[0]), c8193g);
        }
    }

    /* JADX INFO: renamed from: b */
    public C8193g m10724b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (C8193g c8193g : ((LinkedHashMap) this.f28477a).values()) {
            arrayList.add(c8193g.f28472b);
            arrayList2.add(c8193g.f28473c);
            arrayList3.add(c8193g.f28474d);
            arrayList4.add(c8193g.f28475e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        int length = 0;
        for (int[] iArr2 : iArr) {
            length += iArr2.length;
        }
        int[] iArr3 = new int[length];
        int length2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, length2, iArr4.length);
            length2 += iArr4.length;
        }
        return new C8193g(iArr3, C7993c.m10456a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), C7993c.m10456a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), C7993c.m10456a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // p452Ve.InterfaceC7197g
    public /* synthetic */ void onSuccess(Object obj) {
        C16726d0 c16726d0 = (C16726d0) this.f28477a;
        c16726d0.f54548i = (C10007q) obj;
        C6265c.a aVar = c16726d0.f54547h;
        if (aVar != null) {
            aVar.m8605a(null);
        }
    }

    public C8194h() {
        this.f28477a = new LinkedHashMap();
    }
}
