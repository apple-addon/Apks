package p170I;

/* JADX INFO: renamed from: I.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2059J implements InterfaceC2051F {

    /* JADX INFO: renamed from: a */
    public final int f6679a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2043B f6680b;

    /* JADX INFO: renamed from: c */
    public final long f6681c;

    /* JADX INFO: renamed from: d */
    public final long f6682d;

    public C2059J(int i10, int i11, InterfaceC2043B interfaceC2043B) {
        this.f6679a = i10;
        this.f6680b = interfaceC2043B;
        this.f6681c = ((long) i10) * 1000000;
        this.f6682d = ((long) i11) * 1000000;
    }

    @Override // p170I.InterfaceC2051F
    /* JADX INFO: renamed from: c */
    public final float mo3413c(long j10, float f10, float f11, float f12) {
        long j11 = j10 - this.f6682d;
        if (j11 < 0) {
            j11 = 0;
        }
        long j12 = this.f6681c;
        if (j11 > j12) {
            j11 = j12;
        }
        float fMo3390a = this.f6680b.mo3390a(this.f6679a == 0 ? 1.0f : j11 / j12);
        return (f11 * fMo3390a) + ((1 - fMo3390a) * f10);
    }

    @Override // p170I.InterfaceC2051F
    /* JADX INFO: renamed from: d */
    public final float mo3414d(long j10, float f10, float f11, float f12) {
        long j11 = j10 - this.f6682d;
        if (j11 < 0) {
            j11 = 0;
        }
        long j12 = this.f6681c;
        long j13 = j11 > j12 ? j12 : j11;
        if (j13 == 0) {
            return f12;
        }
        return (mo3413c(j13, f10, f11, f12) - mo3413c(j13 - 1000000, f10, f11, f12)) * 1000.0f;
    }

    @Override // p170I.InterfaceC2051F
    /* JADX INFO: renamed from: e */
    public final long mo3415e(float f10, float f11, float f12) {
        return this.f6682d + this.f6681c;
    }
}
