package Z3;

import com.google.android.gms.internal.cast.C4377d0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p038be.C3128q;

/* JADX INFO: renamed from: Z3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2800h implements Ve.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28080a;

    public void a(C2799g c2799g) {
        long[] jArr = c2799g.f28078e;
        if (jArr.length > 0) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f28080a;
            if (linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
                return;
            }
            linkedHashMap.put(Long.valueOf(c2799g.f28078e[0]), c2799g);
        }
    }

    public C2799g b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (C2799g c2799g : ((LinkedHashMap) this.f28080a).values()) {
            arrayList.add(c2799g.f28075b);
            arrayList2.add(c2799g.f28076c);
            arrayList3.add(c2799g.f28077d);
            arrayList4.add(c2799g.f28078e);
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
        return new C2799g(iArr3, Yf.c.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), Yf.c.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), Yf.c.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    @Override // Ve.g
    public /* synthetic */ void onSuccess(Object obj) {
        C4377d0 c4377d0 = (C4377d0) this.f28080a;
        c4377d0.f53109i = (C3128q) obj;
        T1.c.a aVar = c4377d0.f53108h;
        if (aVar != null) {
            aVar.a(null);
        }
    }

    public C2800h() {
        this.f28080a = new LinkedHashMap();
    }
}
