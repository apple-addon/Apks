package p097e7;

import E0.x;
import H0.h;
import H0.i;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f57153a = new h(-1378563111, a.f57154a, false);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<p<? super InterfaceC6988n, ? super Integer, ? extends Unit>, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f57154a = new a();

        @Override // p308oi.q
        public final Unit invoke(p<? super InterfaceC6988n, ? super Integer, ? extends Unit> pVar, InterfaceC6988n interfaceC6988n, Integer num) {
            p<? super InterfaceC6988n, ? super Integer, ? extends Unit> content = pVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(content, "content");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.C(content) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                boolean zM = B3.h.m(interfaceC6988n2);
                x.n(interfaceC6988n2).getClass();
                interfaceC6988n2.P(-434102463);
                AMSUIKitTypography aMSUIKitTypography = new AMSUIKitTypography(x.n(interfaceC6988n2).f35698a.d(interfaceC6988n2), x.n(interfaceC6988n2).f35700c.d(interfaceC6988n2), x.n(interfaceC6988n2).f35702e.d(interfaceC6988n2), x.n(interfaceC6988n2).f35705h.d(interfaceC6988n2), x.n(interfaceC6988n2).f35707j.d(interfaceC6988n2), x.n(interfaceC6988n2).l.d(interfaceC6988n2), x.n(interfaceC6988n2).f35713q.d(interfaceC6988n2), x.n(interfaceC6988n2).f35716t.d(interfaceC6988n2), x.n(interfaceC6988n2).w.d(interfaceC6988n2), x.n(interfaceC6988n2).f35720y.d(interfaceC6988n2), x.n(interfaceC6988n2).f35689B.d(interfaceC6988n2), x.n(interfaceC6988n2).f35699b.d(interfaceC6988n2), x.n(interfaceC6988n2).f35701d.d(interfaceC6988n2), x.n(interfaceC6988n2).f35703f.d(interfaceC6988n2), x.n(interfaceC6988n2).f35706i.d(interfaceC6988n2), x.n(interfaceC6988n2).f35708k.d(interfaceC6988n2), x.n(interfaceC6988n2).f35710n.d(interfaceC6988n2), x.n(interfaceC6988n2).f35715s.d(interfaceC6988n2), x.n(interfaceC6988n2).f35717u.d(interfaceC6988n2), x.n(interfaceC6988n2).f35719x.d(interfaceC6988n2), x.n(interfaceC6988n2).f35721z.d(interfaceC6988n2), x.n(interfaceC6988n2).f35690C.d(interfaceC6988n2));
                interfaceC6988n2.J();
                AMSUIKitThemeKt.AMSUIKitTheme(false, zM, null, null, null, aMSUIKitTypography, null, i.c(230242461, true, new f(content), interfaceC6988n2), interfaceC6988n2, 12582912, 93);
            }
            return Unit.f62964a;
        }
    }
}
