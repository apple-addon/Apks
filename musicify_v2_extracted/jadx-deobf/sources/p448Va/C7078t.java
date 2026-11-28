package p448Va;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p234L0.C3408a;
import p295O1.EnumC4300n;
import p419U0.C6546f;
import p438V0.InterfaceC6977X;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Va.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7078t implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f23971a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f23972b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f23973c;

    public /* synthetic */ C7078t(float f10, float f11, long j10) {
        this.f23971a = f10;
        this.f23972b = f11;
        this.f23973c = j10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC6977X GenericShape = (InterfaceC6977X) obj;
        C6546f c6546f = (C6546f) obj2;
        C19981l.m26525g(GenericShape, "$this$GenericShape");
        C19981l.m26525g((EnumC4300n) obj3, "<unused var>");
        float f10 = 2;
        GenericShape.mo9390G(C3408a.m5300e((((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (c6546f.f22033a >> 32)) / f10) - this.f23971a)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (c6546f.f22033a & 4294967295L)) / f10) - this.f23972b)) & 4294967295L), this.f23973c), InterfaceC6977X.a.CounterClockwise);
        return Unit.f64582a;
    }
}
