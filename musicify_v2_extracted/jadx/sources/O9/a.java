package O9;

import E1.M;
import S.C2062f1;
import U.InterfaceC2404d;
import kotlin.Unit;
import p308oi.q;
import p446w0.k6;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f14798a = new H0.h(-1929965625, C0149a.f14799a, false);

    /* JADX INFO: renamed from: O9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0149a implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0149a f14799a = new C0149a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                M.c(C2062f1.i(O0.i.a.f14365a, k6.f79333a), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }
}
