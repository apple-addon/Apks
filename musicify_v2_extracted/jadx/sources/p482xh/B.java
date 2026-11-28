package p482xh;

import H0.h;
import O0.i;
import O1.c;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.p;
import p446w0.C6455m5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f83912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f83913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f83914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f83915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f83916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f83917f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(i iVar, long j10, long j11, h hVar, c cVar, int i10) {
        super(2);
        this.f83912a = iVar;
        this.f83913b = j10;
        this.f83914c = j11;
        this.f83915d = hVar;
        this.f83916e = cVar;
        this.f83917f = i10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 11) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C6455m5.a(this.f83912a, null, this.f83913b, this.f83914c, 0.0f, 0.0f, null, H0.i.b(interfaceC6988n2, 82878254, new A(this.f83915d, this.f83916e, this.f83917f)), interfaceC6988n2, 12582912, 114);
        }
        return Unit.f62964a;
    }
}
