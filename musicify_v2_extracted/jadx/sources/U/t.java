package U;

import W.X;
import java.util.List;
import p252m1.y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t extends B {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ L f21698H;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f21699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ X f21700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f21701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f21702h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ O0.e.a f21703j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O0.e.b f21704k;
    public final /* synthetic */ int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f21705x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ long f21706y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(long j10, boolean z10, InterfaceC2413m interfaceC2413m, X x10, int i10, int i11, O0.e.a aVar, O0.e.b bVar, int i12, int i13, long j11, L l) {
        super(j10, z10, interfaceC2413m, x10);
        this.f21699e = z10;
        this.f21700f = x10;
        this.f21701g = i10;
        this.f21702h = i11;
        this.f21703j = aVar;
        this.f21704k = bVar;
        this.l = i12;
        this.f21705x = i13;
        this.f21706y = j11;
        this.f21698H = l;
    }

    @Override // U.B
    public final A C(int i10, Object obj, Object obj2, List<? extends y0> list, long j10) {
        int i11 = i10 == this.f21701g + (-1) ? 0 : this.f21702h;
        return new A(i10, list, this.f21699e, this.f21703j, this.f21704k, this.f21700f.f24445b.getLayoutDirection(), this.l, this.f21705x, i11, this.f21706y, obj, obj2, this.f21698H.f21615n, j10);
    }
}
