package p065cj;

import Gj.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import p020ai.n;
import p021aj.c;
import p042bi.A;
import p042bi.B;
import p042bi.C;
import p042bi.G;
import p042bi.o;
import p042bi.p;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class g implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List<String> f37356d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f37357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Integer> f37358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f37359c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37360a;

        static {
            int[] iArr = new int[bj.a.d.c.EnumC0441c.values().length];
            try {
                iArr[bj.a.d.c.EnumC0441c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bj.a.d.c.EnumC0441c.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bj.a.d.c.EnumC0441c.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37360a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String strJ0 = v.j0(o.t('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        List<String> listT = o.t(A.c.d(strJ0, "/Any"), A.c.d(strJ0, "/Nothing"), A.c.d(strJ0, "/Unit"), A.c.d(strJ0, "/Throwable"), A.c.d(strJ0, "/Number"), A.c.d(strJ0, "/Byte"), A.c.d(strJ0, "/Double"), A.c.d(strJ0, "/Float"), A.c.d(strJ0, "/Int"), A.c.d(strJ0, "/Long"), A.c.d(strJ0, "/Short"), A.c.d(strJ0, "/Boolean"), A.c.d(strJ0, "/Char"), A.c.d(strJ0, "/CharSequence"), A.c.d(strJ0, "/String"), A.c.d(strJ0, "/Comparable"), A.c.d(strJ0, "/Enum"), A.c.d(strJ0, "/Array"), A.c.d(strJ0, "/ByteArray"), A.c.d(strJ0, "/DoubleArray"), A.c.d(strJ0, "/FloatArray"), A.c.d(strJ0, "/IntArray"), A.c.d(strJ0, "/LongArray"), A.c.d(strJ0, "/ShortArray"), A.c.d(strJ0, "/BooleanArray"), A.c.d(strJ0, "/CharArray"), A.c.d(strJ0, "/Cloneable"), A.c.d(strJ0, "/Annotation"), A.c.d(strJ0, "/collections/Iterable"), A.c.d(strJ0, "/collections/MutableIterable"), A.c.d(strJ0, "/collections/Collection"), A.c.d(strJ0, "/collections/MutableCollection"), A.c.d(strJ0, "/collections/List"), A.c.d(strJ0, "/collections/MutableList"), A.c.d(strJ0, "/collections/Set"), A.c.d(strJ0, "/collections/MutableSet"), A.c.d(strJ0, "/collections/Map"), A.c.d(strJ0, "/collections/MutableMap"), A.c.d(strJ0, "/collections/Map.Entry"), A.c.d(strJ0, "/collections/MutableMap.MutableEntry"), A.c.d(strJ0, "/collections/Iterator"), A.c.d(strJ0, "/collections/MutableIterator"), A.c.d(strJ0, "/collections/ListIterator"), A.c.d(strJ0, "/collections/MutableListIterator"));
        f37356d = listT;
        B bT0 = v.T0(listT);
        int iN = G.n(p.A(bT0, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
        Iterator it = bT0.iterator();
        while (true) {
            C c10 = (C) it;
            if (!c10.f36212a.hasNext()) {
                return;
            }
            A a10 = (A) c10.next();
            linkedHashMap.put((String) a10.f36209b, Integer.valueOf(a10.f36208a));
        }
    }

    public g(String[] strings, Set set, ArrayList arrayList) {
        l.g(strings, "strings");
        this.f37357a = strings;
        this.f37358b = set;
        this.f37359c = arrayList;
    }

    @Override // p021aj.c
    public final boolean a(int i10) {
        return this.f37358b.contains(Integer.valueOf(i10));
    }

    @Override // p021aj.c
    public final String b(int i10) {
        return c(i10);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    @Override // p021aj.c
    public final String c(int i10) {
        String strC;
        bj.a.d.c cVar = (bj.a.d.c) this.f37359c.get(i10);
        int i11 = cVar.f36326b;
        if ((i11 & 4) == 4) {
            Object obj = cVar.f36329e;
            if (obj instanceof String) {
                strC = (String) obj;
            } else {
                p109ej.c cVar2 = (p109ej.c) obj;
                String strE = cVar2.E();
                if (cVar2.r()) {
                    cVar.f36329e = strE;
                }
                strC = strE;
            }
        } else if ((i11 & 2) == 2) {
            List<String> list = f37356d;
            int size = list.size();
            int i12 = cVar.f36328d;
            if (i12 < 0 || i12 >= size) {
                strC = this.f37357a[i10];
            } else {
                strC = list.get(i12);
            }
        } else {
            strC = this.f37357a[i10];
        }
        if (cVar.f36331g.size() >= 2) {
            List<Integer> list2 = cVar.f36331g;
            l.d(list2);
            Integer num = list2.get(0);
            Integer num2 = list2.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strC.length()) {
                strC = strC.substring(num.intValue(), num2.intValue());
                l.f(strC, "substring(...)");
            }
        }
        if (cVar.f36333j.size() >= 2) {
            List<Integer> list3 = cVar.f36333j;
            l.d(list3);
            Integer num3 = list3.get(0);
            Integer num4 = list3.get(1);
            l.d(strC);
            strC = w.C(strC, (char) num3.intValue(), (char) num4.intValue());
        }
        bj.a.d.c.EnumC0441c enumC0441c = cVar.f36330f;
        if (enumC0441c == null) {
            enumC0441c = bj.a.d.c.EnumC0441c.NONE;
        }
        int i13 = a.f37360a[enumC0441c.ordinal()];
        if (i13 != 1) {
            if (i13 == 2) {
                l.d(strC);
                strC = w.C(strC, '$', '.');
            } else {
                if (i13 != 3) {
                    throw new n();
                }
                if (strC.length() >= 2) {
                    strC = strC.substring(1, strC.length() - 1);
                    l.f(strC, "substring(...)");
                }
                strC = w.C(strC, '$', '.');
            }
        }
        l.d(strC);
        return strC;
    }
}
