package p062Ci;

import bi.C10083v;
import bi.C10087z;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.InterfaceC0412c;
import p040Bi.InterfaceC0417h;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1138e;
import p148Gi.InterfaceC1705b;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p168Hi.C1990N;
import tj.C23360c;

/* JADX INFO: renamed from: Ci.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0644a implements InterfaceC1705b {

    /* JADX INFO: renamed from: a */
    public final C23360c f2170a;

    /* JADX INFO: renamed from: b */
    public final C1990N f2171b;

    public C0644a(C23360c c23360c, C1990N module) {
        C19981l.m26525g(module, "module");
        this.f2170a = c23360c;
        this.f2171b = module;
    }

    @Override // p148Gi.InterfaceC1705b
    /* JADX INFO: renamed from: a */
    public final boolean mo1213a(C18164c packageFqName, C18167f name) {
        C19981l.m26525g(packageFqName, "packageFqName");
        C19981l.m26525g(name, "name");
        String strM24185e = name.m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        return (C1732w.m2973E(strM24185e, "Function", false) || C1732w.m2973E(strM24185e, "KFunction", false) || C1732w.m2973E(strM24185e, "SuspendFunction", false) || C1732w.m2973E(strM24185e, "KSuspendFunction", false)) && C0650g.f2188c.m1246a(packageFqName, strM24185e) != null;
    }

    @Override // p148Gi.InterfaceC1705b
    /* JADX INFO: renamed from: b */
    public final Collection<InterfaceC1138e> mo1214b(C18164c packageFqName) {
        C19981l.m26525g(packageFqName, "packageFqName");
        return C10087z.f36821a;
    }

    @Override // p148Gi.InterfaceC1705b
    /* JADX INFO: renamed from: c */
    public final InterfaceC1138e mo1215c(C18163b classId) {
        C19981l.m26525g(classId, "classId");
        if (classId.f58404c || classId.m24165g()) {
            return null;
        }
        String str = classId.f58403b.f58406a.f58409a;
        if (!C1708A.m2849F(str, "Function", false)) {
            return null;
        }
        C0650g c0650g = C0650g.f2188c;
        C18164c c18164c = classId.f58402a;
        C0650g.a aVarM1246a = c0650g.m1246a(c18164c, str);
        if (aVarM1246a == null) {
            return null;
        }
        List<InterfaceC1113I> listMo1839f0 = this.f2171b.mo1817o0(c18164c).mo1839f0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo1839f0) {
            if (obj instanceof InterfaceC0412c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof InterfaceC0417h) {
                arrayList2.add(obj2);
            }
        }
        InterfaceC0412c interfaceC0412c = (InterfaceC0417h) C10083v.m14448d0(arrayList2);
        if (interfaceC0412c == null) {
            interfaceC0412c = (InterfaceC0412c) C10083v.m14446b0(arrayList);
        }
        return new C0645b(this.f2170a, interfaceC0412c, aVarM1246a.f2191a, aVarM1246a.f2192b);
    }
}
