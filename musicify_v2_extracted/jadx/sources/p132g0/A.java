package p132g0;

import V0.C2558y;
import android.graphics.drawable.Drawable;
import kotlin.Unit;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements q<C2558y, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Drawable f58385a;

    public A(Drawable drawable) {
        this.f58385a = drawable;
    }

    @Override // p308oi.q
    public final Unit invoke(C2558y c2558y, InterfaceC6988n interfaceC6988n, Integer num) {
        long j10 = c2558y.f23313a;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 17) != 16)) {
            B.f58386a.a(this.f58385a, interfaceC6988n2, 48);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
