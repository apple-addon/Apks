package p291o1;

import O0.i;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.a;

/* JADX INFO: renamed from: o1.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5562f0 extends n implements a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC5558d0 f66757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i.c f66758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC5558d0.e f66759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f66760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C5585u f66761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f66762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f66763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f66764h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5562f0(AbstractC5558d0 abstractC5558d0, i.c cVar, AbstractC5558d0.e eVar, long j10, C5585u c5585u, int i10, boolean z10, float f10) {
        super(0);
        this.f66757a = abstractC5558d0;
        this.f66758b = cVar;
        this.f66759c = eVar;
        this.f66760d = j10;
        this.f66761e = c5585u;
        this.f66762f = i10;
        this.f66763g = z10;
        this.f66764h = f10;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        i.c cVarA = C5564g0.a(this.f66758b, this.f66759c.a());
        this.f66757a.P1(cVarA, this.f66759c, this.f66760d, this.f66761e, this.f66762f, this.f66763g, this.f66764h, false);
        return Unit.f62964a;
    }
}
