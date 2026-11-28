package p446w0;

import H0.h;
import S.T0;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: renamed from: w0.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6429j0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V3 f79269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f79270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f79271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f79272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ X f79273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f79274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f79275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ T0 f79276h;

    public C6429j0(V3 v9, boolean z10, boolean z11, h hVar, X x10, h hVar2, float f10, T0 t9) {
        this.f79269a = v9;
        this.f79270b = z10;
        this.f79271c = z11;
        this.f79272d = hVar;
        this.f79273e = x10;
        this.f79274f = hVar2;
        this.f79275g = f10;
        this.f79276h = t9;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        long j10;
        long j11;
        long j12;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            V3 v9 = this.f79269a;
            boolean z10 = this.f79270b;
            boolean z11 = this.f79271c;
            if (z10) {
                j10 = !z11 ? v9.f78690b : v9.f78699k;
            } else {
                j10 = v9.f78694f;
            }
            long j13 = j10;
            if (z10) {
                j11 = !z11 ? v9.f78691c : v9.l;
            } else {
                j11 = v9.f78695g;
            }
            long j14 = j11;
            if (z10) {
                j12 = !z11 ? v9.f78692d : v9.f78700m;
            } else {
                j12 = v9.f78696h;
            }
            C6443l0.a(this.f79272d, this.f79273e, j13, this.f79274f, j14, j12, this.f79275g, this.f79276h, interfaceC6988n2, 0);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
