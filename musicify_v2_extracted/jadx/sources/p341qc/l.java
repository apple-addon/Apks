package p341qc;

import H0.i;
import X2.s;
import kotlin.Unit;
import p135g3.B;
import p135g3.t;
import p135g3.y;
import p263mc.O;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f74219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f74220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f74222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f74223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f74224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f74225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ O.c f74226h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f74227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f74228k;
    public final /* synthetic */ boolean l;

    public l(float f10, String str, String str2, String str3, O.c cVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f74219a = f10;
        this.f74220b = z10;
        this.f74221c = str;
        this.f74222d = str2;
        this.f74223e = str3;
        this.f74224f = z11;
        this.f74225g = z12;
        this.f74226h = cVar;
        this.f74227j = z13;
        this.f74228k = z14;
        this.l = z15;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            float f10 = s.f74256b;
            float f11 = this.f74219a - (2 * f10);
            s sVarC = B.c(s.a.f25535a);
            boolean z10 = this.f74220b;
            y.a(t.d(sVarC, f10, z10 ? 0 : f10, 0.0f, z10 ? 0 : f10, 4), 0, 1, i.c(-82671868, true, new k(f11, this.f74221c, this.f74222d, this.f74223e, this.f74226h, this.f74220b, this.f74224f, this.f74225g, this.f74227j, this.f74228k, this.l), interfaceC6988n2), interfaceC6988n2, 3072, 2);
        }
        return Unit.f62964a;
    }
}
