package H;

import I.C1230b0;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1230b0<Boolean> f5602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i.a f5603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N0 f5604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P0 f5605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f5606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f5607f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(C1230b0 c1230b0, O0.i.a aVar, N0 n10, P0 p8, String str, H0.h hVar, int i10) {
        super(2);
        this.f5602a = c1230b0;
        this.f5603b = aVar;
        this.f5604c = n10;
        this.f5605d = p8;
        this.f5606e = str;
        this.f5607f = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = com.apple.android.music.library3.librarypin.o.m(1572871);
        H0.h hVar = this.f5607f;
        C1230b0<Boolean> c1230b0 = this.f5602a;
        N0 n10 = this.f5604c;
        P0 p8 = this.f5605d;
        S.e(c1230b0, this.f5603b, n10, p8, this.f5606e, hVar, interfaceC6988n, iM);
        return Unit.f62964a;
    }
}
