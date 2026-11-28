package p032Ba;

import android.content.Context;
import com.apple.android.music.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1852h;
import p151H0.C1853i;
import p377S.InterfaceC5512A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p920w0.C23880C1;
import p920w0.C24179r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ba.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0296T implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C0280C.d> f1028a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f1029b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f1030c;

    public C0296T(List<C0280C.d> list, Context context, boolean z10) {
        this.f1028a = list;
        this.f1029b = context;
        this.f1030c = z10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10 = 0;
        InterfaceC5512A AppleMaterialDropdownMenu = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(AppleMaterialDropdownMenu, "$this$AppleMaterialDropdownMenu");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(765983375);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            List<C0280C.d> list = this.f1028a;
            if (list != null) {
                for (C0280C.d dVar : list) {
                    C1852h c1852hM3073c = C1853i.m3073c(450574494, true, new C0294Q(dVar), interfaceC25604n2);
                    interfaceC25604n2.mo31810P(-1988613764);
                    boolean zMo31809O = interfaceC25604n2.mo31809O(dVar);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31809O || objMo31795A == c26305a) {
                        objMo31795A = new C0290M(dVar, 0);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    C24179r.m30430b(c1852hM3073c, (InterfaceC21222a) objMo31795A, null, C1853i.m3073c(1643226209, true, new C0295S(dVar), interfaceC25604n2), false, null, null, interfaceC25604n2, 3078, 500);
                }
                Unit unit = Unit.f64582a;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(766008236);
            List<C0280C.d> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                C23880C1.m30274a(null, (float) 0.5d, 0L, interfaceC25604n2, 48, 5);
            }
            interfaceC25604n2.mo31804J();
            C1852h c1852h = C0298V.f1032a;
            interfaceC25604n2.mo31810P(766023514);
            Context context = this.f1029b;
            boolean zMo31797C = interfaceC25604n2.mo31797C(context);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C0291N(context, 0);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C24179r.m30430b(c1852h, (InterfaceC21222a) objMo31795A2, null, null, false, null, null, interfaceC25604n2, 6, 508);
            interfaceC25604n2.mo31810P(766031895);
            if (this.f1030c) {
                C1852h c1852h2 = C0298V.f1033b;
                interfaceC25604n2.mo31810P(766045162);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(context);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C0292O(context, 0);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                interfaceC25604n2.mo31804J();
                C24179r.m30430b(c1852h2, (InterfaceC21222a) objMo31795A3, null, null, false, null, null, interfaceC25604n2, 6, 508);
            }
            interfaceC25604n2.mo31804J();
            if (C0953M.m1664e(interfaceC25604n2, R.bool.debugInternal)) {
                C1852h c1852h3 = C0298V.f1034c;
                interfaceC25604n2.mo31810P(766065041);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(context);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C0293P(context, i10);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                interfaceC25604n2.mo31804J();
                C24179r.m30430b(c1852h3, (InterfaceC21222a) objMo31795A4, null, null, false, null, null, interfaceC25604n2, 6, 508);
            }
        }
        return Unit.f64582a;
    }
}
