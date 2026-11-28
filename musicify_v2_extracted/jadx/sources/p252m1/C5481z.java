package p252m1;

import O1.n;
import androidx.compose.ui.platform.a;
import java.util.Map;
import p308oi.l;

/* JADX INFO: renamed from: m1.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5481z implements InterfaceC5440d0, InterfaceC5474v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5474v f65025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f65026b;

    public C5481z(InterfaceC5474v interfaceC5474v, n nVar) {
        this.f65025a = interfaceC5474v;
        this.f65026b = nVar;
    }

    @Override // O1.c
    public final float A1(float f10) {
        return this.f65025a.A1(f10);
    }

    @Override // O1.c
    public final long B(float f10) {
        return this.f65025a.B(f10);
    }

    @Override // O1.c
    public final long C(long j10) {
        return this.f65025a.C(j10);
    }

    @Override // O1.c
    public final float H0(long j10) {
        return this.f65025a.H0(j10);
    }

    @Override // O1.c
    public final float K(long j10) {
        return this.f65025a.K(j10);
    }

    @Override // O1.c
    public final long U(float f10) {
        return this.f65025a.U(f10);
    }

    @Override // O1.c
    public final long U1(long j10) {
        return this.f65025a.U1(j10);
    }

    @Override // p252m1.InterfaceC5440d0
    public final InterfaceC5436b0 e2(int i10, int i11, Map map, a.C0347a.c cVar, l lVar) {
        if (i10 < 0) {
            i10 = 0;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            p234l1.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new C5480y(i10, i11, map, cVar);
    }

    @Override // O1.c
    public final float getDensity() {
        return this.f65025a.getDensity();
    }

    @Override // p252m1.InterfaceC5474v
    public final n getLayoutDirection() {
        return this.f65026b;
    }

    @Override // p252m1.InterfaceC5474v
    public final boolean k0() {
        return this.f65025a.k0();
    }

    @Override // O1.c
    public final float q1(int i10) {
        return this.f65025a.q1(i10);
    }

    @Override // O1.c
    public final float r1(float f10) {
        return this.f65025a.r1(f10);
    }

    @Override // O1.c
    public final int x0(float f10) {
        return this.f65025a.x0(f10);
    }

    @Override // O1.c
    public final float y1() {
        return this.f65025a.y1();
    }
}
