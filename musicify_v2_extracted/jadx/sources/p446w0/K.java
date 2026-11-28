package p446w0;

import H0.i;
import Qd.b;
import S.InterfaceC2050b1;
import S.T0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f78315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0 f78316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> f78317c;

    public K(long j10, T0 t9, q qVar) {
        this.f78315a = j10;
        this.f78316b = t9;
        this.f78317c = qVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            b.d(this.f78315a, ((n6) interfaceC6988n2.y(o6.f79570a)).f79460m, i.c(417635459, true, new J(this.f78316b, this.f78317c), interfaceC6988n2), interfaceC6988n2, BR.showDescription);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
