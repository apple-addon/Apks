package p707j5;

import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import ci.C10360c;
import ci.C10366i;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0414e;
import p118F9.C1363i;
import p129G.C1477b;
import p149Gj.C1708A;
import p149Gj.C1728s;
import p149Gj.C1732w;
import p195J3.C2448C;
import p279N5.C3874b0;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;

/* JADX INFO: renamed from: j5.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19311j {

    /* JADX INFO: renamed from: a */
    public final String f61770a;

    /* JADX INFO: renamed from: b */
    public final Object f61771b;

    /* JADX INFO: renamed from: c */
    public final AbstractSet f61772c;

    /* JADX INFO: renamed from: d */
    public final AbstractSet f61773d;

    /* JADX INFO: renamed from: j5.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f61774a;

        /* JADX INFO: renamed from: b */
        public final String f61775b;

        /* JADX INFO: renamed from: c */
        public final boolean f61776c;

        /* JADX INFO: renamed from: d */
        public final int f61777d;

        /* JADX INFO: renamed from: e */
        public final String f61778e;

        /* JADX INFO: renamed from: f */
        public final int f61779f;

        /* JADX INFO: renamed from: g */
        public final int f61780g;

        public a(int i10, String name, String type, String str, boolean z10, int i11) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(type, "type");
            this.f61774a = name;
            this.f61775b = type;
            this.f61776c = z10;
            this.f61777d = i10;
            this.f61778e = str;
            this.f61779f = i11;
            String upperCase = type.toUpperCase(Locale.ROOT);
            C19981l.m26524f(upperCase, "toUpperCase(...)");
            this.f61780g = C1708A.m2849F(upperCase, "INT", false) ? 3 : (C1708A.m2849F(upperCase, "CHAR", false) || C1708A.m2849F(upperCase, "CLOB", false) || C1708A.m2849F(upperCase, "TEXT", false)) ? 2 : C1708A.m2849F(upperCase, "BLOB", false) ? 5 : (C1708A.m2849F(upperCase, "REAL", false) || C1708A.m2849F(upperCase, "FLOA", false) || C1708A.m2849F(upperCase, "DOUB", false)) ? 4 : 1;
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if ((this.f61777d > 0) == (aVar.f61777d > 0) && C19981l.m26521c(this.f61774a, aVar.f61774a) && this.f61776c == aVar.f61776c) {
                        int i10 = aVar.f61779f;
                        String str = aVar.f61778e;
                        int i11 = this.f61779f;
                        String str2 = this.f61778e;
                        if ((i11 != 1 || i10 != 2 || str2 == null || C19314m.m25642a(str2, str)) && ((i11 != 2 || i10 != 1 || str == null || C19314m.m25642a(str, str2)) && ((i11 == 0 || i11 != i10 || (str2 == null ? str == null : C19314m.m25642a(str2, str))) && this.f61780g == aVar.f61780g))) {
                        }
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (((((this.f61774a.hashCode() * 31) + this.f61780g) * 31) + (this.f61776c ? 1231 : 1237)) * 31) + this.f61777d;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("\n            |Column {\n            |   name = '");
            sb2.append(this.f61774a);
            sb2.append("',\n            |   type = '");
            sb2.append(this.f61775b);
            sb2.append("',\n            |   affinity = '");
            sb2.append(this.f61780g);
            sb2.append("',\n            |   notNull = '");
            sb2.append(this.f61776c);
            sb2.append("',\n            |   primaryKeyPosition = '");
            sb2.append(this.f61777d);
            sb2.append("',\n            |   defaultValue = '");
            String str = this.f61778e;
            if (str == null) {
                str = "undefined";
            }
            sb2.append(str);
            sb2.append("'\n            |}\n        ");
            return C1728s.m2960j(C1728s.m2963m(sb2.toString()), "    ");
        }
    }

    /* JADX INFO: renamed from: j5.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static C19311j m25641a(String str, InterfaceC21050a interfaceC21050a) throws Exception {
            Map mapM14842b;
            C10366i c10366iM2531e;
            InterfaceC21052c interfaceC21052cMo24558J0 = interfaceC21050a.mo24558J0("PRAGMA table_info(`" + str + "`)");
            try {
                long j10 = 0;
                if (interfaceC21052cMo24558J0.mo13839H0()) {
                    int iM734c = C0414e.m734c(interfaceC21052cMo24558J0, "name");
                    int iM734c2 = C0414e.m734c(interfaceC21052cMo24558J0, "type");
                    int iM734c3 = C0414e.m734c(interfaceC21052cMo24558J0, "notnull");
                    int iM734c4 = C0414e.m734c(interfaceC21052cMo24558J0, "pk");
                    int iM734c5 = C0414e.m734c(interfaceC21052cMo24558J0, "dflt_value");
                    C10360c c10360c = new C10360c();
                    do {
                        String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(iM734c);
                        c10360c.put(strMo13849y0, new a((int) interfaceC21052cMo24558J0.mo13845n0(iM734c4), strMo13849y0, interfaceC21052cMo24558J0.mo13849y0(iM734c2), interfaceC21052cMo24558J0.mo13841N(iM734c5) ? null : interfaceC21052cMo24558J0.mo13849y0(iM734c5), interfaceC21052cMo24558J0.mo13845n0(iM734c3) != 0, 2));
                    } while (interfaceC21052cMo24558J0.mo13839H0());
                    mapM14842b = c10360c.m14842b();
                    interfaceC21052cMo24558J0.close();
                } else {
                    mapM14842b = C10086y.f36820a;
                    interfaceC21052cMo24558J0.close();
                }
                InterfaceC21052c interfaceC21052cMo24558J1 = interfaceC21050a.mo24558J0("PRAGMA foreign_key_list(`" + str + "`)");
                try {
                    int iM734c6 = C0414e.m734c(interfaceC21052cMo24558J1, "id");
                    int iM734c7 = C0414e.m734c(interfaceC21052cMo24558J1, "seq");
                    int iM734c8 = C0414e.m734c(interfaceC21052cMo24558J1, "table");
                    int iM734c9 = C0414e.m734c(interfaceC21052cMo24558J1, "on_delete");
                    int iM734c10 = C0414e.m734c(interfaceC21052cMo24558J1, "on_update");
                    List<C19306e> listM25639b = C19310i.m25639b(interfaceC21052cMo24558J1);
                    interfaceC21052cMo24558J1.reset();
                    C10366i c10366i = new C10366i();
                    while (interfaceC21052cMo24558J1.mo13839H0()) {
                        if (interfaceC21052cMo24558J1.mo13845n0(iM734c7) == j10) {
                            int iMo13845n0 = (int) interfaceC21052cMo24558J1.mo13845n0(iM734c6);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            int i10 = iM734c6;
                            ArrayList<C19306e> arrayList3 = new ArrayList();
                            for (Object obj : listM25639b) {
                                int i11 = iM734c7;
                                List<C19306e> list = listM25639b;
                                if (((C19306e) obj).f61762a == iMo13845n0) {
                                    arrayList3.add(obj);
                                }
                                iM734c7 = i11;
                                listM25639b = list;
                            }
                            int i12 = iM734c7;
                            List<C19306e> list2 = listM25639b;
                            for (C19306e c19306e : arrayList3) {
                                arrayList.add(c19306e.f61764c);
                                arrayList2.add(c19306e.f61765d);
                            }
                            c10366i.add(new c(interfaceC21052cMo24558J1.mo13849y0(iM734c8), interfaceC21052cMo24558J1.mo13849y0(iM734c9), interfaceC21052cMo24558J1.mo13849y0(iM734c10), arrayList, arrayList2));
                            iM734c6 = i10;
                            iM734c7 = i12;
                            listM25639b = list2;
                            j10 = 0;
                        }
                    }
                    C10366i c10366iM2531e2 = C1477b.m2531e(c10366i);
                    interfaceC21052cMo24558J1.close();
                    InterfaceC21052c interfaceC21052cMo24558J2 = interfaceC21050a.mo24558J0("PRAGMA index_list(`" + str + "`)");
                    try {
                        int iM734c11 = C0414e.m734c(interfaceC21052cMo24558J2, "name");
                        int iM734c12 = C0414e.m734c(interfaceC21052cMo24558J2, TtmlNode.ATTR_TTS_ORIGIN);
                        int iM734c13 = C0414e.m734c(interfaceC21052cMo24558J2, "unique");
                        if (iM734c11 != -1 && iM734c12 != -1 && iM734c13 != -1) {
                            C10366i c10366i2 = new C10366i();
                            while (true) {
                                if (!interfaceC21052cMo24558J2.mo13839H0()) {
                                    c10366iM2531e = C1477b.m2531e(c10366i2);
                                    interfaceC21052cMo24558J2.close();
                                    break;
                                }
                                if ("c".equals(interfaceC21052cMo24558J2.mo13849y0(iM734c12))) {
                                    d dVarM25640c = C19310i.m25640c(interfaceC21050a, interfaceC21052cMo24558J2.mo13849y0(iM734c11), interfaceC21052cMo24558J2.mo13845n0(iM734c13) == 1);
                                    if (dVarM25640c == null) {
                                        interfaceC21052cMo24558J2.close();
                                    } else {
                                        c10366i2.add(dVarM25640c);
                                    }
                                }
                            }
                            return new C19311j(str, mapM14842b, c10366iM2531e2, c10366iM2531e);
                        }
                        interfaceC21052cMo24558J2.close();
                        c10366iM2531e = null;
                        return new C19311j(str, mapM14842b, c10366iM2531e2, c10366iM2531e);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C3874b0.m5957b(interfaceC21052cMo24558J2, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        C3874b0.m5957b(interfaceC21052cMo24558J1, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    C3874b0.m5957b(interfaceC21052cMo24558J0, th6);
                    throw th7;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j5.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f61781a;

        /* JADX INFO: renamed from: b */
        public final String f61782b;

        /* JADX INFO: renamed from: c */
        public final String f61783c;

        /* JADX INFO: renamed from: d */
        public final List<String> f61784d;

        /* JADX INFO: renamed from: e */
        public final List<String> f61785e;

        public c(String referenceTable, String onDelete, String onUpdate, List<String> list, List<String> list2) {
            C19981l.m26525g(referenceTable, "referenceTable");
            C19981l.m26525g(onDelete, "onDelete");
            C19981l.m26525g(onUpdate, "onUpdate");
            this.f61781a = referenceTable;
            this.f61782b = onDelete;
            this.f61783c = onUpdate;
            this.f61784d = list;
            this.f61785e = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (C19981l.m26521c(this.f61781a, cVar.f61781a) && C19981l.m26521c(this.f61782b, cVar.f61782b) && C19981l.m26521c(this.f61783c, cVar.f61783c) && C19981l.m26521c(this.f61784d, cVar.f61784d)) {
                return C19981l.m26521c(this.f61785e, cVar.f61785e);
            }
            return false;
        }

        public final int hashCode() {
            return this.f61785e.hashCode() + C1363i.m2293d(C2448C.m3853a(C2448C.m3853a(this.f61781a.hashCode() * 31, 31, this.f61782b), 31, this.f61783c), 31, this.f61784d);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("\n            |ForeignKey {\n            |   referenceTable = '");
            sb2.append(this.f61781a);
            sb2.append("',\n            |   onDelete = '");
            sb2.append(this.f61782b);
            sb2.append("',\n            |   onUpdate = '");
            sb2.append(this.f61783c);
            sb2.append("',\n            |   columnNames = {");
            C1728s.m2960j(C10083v.m14454j0(C10083v.m14417D0(this.f61784d), ",", null, null, null, 62), "    ");
            C1728s.m2960j("},", "    ");
            Unit unit = Unit.f64582a;
            sb2.append(unit);
            sb2.append("\n            |   referenceColumnNames = {");
            C1728s.m2960j(C10083v.m14454j0(C10083v.m14417D0(this.f61785e), ",", null, null, null, 62), "    ");
            C1728s.m2960j(" }", "    ");
            sb2.append(unit);
            sb2.append("\n            |}\n        ");
            return C1728s.m2960j(C1728s.m2963m(sb2.toString()), "    ");
        }
    }

    /* JADX INFO: renamed from: j5.j$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final String f61786a;

        /* JADX INFO: renamed from: b */
        public final boolean f61787b;

        /* JADX INFO: renamed from: c */
        public final List<String> f61788c;

        /* JADX INFO: renamed from: d */
        public final List<String> f61789d;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
        public d(String name, boolean z10, List<String> list, List<String> list2) {
            C19981l.m26525g(name, "name");
            this.f61786a = name;
            this.f61787b = z10;
            this.f61788c = list;
            this.f61789d = list2;
            List<String> arrayList = list2;
            if (arrayList.isEmpty()) {
                int size = list.size();
                arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add("ASC");
                }
            }
            this.f61789d = (List) arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f61787b == dVar.f61787b && this.f61788c.equals(dVar.f61788c) && C19981l.m26521c(this.f61789d, dVar.f61789d)) {
                    String str = this.f61786a;
                    boolean zM2973E = C1732w.m2973E(str, "index_", false);
                    String str2 = dVar.f61786a;
                    return zM2973E ? C1732w.m2973E(str2, "index_", false) : str.equals(str2);
                }
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f61786a;
            return this.f61789d.hashCode() + C1363i.m2293d((((C1732w.m2973E(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f61787b ? 1 : 0)) * 31, 31, this.f61788c);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("\n            |Index {\n            |   name = '");
            sb2.append(this.f61786a);
            sb2.append("',\n            |   unique = '");
            sb2.append(this.f61787b);
            sb2.append("',\n            |   columns = {");
            C1728s.m2960j(C10083v.m14454j0(this.f61788c, ",", null, null, null, 62), "    ");
            C1728s.m2960j("},", "    ");
            Unit unit = Unit.f64582a;
            sb2.append(unit);
            sb2.append("\n            |   orders = {");
            C1728s.m2960j(C10083v.m14454j0(this.f61789d, ",", null, null, null, 62), "    ");
            C1728s.m2960j(" }", "    ");
            sb2.append(unit);
            sb2.append("\n            |}\n        ");
            return C1728s.m2960j(C1728s.m2963m(sb2.toString()), "    ");
        }
    }

    public C19311j(String str, Map map, AbstractSet foreignKeys, AbstractSet abstractSet) {
        C19981l.m26525g(foreignKeys, "foreignKeys");
        this.f61770a = str;
        this.f61771b = map;
        this.f61772c = foreignKeys;
        this.f61773d = abstractSet;
    }

    public final boolean equals(Object obj) {
        AbstractSet abstractSet;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19311j)) {
            return false;
        }
        C19311j c19311j = (C19311j) obj;
        if (!this.f61770a.equals(c19311j.f61770a) || !this.f61771b.equals(c19311j.f61771b) || !C19981l.m26521c(this.f61772c, c19311j.f61772c)) {
            return false;
        }
        AbstractSet abstractSet2 = this.f61773d;
        if (abstractSet2 == null || (abstractSet = c19311j.f61773d) == null) {
            return true;
        }
        return abstractSet2.equals(abstractSet);
    }

    public final int hashCode() {
        return this.f61772c.hashCode() + ((this.f61771b.hashCode() + (this.f61770a.hashCode() * 31)) * 31);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Map] */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb2.append(this.f61770a);
        sb2.append("',\n            |    columns = {");
        sb2.append(C19314m.m25643b(C10083v.m14418E0(this.f61771b.values(), new C19312k())));
        sb2.append("\n            |    foreignKeys = {");
        sb2.append(C19314m.m25643b(this.f61772c));
        sb2.append("\n            |    indices = {");
        AbstractSet abstractSet = this.f61773d;
        sb2.append(C19314m.m25643b(abstractSet != null ? C10083v.m14418E0(abstractSet, new C19313l()) : C10085x.f36819a));
        sb2.append("\n            |}\n        ");
        return C1728s.m2963m(sb2.toString());
    }
}
