package Vi;

import Ei.InterfaceC1075h;
import p426uj.o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X f24281a = new X();

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        InterfaceC1075h interfaceC1075hD = ((o0) obj).n0().d();
        if (interfaceC1075hD == null) {
            return Boolean.FALSE;
        }
        p087dj.f name = interfaceC1075hD.getName();
        p087dj.c cVar = Di.c.f2906f;
        return Boolean.valueOf(kotlin.jvm.internal.l.c(name, cVar.f56897a.f()) && kotlin.jvm.internal.l.c(p232kj.d.c(interfaceC1075hD), cVar));
    }
}
