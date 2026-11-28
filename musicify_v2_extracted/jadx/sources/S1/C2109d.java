package S1;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: S1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2109d extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f19042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f19043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f19044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19045d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2109d(p308oi.a aVar, H h3, H0.h hVar, int i10) {
        super(2);
        this.f19042a = aVar;
        this.f19043b = h3;
        this.f19044c = hVar;
        this.f19045d = i10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = com.apple.android.music.library3.librarypin.o.m(this.f19045d | 1);
        H0.h hVar = this.f19044c;
        C2115j.a(this.f19042a, this.f19043b, hVar, interfaceC6988n, iM);
        return Unit.f62964a;
    }
}
