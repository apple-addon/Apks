package H;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: H.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1172k0 extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0<Object> f5818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f5819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.E<Float> f5820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Object, Object> f5821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H0.h f5822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5823f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1172k0(I.C0 c10, O0.i iVar, I.E e10, p308oi.l lVar, H0.h hVar, int i10) {
        super(2);
        this.f5818a = c10;
        this.f5819b = iVar;
        this.f5820c = e10;
        this.f5821d = lVar;
        this.f5822e = hVar;
        this.f5823f = i10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = com.apple.android.music.library3.librarypin.o.m(this.f5823f | 1);
        H0.h hVar = this.f5822e;
        C1174l0.a(this.f5818a, this.f5819b, this.f5820c, this.f5821d, hVar, interfaceC6988n, iM);
        return Unit.f62964a;
    }
}
