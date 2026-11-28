package fk;

import dk.InterfaceC18177e;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p569bk.C10097i;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: fk.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18538a0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC18177e[] f59846a = new InterfaceC18177e[0];

    /* JADX INFO: renamed from: a */
    public static final Set<String> m24718a(InterfaceC18177e interfaceC18177e) {
        C19981l.m26525g(interfaceC18177e, "<this>");
        if (interfaceC18177e instanceof InterfaceC18559l) {
            return ((InterfaceC18559l) interfaceC18177e).mo24203a();
        }
        HashSet hashSet = new HashSet(interfaceC18177e.mo24197d());
        int iMo24197d = interfaceC18177e.mo24197d();
        for (int i10 = 0; i10 < iMo24197d; i10++) {
            hashSet.add(interfaceC18177e.mo24198e(i10));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC18177e[] m24719b(List<? extends InterfaceC18177e> list) {
        InterfaceC18177e[] interfaceC18177eArr;
        List<? extends InterfaceC18177e> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (interfaceC18177eArr = (InterfaceC18177e[]) list.toArray(new InterfaceC18177e[0])) == null) ? f59846a : interfaceC18177eArr;
    }

    /* JADX INFO: renamed from: c */
    public static final void m24720c(InterfaceC23815d interfaceC23815d) {
        C19981l.m26525g(interfaceC23815d, "<this>");
        String strMo26515i = interfaceC23815d.mo26515i();
        if (strMo26515i == null) {
            strMo26515i = "<local class name not available>";
        }
        throw new C10097i(C1364j.m2297c("Serializer for class '", strMo26515i, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
    }
}
