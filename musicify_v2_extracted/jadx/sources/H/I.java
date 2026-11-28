package H;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f5620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i.a f5621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N0 f5622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P0 f5623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f5624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f5625f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(boolean z10, O0.i.a aVar, N0 n10, P0 p8, String str, H0.h hVar, int i10) {
        super(2);
        this.f5620a = z10;
        this.f5621b = aVar;
        this.f5622c = n10;
        this.f5623d = p8;
        this.f5624e = str;
        this.f5625f = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = com.apple.android.music.library3.librarypin.o.m(1600519);
        H0.h hVar = this.f5625f;
        N0 n10 = this.f5622c;
        P0 p8 = this.f5623d;
        S.c(this.f5620a, this.f5621b, n10, p8, this.f5624e, hVar, interfaceC6988n, iM);
        return Unit.f62964a;
    }
}
