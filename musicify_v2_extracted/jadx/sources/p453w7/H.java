package p453w7;

import O0.i;
import O1.q;
import V0.C2558y;
import com.apple.android.music.R;
import kotlin.Unit;
import p025b1.d;
import p036bc.h;
import p308oi.p;
import p411u1.f;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f80368a;

    public H(boolean z10) {
        this.f80368a = z10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i.a aVar = i.a.f14365a;
            interfaceC6988n2.P(-1429444823);
            d dVarB = f.b(R.drawable.ic_actionsheet_check, interfaceC6988n2, 54);
            interfaceC6988n2.J();
            R1.c(dVarB, q.s(interfaceC6988n2, R.string.playlist_menu_save), aVar, this.f80368a ? C2558y.f23304b : C2558y.b(h.f35738J, 0.6f), interfaceC6988n2, 0, 0);
        }
        return Unit.f62964a;
    }
}
