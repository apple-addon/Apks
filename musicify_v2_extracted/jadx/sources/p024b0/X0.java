package p024b0;

import Ck.I;
import java.util.List;
import p042bi.y;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X0 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<Boolean> f34432a;

    public X0(a<Boolean> aVar) {
        this.f34432a = aVar;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        return interfaceC5440d0.G0(O1.a.h(j10), O1.a.g(j10), y.f36259a, new I(list, 2, this));
    }
}
