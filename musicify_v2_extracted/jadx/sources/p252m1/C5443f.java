package p252m1;

import O1.n;
import androidx.compose.ui.platform.a;
import java.util.Map;
import kotlin.Unit;
import p291o1.C;
import p308oi.l;

/* JADX INFO: renamed from: m1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5443f implements InterfaceC5437c, InterfaceC5440d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f64968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC5439d f64969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f64970c;

    public C5443f(C c10, InterfaceC5439d interfaceC5439d) {
        this.f64968a = c10;
        this.f64969b = interfaceC5439d;
    }

    @Override // O1.c
    public final float A1(float f10) {
        return this.f64968a.getDensity() * f10;
    }

    @Override // O1.c
    public final long B(float f10) {
        return this.f64968a.B(f10);
    }

    @Override // O1.c
    public final long C(long j10) {
        return this.f64968a.C(j10);
    }

    @Override // p252m1.InterfaceC5440d0
    public final InterfaceC5436b0 G0(int i10, int i11, Map<AbstractC5433a, Integer> map, l<? super y0.a, Unit> lVar) {
        return this.f64968a.e2(i10, i11, map, null, lVar);
    }

    @Override // O1.c
    public final float H0(long j10) {
        return this.f64968a.H0(j10);
    }

    @Override // O1.c
    public final float K(long j10) {
        return this.f64968a.K(j10);
    }

    @Override // O1.c
    public final long U(float f10) {
        return this.f64968a.U(f10);
    }

    @Override // O1.c
    public final long U1(long j10) {
        return this.f64968a.U1(j10);
    }

    @Override // p252m1.InterfaceC5440d0
    public final InterfaceC5436b0 e2(int i10, int i11, Map map, a.C0347a.c cVar, l lVar) {
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            p234l1.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new C5441e(i10, i11, map, cVar, lVar, this);
    }

    @Override // O1.c
    public final float getDensity() {
        return this.f64968a.getDensity();
    }

    @Override // p252m1.InterfaceC5474v
    public final n getLayoutDirection() {
        return this.f64968a.f66708M.f66483c0;
    }

    @Override // p252m1.InterfaceC5474v
    public final boolean k0() {
        return false;
    }

    @Override // O1.c
    public final float q1(int i10) {
        return this.f64968a.q1(i10);
    }

    @Override // O1.c
    public final float r1(float f10) {
        return f10 / this.f64968a.getDensity();
    }

    @Override // O1.c
    public final int x0(float f10) {
        return this.f64968a.x0(f10);
    }

    @Override // O1.c
    public final float y1() {
        return this.f64968a.y1();
    }
}
