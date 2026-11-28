package X0;

import V0.C2545k;
import V0.InterfaceC2557x;
import V0.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a.b f25377a;

    public b(a.b bVar) {
        this.f25377a = bVar;
    }

    @Override // X0.g
    public final void a(float f10, float f11) {
        this.f25377a.a().a(f10, f11);
    }

    @Override // X0.g
    public final void b(float f10, float f11, long j10) {
        InterfaceC2557x interfaceC2557xA = this.f25377a.a();
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        interfaceC2557xA.a(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
        interfaceC2557xA.b(f10, f11);
        interfaceC2557xA.a(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
    }

    @Override // X0.g
    public final long c() {
        return this.f25377a.d();
    }

    @Override // X0.g
    public final void d(long j10, float f10) {
        InterfaceC2557x interfaceC2557xA = this.f25377a.a();
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        interfaceC2557xA.a(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
        interfaceC2557xA.m(f10);
        interfaceC2557xA.a(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
    }

    public final void f(C2545k c2545k, int i10) {
        this.f25377a.a().j(c2545k, i10);
    }

    public final void g(float f10, float f11, float f12, float f13, int i10) {
        this.f25377a.a().f(f10, f11, f12, f13, i10);
    }

    public final void h(float f10, float f11, float f12, float f13) {
        a.b bVar = this.f25377a;
        InterfaceC2557x interfaceC2557xA = bVar.a();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (bVar.d() >> 32)) - (f12 + f10);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar.d() & 4294967295L)) - (f13 + f11))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) < 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) < 0.0f) {
            Q.a("Width and height must be greater than or equal to zero");
        }
        bVar.h(jFloatToRawIntBits);
        interfaceC2557xA.a(f10, f11);
    }

    @Override // X0.g
    public final long t() {
        return J2.a.g(this.f25377a.d());
    }
}
