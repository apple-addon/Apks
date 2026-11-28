package p583cj;

import ai.C8537n;
import bi.C10049A;
import bi.C10050B;
import bi.C10051C;
import bi.C10055G;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bj.C10088a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p149Gj.C1732w;
import p552aj.InterfaceC8552c;
import p626ej.AbstractC18315c;

/* JADX INFO: renamed from: cj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C10373g implements InterfaceC8552c {

    /* JADX INFO: renamed from: d */
    public static final List<String> f37939d;

    /* JADX INFO: renamed from: a */
    public final String[] f37940a;

    /* JADX INFO: renamed from: b */
    public final Set<Integer> f37941b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f37942c;

    /* JADX INFO: renamed from: cj.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37943a;

        static {
            int[] iArr = new int[C10088a.d.c.EnumC26134c.values().length];
            try {
                iArr[C10088a.d.c.EnumC26134c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C10088a.d.c.EnumC26134c.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C10088a.d.c.EnumC26134c.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37943a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String strM14454j0 = C10083v.m14454j0(C10076o.m14390t('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        List<String> listM14390t = C10076o.m14390t(C0002c.m10d(strM14454j0, "/Any"), C0002c.m10d(strM14454j0, "/Nothing"), C0002c.m10d(strM14454j0, "/Unit"), C0002c.m10d(strM14454j0, "/Throwable"), C0002c.m10d(strM14454j0, "/Number"), C0002c.m10d(strM14454j0, "/Byte"), C0002c.m10d(strM14454j0, "/Double"), C0002c.m10d(strM14454j0, "/Float"), C0002c.m10d(strM14454j0, "/Int"), C0002c.m10d(strM14454j0, "/Long"), C0002c.m10d(strM14454j0, "/Short"), C0002c.m10d(strM14454j0, "/Boolean"), C0002c.m10d(strM14454j0, "/Char"), C0002c.m10d(strM14454j0, "/CharSequence"), C0002c.m10d(strM14454j0, "/String"), C0002c.m10d(strM14454j0, "/Comparable"), C0002c.m10d(strM14454j0, "/Enum"), C0002c.m10d(strM14454j0, "/Array"), C0002c.m10d(strM14454j0, "/ByteArray"), C0002c.m10d(strM14454j0, "/DoubleArray"), C0002c.m10d(strM14454j0, "/FloatArray"), C0002c.m10d(strM14454j0, "/IntArray"), C0002c.m10d(strM14454j0, "/LongArray"), C0002c.m10d(strM14454j0, "/ShortArray"), C0002c.m10d(strM14454j0, "/BooleanArray"), C0002c.m10d(strM14454j0, "/CharArray"), C0002c.m10d(strM14454j0, "/Cloneable"), C0002c.m10d(strM14454j0, "/Annotation"), C0002c.m10d(strM14454j0, "/collections/Iterable"), C0002c.m10d(strM14454j0, "/collections/MutableIterable"), C0002c.m10d(strM14454j0, "/collections/Collection"), C0002c.m10d(strM14454j0, "/collections/MutableCollection"), C0002c.m10d(strM14454j0, "/collections/List"), C0002c.m10d(strM14454j0, "/collections/MutableList"), C0002c.m10d(strM14454j0, "/collections/Set"), C0002c.m10d(strM14454j0, "/collections/MutableSet"), C0002c.m10d(strM14454j0, "/collections/Map"), C0002c.m10d(strM14454j0, "/collections/MutableMap"), C0002c.m10d(strM14454j0, "/collections/Map.Entry"), C0002c.m10d(strM14454j0, "/collections/MutableMap.MutableEntry"), C0002c.m10d(strM14454j0, "/collections/Iterator"), C0002c.m10d(strM14454j0, "/collections/MutableIterator"), C0002c.m10d(strM14454j0, "/collections/ListIterator"), C0002c.m10d(strM14454j0, "/collections/MutableListIterator"));
        f37939d = listM14390t;
        C10050B c10050bM14437T0 = C10083v.m14437T0(listM14390t);
        int iM14317n = C10055G.m14317n(C10077p.m14397A(c10050bM14437T0, 10));
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
        Iterator it = c10050bM14437T0.iterator();
        while (true) {
            C10051C c10051c = (C10051C) it;
            if (!c10051c.f36773a.hasNext()) {
                return;
            }
            C10049A c10049a = (C10049A) c10051c.next();
            linkedHashMap.put((String) c10049a.f36770b, Integer.valueOf(c10049a.f36769a));
        }
    }

    public C10373g(String[] strings, Set set, ArrayList arrayList) {
        C19981l.m26525g(strings, "strings");
        this.f37940a = strings;
        this.f37941b = set;
        this.f37942c = arrayList;
    }

    @Override // p552aj.InterfaceC8552c
    /* JADX INFO: renamed from: a */
    public final boolean mo11041a(int i10) {
        return this.f37941b.contains(Integer.valueOf(i10));
    }

    @Override // p552aj.InterfaceC8552c
    /* JADX INFO: renamed from: b */
    public final String mo11042b(int i10) {
        return mo11043c(i10);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    @Override // p552aj.InterfaceC8552c
    /* JADX INFO: renamed from: c */
    public final String mo11043c(int i10) {
        String strM2971C;
        C10088a.d.c cVar = (C10088a.d.c) this.f37942c.get(i10);
        int i11 = cVar.f36889b;
        if ((i11 & 4) == 4) {
            Object obj = cVar.f36892e;
            if (obj instanceof String) {
                strM2971C = (String) obj;
            } else {
                AbstractC18315c abstractC18315c = (AbstractC18315c) obj;
                String strM24343E = abstractC18315c.m24343E();
                if (abstractC18315c.mo24350r()) {
                    cVar.f36892e = strM24343E;
                }
                strM2971C = strM24343E;
            }
        } else if ((i11 & 2) == 2) {
            List<String> list = f37939d;
            int size = list.size();
            int i12 = cVar.f36891d;
            if (i12 < 0 || i12 >= size) {
                strM2971C = this.f37940a[i10];
            } else {
                strM2971C = list.get(i12);
            }
        } else {
            strM2971C = this.f37940a[i10];
        }
        if (cVar.f36894g.size() >= 2) {
            List<Integer> list2 = cVar.f36894g;
            C19981l.m26522d(list2);
            Integer num = list2.get(0);
            Integer num2 = list2.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strM2971C.length()) {
                strM2971C = strM2971C.substring(num.intValue(), num2.intValue());
                C19981l.m26524f(strM2971C, "substring(...)");
            }
        }
        if (cVar.f36896j.size() >= 2) {
            List<Integer> list3 = cVar.f36896j;
            C19981l.m26522d(list3);
            Integer num3 = list3.get(0);
            Integer num4 = list3.get(1);
            C19981l.m26522d(strM2971C);
            strM2971C = C1732w.m2971C(strM2971C, (char) num3.intValue(), (char) num4.intValue());
        }
        C10088a.d.c.EnumC26134c enumC26134c = cVar.f36893f;
        if (enumC26134c == null) {
            enumC26134c = C10088a.d.c.EnumC26134c.NONE;
        }
        int i13 = a.f37943a[enumC26134c.ordinal()];
        if (i13 != 1) {
            if (i13 == 2) {
                C19981l.m26522d(strM2971C);
                strM2971C = C1732w.m2971C(strM2971C, '$', '.');
            } else {
                if (i13 != 3) {
                    throw new C8537n();
                }
                if (strM2971C.length() >= 2) {
                    strM2971C = strM2971C.substring(1, strM2971C.length() - 1);
                    C19981l.m26524f(strM2971C, "substring(...)");
                }
                strM2971C = C1732w.m2971C(strM2971C, '$', '.');
            }
        }
        C19981l.m26522d(strM2971C);
        return strM2971C;
    }
}
