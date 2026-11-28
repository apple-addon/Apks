package p520Z2;

import ai.C8541r;
import android.content.Context;
import androidx.glance.appwidget.protobuf.C9123z;
import bi.C10055G;
import bi.C10056H;
import bi.C10077p;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import p215K2.C3111b;
import p480X2.InterfaceC7608k;
import p574c3.C10126f;
import p574c3.C10127g;
import p574c3.C10128h;
import p726k3.C19670f;

/* JADX INFO: renamed from: Z2.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8170z0 {

    /* JADX INFO: renamed from: g */
    public static final a f28330g = new a();

    /* JADX INFO: renamed from: a */
    public final Context f28331a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f28332b;

    /* JADX INFO: renamed from: c */
    public int f28333c;

    /* JADX INFO: renamed from: d */
    public final int f28334d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f28335e;

    /* JADX INFO: renamed from: f */
    public final Set<Integer> f28336f;

    /* JADX INFO: renamed from: Z2.z0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX INFO: renamed from: a */
        public final Object m10691a(Context context, int i10, AbstractC18775c abstractC18775c) {
            C8168y0 c8168y0;
            C10126f c10126fM14647u;
            if (abstractC18775c instanceof C8168y0) {
                c8168y0 = (C8168y0) abstractC18775c;
                int i11 = c8168y0.f28329e;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c8168y0.f28329e = i11 - Integer.MIN_VALUE;
                } else {
                    c8168y0 = new C8168y0(this, abstractC18775c);
                }
            } else {
                c8168y0 = new C8168y0(this, abstractC18775c);
            }
            Object objMo26248a = c8168y0.f28327c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i12 = c8168y0.f28329e;
            try {
                if (i12 == 0) {
                    C8541r.m11034b(objMo26248a);
                    C19670f c19670f = C19670f.f63464a;
                    C8060F0 c8060f0 = C8060F0.f28036a;
                    String strM10673b = C8150q1.m10673b(i10);
                    c8168y0.f28325a = context;
                    c8168y0.f28326b = i10;
                    c8168y0.f28329e = 1;
                    objMo26248a = c19670f.mo26248a(context, c8060f0, strM10673b, c8168y0);
                    if (objMo26248a == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c8168y0.f28326b;
                    context = c8168y0.f28325a;
                    C8541r.m11034b(objMo26248a);
                }
                c10126fM14647u = (C10126f) objMo26248a;
            } catch (C3111b unused) {
                c10126fM14647u = C10126f.m14647u();
            } catch (IOException unused2) {
                c10126fM14647u = C10126f.m14647u();
            }
            Context context2 = context;
            int i13 = i10;
            C9123z.e<C10127g> eVarM14649v = c10126fM14647u.m14649v();
            int iM14317n = C10055G.m14317n(C10077p.m14397A(eVarM14649v, 10));
            if (iM14317n < 16) {
                iM14317n = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
            for (C10127g c10127g : eVarM14649v) {
                Pair pair = new Pair(c10127g.m14655t(), new Integer(c10127g.m14656u()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(linkedHashMap);
            return new C8170z0(context2, linkedHashMapM14321B, c10126fM14647u.m14650w(), i13, C10083v.m14431Q0(linkedHashMapM14321B.values()));
        }
    }

    public C8170z0() {
        throw null;
    }

    public C8170z0(Context context, LinkedHashMap linkedHashMap, int i10, int i11, Set set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f28331a = context;
        this.f28332b = linkedHashMap;
        this.f28333c = i10;
        this.f28334d = i11;
        this.f28335e = linkedHashSet;
        this.f28336f = set;
    }

    /* JADX INFO: renamed from: a */
    public final int m10689a(InterfaceC7608k interfaceC7608k) {
        C10128h c10128hM10672a = C8150q1.m10672a(this.f28331a, interfaceC7608k);
        synchronized (this) {
            Integer num = (Integer) this.f28332b.get(c10128hM10672a);
            if (num != null) {
                int iIntValue = num.intValue();
                this.f28335e.add(Integer.valueOf(iIntValue));
                return iIntValue;
            }
            int i10 = this.f28333c;
            while (this.f28336f.contains(Integer.valueOf(i10))) {
                i10 = (i10 + 1) % C8056D0.f28021c;
                if (i10 == this.f28333c) {
                    throw new IllegalArgumentException("Cannot assign a valid layout index to the new layout: no free index left.");
                }
            }
            this.f28333c = (i10 + 1) % C8056D0.f28021c;
            this.f28335e.add(Integer.valueOf(i10));
            this.f28336f.add(Integer.valueOf(i10));
            this.f28332b.put(c10128hM10672a, Integer.valueOf(i10));
            return i10;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m10690b(C8136m c8136m) {
        Object objM26251d = C19670f.f63464a.m26251d(this.f28331a, C8060F0.f28036a, C8150q1.m10673b(this.f28334d), new C8050A0(this, null), c8136m);
        return objM26251d == EnumC18475a.COROUTINE_SUSPENDED ? objM26251d : Unit.f64582a;
    }
}
