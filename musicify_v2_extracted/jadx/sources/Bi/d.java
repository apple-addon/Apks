package Bi;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f1451a;

    static {
        Set<p> set = p.NUMBER_TYPES;
        ArrayList arrayList = new ArrayList(p042bi.p.A(set, 10));
        for (p primitiveType : set) {
            kotlin.jvm.internal.l.g(primitiveType, "primitiveType");
            arrayList.add(s.l.a(primitiveType.p()));
        }
        ArrayList<p087dj.c> arrayListV0 = p042bi.v.v0(s.a.f1532j.g(), p042bi.v.v0(s.a.f1530h.g(), p042bi.v.v0(s.a.f1528f.g(), arrayList)));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (p087dj.c topLevelFqName : arrayListV0) {
            kotlin.jvm.internal.l.g(topLevelFqName, "topLevelFqName");
            linkedHashSet.add(new p087dj.b(topLevelFqName.b(), topLevelFqName.f56897a.f()));
        }
        f1451a = linkedHashSet;
    }
}
