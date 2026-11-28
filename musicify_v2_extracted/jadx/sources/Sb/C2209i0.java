package Sb;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2209i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f20201a = new H0.h(-472711964, a.f20202a, false);

    /* JADX INFO: renamed from: Sb.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20202a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                Ba.C.f988a.o(null, null, null, interfaceC6988n2, 3072, 7);
            }
            return Unit.f62964a;
        }
    }
}
