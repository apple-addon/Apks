package H;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0<Object> f5683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Object, Boolean> f5684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0.i f5685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N0 f5686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P0 f5687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f5688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5689g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(I.C0 c10, p308oi.l lVar, O0.i iVar, N0 n10, P0 p8, H0.h hVar, int i10) {
        super(2);
        this.f5683a = c10;
        this.f5684b = lVar;
        this.f5685c = iVar;
        this.f5686d = n10;
        this.f5687e = p8;
        this.f5688f = hVar;
        this.f5689g = i10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = com.apple.android.music.library3.librarypin.o.m(this.f5689g | 1);
        H0.h hVar = this.f5688f;
        O0.i iVar = this.f5685c;
        N0 n10 = this.f5686d;
        S.g(this.f5683a, this.f5684b, iVar, n10, this.f5687e, hVar, interfaceC6988n, iM);
        return Unit.f62964a;
    }
}
