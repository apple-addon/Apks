package H;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f5609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f5610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N0 f5611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P0 f5612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f5613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f5614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5616h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(boolean z10, O0.i iVar, N0 n10, P0 p8, String str, H0.h hVar, int i10, int i11) {
        super(2);
        this.f5609a = z10;
        this.f5610b = iVar;
        this.f5611c = n10;
        this.f5612d = p8;
        this.f5613e = str;
        this.f5614f = hVar;
        this.f5615g = i10;
        this.f5616h = i11;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = com.apple.android.music.library3.librarypin.o.m(this.f5615g | 1);
        H0.h hVar = this.f5614f;
        P0 p8 = this.f5612d;
        S.d(this.f5609a, this.f5610b, this.f5611c, p8, this.f5613e, hVar, interfaceC6988n, iM, this.f5616h);
        return Unit.f62964a;
    }
}
