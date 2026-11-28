package p482xh;

import H0.h;
import O0.i;
import O1.a;
import O1.c;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p042bi.y;
import p252m1.InterfaceC5436b0;
import p252m1.N0;
import p252m1.y0;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends n implements p<N0, a, InterfaceC5436b0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f83920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f83921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f83922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f83923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f83924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f83925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f83926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f83927h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Float> f83928j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(h hVar, h hVar2, h hVar3, i iVar, long j10, long j11, h hVar4, c cVar, p308oi.a aVar) {
        super(2);
        this.f83920a = hVar;
        this.f83921b = hVar2;
        this.f83922c = hVar3;
        this.f83923d = iVar;
        this.f83924e = j10;
        this.f83925f = j11;
        this.f83926g = hVar4;
        this.f83927h = cVar;
        this.f83928j = aVar;
    }

    @Override // p308oi.p
    public final InterfaceC5436b0 invoke(N0 n10, a aVar) {
        N0 SubcomposeLayout = n10;
        long j10 = aVar.f14391a;
        l.g(SubcomposeLayout, "$this$SubcomposeLayout");
        int iH = a.h(j10);
        int iG = a.g(j10);
        long jA = a.a(j10, 0, 0, 0, 0, 10);
        y0 y0VarZ = SubcomposeLayout.S(O.Sheet, new h(-1535260770, new C(this.f83922c, iG), true)).get(0).z(jA);
        h hVar = this.f83920a;
        y0 y0VarZ2 = hVar != null ? SubcomposeLayout.S(O.TopBar, hVar).get(0).z(jA) : null;
        return SubcomposeLayout.G0(iH, iG, y.f36259a, new C6880z(this.f83928j, iH, y0VarZ, SubcomposeLayout.S(O.Snackbar, this.f83921b).get(0).z(jA), iG, SubcomposeLayout.S(O.Body, new h(-574047895, new B(this.f83923d, this.f83924e, this.f83925f, this.f83926g, this.f83927h, y0VarZ2 != null ? y0VarZ2.f65020b : 0), true)).get(0).z(a.a(jA, 0, 0, 0, iG, 7)), y0VarZ2));
    }
}
