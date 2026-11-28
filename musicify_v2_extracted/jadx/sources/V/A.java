package V;

import I.Q0;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A extends Q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2524o f22966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W.X f22967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W.X f22969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Z f22970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f22971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f22972h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f22973j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(InterfaceC2524o interfaceC2524o, W.X x10, int i10, Z z10, int i11, int i12, long j10) {
        super(2);
        this.f22969e = x10;
        this.f22970f = z10;
        this.f22971g = i11;
        this.f22972h = i12;
        this.f22973j = j10;
        this.f22966b = interfaceC2524o;
        this.f22967c = x10;
        this.f22968d = i10;
    }

    public final I C(int i10, int i11, int i12, int i13, long j10) {
        int i14;
        InterfaceC2524o interfaceC2524o = this.f22966b;
        Object objF = interfaceC2524o.f(i10);
        Object objD = interfaceC2524o.d(i10);
        List listU = u(this.f22967c, i10, j10);
        if (O1.a.f(j10)) {
            i14 = O1.a.j(j10);
        } else {
            if (!O1.a.e(j10)) {
                R.d.a("does not have fixed height");
            }
            i14 = O1.a.i(j10);
        }
        return new I(i10, objF, i14, i13, this.f22969e.f24445b.getLayoutDirection(), this.f22971g, this.f22972h, listU, this.f22973j, objD, this.f22970f.f23091m, j10, i11, i12);
    }

    @Override // I.Q0
    public final W.Y s(int i10, int i11, long j10, int i12) {
        return C(i10, i11, i12, this.f22968d, j10);
    }
}
