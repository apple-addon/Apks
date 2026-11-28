package H;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f5629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f5630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N0 f5631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P0 f5632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f5633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f5634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5636h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(boolean z10, O0.i iVar, N0 n10, P0 p8, String str, H0.h hVar, int i10, int i11) {
        super(2);
        this.f5629a = z10;
        this.f5630b = iVar;
        this.f5631c = n10;
        this.f5632d = p8;
        this.f5633e = str;
        this.f5634f = hVar;
        this.f5635g = i10;
        this.f5636h = i11;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = com.apple.android.music.library3.librarypin.o.m(this.f5635g | 1);
        H0.h hVar = this.f5634f;
        P0 p8 = this.f5632d;
        S.f(this.f5629a, this.f5630b, this.f5631c, p8, this.f5633e, hVar, interfaceC6988n, iM, this.f5636h);
        return Unit.f62964a;
    }
}
