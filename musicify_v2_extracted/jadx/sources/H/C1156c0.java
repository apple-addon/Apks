package H;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: H.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1156c0 extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f5772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f5773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.E<Float> f5774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f5775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H0.h f5776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5778g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1156c0(Object obj, O0.i iVar, I.E e10, String str, H0.h hVar, int i10, int i11) {
        super(2);
        this.f5772a = obj;
        this.f5773b = iVar;
        this.f5774c = e10;
        this.f5775d = str;
        this.f5776e = hVar;
        this.f5777f = i10;
        this.f5778g = i11;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = com.apple.android.music.library3.librarypin.o.m(this.f5777f | 1);
        H0.h hVar = this.f5776e;
        I.E<Float> e10 = this.f5774c;
        C1174l0.b(this.f5772a, this.f5773b, e10, this.f5775d, hVar, interfaceC6988n, iM, this.f5778g);
        return Unit.f62964a;
    }
}
