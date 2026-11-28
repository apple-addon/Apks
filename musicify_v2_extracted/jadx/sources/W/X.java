package W;

import F.C1104l;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p252m1.AbstractC5433a;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X implements W, InterfaceC5440d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f24444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N0 f24445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L f24446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F.B<List<p252m1.Z>> f24447d;

    public X(H h3, N0 n10) {
        this.f24444a = h3;
        this.f24445b = n10;
        this.f24446c = (L) h3.f24403b.invoke();
        C1104l.a();
        this.f24447d = new F.B<>();
    }

    @Override // O1.c
    public final float A1(float f10) {
        return this.f24445b.A1(f10);
    }

    @Override // O1.c
    public final long B(float f10) {
        return this.f24445b.B(f10);
    }

    @Override // O1.c
    public final long C(long j10) {
        return this.f24445b.C(j10);
    }

    @Override // p252m1.InterfaceC5440d0
    public final InterfaceC5436b0 G0(int i10, int i11, Map<AbstractC5433a, Integer> map, p308oi.l<? super m1.y0.a, Unit> lVar) {
        return this.f24445b.G0(i10, i11, map, lVar);
    }

    @Override // O1.c
    public final float H0(long j10) {
        return this.f24445b.H0(j10);
    }

    @Override // O1.c
    public final float K(long j10) {
        return this.f24445b.K(j10);
    }

    @Override // O1.c
    public final long U(float f10) {
        return this.f24445b.U(f10);
    }

    @Override // O1.c
    public final long U1(long j10) {
        return this.f24445b.U1(j10);
    }

    public final List<p252m1.Z> b(int i10) {
        F.B<List<p252m1.Z>> b10 = this.f24447d;
        List<p252m1.Z> listB = b10.b(i10);
        if (listB != null) {
            return listB;
        }
        L l = this.f24446c;
        Object objF = l.f(i10);
        List<p252m1.Z> listS = this.f24445b.S(objF, this.f24444a.a(objF, i10, l.d(i10)));
        b10.i(i10, listS);
        return listS;
    }

    @Override // p252m1.InterfaceC5440d0
    public final InterfaceC5436b0 e2(int i10, int i11, Map map, androidx.compose.ui.platform.a.C0347a.c cVar, p308oi.l lVar) {
        return this.f24445b.e2(i10, i11, map, cVar, lVar);
    }

    @Override // O1.c
    public final float getDensity() {
        return this.f24445b.getDensity();
    }

    @Override // p252m1.InterfaceC5474v
    public final O1.n getLayoutDirection() {
        return this.f24445b.getLayoutDirection();
    }

    @Override // p252m1.InterfaceC5474v
    public final boolean k0() {
        return this.f24445b.k0();
    }

    @Override // O1.c
    public final float q1(int i10) {
        return this.f24445b.q1(i10);
    }

    @Override // O1.c
    public final float r1(float f10) {
        return this.f24445b.r1(f10);
    }

    @Override // O1.c
    public final int x0(float f10) {
        return this.f24445b.x0(f10);
    }

    @Override // O1.c
    public final float y1() {
        return this.f24445b.y1();
    }
}
