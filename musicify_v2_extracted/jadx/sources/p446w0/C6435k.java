package p446w0;

import H0.h;
import H0.i;
import V0.f0;
import kotlin.Unit;
import p308oi.p;
import p486y0.C6895o;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6435k implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f79294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f79295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f79296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f79297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f79298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f79299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f79300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f79301h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f79302j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h f79303k;

    public C6435k(p pVar, h hVar, f0 f0Var, long j10, float f10, long j11, long j12, long j13, p pVar2, h hVar2) {
        this.f79294a = pVar;
        this.f79295b = hVar;
        this.f79296c = f0Var;
        this.f79297d = j10;
        this.f79298e = f10;
        this.f79299f = j11;
        this.f79300g = j12;
        this.f79301h = j13;
        this.f79302j = pVar2;
        this.f79303k = hVar2;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C6442l.a(i.c(1367541877, true, new C6428j(this.f79302j, this.f79303k), interfaceC6988n2), null, this.f79294a, this.f79295b, this.f79296c, this.f79297d, this.f79298e, C6478q0.e(C6895o.f84667a, interfaceC6988n2), this.f79299f, this.f79300g, this.f79301h, interfaceC6988n2, 6);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
