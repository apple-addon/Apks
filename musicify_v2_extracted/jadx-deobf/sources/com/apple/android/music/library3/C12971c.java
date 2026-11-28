package com.apple.android.music.library3;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p347Qb.C4777a;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.InterfaceC5577b1;
import p418U.InterfaceC6518d;
import p568bc.C9922g;
import p712ja.C19374E0;
import p712ja.C19418a1;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p920w0.C23995S5;
import p920w0.C24132k6;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12971c {

    /* JADX INFO: renamed from: a */
    public static final C1852h f45800a = new C1852h(1643561365, a.f45803a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f45801b = new C1852h(1928854396, b.f45804a, false);

    /* JADX INFO: renamed from: c */
    public static final C1852h f45802c = new C1852h(-1987706239, c.f45805a, false);

    /* JADX INFO: renamed from: com.apple.android.music.library3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f45803a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0953M.m1662c(C5589f1.m8198i(InterfaceC4280i.a.f14547a, C24132k6.f81136a), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f45804a = new b();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            String strM6520s;
            InterfaceC5577b1 Button = interfaceC5577b1;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                interfaceC25604n2.mo31810P(-85797017);
                C4777a.f15977a.getClass();
                boolean zM7057k = C4777a.m7057k();
                interfaceC25604n2.mo31810P(-1533442389);
                if (zM7057k) {
                    strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.sign_in);
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31804J();
                    C19418a1.f62237a.getClass();
                    InterfaceC25623t0 interfaceC25623t0M28509b = C21844b.m28509b(C19418a1.m25769j().m25678c(C19418a1.f62251o, ""), "", interfaceC25604n2, 48);
                    C19374E0 c19374e0M25769j = C19418a1.m25769j();
                    Boolean bool = Boolean.TRUE;
                    InterfaceC25623t0 interfaceC25623t0M28509b2 = C21844b.m28509b(c19374e0M25769j.m25678c(C19418a1.f62257u, bool), bool, interfaceC25604n2, 48);
                    InterfaceC25623t0 interfaceC25623t0M28509b3 = C21844b.m28509b(C19418a1.m25769j().m25678c(C19418a1.f62252p, ""), "", interfaceC25604n2, 48);
                    if (((Boolean) interfaceC25623t0M28509b2.getValue()).booleanValue()) {
                        interfaceC25604n2.mo31810P(-291571787);
                        strM6520s = (String) interfaceC25623t0M28509b3.getValue();
                        if (strM6520s.length() == 0) {
                            strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.default_welcome_button);
                        }
                        interfaceC25604n2.mo31804J();
                    } else {
                        interfaceC25604n2.mo31810P(-291482197);
                        strM6520s = (String) interfaceC25623t0M28509b.getValue();
                        if (strM6520s.length() == 0) {
                            strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.default_welcome_button_notrial);
                        }
                        interfaceC25604n2.mo31804J();
                    }
                    interfaceC25604n2.mo31804J();
                }
                C23995S5.m30325b(strM6520s, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131070);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final c f45805a = new c();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, C0953M.m1665f(interfaceC25604n2, R.dimen.margin_24)), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }
}
