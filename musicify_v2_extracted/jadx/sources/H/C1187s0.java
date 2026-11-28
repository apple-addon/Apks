package H;

import kotlin.Unit;

/* JADX INFO: renamed from: H.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1187s0 extends kotlin.jvm.internal.n implements p308oi.l<V0.M, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0.a.C0066a f5880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C0.a.C0066a f5881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.C0.a.C0066a f5882c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187s0(I.C0.a.C0066a c0066a, I.C0.a.C0066a c0066a2, I.C0.a.C0066a c0066a3) {
        super(1);
        this.f5880a = c0066a;
        this.f5881b = c0066a2;
        this.f5882c = c0066a3;
    }

    @Override // p308oi.l
    public final Unit invoke(V0.M m10) {
        V0.M m11 = m10;
        I.C0.a.C0066a c0066a = this.f5880a;
        m11.r(c0066a != null ? ((Number) c0066a.getValue()).floatValue() : 1.0f);
        I.C0.a.C0066a c0066a2 = this.f5881b;
        m11.r0(c0066a2 != null ? ((Number) c0066a2.getValue()).floatValue() : 1.0f);
        m11.f1(c0066a2 != null ? ((Number) c0066a2.getValue()).floatValue() : 1.0f);
        I.C0.a.C0066a c0066a3 = this.f5882c;
        m11.y0(c0066a3 != null ? ((V0.l0) c0066a3.getValue()).f23290a : V0.l0.f23288b);
        return Unit.f62964a;
    }
}
