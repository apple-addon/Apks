package p478X0;

import p194J2.C2443a;
import p438V0.C6971Q;
import p438V0.C7000k;
import p438V0.InterfaceC7016x;

/* JADX INFO: renamed from: X0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7565b implements InterfaceC7570g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7564a.b f25720a;

    public C7565b(C7564a.b bVar) {
        this.f25720a = bVar;
    }

    @Override // p478X0.InterfaceC7570g
    /* JADX INFO: renamed from: a */
    public final void mo10027a(float f10, float f11) {
        this.f25720a.m10019a().mo9406a(f10, f11);
    }

    @Override // p478X0.InterfaceC7570g
    /* JADX INFO: renamed from: b */
    public final void mo10028b(float f10, float f11, long j10) {
        InterfaceC7016x interfaceC7016xM10019a = this.f25720a.m10019a();
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        interfaceC7016xM10019a.mo9406a(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
        interfaceC7016xM10019a.mo9407b(f10, f11);
        interfaceC7016xM10019a.mo9406a(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
    }

    @Override // p478X0.InterfaceC7570g
    /* JADX INFO: renamed from: c */
    public final long mo10029c() {
        return this.f25720a.m10022d();
    }

    @Override // p478X0.InterfaceC7570g
    /* JADX INFO: renamed from: d */
    public final void mo10030d(long j10, float f10) {
        InterfaceC7016x interfaceC7016xM10019a = this.f25720a.m10019a();
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        interfaceC7016xM10019a.mo9406a(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
        interfaceC7016xM10019a.mo9418m(f10);
        interfaceC7016xM10019a.mo9406a(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
    }

    /* JADX INFO: renamed from: f */
    public final void m10031f(C7000k c7000k, int i10) {
        this.f25720a.m10019a().mo9415j(c7000k, i10);
    }

    /* JADX INFO: renamed from: g */
    public final void m10032g(float f10, float f11, float f12, float f13, int i10) {
        this.f25720a.m10019a().mo9411f(f10, f11, f12, f13, i10);
    }

    /* JADX INFO: renamed from: h */
    public final void m10033h(float f10, float f11, float f12, float f13) {
        C7564a.b bVar = this.f25720a;
        InterfaceC7016x interfaceC7016xM10019a = bVar.m10019a();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (bVar.m10022d() >> 32)) - (f12 + f10);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar.m10022d() & 4294967295L)) - (f13 + f11))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) < 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) < 0.0f) {
            C6971Q.m9362a("Width and height must be greater than or equal to zero");
        }
        bVar.m10026h(jFloatToRawIntBits);
        interfaceC7016xM10019a.mo9406a(f10, f11);
    }

    @Override // p478X0.InterfaceC7570g
    /* JADX INFO: renamed from: t */
    public final long mo10034t() {
        return C2443a.m3844g(this.f25720a.m10022d());
    }
}
