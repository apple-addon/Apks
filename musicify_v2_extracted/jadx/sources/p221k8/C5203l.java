package p221k8;

import H0.h;
import Rb.n;
import S.InterfaceC2050b1;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p308oi.q;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: k8.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5203l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f62417a = new h(1806396198, a.f62418a, false);

    /* JADX INFO: renamed from: k8.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f62418a = new a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2050b1 Button = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(O1.q.s(interfaceC6988n2, R.string.remove_filters), null, ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35651h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35710n.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
            }
            return Unit.f62964a;
        }
    }
}
