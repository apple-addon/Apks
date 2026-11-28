package p520Z2;

import android.content.Context;
import android.os.Build;
import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import p118F9.C1357c;
import p480X2.AbstractC7613p;
import p480X2.C7593D;
import p480X2.C7609l;
import p480X2.C7611n;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;
import p500Y2.C7897b;
import p561b3.AbstractC9759b;
import p561b3.C9758a;
import p561b3.C9760c;
import p561b3.C9761d;
import p561b3.C9763f;
import p574c3.C10128h;
import p574c3.EnumC10123c;
import p574c3.EnumC10124d;
import p574c3.EnumC10125e;
import p574c3.EnumC10129i;
import p574c3.EnumC10130j;
import p574c3.EnumC10131k;
import p651g3.C18640E;
import p651g3.C18641a;
import p651g3.C18653m;
import p651g3.C18654n;
import p651g3.C18655o;
import p651g3.C18656p;
import p651g3.C18657q;
import p651g3.C18658r;
import p743l3.C20120a;
import p759m3.AbstractC20570b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8150q1 {

    /* JADX INFO: renamed from: Z2.q1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<C7897b, InterfaceC7616s.b, C7897b> {

        /* JADX INFO: renamed from: a */
        public static final a f28268a = new a();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, Y2.b] */
        @Override // p803oi.InterfaceC21237p
        public final C7897b invoke(C7897b c7897b, InterfaceC7616s.b bVar) {
            InterfaceC7616s.b bVar2 = bVar;
            return bVar2 instanceof C7897b ? bVar2 : c7897b;
        }
    }

    /* JADX INFO: renamed from: Z2.q1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<C8121h, InterfaceC7616s.b, C8121h> {

        /* JADX INFO: renamed from: a */
        public static final b f28269a = new b();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, Z2.h] */
        @Override // p803oi.InterfaceC21237p
        public final C8121h invoke(C8121h c8121h, InterfaceC7616s.b bVar) {
            InterfaceC7616s.b bVar2 = bVar;
            return bVar2 instanceof C8121h ? bVar2 : c8121h;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C10128h m10672a(Context context, InterfaceC7608k interfaceC7608k) {
        EnumC10129i enumC10129i;
        AbstractC20570b abstractC20570b;
        AbstractC20570b abstractC20570b2;
        EnumC10123c enumC10123c;
        C10128h.a aVarM14661E = C10128h.m14661E();
        if (interfaceC7608k instanceof C18654n) {
            enumC10129i = EnumC10129i.BOX;
        } else if (interfaceC7608k instanceof C7609l) {
            enumC10129i = EnumC10129i.BUTTON;
        } else if (interfaceC7608k instanceof C18656p) {
            enumC10129i = C8095X0.m10626a(((C18656p) interfaceC7608k).f60132d) ? EnumC10129i.RADIO_ROW : EnumC10129i.ROW;
        } else if (interfaceC7608k instanceof C18655o) {
            enumC10129i = C8095X0.m10626a(((C18655o) interfaceC7608k).f60129d) ? EnumC10129i.RADIO_COLUMN : EnumC10129i.COLUMN;
        } else if (interfaceC7608k instanceof C20120a) {
            enumC10129i = EnumC10129i.TEXT;
        } else if (interfaceC7608k instanceof C9760c) {
            enumC10129i = EnumC10129i.LIST_ITEM;
        } else if (interfaceC7608k instanceof C9758a) {
            enumC10129i = EnumC10129i.LAZY_COLUMN;
        } else if (interfaceC7608k instanceof C8071L) {
            enumC10129i = EnumC10129i.ANDROID_REMOTE_VIEWS;
        } else if (interfaceC7608k instanceof C8073M) {
            enumC10129i = EnumC10129i.CHECK_BOX;
        } else if (interfaceC7608k instanceof C18657q) {
            enumC10129i = EnumC10129i.SPACER;
        } else if (interfaceC7608k instanceof C8086T) {
            enumC10129i = EnumC10129i.SWITCH;
        } else if (interfaceC7608k instanceof C7611n) {
            enumC10129i = EnumC10129i.IMAGE;
        } else if (interfaceC7608k instanceof C8079P) {
            enumC10129i = EnumC10129i.LINEAR_PROGRESS_INDICATOR;
        } else if (interfaceC7608k instanceof C8075N) {
            enumC10129i = EnumC10129i.CIRCULAR_PROGRESS_INDICATOR;
        } else if (interfaceC7608k instanceof C9761d) {
            enumC10129i = EnumC10129i.LAZY_VERTICAL_GRID;
        } else if (interfaceC7608k instanceof C9763f) {
            enumC10129i = EnumC10129i.LIST_ITEM;
        } else if (interfaceC7608k instanceof C8102a1) {
            enumC10129i = EnumC10129i.REMOTE_VIEWS_ROOT;
        } else if (interfaceC7608k instanceof C8081Q) {
            enumC10129i = EnumC10129i.RADIO_BUTTON;
        } else {
            if (!(interfaceC7608k instanceof C8084S)) {
                throw new IllegalArgumentException("Unknown element type " + interfaceC7608k.getClass().getCanonicalName());
            }
            enumC10129i = EnumC10129i.SIZE_BOX;
        }
        aVarM14661E.m12760f();
        C10128h.m14663r((C10128h) aVarM14661E.f31850b, enumC10129i);
        C18640E c18640e = (C18640E) interfaceC7608k.mo10106a().mo10104b(null, C8153r1.f28288a);
        if (c18640e == null || (abstractC20570b = c18640e.f60100a) == null) {
            abstractC20570b = AbstractC20570b.e.f66732a;
        }
        EnumC10124d enumC10124dM10674c = m10674c(abstractC20570b, context);
        aVarM14661E.m12760f();
        C10128h.m14664s((C10128h) aVarM14661E.f31850b, enumC10124dM10674c);
        C18658r c18658r = (C18658r) interfaceC7608k.mo10106a().mo10104b(null, C8156s1.f28294a);
        if (c18658r == null || (abstractC20570b2 = c18658r.f60136a) == null) {
            abstractC20570b2 = AbstractC20570b.e.f66732a;
        }
        EnumC10124d enumC10124dM10674c2 = m10674c(abstractC20570b2, context);
        aVarM14661E.m12760f();
        C10128h.m14665t((C10128h) aVarM14661E.f31850b, enumC10124dM10674c2);
        boolean z10 = interfaceC7608k.mo10106a().mo10104b(null, a.f28268a) != null;
        aVarM14661E.m12760f();
        C10128h.m14670y((C10128h) aVarM14661E.f31850b, z10);
        if (interfaceC7608k.mo10106a().mo10104b(null, b.f28269a) != null) {
            EnumC10130j enumC10130j = EnumC10130j.BACKGROUND_NODE;
            aVarM14661E.m12760f();
            C10128h.m14669x((C10128h) aVarM14661E.f31850b, enumC10130j);
        }
        if (interfaceC7608k instanceof C7611n) {
            C7611n c7611n = (C7611n) interfaceC7608k;
            int i10 = c7611n.f25872e;
            if (i10 == 1) {
                enumC10123c = EnumC10123c.FIT;
            } else if (i10 == 0) {
                enumC10123c = EnumC10123c.CROP;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException(("Unknown content scale " + ((Object) C18653m.m24784a(c7611n.f25872e))).toString());
                }
                enumC10123c = EnumC10123c.FILL_BOUNDS;
            }
            aVarM14661E.m12760f();
            C10128h.m14668w((C10128h) aVarM14661E.f31850b, enumC10123c);
            boolean z11 = !C7593D.m10095c(c7611n);
            aVarM14661E.m12760f();
            C10128h.m14657A((C10128h) aVarM14661E.f31850b, z11);
            boolean z12 = c7611n.f25870c != null;
            aVarM14661E.m12760f();
            C10128h.m14658B((C10128h) aVarM14661E.f31850b, z12);
            boolean z13 = c7611n.f25871d != null;
            aVarM14661E.m12760f();
            C10128h.m14659C((C10128h) aVarM14661E.f31850b, z13);
        } else if (interfaceC7608k instanceof C18655o) {
            EnumC10125e enumC10125eM10676e = m10676e(((C18655o) interfaceC7608k).f60131f);
            aVarM14661E.m12760f();
            C10128h.m14666u((C10128h) aVarM14661E.f31850b, enumC10125eM10676e);
        } else if (interfaceC7608k instanceof C18656p) {
            EnumC10131k enumC10131kM10675d = m10675d(((C18656p) interfaceC7608k).f60134f);
            aVarM14661E.m12760f();
            C10128h.m14667v((C10128h) aVarM14661E.f31850b, enumC10131kM10675d);
        } else if (interfaceC7608k instanceof C18654n) {
            C18654n c18654n = (C18654n) interfaceC7608k;
            EnumC10125e enumC10125eM10676e2 = m10676e(c18654n.f60128e.f60107a);
            aVarM14661E.m12760f();
            C10128h.m14666u((C10128h) aVarM14661E.f31850b, enumC10125eM10676e2);
            EnumC10131k enumC10131kM10675d2 = m10675d(c18654n.f60128e.f60108b);
            aVarM14661E.m12760f();
            C10128h.m14667v((C10128h) aVarM14661E.f31850b, enumC10131kM10675d2);
        } else if (interfaceC7608k instanceof C9758a) {
            EnumC10125e enumC10125eM10676e3 = m10676e(((C9758a) interfaceC7608k).f35546e);
            aVarM14661E.m12760f();
            C10128h.m14666u((C10128h) aVarM14661E.f31850b, enumC10125eM10676e3);
        }
        if ((interfaceC7608k instanceof AbstractC7613p) && !(interfaceC7608k instanceof AbstractC9759b)) {
            ArrayList arrayList = ((AbstractC7613p) interfaceC7608k).f25876c;
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(m10672a(context, (InterfaceC7608k) it.next()));
            }
            aVarM14661E.m12760f();
            C10128h.m14671z((C10128h) aVarM14661E.f31850b, arrayList2);
        }
        return aVarM14661E.m12758c();
    }

    /* JADX INFO: renamed from: b */
    public static final String m10673b(int i10) {
        return C1357c.m2282a(i10, "appWidgetLayout-");
    }

    /* JADX INFO: renamed from: c */
    public static final EnumC10124d m10674c(AbstractC20570b abstractC20570b, Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return abstractC20570b instanceof AbstractC20570b.b ? EnumC10124d.EXPAND : EnumC10124d.WRAP;
        }
        AbstractC20570b abstractC20570bM10609e = C8056D0.m10609e(abstractC20570b, context);
        if (abstractC20570bM10609e instanceof AbstractC20570b.a) {
            return EnumC10124d.EXACT;
        }
        if (abstractC20570bM10609e instanceof AbstractC20570b.e) {
            return EnumC10124d.WRAP;
        }
        if (abstractC20570bM10609e instanceof AbstractC20570b.c) {
            return EnumC10124d.FILL;
        }
        if (abstractC20570bM10609e instanceof AbstractC20570b.b) {
            return EnumC10124d.EXPAND;
        }
        throw new IllegalStateException("After resolution, no other type should be present");
    }

    /* JADX INFO: renamed from: d */
    public static final EnumC10131k m10675d(int i10) {
        if (i10 == 0) {
            return EnumC10131k.TOP;
        }
        if (i10 == 1) {
            return EnumC10131k.CENTER_VERTICALLY;
        }
        if (i10 == 2) {
            return EnumC10131k.BOTTOM;
        }
        throw new IllegalStateException(("unknown vertical alignment " + ((Object) C18641a.b.m24780b(i10))).toString());
    }

    /* JADX INFO: renamed from: e */
    public static final EnumC10125e m10676e(int i10) {
        if (i10 == 0) {
            return EnumC10125e.START;
        }
        if (i10 == 1) {
            return EnumC10125e.CENTER_HORIZONTALLY;
        }
        if (i10 == 2) {
            return EnumC10125e.END;
        }
        throw new IllegalStateException(("unknown horizontal alignment " + ((Object) C18641a.a.m24778b(i10))).toString());
    }
}
