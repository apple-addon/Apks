package p170I;

/* JADX INFO: renamed from: I.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2051F extends InterfaceC2125l<Float> {
    @Override // p170I.InterfaceC2125l
    /* JADX INFO: renamed from: a */
    default InterfaceC2121j1 mo3389a(InterfaceC2077S0 interfaceC2077S0) {
        return new C2139p1(this);
    }

    /* JADX INFO: renamed from: b */
    default float mo3412b(float f10, float f11, float f12) {
        return mo3414d(mo3415e(f10, f11, f12), f10, f11, f12);
    }

    /* JADX INFO: renamed from: c */
    float mo3413c(long j10, float f10, float f11, float f12);

    /* JADX INFO: renamed from: d */
    float mo3414d(long j10, float f10, float f11, float f12);

    /* JADX INFO: renamed from: e */
    long mo3415e(float f10, float f11, float f12);
}
