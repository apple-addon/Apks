package p782nj;

import bi.C10083v;
import bi.C10085x;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: renamed from: nj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20889d {

    /* JADX INFO: renamed from: c */
    public static final a f67760c = new a();

    /* JADX INFO: renamed from: d */
    public static final int f67761d;

    /* JADX INFO: renamed from: e */
    public static final int f67762e;

    /* JADX INFO: renamed from: f */
    public static final int f67763f;

    /* JADX INFO: renamed from: g */
    public static final int f67764g;

    /* JADX INFO: renamed from: h */
    public static final int f67765h;

    /* JADX INFO: renamed from: i */
    public static final int f67766i;

    /* JADX INFO: renamed from: j */
    public static final int f67767j;

    /* JADX INFO: renamed from: k */
    public static final int f67768k;

    /* JADX INFO: renamed from: l */
    public static final int f67769l;

    /* JADX INFO: renamed from: m */
    public static final C20889d f67770m;

    /* JADX INFO: renamed from: n */
    public static final C20889d f67771n;

    /* JADX INFO: renamed from: o */
    public static final C20889d f67772o;

    /* JADX INFO: renamed from: p */
    public static final C20889d f67773p;

    /* JADX INFO: renamed from: q */
    public static final C20889d f67774q;

    /* JADX INFO: renamed from: r */
    public static final ArrayList f67775r;

    /* JADX INFO: renamed from: s */
    public static final ArrayList f67776s;

    /* JADX INFO: renamed from: a */
    public final List<AbstractC20888c> f67777a;

    /* JADX INFO: renamed from: b */
    public final int f67778b;

    /* JADX INFO: renamed from: nj.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: nj.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26254a {

            /* JADX INFO: renamed from: a */
            public final int f67779a;

            /* JADX INFO: renamed from: b */
            public final String f67780b;

            public C26254a(int i10, String str) {
                this.f67779a = i10;
                this.f67780b = str;
            }
        }
    }

    static {
        a.C26254a c26254a;
        int i10 = f67761d;
        int i11 = i10 << 1;
        f67762e = i10;
        int i12 = i10 << 2;
        f67763f = i11;
        int i13 = i10 << 3;
        f67764g = i12;
        int i14 = i10 << 4;
        f67765h = i13;
        int i15 = i10 << 5;
        f67766i = i14;
        f67767j = i15;
        f67761d = i10 << 7;
        int i16 = (i10 << 6) - 1;
        f67768k = i16;
        int i17 = i10 | i11 | i12;
        f67769l = i17;
        f67770m = new C20889d(i16);
        f67771n = new C20889d(i14 | i15);
        new C20889d(i10);
        new C20889d(i11);
        new C20889d(i12);
        f67772o = new C20889d(i17);
        new C20889d(i13);
        f67773p = new C20889d(i14);
        f67774q = new C20889d(i15);
        new C20889d(i11 | i14 | i15);
        Field[] fields = C20889d.class.getFields();
        C19981l.m26524f(fields, "getFields(...)");
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            a.C26254a c26254a2 = null;
            if (!it.hasNext()) {
                break;
            }
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            C20889d c20889d = obj instanceof C20889d ? (C20889d) obj : null;
            if (c20889d != null) {
                String name = field2.getName();
                C19981l.m26524f(name, "getName(...)");
                c26254a2 = new a.C26254a(c20889d.f67778b, name);
            }
            if (c26254a2 != null) {
                arrayList2.add(c26254a2);
            }
        }
        f67775r = arrayList2;
        Field[] fields2 = C20889d.class.getFields();
        C19981l.m26524f(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (C19981l.m26521c(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                C19981l.m26524f(name2, "getName(...)");
                c26254a = new a.C26254a(iIntValue, name2);
            } else {
                c26254a = null;
            }
            if (c26254a != null) {
                arrayList5.add(c26254a);
            }
        }
        f67776s = arrayList5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20889d(int i10, List<? extends AbstractC20888c> excludes) {
        C19981l.m26525g(excludes, "excludes");
        this.f67777a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i10 &= ~((AbstractC20888c) it.next()).mo27459a();
        }
        this.f67778b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m27460a(int i10) {
        return (this.f67778b & i10) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C20889d.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        C20889d c20889d = (C20889d) obj;
        return C19981l.m26521c(this.f67777a, c20889d.f67777a) && this.f67778b == c20889d.f67778b;
    }

    public final int hashCode() {
        return (this.f67777a.hashCode() * 31) + this.f67778b;
    }

    public final String toString() {
        Object next;
        Iterator it = f67775r.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a.C26254a) next).f67779a != this.f67778b);
        a.C26254a c26254a = (a.C26254a) next;
        String strM14454j0 = c26254a != null ? c26254a.f67780b : null;
        if (strM14454j0 == null) {
            ArrayList<a.C26254a> arrayList = f67776s;
            ArrayList arrayList2 = new ArrayList();
            for (a.C26254a c26254a2 : arrayList) {
                String str = m27460a(c26254a2.f67779a) ? c26254a2.f67780b : null;
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            strM14454j0 = C10083v.m14454j0(arrayList2, " | ", null, null, null, 62);
        }
        StringBuilder sbM3022h = C1787a.m3022h("DescriptorKindFilter(", strM14454j0, ", ");
        sbM3022h.append(this.f67777a);
        sbM3022h.append(')');
        return sbM3022h.toString();
    }

    public /* synthetic */ C20889d(int i10) {
        this(i10, C10085x.f36819a);
    }
}
