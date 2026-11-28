package p040Bi;

import android.content.Context;
import androidx.paging.C9333n0;
import bi.C10055G;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import dj.C18163b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p035Bd.C0354c;
import p053C9.C0584G;
import p106Ei.InterfaceC1138e;
import p292Nj.C4091b;
import p292Nj.C4111l;
import p292Nj.C4127t;
import p298O4.C4385r;
import p371Re.InterfaceC5193Q;
import p436Uj.C6880g;
import p436Uj.C6881h;
import p436Uj.C6898y;
import p659gj.C18789h;
import p707j5.C19308g;
import p738kj.C19955d;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p815p9.C21534a;
import p950x9.C25000a2;

/* JADX INFO: renamed from: Bi.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C0414e implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1440a;

    public /* synthetic */ C0414e(int i10) {
        this.f1440a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final void m733b(List list, Object obj, C9333n0 c9333n0, C9333n0 c9333n1, int i10, int i11) {
        C19981l.m26525g(list, "<this>");
        int[] iArrM14425L0 = c9333n0 != null ? c9333n0.f33326a : null;
        int[] iArr = c9333n1 != null ? c9333n1.f33326a : null;
        if (iArrM14425L0 != null && iArr != null) {
            int[] iArrM26714E = C20236f0.m26714E(iArrM14425L0, iArr);
            LinkedHashSet linkedHashSet = new LinkedHashSet(C10055G.m14317n(iArrM26714E.length));
            for (int i12 : iArrM26714E) {
                linkedHashSet.add(Integer.valueOf(i12));
            }
            iArrM14425L0 = C10083v.m14425L0(C10083v.m14417D0(C10083v.m14426M0(linkedHashSet)));
        } else if (iArrM14425L0 == null && iArr != null) {
            iArrM14425L0 = iArr;
        } else if (iArrM14425L0 == null || iArr != null) {
            throw new IllegalArgumentException("Separator page expected adjacentPageBefore or adjacentPageAfter, but both were null.");
        }
        if (obj == null) {
            return;
        }
        list.add(new C9333n0(iArrM14425L0, C0354c.m568l(obj), i10, C0354c.m568l(Integer.valueOf(i11))));
    }

    /* JADX INFO: renamed from: c */
    public static final int m734c(InterfaceC21052c interfaceC21052c, String str) {
        C19981l.m26525g(interfaceC21052c, "<this>");
        int iM735d = m735d(interfaceC21052c, str);
        if (iM735d >= 0) {
            return iM735d;
        }
        int iM735d2 = m735d(interfaceC21052c, "`" + str + '`');
        if (iM735d2 >= 0) {
            return iM735d2;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static final int m735d(InterfaceC21052c interfaceC21052c, String name) {
        C19981l.m26525g(interfaceC21052c, "<this>");
        C19981l.m26525g(name, "name");
        if (interfaceC21052c instanceof C19308g) {
            throw null;
        }
        int iMo13842R = interfaceC21052c.mo13842R();
        for (int i10 = 0; i10 < iMo13842R; i10++) {
            if (name.equals(interfaceC21052c.mo13847s0(i10))) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static final int m736e(InterfaceC21052c stmt, String str) {
        C19981l.m26525g(stmt, "stmt");
        return m734c(stmt, str);
    }

    /* JADX INFO: renamed from: f */
    public static final int m737f(InterfaceC21052c stmt, String str) {
        C19981l.m26525g(stmt, "stmt");
        int iM734c = m734c(stmt, str);
        if (iM734c >= 0) {
            return iM734c;
        }
        int iMo13842R = stmt.mo13842R();
        ArrayList arrayList = new ArrayList(iMo13842R);
        for (int i10 = 0; i10 < iMo13842R; i10++) {
            arrayList.add(stmt.mo13847s0(i10));
        }
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + C10083v.m14454j0(arrayList, null, null, null, null, 63) + ']');
    }

    /* JADX INFO: renamed from: g */
    public static final C4111l m738g(Continuation continuation) {
        C4111l c4111l;
        C4111l c4111l2;
        if (!(continuation instanceof C6880g)) {
            return new C4111l(1, continuation);
        }
        C6880g c6880g = (C6880g) continuation;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C6880g.f23218h;
            Object obj = atomicReferenceFieldUpdater.get(c6880g);
            C6898y c6898y = C6881h.f23224b;
            c4111l = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c6880g, c6898y);
                c4111l2 = null;
                break;
            }
            if (obj instanceof C4111l) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(c6880g, obj, c6898y)) {
                        c4111l2 = (C4111l) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(c6880g) == obj);
            } else if (obj != c6898y && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c4111l2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C4111l.f13812g;
            Object obj2 = atomicReferenceFieldUpdater2.get(c4111l2);
            if (!(obj2 instanceof C4127t) || ((C4127t) obj2).f13832d == null) {
                C4111l.f13811f.set(c4111l2, 536870911);
                atomicReferenceFieldUpdater2.set(c4111l2, C4091b.f13774a);
                c4111l = c4111l2;
            } else {
                c4111l2.m6241n();
            }
            if (c4111l != null) {
                return c4111l;
            }
        }
        return new C4111l(2, continuation);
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
    /* JADX INFO: renamed from: h */
    public static final java.lang.Object m739h(androidx.paging.C9333n0 r10, p402T4.C6332m0 r11, gi.AbstractC18775c r12) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p040Bi.C0414e.m739h(androidx.paging.n0, T4.m0, gi.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m740i(InterfaceC1138e interfaceC1138e) {
        LinkedHashSet linkedHashSet = C0413d.f1439a;
        if (!C18789h.m24936l(interfaceC1138e)) {
            return false;
        }
        LinkedHashSet linkedHashSet2 = C0413d.f1439a;
        C18163b c18163bM26452f = C19955d.m26452f(interfaceC1138e);
        return C10083v.m14436T(linkedHashSet2, c18163bM26452f != null ? c18163bM26452f.m24163e() : null);
    }

    /* JADX INFO: renamed from: j */
    public static final ArrayList m741j(Map map, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            C4385r c4385r = (C4385r) entry.getValue();
            Boolean boolValueOf = c4385r != null ? Boolean.valueOf(c4385r.f14905b) : null;
            C19981l.m26522d(boolValueOf);
            if (!boolValueOf.booleanValue() && !c4385r.f14906c) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (((Boolean) interfaceC21233l.invoke((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public static final C21534a m742k(MediaEntity mediaEntity, Long l, Map map) {
        C21534a c21534a = new C21534a();
        String id2 = mediaEntity.getId();
        C19981l.m26522d(id2);
        c21534a.f69846a = id2;
        String type = mediaEntity.getType();
        C19981l.m26522d(type);
        c21534a.f69847b = type;
        c21534a.f69849d = Long.valueOf(C0584G.m1147e() + (l != null ? l.longValue() : 60L));
        String strM31161d = C25000a2.m31161d(mediaEntity);
        c21534a.f69850e = strM31161d;
        c21534a.f69851f = Integer.valueOf(strM31161d.length());
        c21534a.f69848c = map != null ? map.hashCode() : 0;
        return c21534a;
    }

    /* JADX INFO: renamed from: l */
    public static List m743l(List list) {
        return list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(list));
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ String m744m(int i10, String str) {
        return str + i10;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f1440a) {
            case 4:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20915b());
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20957z());
        }
    }

    public C0414e(Context context) {
        this.f1440a = 1;
        context.getApplicationContext();
    }
}
