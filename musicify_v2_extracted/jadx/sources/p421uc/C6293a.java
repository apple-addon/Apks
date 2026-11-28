package p421uc;

import H0.h;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p263mc.H;
import p263mc.InterfaceC5482a;
import p308oi.q;
import p322pc.O;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: uc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6293a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f76580a = new h(-260927968, C0837a.f76583a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f76581b = new h(1028033703, b.f76584a, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f76582c = new h(64263079, c.f76585a, false);

    /* JADX INFO: renamed from: uc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0837a implements q<InterfaceC5482a, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0837a f76583a = new C0837a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC5482a interfaceC5482a, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC5482a item = interfaceC5482a;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "item");
            if ((iIntValue & 6) == 0) {
                iIntValue |= (iIntValue & 8) == 0 ? interfaceC6988n2.O(item) : interfaceC6988n2.C(item) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O.a(item, p302oc.b.f67354y, false, interfaceC6988n2, (iIntValue & 14) | 48, 4);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: uc.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q<H, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f76584a = new b();

        @Override // p308oi.q
        public final Unit invoke(H h3, InterfaceC6988n interfaceC6988n, Integer num) {
            H item = h3;
            int iIntValue = num.intValue();
            l.g(item, "item");
            O.a(item, 0.0f, false, interfaceC6988n, iIntValue & 14, 6);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: uc.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements q<H, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f76585a = new c();

        @Override // p308oi.q
        public final Unit invoke(H h3, InterfaceC6988n interfaceC6988n, Integer num) {
            H item = h3;
            int iIntValue = num.intValue();
            l.g(item, "item");
            O.a(item, 0.0f, false, interfaceC6988n, iIntValue & 14, 6);
            return Unit.f62964a;
        }
    }
}
