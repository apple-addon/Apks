package p200j8;

import Ba.C;
import H0.h;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: j8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5093b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f60281a = new h(-451718971, a.f60282a, false);

    /* JADX INFO: renamed from: j8.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f60282a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C.f988a.a(null, null, null, null, interfaceC6988n2, 24576, 15);
            }
            return Unit.f62964a;
        }
    }
}
