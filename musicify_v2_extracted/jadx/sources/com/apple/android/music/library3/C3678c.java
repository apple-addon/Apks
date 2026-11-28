package com.apple.android.music.library3;

import S.C2062f1;
import S.InterfaceC2050b1;
import U.InterfaceC2404d;
import com.apple.android.music.R;
import kotlin.Unit;
import p446w0.S5;
import p446w0.k6;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3678c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f44570a = new H0.h(1643561365, a.f44573a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f44571b = new H0.h(1928854396, b.f44574a, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final H0.h f44572c = new H0.h(-1987706239, C0534c.f44575a, false);

    /* JADX INFO: renamed from: com.apple.android.music.library3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f44573a = new a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                E1.M.c(C2062f1.i(O0.i.a.f14365a, k6.f79333a), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f44574a = new b();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            String strS;
            InterfaceC2050b1 Button = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                interfaceC6988n2.P(-85797017);
                Qb.a.f15781a.getClass();
                boolean zK = Qb.a.k();
                interfaceC6988n2.P(-1533442389);
                if (zK) {
                    strS = O1.q.s(interfaceC6988n2, R.string.sign_in);
                    interfaceC6988n2.J();
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.J();
                    p202ja.a1.f60659a.getClass();
                    InterfaceC7000t0 interfaceC7000t0B = p333q3.b.b(p202ja.a1.j().c(p202ja.a1.f60672o, ""), "", interfaceC6988n2, 48);
                    p202ja.E0 e0J = p202ja.a1.j();
                    Boolean bool = Boolean.TRUE;
                    InterfaceC7000t0 interfaceC7000t0B2 = p333q3.b.b(e0J.c(p202ja.a1.f60678u, bool), bool, interfaceC6988n2, 48);
                    InterfaceC7000t0 interfaceC7000t0B3 = p333q3.b.b(p202ja.a1.j().c(p202ja.a1.f60673p, ""), "", interfaceC6988n2, 48);
                    if (((Boolean) interfaceC7000t0B2.getValue()).booleanValue()) {
                        interfaceC6988n2.P(-291571787);
                        strS = (String) interfaceC7000t0B3.getValue();
                        if (strS.length() == 0) {
                            strS = O1.q.s(interfaceC6988n2, R.string.default_welcome_button);
                        }
                        interfaceC6988n2.J();
                    } else {
                        interfaceC6988n2.P(-291482197);
                        strS = (String) interfaceC7000t0B.getValue();
                        if (strS.length() == 0) {
                            strS = O1.q.s(interfaceC6988n2, R.string.default_welcome_button_notrial);
                        }
                        interfaceC6988n2.J();
                    }
                    interfaceC6988n2.J();
                }
                S5.b(strS, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131070);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0534c implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0534c f44575a = new C0534c();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                E1.M.c(C2062f1.f(O0.i.a.f14365a, E1.M.f(interfaceC6988n2, R.dimen.margin_24)), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }
}
