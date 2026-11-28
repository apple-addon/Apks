package Va;

import V0.X;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f23665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f23666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f23667c;

    public /* synthetic */ t(float f10, float f11, long j10) {
        this.f23665a = f10;
        this.f23666b = f11;
        this.f23667c = j10;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        X GenericShape = (X) obj;
        U0.f fVar = (U0.f) obj2;
        kotlin.jvm.internal.l.g(GenericShape, "$this$GenericShape");
        kotlin.jvm.internal.l.g((O1.n) obj3, "<unused var>");
        float f10 = 2;
        GenericShape.G(L0.a.e((((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (fVar.f21757a >> 32)) / f10) - this.f23665a)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (fVar.f21757a & 4294967295L)) / f10) - this.f23666b)) & 4294967295L), this.f23667c), X.a.CounterClockwise);
        return Unit.f62964a;
    }
}
