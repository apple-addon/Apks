package p151gj;

import Ei.InterfaceC1068a;
import Ei.InterfaceC1075h;
import Ei.g0;
import com.apple.android.music.library3.S0;
import kotlin.jvm.internal.l;
import p426uj.Y;
import vj.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f58870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1068a f58871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1068a f58872c;

    public e(InterfaceC1068a interfaceC1068a, InterfaceC1068a interfaceC1068a2, boolean z10) {
        this.f58870a = z10;
        this.f58871b = interfaceC1068a;
        this.f58872c = interfaceC1068a2;
    }

    @Override // vj.d.a
    public final boolean a(Y c10, Y c11) {
        l.g(c10, "c1");
        l.g(c11, "c2");
        if (c10.equals(c11)) {
            return true;
        }
        InterfaceC1075h interfaceC1075hD = c10.d();
        InterfaceC1075h interfaceC1075hD2 = c11.d();
        if (!(interfaceC1075hD instanceof g0) || !(interfaceC1075hD2 instanceof g0)) {
            return false;
        }
        return f.f58873a.b((g0) interfaceC1075hD, (g0) interfaceC1075hD2, this.f58870a, new S0(this.f58871b, 1, this.f58872c));
    }
}
