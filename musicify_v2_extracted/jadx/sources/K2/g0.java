package K2;

import Nj.InterfaceC1721r0;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.G f9995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f9996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pj.c f9997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E1.S f9998d;

    public g0(Nj.G g10, F f10, G onUndeliveredElement, H h3) {
        kotlin.jvm.internal.l.g(onUndeliveredElement, "onUndeliveredElement");
        this.f9995a = g10;
        this.f9996b = h3;
        this.f9997c = Pj.k.a(Log.LOG_LEVEL_OFF, 6, null);
        this.f9998d = new E1.S();
        InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) g10.getCoroutineContext().get(InterfaceC1721r0.a.f13653a);
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.G(new e0(f10, this, onUndeliveredElement));
        }
    }
}
