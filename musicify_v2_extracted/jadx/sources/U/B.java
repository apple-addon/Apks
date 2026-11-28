package U;

import I.Q0;
import W.X;
import W.Y;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import p252m1.y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class B extends Q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2413m f21581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X f21582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21583d;

    public B(long j10, boolean z10, InterfaceC2413m interfaceC2413m, X x10) {
        super(2);
        this.f21581b = interfaceC2413m;
        this.f21582c = x10;
        this.f21583d = O1.b.b(z10 ? O1.a.h(j10) : Integer.MAX_VALUE, z10 ? Log.LOG_LEVEL_OFF : O1.a.g(j10), 5);
    }

    public static A F(t tVar, int i10) {
        InterfaceC2413m interfaceC2413m = tVar.f21581b;
        Object objF = interfaceC2413m.f(i10);
        Object objD = interfaceC2413m.d(i10);
        X x10 = tVar.f21582c;
        long j10 = tVar.f21583d;
        return tVar.C(i10, objF, objD, tVar.u(x10, i10, j10), j10);
    }

    public abstract A C(int i10, Object obj, Object obj2, List<? extends y0> list, long j10);

    @Override // I.Q0
    public final Y s(int i10, int i11, long j10, int i12) {
        InterfaceC2413m interfaceC2413m = this.f21581b;
        return C(i10, interfaceC2413m.f(i10), interfaceC2413m.d(i10), u(this.f21582c, i10, j10), j10);
    }
}
