package fk;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: fk.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4956a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p088dk.e[] f58296a = new p088dk.e[0];

    public static final Set<String> a(p088dk.e eVar) {
        kotlin.jvm.internal.l.g(eVar, "<this>");
        if (eVar instanceof InterfaceC4969l) {
            return ((InterfaceC4969l) eVar).a();
        }
        HashSet hashSet = new HashSet(eVar.d());
        int iD = eVar.d();
        for (int i10 = 0; i10 < iD; i10++) {
            hashSet.add(eVar.e(i10));
        }
        return hashSet;
    }

    public static final p088dk.e[] b(List<? extends p088dk.e> list) {
        p088dk.e[] eVarArr;
        List<? extends p088dk.e> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (eVarArr = (p088dk.e[]) list.toArray(new p088dk.e[0])) == null) ? f58296a : eVarArr;
    }

    public static final void c(p445vi.d dVar) {
        kotlin.jvm.internal.l.g(dVar, "<this>");
        String strI = dVar.i();
        if (strI == null) {
            strI = "<local class name not available>";
        }
        throw new p044bk.i(F9.j.c("Serializer for class '", strI, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
    }
}
