package p221k8;

import Ba.C;
import E1.M;
import H0.h;
import O0.i;
import Rb.n;
import S.C2062f1;
import U.InterfaceC2404d;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: k8.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5200k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f62400a = new h(-793499624, a.f62402a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f62401b = new h(995473935, b.f62403a, false);

    /* JADX INFO: renamed from: k8.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f62402a = new a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                M.c(C2062f1.f(i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35823h), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: k8.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f62403a = new b();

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
