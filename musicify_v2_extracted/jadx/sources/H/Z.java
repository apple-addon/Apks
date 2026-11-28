package H;

import V0.C2558y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends kotlin.jvm.internal.n implements p308oi.l<I.r, C2558y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W0.c f5727a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(W0.c cVar) {
        super(1);
        this.f5727a = cVar;
    }

    @Override // p308oi.l
    public final C2558y invoke(I.r rVar) {
        I.r rVar2 = rVar;
        float f10 = rVar2.f6841b;
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        float f11 = rVar2.f6842c;
        if (f11 < -0.5f) {
            f11 = -0.5f;
        }
        if (f11 > 0.5f) {
            f11 = 0.5f;
        }
        float f12 = rVar2.f6843d;
        float f13 = f12 >= -0.5f ? f12 : -0.5f;
        float f14 = f13 <= 0.5f ? f13 : 0.5f;
        float f15 = rVar2.f6840a;
        float f16 = f15 >= 0.0f ? f15 : 0.0f;
        return new C2558y(C2558y.a(F3.m.b(f10, f11, f14, f16 <= 1.0f ? f16 : 1.0f, W0.e.f24683x), this.f5727a));
    }
}
