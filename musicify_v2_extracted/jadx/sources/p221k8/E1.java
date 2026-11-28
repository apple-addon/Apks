package p221k8;

import K1.h;
import Rb.n;
import S.InterfaceC2050b1;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p200j8.C;
import p308oi.q;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E1 implements q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f61957a;

    public E1(C c10) {
        this.f61957a = c10;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2050b1 Button = interfaceC2050b1;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(Button, "$this$Button");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            S5.b(O1.q.r(R.string.nearby_location_update_btn, new Object[]{this.f61957a.f60247d}, interfaceC6988n2), null, 0L, 0L, null, null, null, 0L, null, new h(3), 0L, 2, false, 1, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35709m.d(interfaceC6988n2), interfaceC6988n2, 0, 24960, 109566);
        }
        return Unit.f62964a;
    }
}
