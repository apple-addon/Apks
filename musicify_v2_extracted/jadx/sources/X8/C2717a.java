package X8;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: X8.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C2717a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f25973a = new H0.h(1106342489, C0270a.f25974a, false);

    /* JADX INFO: renamed from: X8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0270a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0270a f25974a = new C0270a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                Ba.C.f988a.a(null, null, null, null, interfaceC6988n2, 24576, 15);
            }
            return Unit.f62964a;
        }
    }
}
