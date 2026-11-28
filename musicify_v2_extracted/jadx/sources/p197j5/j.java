package p197j5;

import Bi.e;
import Gj.A;
import Gj.s;
import Gj.w;
import J3.C;
import N5.b0;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.v;
import p042bi.x;
import p042bi.y;
import p064ci.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f60200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractSet f60201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractSet f60202d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f60203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f60204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f60205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f60206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f60207e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f60208f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f60209g;

        public a(int i10, String name, String type, String str, boolean z10, int i11) {
            l.g(name, "name");
            l.g(type, "type");
            this.f60203a = name;
            this.f60204b = type;
            this.f60205c = z10;
            this.f60206d = i10;
            this.f60207e = str;
            this.f60208f = i11;
            String upperCase = type.toUpperCase(Locale.ROOT);
            l.f(upperCase, "toUpperCase(...)");
            this.f60209g = A.F(upperCase, "INT", false) ? 3 : (A.F(upperCase, "CHAR", false) || A.F(upperCase, "CLOB", false) || A.F(upperCase, "TEXT", false)) ? 2 : A.F(upperCase, "BLOB", false) ? 5 : (A.F(upperCase, "REAL", false) || A.F(upperCase, "FLOA", false) || A.F(upperCase, "DOUB", false)) ? 4 : 1;
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if ((this.f60206d > 0) == (aVar.f60206d > 0) && l.c(this.f60203a, aVar.f60203a) && this.f60205c == aVar.f60205c) {
                        int i10 = aVar.f60208f;
                        String str = aVar.f60207e;
                        int i11 = this.f60208f;
                        String str2 = this.f60207e;
                        if ((i11 != 1 || i10 != 2 || str2 == null || m.a(str2, str)) && ((i11 != 2 || i10 != 1 || str == null || m.a(str, str2)) && ((i11 == 0 || i11 != i10 || (str2 == null ? str == null : m.a(str2, str))) && this.f60209g == aVar.f60209g))) {
                        }
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (((((this.f60203a.hashCode() * 31) + this.f60209g) * 31) + (this.f60205c ? 1231 : 1237)) * 31) + this.f60206d;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("\n            |Column {\n            |   name = '");
            sb2.append(this.f60203a);
            sb2.append("',\n            |   type = '");
            sb2.append(this.f60204b);
            sb2.append("',\n            |   affinity = '");
            sb2.append(this.f60209g);
            sb2.append("',\n            |   notNull = '");
            sb2.append(this.f60205c);
            sb2.append("',\n            |   primaryKeyPosition = '");
            sb2.append(this.f60206d);
            sb2.append("',\n            |   defaultValue = '");
            String str = this.f60207e;
            if (str == null) {
                str = "undefined";
            }
            sb2.append(str);
            sb2.append("'\n            |}\n        ");
            return s.j(s.m(sb2.toString()), "    ");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static j a(String str, p295o5.a aVar) throws Exception {
            Map mapB;
            i iVarE;
            p295o5.c cVarJ0 = aVar.J0("PRAGMA table_info(`" + str + "`)");
            try {
                long j10 = 0;
                if (cVarJ0.H0()) {
                    int iC = e.c(cVarJ0, "name");
                    int iC2 = e.c(cVarJ0, "type");
                    int iC3 = e.c(cVarJ0, "notnull");
                    int iC4 = e.c(cVarJ0, "pk");
                    int iC5 = e.c(cVarJ0, "dflt_value");
                    p064ci.c cVar = new p064ci.c();
                    do {
                        String strY0 = cVarJ0.y0(iC);
                        cVar.put(strY0, new a((int) cVarJ0.n0(iC4), strY0, cVarJ0.y0(iC2), cVarJ0.N(iC5) ? null : cVarJ0.y0(iC5), cVarJ0.n0(iC3) != 0, 2));
                    } while (cVarJ0.H0());
                    mapB = cVar.b();
                    cVarJ0.close();
                } else {
                    mapB = y.f36259a;
                    cVarJ0.close();
                }
                p295o5.c cVarJ1 = aVar.J0("PRAGMA foreign_key_list(`" + str + "`)");
                try {
                    int iC6 = e.c(cVarJ1, "id");
                    int iC7 = e.c(cVarJ1, "seq");
                    int iC8 = e.c(cVarJ1, "table");
                    int iC9 = e.c(cVarJ1, "on_delete");
                    int iC10 = e.c(cVarJ1, "on_update");
                    List<e> listB = i.b(cVarJ1);
                    cVarJ1.reset();
                    i iVar = new i();
                    while (cVarJ1.H0()) {
                        if (cVarJ1.n0(iC7) == j10) {
                            int iN0 = (int) cVarJ1.n0(iC6);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            int i10 = iC6;
                            ArrayList<e> arrayList3 = new ArrayList();
                            for (Object obj : listB) {
                                int i11 = iC7;
                                List<e> list = listB;
                                if (((e) obj).f60191a == iN0) {
                                    arrayList3.add(obj);
                                }
                                iC7 = i11;
                                listB = list;
                            }
                            int i12 = iC7;
                            List<e> list2 = listB;
                            for (e eVar : arrayList3) {
                                arrayList.add(eVar.f60193c);
                                arrayList2.add(eVar.f60194d);
                            }
                            iVar.add(new c(cVarJ1.y0(iC8), cVarJ1.y0(iC9), cVarJ1.y0(iC10), arrayList, arrayList2));
                            iC6 = i10;
                            iC7 = i12;
                            listB = list2;
                            j10 = 0;
                        }
                    }
                    i iVarE2 = G.b.e(iVar);
                    cVarJ1.close();
                    p295o5.c cVarJ2 = aVar.J0("PRAGMA index_list(`" + str + "`)");
                    try {
                        int iC11 = e.c(cVarJ2, "name");
                        int iC12 = e.c(cVarJ2, TtmlNode.ATTR_TTS_ORIGIN);
                        int iC13 = e.c(cVarJ2, "unique");
                        if (iC11 != -1 && iC12 != -1 && iC13 != -1) {
                            i iVar2 = new i();
                            while (true) {
                                if (!cVarJ2.H0()) {
                                    iVarE = G.b.e(iVar2);
                                    cVarJ2.close();
                                    break;
                                }
                                if ("c".equals(cVarJ2.y0(iC12))) {
                                    d dVarC = i.c(aVar, cVarJ2.y0(iC11), cVarJ2.n0(iC13) == 1);
                                    if (dVarC == null) {
                                        cVarJ2.close();
                                    } else {
                                        iVar2.add(dVarC);
                                    }
                                }
                            }
                            return new j(str, mapB, iVarE2, iVarE);
                        }
                        cVarJ2.close();
                        iVarE = null;
                        return new j(str, mapB, iVarE2, iVarE);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            b0.b(cVarJ2, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        b0.b(cVarJ1, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    b0.b(cVarJ0, th6);
                    throw th7;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f60210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f60211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f60212c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<String> f60213d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<String> f60214e;

        public c(String referenceTable, String onDelete, String onUpdate, List<String> list, List<String> list2) {
            l.g(referenceTable, "referenceTable");
            l.g(onDelete, "onDelete");
            l.g(onUpdate, "onUpdate");
            this.f60210a = referenceTable;
            this.f60211b = onDelete;
            this.f60212c = onUpdate;
            this.f60213d = list;
            this.f60214e = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (l.c(this.f60210a, cVar.f60210a) && l.c(this.f60211b, cVar.f60211b) && l.c(this.f60212c, cVar.f60212c) && l.c(this.f60213d, cVar.f60213d)) {
                return l.c(this.f60214e, cVar.f60214e);
            }
            return false;
        }

        public final int hashCode() {
            return this.f60214e.hashCode() + F9.i.d(C.a(C.a(this.f60210a.hashCode() * 31, 31, this.f60211b), 31, this.f60212c), 31, this.f60213d);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("\n            |ForeignKey {\n            |   referenceTable = '");
            sb2.append(this.f60210a);
            sb2.append("',\n            |   onDelete = '");
            sb2.append(this.f60211b);
            sb2.append("',\n            |   onUpdate = '");
            sb2.append(this.f60212c);
            sb2.append("',\n            |   columnNames = {");
            s.j(v.j0(v.D0(this.f60213d), ",", null, null, null, 62), "    ");
            s.j("},", "    ");
            Unit unit = Unit.f62964a;
            sb2.append(unit);
            sb2.append("\n            |   referenceColumnNames = {");
            s.j(v.j0(v.D0(this.f60214e), ",", null, null, null, 62), "    ");
            s.j(" }", "    ");
            sb2.append(unit);
            sb2.append("\n            |}\n        ");
            return s.j(s.m(sb2.toString()), "    ");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f60215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f60216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<String> f60217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<String> f60218d;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
        public d(String name, boolean z10, List<String> list, List<String> list2) {
            l.g(name, "name");
            this.f60215a = name;
            this.f60216b = z10;
            this.f60217c = list;
            this.f60218d = list2;
            List<String> arrayList = list2;
            if (arrayList.isEmpty()) {
                int size = list.size();
                arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add("ASC");
                }
            }
            this.f60218d = (List) arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f60216b == dVar.f60216b && this.f60217c.equals(dVar.f60217c) && l.c(this.f60218d, dVar.f60218d)) {
                    String str = this.f60215a;
                    boolean zE = w.E(str, "index_", false);
                    String str2 = dVar.f60215a;
                    return zE ? w.E(str2, "index_", false) : str.equals(str2);
                }
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f60215a;
            return this.f60218d.hashCode() + F9.i.d((((w.E(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f60216b ? 1 : 0)) * 31, 31, this.f60217c);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("\n            |Index {\n            |   name = '");
            sb2.append(this.f60215a);
            sb2.append("',\n            |   unique = '");
            sb2.append(this.f60216b);
            sb2.append("',\n            |   columns = {");
            s.j(v.j0(this.f60217c, ",", null, null, null, 62), "    ");
            s.j("},", "    ");
            Unit unit = Unit.f62964a;
            sb2.append(unit);
            sb2.append("\n            |   orders = {");
            s.j(v.j0(this.f60218d, ",", null, null, null, 62), "    ");
            s.j(" }", "    ");
            sb2.append(unit);
            sb2.append("\n            |}\n        ");
            return s.j(s.m(sb2.toString()), "    ");
        }
    }

    public j(String str, Map map, AbstractSet foreignKeys, AbstractSet abstractSet) {
        l.g(foreignKeys, "foreignKeys");
        this.f60199a = str;
        this.f60200b = map;
        this.f60201c = foreignKeys;
        this.f60202d = abstractSet;
    }

    public final boolean equals(Object obj) {
        AbstractSet abstractSet;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (!this.f60199a.equals(jVar.f60199a) || !this.f60200b.equals(jVar.f60200b) || !l.c(this.f60201c, jVar.f60201c)) {
            return false;
        }
        AbstractSet abstractSet2 = this.f60202d;
        if (abstractSet2 == null || (abstractSet = jVar.f60202d) == null) {
            return true;
        }
        return abstractSet2.equals(abstractSet);
    }

    public final int hashCode() {
        return this.f60201c.hashCode() + ((this.f60200b.hashCode() + (this.f60199a.hashCode() * 31)) * 31);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Map] */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb2.append(this.f60199a);
        sb2.append("',\n            |    columns = {");
        sb2.append(m.b(v.E0(this.f60200b.values(), new k())));
        sb2.append("\n            |    foreignKeys = {");
        sb2.append(m.b(this.f60201c));
        sb2.append("\n            |    indices = {");
        AbstractSet abstractSet = this.f60202d;
        sb2.append(m.b(abstractSet != null ? v.E0(abstractSet, new l()) : x.f36258a));
        sb2.append("\n            |}\n        ");
        return s.m(sb2.toString());
    }
}
