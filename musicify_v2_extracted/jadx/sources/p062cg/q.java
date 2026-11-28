package p062cg;

import com.google.crypto.tink.shaded.protobuf.P;
import java.security.GeneralSecurityException;
import p040bg.a;
import p040bg.f;
import p040bg.j;
import p187ig.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends f.b<a, G> {
    @Override // bg.f.b
    public final Object a(P p8) throws GeneralSecurityException {
        G g10 = (G) p8;
        String strR = g10.s().r();
        return new p(g10.s().q(), j.a(strR).b(strR));
    }
}
