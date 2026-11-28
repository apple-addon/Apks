package Bi;

import Ei.InterfaceC1072e;
import Nj.C1689b;
import Nj.C1709l;
import Nj.C1724t;
import Re.Q;
import Uj.C2508g;
import Uj.C2509h;
import Uj.y;
import android.content.Context;
import androidx.paging.n0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import p042bi.G;
import p242la.C5335f0;
import p474x9.a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class e implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1452a;

    public /* synthetic */ e(int i10) {
        this.f1452a = i10;
    }

    public static final void b(List list, Object obj, n0 n0Var, n0 n0Var2, int i10, int i11) {
        kotlin.jvm.internal.l.g(list, "<this>");
        int[] iArrL0 = n0Var != null ? n0Var.f32826a : null;
        int[] iArr = n0Var2 != null ? n0Var2.f32826a : null;
        if (iArrL0 != null && iArr != null) {
            int[] iArrE = C5335f0.E(iArrL0, iArr);
            LinkedHashSet linkedHashSet = new LinkedHashSet(G.n(iArrE.length));
            for (int i12 : iArrE) {
                linkedHashSet.add(Integer.valueOf(i12));
            }
            iArrL0 = p042bi.v.L0(p042bi.v.D0(p042bi.v.M0(linkedHashSet)));
        } else if (iArrL0 == null && iArr != null) {
            iArrL0 = iArr;
        } else if (iArrL0 == null || iArr != null) {
            throw new IllegalArgumentException("Separator page expected adjacentPageBefore or adjacentPageAfter, but both were null.");
        }
        if (obj == null) {
            return;
        }
        list.add(new n0(iArrL0, Bd.c.l(obj), i10, Bd.c.l(Integer.valueOf(i11))));
    }

    public static final int c(p295o5.c cVar, String str) {
        kotlin.jvm.internal.l.g(cVar, "<this>");
        int iD = d(cVar, str);
        if (iD >= 0) {
            return iD;
        }
        int iD2 = d(cVar, "`" + str + '`');
        if (iD2 >= 0) {
            return iD2;
        }
        return -1;
    }

    public static final int d(p295o5.c cVar, String name) {
        kotlin.jvm.internal.l.g(cVar, "<this>");
        kotlin.jvm.internal.l.g(name, "name");
        if (cVar instanceof p197j5.g) {
            throw null;
        }
        int iR = cVar.R();
        for (int i10 = 0; i10 < iR; i10++) {
            if (name.equals(cVar.s0(i10))) {
                return i10;
            }
        }
        return -1;
    }

    public static final int e(p295o5.c stmt, String str) {
        kotlin.jvm.internal.l.g(stmt, "stmt");
        return c(stmt, str);
    }

    public static final int f(p295o5.c stmt, String str) {
        kotlin.jvm.internal.l.g(stmt, "stmt");
        int iC = c(stmt, str);
        if (iC >= 0) {
            return iC;
        }
        int iR = stmt.R();
        ArrayList arrayList = new ArrayList(iR);
        for (int i10 = 0; i10 < iR; i10++) {
            arrayList.add(stmt.s0(i10));
        }
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + p042bi.v.j0(arrayList, null, null, null, null, 63) + ']');
    }

    public static final C1709l g(Continuation continuation) {
        C1709l c1709l;
        C1709l c1709l2;
        if (!(continuation instanceof C2508g)) {
            return new C1709l(1, continuation);
        }
        C2508g c2508g = (C2508g) continuation;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2508g.f22926h;
            Object obj = atomicReferenceFieldUpdater.get(c2508g);
            y yVar = C2509h.f22932b;
            c1709l = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c2508g, yVar);
                c1709l2 = null;
                break;
            }
            if (obj instanceof C1709l) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(c2508g, obj, yVar)) {
                        c1709l2 = (C1709l) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(c2508g) == obj);
            } else if (obj != yVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c1709l2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C1709l.f13638g;
            Object obj2 = atomicReferenceFieldUpdater2.get(c1709l2);
            if (!(obj2 instanceof C1724t) || ((C1724t) obj2).f13658d == null) {
                C1709l.f13637f.set(c1709l2, 536870911);
                atomicReferenceFieldUpdater2.set(c1709l2, C1689b.f13600a);
                c1709l = c1709l2;
            } else {
                c1709l2.n();
            }
            if (c1709l != null) {
                return c1709l;
            }
        }
        return new C1709l(2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b3 -> B:12:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(androidx.paging.n0 r10, T4.m0 r11, p150gi.c r12) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Bi.e.h(androidx.paging.n0, T4.m0, gi.c):java.lang.Object");
    }

    public static final boolean i(InterfaceC1072e interfaceC1072e) {
        LinkedHashSet linkedHashSet = d.f1451a;
        if (!p151gj.h.l(interfaceC1072e)) {
            return false;
        }
        LinkedHashSet linkedHashSet2 = d.f1451a;
        p087dj.b bVarF = p232kj.d.f(interfaceC1072e);
        return p042bi.v.T(linkedHashSet2, bVarF != null ? bVarF.e() : null);
    }

    public static final ArrayList j(Map map, p308oi.l lVar) {
        kotlin.jvm.internal.l.g(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            O4.r rVar = (O4.r) entry.getValue();
            Boolean boolValueOf = rVar != null ? Boolean.valueOf(rVar.f14717b) : null;
            kotlin.jvm.internal.l.d(boolValueOf);
            if (!boolValueOf.booleanValue() && !rVar.f14718c) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (((Boolean) lVar.invoke((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final p319p9.a k(MediaEntity mediaEntity, Long l, Map map) {
        p319p9.a aVar = new p319p9.a();
        String id2 = mediaEntity.getId();
        kotlin.jvm.internal.l.d(id2);
        aVar.f68159a = id2;
        String type = mediaEntity.getType();
        kotlin.jvm.internal.l.d(type);
        aVar.f68160b = type;
        aVar.f68162d = Long.valueOf(C9.G.e() + (l != null ? l.longValue() : 60L));
        String strD = a2.d(mediaEntity);
        aVar.f68163e = strD;
        aVar.f68164f = Integer.valueOf(strD.length());
        aVar.f68161c = map != null ? map.hashCode() : 0;
        return aVar;
    }

    public static List l(List list) {
        return list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(list));
    }

    public static /* synthetic */ String m(int i10, String str) {
        return str + i10;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f1452a) {
            case 4:
                return Long.valueOf(((L4) I4.f53457b.get()).b());
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).z());
        }
    }

    public e(Context context) {
        this.f1452a = 1;
        context.getApplicationContext();
    }
}
