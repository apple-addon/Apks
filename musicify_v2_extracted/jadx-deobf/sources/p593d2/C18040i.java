package p593d2;

import java.util.ArrayList;
import p573c2.C10111e;
import p573c2.C10114h;
import p573c2.C10116j;

/* JADX INFO: renamed from: d2.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18040i {
    /* JADX INFO: renamed from: a */
    public static C18046o m24047a(C10111e c10111e, int i10, ArrayList<C18046o> arrayList, C18046o c18046o) {
        int i11;
        int i12 = i10 == 0 ? c10111e.f37031t0 : c10111e.f37033u0;
        if (i12 != -1 && (c18046o == null || i12 != c18046o.f58055b)) {
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                C18046o c18046o2 = arrayList.get(i13);
                if (c18046o2.f58055b == i12) {
                    if (c18046o != null) {
                        c18046o.m24058c(i10, c18046o2);
                        arrayList.remove(c18046o);
                    }
                    c18046o = c18046o2;
                    break;
                }
            }
        } else if (i12 != -1) {
            return c18046o;
        }
        if (c18046o == null) {
            if (c10111e instanceof C10116j) {
                C10116j c10116j = (C10116j) c10111e;
                int i14 = 0;
                while (true) {
                    if (i14 >= c10116j.f37112w0) {
                        i11 = -1;
                        break;
                    }
                    C10111e c10111e2 = c10116j.f37111v0[i14];
                    if ((i10 == 0 && (i11 = c10111e2.f37031t0) != -1) || (i10 == 1 && (i11 = c10111e2.f37033u0) != -1)) {
                        break;
                    }
                    i14++;
                }
                if (i11 != -1) {
                    for (int i15 = 0; i15 < arrayList.size(); i15++) {
                        C18046o c18046o3 = arrayList.get(i15);
                        if (c18046o3.f58055b == i11) {
                            c18046o = c18046o3;
                            break;
                        }
                    }
                }
            }
            if (c18046o == null) {
                c18046o = new C18046o();
                c18046o.f58054a = new ArrayList<>();
                c18046o.f58057d = null;
                c18046o.f58058e = -1;
                int i16 = C18046o.f58053f;
                C18046o.f58053f = i16 + 1;
                c18046o.f58055b = i16;
                c18046o.f58056c = i10;
            }
            arrayList.add(c18046o);
        }
        ArrayList<C10111e> arrayList2 = c18046o.f58054a;
        if (arrayList2.contains(c10111e)) {
            return c18046o;
        }
        arrayList2.add(c10111e);
        if (c10111e instanceof C10114h) {
            C10114h c10114h = (C10114h) c10111e;
            c10114h.f37108y0.m14503c(c10114h.f37109z0 == 0 ? 1 : 0, c18046o, arrayList);
        }
        int i17 = c18046o.f58055b;
        if (i10 == 0) {
            c10111e.f37031t0 = i17;
            c10111e.f36976K.m14503c(i10, c18046o, arrayList);
            c10111e.f36978M.m14503c(i10, c18046o, arrayList);
        } else {
            c10111e.f37033u0 = i17;
            c10111e.f36977L.m14503c(i10, c18046o, arrayList);
            c10111e.f36980O.m14503c(i10, c18046o, arrayList);
            c10111e.f36979N.m14503c(i10, c18046o, arrayList);
        }
        c10111e.f36983R.m14503c(i10, c18046o, arrayList);
        return c18046o;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m24048b(C10111e.b bVar, C10111e.b bVar2, C10111e.b bVar3, C10111e.b bVar4) {
        C10111e.b bVar5;
        C10111e.b bVar6;
        C10111e.b bVar7 = C10111e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = C10111e.b.WRAP_CONTENT) || (bVar3 == C10111e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = C10111e.b.WRAP_CONTENT) || (bVar4 == C10111e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
