package dk;

import ai.C8535l;
import ai.C8543t;
import bi.C10049A;
import bi.C10050B;
import bi.C10051C;
import bi.C10055G;
import bi.C10056H;
import bi.C10075n;
import bi.C10077p;
import bi.C10083v;
import fk.C18538a0;
import fk.InterfaceC18559l;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p066D0.C0732b;
import p150H.C1787a;
import p170I.C2141q0;
import p902ui.C23539j;

/* JADX INFO: renamed from: dk.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18178f implements InterfaceC18177e, InterfaceC18559l {

    /* JADX INFO: renamed from: a */
    public final String f58472a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18181i f58473b;

    /* JADX INFO: renamed from: c */
    public final int f58474c;

    /* JADX INFO: renamed from: d */
    public final List<Annotation> f58475d;

    /* JADX INFO: renamed from: e */
    public final HashSet f58476e;

    /* JADX INFO: renamed from: f */
    public final String[] f58477f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC18177e[] f58478g;

    /* JADX INFO: renamed from: h */
    public final List<Annotation>[] f58479h;

    /* JADX INFO: renamed from: i */
    public final boolean[] f58480i;

    /* JADX INFO: renamed from: j */
    public final Map<String, Integer> f58481j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC18177e[] f58482k;

    /* JADX INFO: renamed from: l */
    public final C8543t f58483l;

    public C18178f(String serialName, AbstractC18181i kind, int i10, List<? extends InterfaceC18177e> list, C18173a c18173a) {
        C19981l.m26525g(serialName, "serialName");
        C19981l.m26525g(kind, "kind");
        this.f58472a = serialName;
        this.f58473b = kind;
        this.f58474c = i10;
        this.f58475d = c18173a.f58452b;
        ArrayList arrayList = c18173a.f58453c;
        C19981l.m26525g(arrayList, "<this>");
        HashSet hashSet = new HashSet(C10055G.m14317n(C10077p.m14397A(arrayList, 12)));
        C10083v.m14423J0(arrayList, hashSet);
        this.f58476e = hashSet;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.f58477f = strArr;
        this.f58478g = C18538a0.m24719b(c18173a.f58455e);
        this.f58479h = (List[]) c18173a.f58456f.toArray(new List[0]);
        this.f58480i = C10083v.m14422I0(c18173a.f58457g);
        C10050B c10050bM14384r0 = C10075n.m14384r0(strArr);
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(c10050bM14384r0, 10));
        Iterator it = c10050bM14384r0.iterator();
        while (true) {
            C10051C c10051c = (C10051C) it;
            if (!c10051c.f36773a.hasNext()) {
                this.f58481j = C10056H.m14330y(arrayList2);
                this.f58482k = C18538a0.m24719b(list);
                this.f58483l = C8535l.m11031b(new C2141q0(this, 10));
                return;
            }
            C10049A c10049a = (C10049A) c10051c.next();
            arrayList2.add(new Pair(c10049a.f36770b, Integer.valueOf(c10049a.f36769a)));
        }
    }

    @Override // fk.InterfaceC18559l
    /* JADX INFO: renamed from: a */
    public final Set<String> mo24203a() {
        return this.f58476e;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: c */
    public final int mo24196c(String name) {
        C19981l.m26525g(name, "name");
        Integer num = this.f58481j.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: d */
    public final int mo24197d() {
        return this.f58474c;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: e */
    public final String mo24198e(int i10) {
        return this.f58477f[i10];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18178f) {
            InterfaceC18177e interfaceC18177e = (InterfaceC18177e) obj;
            if (C19981l.m26521c(this.f58472a, interfaceC18177e.mo24201h()) && Arrays.equals(this.f58482k, ((C18178f) obj).f58482k)) {
                int iMo24197d = interfaceC18177e.mo24197d();
                int i10 = this.f58474c;
                if (i10 == iMo24197d) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        InterfaceC18177e[] interfaceC18177eArr = this.f58478g;
                        if (C19981l.m26521c(interfaceC18177eArr[i11].mo24201h(), interfaceC18177e.mo24200g(i11).mo24201h()) && C19981l.m26521c(interfaceC18177eArr[i11].getKind(), interfaceC18177e.mo24200g(i11).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: f */
    public final List<Annotation> mo24199f(int i10) {
        return this.f58479h[i10];
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: g */
    public final InterfaceC18177e mo24200g(int i10) {
        return this.f58478g[i10];
    }

    @Override // dk.InterfaceC18177e
    public final List<Annotation> getAnnotations() {
        return this.f58475d;
    }

    @Override // dk.InterfaceC18177e
    public final AbstractC18181i getKind() {
        return this.f58473b;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: h */
    public final String mo24201h() {
        return this.f58472a;
    }

    public final int hashCode() {
        return ((Number) this.f58483l.getValue()).intValue();
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: i */
    public final boolean mo24202i(int i10) {
        return this.f58480i[i10];
    }

    public final String toString() {
        return C10083v.m14454j0(C23539j.m29866n(0, this.f58474c), ", ", C1787a.m3020f(new StringBuilder(), this.f58472a, '('), ")", new C0732b(this, 7), 24);
    }
}
