package p221k8;

import E1.M;
import H0.h;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.O0;
import Sb.T3;
import U.InterfaceC2404d;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: k8.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5215p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f62471a = new h(-461529074, a.f62473a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f62472b = new h(-1630912236, b.f62474a, false);

    /* JADX INFO: renamed from: k8.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f62473a = new a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                T3.a(O0.h(i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35817b, 0.0f, 2), O1.q.s(interfaceC6988n2, R.string.concerts), false, false, null, interfaceC6988n2, BR.showDescription, 24);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: k8.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f62474a = new b();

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
}
