package Z2;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import p135g3.C4987a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<Y2.b, X2.s.b, Y2.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f27874a = new a();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, Y2.b] */
        @Override // p308oi.p
        public final Y2.b invoke(Y2.b bVar, X2.s.b bVar2) {
            X2.s.b bVar3 = bVar2;
            return bVar3 instanceof Y2.b ? bVar3 : bVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<C2756h, X2.s.b, C2756h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f27875a = new b();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, Z2.h] */
        @Override // p308oi.p
        public final C2756h invoke(C2756h c2756h, X2.s.b bVar) {
            X2.s.b bVar2 = bVar;
            return bVar2 instanceof C2756h ? bVar2 : c2756h;
        }
    }

    public static final p049c3.h a(Context context, X2.k kVar) {
        p049c3.i iVar;
        p254m3.b bVar;
        p254m3.b bVar2;
        p049c3.c cVar;
        c3.h.a aVarE = p049c3.h.E();
        if (kVar instanceof p135g3.n) {
            iVar = p049c3.i.BOX;
        } else if (kVar instanceof X2.l) {
            iVar = p049c3.i.BUTTON;
        } else if (kVar instanceof p135g3.p) {
            iVar = X0.a(((p135g3.p) kVar).f58577d) ? p049c3.i.RADIO_ROW : p049c3.i.ROW;
        } else if (kVar instanceof p135g3.o) {
            iVar = X0.a(((p135g3.o) kVar).f58574d) ? p049c3.i.RADIO_COLUMN : p049c3.i.COLUMN;
        } else if (kVar instanceof p236l3.a) {
            iVar = p049c3.i.TEXT;
        } else if (kVar instanceof p027b3.c) {
            iVar = p049c3.i.LIST_ITEM;
        } else if (kVar instanceof p027b3.a) {
            iVar = p049c3.i.LAZY_COLUMN;
        } else if (kVar instanceof L) {
            iVar = p049c3.i.ANDROID_REMOTE_VIEWS;
        } else if (kVar instanceof M) {
            iVar = p049c3.i.CHECK_BOX;
        } else if (kVar instanceof p135g3.q) {
            iVar = p049c3.i.SPACER;
        } else if (kVar instanceof T) {
            iVar = p049c3.i.SWITCH;
        } else if (kVar instanceof X2.n) {
            iVar = p049c3.i.IMAGE;
        } else if (kVar instanceof P) {
            iVar = p049c3.i.LINEAR_PROGRESS_INDICATOR;
        } else if (kVar instanceof N) {
            iVar = p049c3.i.CIRCULAR_PROGRESS_INDICATOR;
        } else if (kVar instanceof p027b3.d) {
            iVar = p049c3.i.LAZY_VERTICAL_GRID;
        } else if (kVar instanceof p027b3.f) {
            iVar = p049c3.i.LIST_ITEM;
        } else if (kVar instanceof a1) {
            iVar = p049c3.i.REMOTE_VIEWS_ROOT;
        } else if (kVar instanceof Q) {
            iVar = p049c3.i.RADIO_BUTTON;
        } else {
            if (!(kVar instanceof S)) {
                throw new IllegalArgumentException("Unknown element type " + kVar.getClass().getCanonicalName());
            }
            iVar = p049c3.i.SIZE_BOX;
        }
        aVarE.f();
        p049c3.h.r((p049c3.h) aVarE.f31385b, iVar);
        p135g3.E e10 = (p135g3.E) kVar.a().b(null, r1.f27894a);
        if (e10 == null || (bVar = e10.f58545a) == null) {
            bVar = m3.b.e.f65081a;
        }
        p049c3.d dVarC = c(bVar, context);
        aVarE.f();
        p049c3.h.s((p049c3.h) aVarE.f31385b, dVarC);
        p135g3.r rVar = (p135g3.r) kVar.a().b(null, s1.f27900a);
        if (rVar == null || (bVar2 = rVar.f58581a) == null) {
            bVar2 = m3.b.e.f65081a;
        }
        p049c3.d dVarC2 = c(bVar2, context);
        aVarE.f();
        p049c3.h.t((p049c3.h) aVarE.f31385b, dVarC2);
        boolean z10 = kVar.a().b(null, a.f27874a) != null;
        aVarE.f();
        p049c3.h.y((p049c3.h) aVarE.f31385b, z10);
        if (kVar.a().b(null, b.f27875a) != null) {
            p049c3.j jVar = p049c3.j.BACKGROUND_NODE;
            aVarE.f();
            p049c3.h.x((p049c3.h) aVarE.f31385b, jVar);
        }
        if (kVar instanceof X2.n) {
            X2.n nVar = (X2.n) kVar;
            int i10 = nVar.f25527e;
            if (i10 == 1) {
                cVar = p049c3.c.FIT;
            } else if (i10 == 0) {
                cVar = p049c3.c.CROP;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException(("Unknown content scale " + ((Object) p135g3.m.a(nVar.f25527e))).toString());
                }
                cVar = p049c3.c.FILL_BOUNDS;
            }
            aVarE.f();
            p049c3.h.w((p049c3.h) aVarE.f31385b, cVar);
            boolean z11 = !X2.D.c(nVar);
            aVarE.f();
            p049c3.h.A((p049c3.h) aVarE.f31385b, z11);
            boolean z12 = nVar.f25525c != null;
            aVarE.f();
            p049c3.h.B((p049c3.h) aVarE.f31385b, z12);
            boolean z13 = nVar.f25526d != null;
            aVarE.f();
            p049c3.h.C((p049c3.h) aVarE.f31385b, z13);
        } else if (kVar instanceof p135g3.o) {
            p049c3.e eVarE = e(((p135g3.o) kVar).f58576f);
            aVarE.f();
            p049c3.h.u((p049c3.h) aVarE.f31385b, eVarE);
        } else if (kVar instanceof p135g3.p) {
            p049c3.k kVarD = d(((p135g3.p) kVar).f58579f);
            aVarE.f();
            p049c3.h.v((p049c3.h) aVarE.f31385b, kVarD);
        } else if (kVar instanceof p135g3.n) {
            p135g3.n nVar2 = (p135g3.n) kVar;
            p049c3.e eVarE2 = e(nVar2.f58573e.f58552a);
            aVarE.f();
            p049c3.h.u((p049c3.h) aVarE.f31385b, eVarE2);
            p049c3.k kVarD2 = d(nVar2.f58573e.f58553b);
            aVarE.f();
            p049c3.h.v((p049c3.h) aVarE.f31385b, kVarD2);
        } else if (kVar instanceof p027b3.a) {
            p049c3.e eVarE3 = e(((p027b3.a) kVar).f35002e);
            aVarE.f();
            p049c3.h.u((p049c3.h) aVarE.f31385b, eVarE3);
        }
        if ((kVar instanceof X2.p) && !(kVar instanceof p027b3.b)) {
            ArrayList arrayList = ((X2.p) kVar).f25531c;
            ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(a(context, (X2.k) it.next()));
            }
            aVarE.f();
            p049c3.h.z((p049c3.h) aVarE.f31385b, arrayList2);
        }
        return aVarE.c();
    }

    public static final String b(int i10) {
        return F9.c.a(i10, "appWidgetLayout-");
    }

    public static final p049c3.d c(p254m3.b bVar, Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return bVar instanceof p254m3.b.C0770b ? p049c3.d.EXPAND : p049c3.d.WRAP;
        }
        p254m3.b bVarE = D0.e(bVar, context);
        if (bVarE instanceof m3.b.a) {
            return p049c3.d.EXACT;
        }
        if (bVarE instanceof m3.b.e) {
            return p049c3.d.WRAP;
        }
        if (bVarE instanceof m3.b.c) {
            return p049c3.d.FILL;
        }
        if (bVarE instanceof p254m3.b.C0770b) {
            return p049c3.d.EXPAND;
        }
        throw new IllegalStateException("After resolution, no other type should be present");
    }

    public static final p049c3.k d(int i10) {
        if (i10 == 0) {
            return p049c3.k.TOP;
        }
        if (i10 == 1) {
            return p049c3.k.CENTER_VERTICALLY;
        }
        if (i10 == 2) {
            return p049c3.k.BOTTOM;
        }
        throw new IllegalStateException(("unknown vertical alignment " + ((Object) C4987a.b.b(i10))).toString());
    }

    public static final p049c3.e e(int i10) {
        if (i10 == 0) {
            return p049c3.e.START;
        }
        if (i10 == 1) {
            return p049c3.e.CENTER_HORIZONTALLY;
        }
        if (i10 == 2) {
            return p049c3.e.END;
        }
        throw new IllegalStateException(("unknown horizontal alignment " + ((Object) C4987a.C0691a.b(i10))).toString());
    }
}
