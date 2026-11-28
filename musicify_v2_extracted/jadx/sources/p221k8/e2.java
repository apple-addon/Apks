package p221k8;

import O0.i;
import Rb.n;
import S.InterfaceC2050b1;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p036bc.g;
import p308oi.q;
import p411u1.f;
import p446w0.R1;
import p446w0.S5;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e2 implements q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f62351a;

    public e2(String str) {
        this.f62351a = str;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2050b1 Button = interfaceC2050b1;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(Button, "$this$Button");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(Button) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i iVarA = Button.a(i.a.f14365a, 1.0f, true);
            E1 e10 = n.f17009d;
            S5.b(this.f62351a, iVarA, ((a) interfaceC6988n2.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35717u.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131064);
            R1.c(f.b(R.drawable.button_icon_arrowupward, interfaceC6988n2, 54), null, null, ((a) interfaceC6988n2.y(e10)).f35667z, interfaceC6988n2, 48, 4);
        }
        return Unit.f62964a;
    }
}
