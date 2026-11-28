package p482xh;

import kotlin.Unit;
import kotlin.jvm.internal.n;
import p252m1.y0;
import p308oi.a;
import p308oi.l;

/* JADX INFO: renamed from: xh.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6880z extends n implements l<y0.a, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a<Float> f84130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f84131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y0 f84132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f84133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f84134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f84135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f84136g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6880z(a<Float> aVar, int i10, y0 y0Var, y0 y0Var2, int i11, y0 y0Var3, y0 y0Var4) {
        super(1);
        this.f84130a = aVar;
        this.f84131b = i10;
        this.f84132c = y0Var;
        this.f84133d = y0Var2;
        this.f84134e = i11;
        this.f84135f = y0Var3;
        this.f84136g = y0Var4;
    }

    @Override // p308oi.l
    public final Unit invoke(y0.a aVar) {
        y0.a layout = aVar;
        kotlin.jvm.internal.l.g(layout, "$this$layout");
        int iB = p347qi.a.b(this.f84130a.invoke().floatValue());
        y0 y0Var = this.f84132c;
        int i10 = y0Var.f65019a;
        int i11 = this.f84131b;
        int iMax = Integer.max(0, (i11 - i10) / 2);
        y0 y0Var2 = this.f84133d;
        int i12 = (i11 - y0Var2.f65019a) / 2;
        float f10 = y0Var2.f65020b * 2.0f;
        int i13 = this.f84134e;
        int i14 = ((float) (i13 - iB)) < Math.min(f10, ((float) i13) * 0.3f) ? iB - y0Var2.f65020b : i13 - y0Var2.f65020b;
        y0.a.k(layout, this.f84135f, 0, 0);
        y0 y0Var3 = this.f84136g;
        if (y0Var3 != null) {
            y0.a.k(layout, y0Var3, 0, 0);
        }
        y0.a.k(layout, y0Var, iMax, iB);
        y0.a.k(layout, y0Var2, i12, i14);
        return Unit.f62964a;
    }
}
