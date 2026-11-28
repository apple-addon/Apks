package p322pc;

import H0.h;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p263mc.InterfaceC5482a;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: pc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5697a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f68460a = new h(-409003943, C0803a.f68462a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f68461b = new h(120365175, b.f68463a, false);

    /* JADX INFO: renamed from: pc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0803a implements q<Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0803a f68462a = new C0803a();

        @Override // p308oi.q
        public final Unit invoke(Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num2.intValue() & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C5711o.a(0.0f, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: pc.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q<InterfaceC5482a, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f68463a = new b();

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
                float f10 = p302oc.b.f67331a;
                C5717v.a(item, interfaceC6988n2, (iIntValue & 14) | 48);
            }
            return Unit.f62964a;
        }
    }
}
