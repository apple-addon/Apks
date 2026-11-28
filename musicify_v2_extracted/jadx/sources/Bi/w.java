package Bi;

import Ei.I;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import p042bi.H;
import p426uj.AbstractC6333z;
import p426uj.m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set<p087dj.f> f1548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<p087dj.f> f1549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<p087dj.b, p087dj.b> f1550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap<p087dj.b, p087dj.b> f1551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LinkedHashSet f1552e;

    static {
        v[] vVarArrValues = v.values();
        ArrayList arrayList = new ArrayList(vVarArrValues.length);
        for (v vVar : vVarArrValues) {
            arrayList.add(vVar.g());
        }
        f1548a = p042bi.v.R0(arrayList);
        u[] uVarArrValues = u.values();
        ArrayList arrayList2 = new ArrayList(uVarArrValues.length);
        for (u uVar : uVarArrValues) {
            arrayList2.add(uVar.a());
        }
        f1549b = p042bi.v.R0(arrayList2);
        f1550c = new HashMap<>();
        f1551d = new HashMap<>();
        H.r(new Pair(u.UBYTEARRAY, p087dj.f.o("ubyteArrayOf")), new Pair(u.USHORTARRAY, p087dj.f.o("ushortArrayOf")), new Pair(u.UINTARRAY, p087dj.f.o("uintArrayOf")), new Pair(u.ULONGARRAY, p087dj.f.o("ulongArrayOf")));
        v[] vVarArrValues2 = v.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (v vVar2 : vVarArrValues2) {
            linkedHashSet.add(vVar2.a().f());
        }
        f1552e = linkedHashSet;
        for (v vVar3 : v.values()) {
            f1550c.put(vVar3.a(), vVar3.e());
            f1551d.put(vVar3.e(), vVar3.a());
        }
    }

    public static final boolean a(AbstractC6333z abstractC6333z) {
        InterfaceC1075h interfaceC1075hD;
        if (m0.m(abstractC6333z) || (interfaceC1075hD = abstractC6333z.n0().d()) == null) {
            return false;
        }
        InterfaceC1078k interfaceC1078kD = interfaceC1075hD.d();
        return (interfaceC1078kD instanceof I) && kotlin.jvm.internal.l.c(((I) interfaceC1078kD).c(), s.l) && f1548a.contains(interfaceC1075hD.getName());
    }
}
