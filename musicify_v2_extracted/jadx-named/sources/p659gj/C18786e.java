package p659gj;

import com.apple.android.music.library3.C12950S0;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p903uj.InterfaceC23563Y;
import p918vj.InterfaceC23840d;

/* JADX INFO: renamed from: gj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18786e implements InterfaceC23840d.a {

    /* JADX INFO: renamed from: a */
    public final boolean f60430a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1130a f60431b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1130a f60432c;

    public C18786e(InterfaceC1130a interfaceC1130a, InterfaceC1130a interfaceC1130a2, boolean z10) {
        this.f60430a = z10;
        this.f60431b = interfaceC1130a;
        this.f60432c = interfaceC1130a2;
    }

    @Override // p918vj.InterfaceC23840d.a
    /* JADX INFO: renamed from: a */
    public final boolean mo24910a(InterfaceC23563Y c10, InterfaceC23563Y c11) {
        C19981l.m26525g(c10, "c1");
        C19981l.m26525g(c11, "c2");
        if (c10.equals(c11)) {
            return true;
        }
        InterfaceC1144h interfaceC1144hMo1235d = c10.mo1235d();
        InterfaceC1144h interfaceC1144hMo1235d2 = c11.mo1235d();
        if (!(interfaceC1144hMo1235d instanceof InterfaceC1143g0) || !(interfaceC1144hMo1235d2 instanceof InterfaceC1143g0)) {
            return false;
        }
        return C18787f.f60433a.m24913b((InterfaceC1143g0) interfaceC1144hMo1235d, (InterfaceC1143g0) interfaceC1144hMo1235d2, this.f60430a, new C12950S0(this.f60431b, 1, this.f60432c));
    }
}
