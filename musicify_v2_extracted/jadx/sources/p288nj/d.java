package p288nj;

import H.C1151a;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.v;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f66100c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f66101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f66102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f66103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f66104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f66105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f66106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f66107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f66108k;
    public static final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f66109m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f66110n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f66111o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f66112p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f66113q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ArrayList f66114r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ArrayList f66115s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f66116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f66117b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: nj.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0781a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f66118a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f66119b;

            public C0781a(int i10, String str) {
                this.f66118a = i10;
                this.f66119b = str;
            }
        }
    }

    static {
        a.C0781a c0781a;
        int i10 = f66101d;
        int i11 = i10 << 1;
        f66102e = i10;
        int i12 = i10 << 2;
        f66103f = i11;
        int i13 = i10 << 3;
        f66104g = i12;
        int i14 = i10 << 4;
        f66105h = i13;
        int i15 = i10 << 5;
        f66106i = i14;
        f66107j = i15;
        f66101d = i10 << 7;
        int i16 = (i10 << 6) - 1;
        f66108k = i16;
        int i17 = i10 | i11 | i12;
        l = i17;
        f66109m = new d(i16);
        f66110n = new d(i14 | i15);
        new d(i10);
        new d(i11);
        new d(i12);
        f66111o = new d(i17);
        new d(i13);
        f66112p = new d(i14);
        f66113q = new d(i15);
        new d(i11 | i14 | i15);
        Field[] fields = d.class.getFields();
        l.f(fields, "getFields(...)");
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            a.C0781a c0781a2 = null;
            if (!it.hasNext()) {
                break;
            }
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            d dVar = obj instanceof d ? (d) obj : null;
            if (dVar != null) {
                String name = field2.getName();
                l.f(name, "getName(...)");
                c0781a2 = new a.C0781a(dVar.f66117b, name);
            }
            if (c0781a2 != null) {
                arrayList2.add(c0781a2);
            }
        }
        f66114r = arrayList2;
        Field[] fields2 = d.class.getFields();
        l.f(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (l.c(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            l.e(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                l.f(name2, "getName(...)");
                c0781a = new a.C0781a(iIntValue, name2);
            } else {
                c0781a = null;
            }
            if (c0781a != null) {
                arrayList5.add(c0781a);
            }
        }
        f66115s = arrayList5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(int i10, List<? extends c> excludes) {
        l.g(excludes, "excludes");
        this.f66116a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i10 &= ~((c) it.next()).a();
        }
        this.f66117b = i10;
    }

    public final boolean a(int i10) {
        return (this.f66117b & i10) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!d.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        d dVar = (d) obj;
        return l.c(this.f66116a, dVar.f66116a) && this.f66117b == dVar.f66117b;
    }

    public final int hashCode() {
        return (this.f66116a.hashCode() * 31) + this.f66117b;
    }

    public final String toString() {
        Object next;
        Iterator it = f66114r.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a.C0781a) next).f66118a != this.f66117b);
        a.C0781a c0781a = (a.C0781a) next;
        String strJ0 = c0781a != null ? c0781a.f66119b : null;
        if (strJ0 == null) {
            ArrayList<a.C0781a> arrayList = f66115s;
            ArrayList arrayList2 = new ArrayList();
            for (a.C0781a c0781a2 : arrayList) {
                String str = a(c0781a2.f66118a) ? c0781a2.f66119b : null;
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            strJ0 = v.j0(arrayList2, " | ", null, null, null, 62);
        }
        StringBuilder sbH = C1151a.h("DescriptorKindFilter(", strJ0, ", ");
        sbH.append(this.f66116a);
        sbH.append(')');
        return sbH.toString();
    }

    public /* synthetic */ d(int i10) {
        this(i10, x.f36258a);
    }
}
