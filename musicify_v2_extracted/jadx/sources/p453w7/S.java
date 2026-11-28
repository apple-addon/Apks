package p453w7;

import Rb.n;
import V0.C2558y;
import Xb.f;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p036bc.g;
import p308oi.q;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S implements q<String, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f80410a;

    public S(MediaEntity mediaEntity) {
        this.f80410a = mediaEntity;
    }

    @Override // p308oi.q
    public final Unit invoke(String str, InterfaceC6988n interfaceC6988n, Integer num) {
        String title = str;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(title, "title");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(title) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            E1 e10 = n.f17009d;
            f.a(null, title, ((g) interfaceC6988n2.y(n.f17010e)).f35713q.d(interfaceC6988n2), 1, 0, ((a) interfaceC6988n2.y(e10)).l, 0L, C2558y.b(((a) interfaceC6988n2.y(e10)).l, 0.6f), false, this.f80410a.isExplicit(), null, interfaceC6988n2, ((iIntValue << 3) & 112) | 3072, 1361);
        }
        return Unit.f62964a;
    }
}
