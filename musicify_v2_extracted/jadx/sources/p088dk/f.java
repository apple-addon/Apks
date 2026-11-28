package p088dk;

import D0.b;
import H.C1151a;
import I.C1260q0;
import fk.C4956a0;
import fk.InterfaceC4969l;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p020ai.t;
import p042bi.A;
import p042bi.B;
import p042bi.C;
import p042bi.G;
import p042bi.H;
import p042bi.n;
import p042bi.p;
import p042bi.v;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements e, InterfaceC4969l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f56962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Annotation> f56964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f56965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f56966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e[] f56967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<Annotation>[] f56968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f56969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map<String, Integer> f56970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e[] f56971k;
    public final t l;

    public f(String serialName, i kind, int i10, List<? extends e> list, a aVar) {
        l.g(serialName, "serialName");
        l.g(kind, "kind");
        this.f56961a = serialName;
        this.f56962b = kind;
        this.f56963c = i10;
        this.f56964d = aVar.f56941b;
        ArrayList arrayList = aVar.f56942c;
        l.g(arrayList, "<this>");
        HashSet hashSet = new HashSet(G.n(p.A(arrayList, 12)));
        v.J0(arrayList, hashSet);
        this.f56965e = hashSet;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.f56966f = strArr;
        this.f56967g = C4956a0.b(aVar.f56944e);
        this.f56968h = (List[]) aVar.f56945f.toArray(new List[0]);
        this.f56969i = v.I0(aVar.f56946g);
        B bR0 = n.r0(strArr);
        ArrayList arrayList2 = new ArrayList(p.A(bR0, 10));
        Iterator it = bR0.iterator();
        while (true) {
            C c10 = (C) it;
            if (!c10.f36212a.hasNext()) {
                this.f56970j = H.y(arrayList2);
                this.f56971k = C4956a0.b(list);
                this.l = p020ai.l.b(new C1260q0(this, 10));
                return;
            }
            A a10 = (A) c10.next();
            arrayList2.add(new Pair(a10.f36209b, Integer.valueOf(a10.f36208a)));
        }
    }

    @Override // fk.InterfaceC4969l
    public final Set<String> a() {
        return this.f56965e;
    }

    @Override // p088dk.e
    public final int c(String name) {
        l.g(name, "name");
        Integer num = this.f56970j.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p088dk.e
    public final int d() {
        return this.f56963c;
    }

    @Override // p088dk.e
    public final String e(int i10) {
        return this.f56966f[i10];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            e eVar = (e) obj;
            if (l.c(this.f56961a, eVar.h()) && Arrays.equals(this.f56971k, ((f) obj).f56971k)) {
                int iD = eVar.d();
                int i10 = this.f56963c;
                if (i10 == iD) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        e[] eVarArr = this.f56967g;
                        if (l.c(eVarArr[i11].h(), eVar.g(i11).h()) && l.c(eVarArr[i11].getKind(), eVar.g(i11).getKind())) {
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
        return this.f56968h[i10];
    }

    @Override // p088dk.e
    public final e g(int i10) {
        return this.f56967g[i10];
    }

    @Override // p088dk.e
    public final List<Annotation> getAnnotations() {
        return this.f56964d;
    }

    @Override // p088dk.e
    public final i getKind() {
        return this.f56962b;
    }

    @Override // p088dk.e
    public final String h() {
        return this.f56961a;
    }

    public final int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // p088dk.e
    public final boolean i(int i10) {
        return this.f56969i[i10];
    }

    public final String toString() {
        return v.j0(j.n(0, this.f56963c), ", ", C1151a.f(new StringBuilder(), this.f56961a, '('), ")", new b(this, 7), 24);
    }
}
