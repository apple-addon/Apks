package p040Bi;

import bi.C10056H;
import bi.C10083v;
import dj.C18163b;
import dj.C18167f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p903uj.AbstractC23607z;
import p903uj.C23590m0;

/* JADX INFO: renamed from: Bi.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0432w {

    /* JADX INFO: renamed from: a */
    public static final Set<C18167f> f1539a;

    /* JADX INFO: renamed from: b */
    public static final Set<C18167f> f1540b;

    /* JADX INFO: renamed from: c */
    public static final HashMap<C18163b, C18163b> f1541c;

    /* JADX INFO: renamed from: d */
    public static final HashMap<C18163b, C18163b> f1542d;

    /* JADX INFO: renamed from: e */
    public static final LinkedHashSet f1543e;

    static {
        EnumC0431v[] enumC0431vArrValues = EnumC0431v.values();
        ArrayList arrayList = new ArrayList(enumC0431vArrValues.length);
        for (EnumC0431v enumC0431v : enumC0431vArrValues) {
            arrayList.add(enumC0431v.m804g());
        }
        f1539a = C10083v.m14433R0(arrayList);
        EnumC0430u[] enumC0430uArrValues = EnumC0430u.values();
        ArrayList arrayList2 = new ArrayList(enumC0430uArrValues.length);
        for (EnumC0430u enumC0430u : enumC0430uArrValues) {
            arrayList2.add(enumC0430u.m801a());
        }
        f1540b = C10083v.m14433R0(arrayList2);
        f1541c = new HashMap<>();
        f1542d = new HashMap<>();
        C10056H.m14323r(new Pair(EnumC0430u.UBYTEARRAY, C18167f.m24182o("ubyteArrayOf")), new Pair(EnumC0430u.USHORTARRAY, C18167f.m24182o("ushortArrayOf")), new Pair(EnumC0430u.UINTARRAY, C18167f.m24182o("uintArrayOf")), new Pair(EnumC0430u.ULONGARRAY, C18167f.m24182o("ulongArrayOf")));
        EnumC0431v[] enumC0431vArrValues2 = EnumC0431v.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (EnumC0431v enumC0431v2 : enumC0431vArrValues2) {
            linkedHashSet.add(enumC0431v2.m802a().m24164f());
        }
        f1543e = linkedHashSet;
        for (EnumC0431v enumC0431v3 : EnumC0431v.values()) {
            f1541c.put(enumC0431v3.m802a(), enumC0431v3.m803e());
            f1542d.put(enumC0431v3.m803e(), enumC0431v3.m802a());
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m805a(AbstractC23607z abstractC23607z) {
        InterfaceC1144h interfaceC1144hMo1235d;
        if (C23590m0.m29955m(abstractC23607z) || (interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d()) == null) {
            return false;
        }
        InterfaceC1150k interfaceC1150kMo1223d = interfaceC1144hMo1235d.mo1223d();
        return (interfaceC1150kMo1223d instanceof InterfaceC1113I) && C19981l.m26521c(((InterfaceC1113I) interfaceC1150kMo1223d).mo1823c(), C0428s.f1476l) && f1539a.contains(interfaceC1144hMo1235d.getName());
    }
}
