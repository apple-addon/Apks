package H;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0<Object> f5580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Object, Boolean> f5581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0.i f5582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ M0 f5583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O0 f5584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<EnumC1176m0, EnumC1176m0, Boolean> f5585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ H0.h f5586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5587h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(I.C0 c10, p308oi.l lVar, O0.i iVar, M0 m10, O0 o10, p308oi.p pVar, H0.h hVar, int i10) {
        super(2);
        this.f5580a = c10;
        this.f5581b = lVar;
        this.f5582c = iVar;
        this.f5583d = m10;
        this.f5584e = o10;
        this.f5585f = pVar;
        this.f5586g = hVar;
        this.f5587h = i10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = com.apple.android.music.library3.librarypin.o.m(this.f5587h | 1);
        H0.h hVar = this.f5586g;
        O0 o10 = this.f5584e;
        p308oi.p<EnumC1176m0, EnumC1176m0, Boolean> pVar = this.f5585f;
        S.a(this.f5580a, this.f5581b, this.f5582c, this.f5583d, o10, pVar, hVar, interfaceC6988n, iM);
        return Unit.f62964a;
    }
}
