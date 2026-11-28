package S0;

import V0.C2554u;
import V0.M;
import V0.a0;
import kotlin.Unit;

/* JADX INFO: renamed from: S0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2105a extends kotlin.jvm.internal.n implements p308oi.l<M, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f18908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f18909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0.a f18911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f18912e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2105a(float f10, float f11, int i10, a0.a aVar, boolean z10) {
        super(1);
        this.f18908a = f10;
        this.f18909b = f11;
        this.f18910c = i10;
        this.f18911d = aVar;
        this.f18912e = z10;
    }

    @Override // p308oi.l
    public final Unit invoke(M m10) {
        M m11 = m10;
        float fA1 = m11.A1(this.f18908a);
        float fA2 = m11.A1(this.f18909b);
        m11.L((fA1 <= 0.0f || fA2 <= 0.0f) ? null : new C2554u(fA1, fA2, this.f18910c));
        a0.a aVar = this.f18911d;
        if (aVar == null) {
            aVar = a0.f23213a;
        }
        m11.B1(aVar);
        m11.v0(this.f18912e);
        return Unit.f62964a;
    }
}
