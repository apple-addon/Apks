package Z2;

import kotlin.Unit;
import p135g3.C4987a;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Z2.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2784v0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27910a;

    public /* synthetic */ C2784v0(int i10) {
        this.f27910a = 0;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f27910a) {
            case 0:
                ((Integer) obj2).getClass();
                C2786w0.a((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            case 1:
                ((p135g3.o) obj).f58576f = ((C4987a.C0691a) obj2).f58554a;
                return Unit.f62964a;
            case 2:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                p507z1.W w = (p507z1.W) obj2;
                return p042bi.o.p(Integer.valueOf((int) (w.f86329a >> 32)), Integer.valueOf((int) (w.f86329a & 4294967295L)));
        }
    }

    public /* synthetic */ C2784v0(int i10, byte b10) {
        this.f27910a = i10;
    }
}
