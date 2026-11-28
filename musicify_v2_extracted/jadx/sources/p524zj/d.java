package p524zj;

import kotlin.jvm.internal.l;
import p170hj.b;
import p426uj.Y;
import p426uj.a0;
import p426uj.d0;
import p426uj.f0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends a0 {
    @Override // p426uj.a0
    public final d0 g(Y key) {
        l.g(key, "key");
        b bVar = key instanceof b ? (b) key : null;
        if (bVar == null) {
            return null;
        }
        if (bVar.c().b()) {
            return new f0(bVar.c().getType(), p0.OUT_VARIANCE);
        }
        return bVar.c();
    }
}
