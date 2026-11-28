package p040Bi;

import bi.C10077p;
import bi.C10083v;
import dj.C18163b;
import dj.C18164c;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Bi.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0413d {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashSet f1439a;

    static {
        Set<EnumC0425p> set = EnumC0425p.NUMBER_TYPES;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(set, 10));
        for (EnumC0425p primitiveType : set) {
            C19981l.m26525g(primitiveType, "primitiveType");
            arrayList.add(C0428s.f1476l.m24168a(primitiveType.m796p()));
        }
        ArrayList<C18164c> arrayListM14466v0 = C10083v.m14466v0(C0428s.a.f1521j.m24178g(), C10083v.m14466v0(C0428s.a.f1519h.m24178g(), C10083v.m14466v0(C0428s.a.f1517f.m24178g(), arrayList)));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C18164c topLevelFqName : arrayListM14466v0) {
            C19981l.m26525g(topLevelFqName, "topLevelFqName");
            linkedHashSet.add(new C18163b(topLevelFqName.m24169b(), topLevelFqName.f58406a.m24177f()));
        }
        f1439a = linkedHashSet;
    }
}
