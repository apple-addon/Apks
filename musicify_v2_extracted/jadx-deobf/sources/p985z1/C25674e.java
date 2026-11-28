package p985z1;

import java.util.ArrayList;
import java.util.List;
import p170I.C2060J0;
import p902ui.C23539j;

/* JADX INFO: renamed from: z1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25674e {

    /* JADX INFO: renamed from: a */
    public static final C25672c f88279a = new C25672c("");

    /* JADX INFO: renamed from: a */
    public static final List m32027a(C25672c c25672c, int i10, int i11, C2060J0 c2060j0) {
        List<C25672c.d<? extends C25672c.a>> list;
        if (i10 == i11 || (list = c25672c.f88264a) == null) {
            return null;
        }
        if (i10 != 0 || i11 < c25672c.f88265b.length()) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                C25672c.d<? extends C25672c.a> dVar = list.get(i12);
                if ((c2060j0 != null ? ((Boolean) c2060j0.invoke(dVar.f88275a)).booleanValue() : true) && m32028b(i10, i11, dVar.f88276b, dVar.f88277c)) {
                    arrayList.add(new C25672c.d((C25672c.a) dVar.f88275a, C23539j.m29860h(dVar.f88276b, i10, i11) - i10, C23539j.m29860h(dVar.f88277c, i10, i11) - i10, dVar.f88278d));
                }
            }
            return arrayList;
        }
        if (c2060j0 == null) {
            return list;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            C25672c.d<? extends C25672c.a> dVar2 = list.get(i13);
            if (((Boolean) c2060j0.invoke(dVar2.f88275a)).booleanValue()) {
                arrayList2.add(dVar2);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m32028b(int i10, int i11, int i12, int i13) {
        return ((i10 < i13) & (i12 < i11)) | (((i10 == i11) | (i12 == i13)) & (i10 == i12));
    }
}
