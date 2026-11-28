package p446w0;

import H0.h;
import kotlin.Unit;
import p308oi.p;
import p466x0.C6739i0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I3 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f78281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f78282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f78283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f78284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C6739i0 f78285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f78286g;

    public I3(int i10, h hVar, h hVar2, h hVar3, h hVar4, C6739i0 c6739i0, h hVar5) {
        this.f78280a = i10;
        this.f78281b = hVar;
        this.f78282c = hVar2;
        this.f78283d = hVar3;
        this.f78284e = hVar4;
        this.f78285f = c6739i0;
        this.f78286g = hVar5;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            P3.b(this.f78280a, this.f78281b, this.f78282c, this.f78283d, this.f78284e, this.f78285f, this.f78286g, interfaceC6988n2, 0);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
