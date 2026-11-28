package fk;

import K.C1524b;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: fk.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4958b0 implements p088dk.e, InterfaceC4969l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C<?> f58298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f58299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f58300d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f58301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<Annotation>[] f58302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f58303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f58304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f58305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f58306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f58307k;
    public final Object l;

    public C4958b0(String str, C<?> c10, int i10) {
        this.f58297a = str;
        this.f58298b = c10;
        this.f58299c = i10;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f58301e = strArr;
        int i12 = this.f58299c;
        this.f58302f = new List[i12];
        this.f58304h = new boolean[i12];
        this.f58305i = p042bi.y.f36259a;
        p020ai.m mVar = p020ai.m.PUBLICATION;
        this.f58306j = p020ai.l.a(mVar, new Ck.C(this, 7));
        this.f58307k = p020ai.l.a(mVar, new Ck.D(this, 4));
        this.l = p020ai.l.a(mVar, new C1524b(this, 3));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // fk.InterfaceC4969l
    public final Set<String> a() {
        return this.f58305i.keySet();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    @Override // p088dk.e
    public final int c(String name) {
        kotlin.jvm.internal.l.g(name, "name");
        Integer num = (Integer) this.f58305i.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p088dk.e
    public final int d() {
        return this.f58299c;
    }

    @Override // p088dk.e
    public final String e(int i10) {
        return this.f58301e[i10];
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [ai.k, java.lang.Object] */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4958b0) {
            p088dk.e eVar = (p088dk.e) obj;
            if (this.f58297a.equals(eVar.h()) && Arrays.equals((p088dk.e[]) this.f58307k.getValue(), (p088dk.e[]) ((C4958b0) obj).f58307k.getValue())) {
                int iD = eVar.d();
                int i10 = this.f58299c;
                if (i10 == iD) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (kotlin.jvm.internal.l.c(g(i11).h(), eVar.g(i11).h()) && kotlin.jvm.internal.l.c(g(i11).getKind(), eVar.g(i11).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p088dk.e
    public final List<Annotation> f(int i10) {
        List<Annotation> list = this.f58302f[i10];
        return list == null ? p042bi.x.f36258a : list;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p088dk.e
    public p088dk.e g(int i10) {
        return ((p044bk.c[]) this.f58306j.getValue())[i10].getDescriptor();
    }

    @Override // p088dk.e
    public final List<Annotation> getAnnotations() {
        ArrayList arrayList = this.f58303g;
        return arrayList == null ? p042bi.x.f36258a : arrayList;
    }

    @Override // p088dk.e
    public p088dk.i getKind() {
        return dk.j.a.f56976a;
    }

    @Override // p088dk.e
    public final String h() {
        return this.f58297a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    public int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // p088dk.e
    public final boolean i(int i10) {
        return this.f58304h[i10];
    }

    public final void j(String name, boolean z10) {
        kotlin.jvm.internal.l.g(name, "name");
        int i10 = this.f58300d + 1;
        this.f58300d = i10;
        String[] strArr = this.f58301e;
        strArr[i10] = name;
        this.f58304h[i10] = z10;
        this.f58302f[i10] = null;
        if (i10 == this.f58299c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                map.put(strArr[i11], Integer.valueOf(i11));
            }
            this.f58305i = map;
        }
    }

    public final void k(Annotation annotation) {
        kotlin.jvm.internal.l.g(annotation, "annotation");
        int i10 = this.f58300d;
        List<Annotation>[] listArr = this.f58302f;
        List<Annotation> arrayList = listArr[i10];
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            listArr[this.f58300d] = arrayList;
        }
        arrayList.add(annotation);
    }

    public final void l(Annotation a10) {
        kotlin.jvm.internal.l.g(a10, "a");
        if (this.f58303g == null) {
            this.f58303g = new ArrayList(1);
        }
        ArrayList arrayList = this.f58303g;
        kotlin.jvm.internal.l.d(arrayList);
        arrayList.add(a10);
    }

    public String toString() {
        return p042bi.v.j0(p425ui.j.n(0, this.f58299c), ", ", this.f58297a.concat("("), ")", new Ac.a(this, 7), 24);
    }
}
