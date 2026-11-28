package p507z1;

import I.J0;
import java.util.ArrayList;
import java.util.List;
import p425ui.j;

/* JADX INFO: renamed from: z1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7017e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C7015c f86361a = new C7015c("");

    public static final List a(C7015c c7015c, int i10, int i11, J0 j10) {
        List<C7015c.d<? extends C7015c.a>> list;
        if (i10 == i11 || (list = c7015c.f86346a) == null) {
            return null;
        }
        if (i10 != 0 || i11 < c7015c.f86347b.length()) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                C7015c.d<? extends C7015c.a> dVar = list.get(i12);
                if ((j10 != null ? ((Boolean) j10.invoke(dVar.f86357a)).booleanValue() : true) && b(i10, i11, dVar.f86358b, dVar.f86359c)) {
                    arrayList.add(new C7015c.d((C7015c.a) dVar.f86357a, j.h(dVar.f86358b, i10, i11) - i10, j.h(dVar.f86359c, i10, i11) - i10, dVar.f86360d));
                }
            }
            return arrayList;
        }
        if (j10 == null) {
            return list;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            C7015c.d<? extends C7015c.a> dVar2 = list.get(i13);
            if (((Boolean) j10.invoke(dVar2.f86357a)).booleanValue()) {
                arrayList2.add(dVar2);
            }
        }
        return arrayList2;
    }

    public static final boolean b(int i10, int i11, int i12, int i13) {
        return ((i10 < i13) & (i12 < i11)) | (((i10 == i11) | (i12 == i13)) & (i10 == i12));
    }
}
