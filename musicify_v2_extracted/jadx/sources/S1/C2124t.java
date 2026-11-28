package S1;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: S1.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2124t extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S f19081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f19082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T f19083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f19084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f19085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f19086f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2124t(S s10, p308oi.a aVar, T t9, H0.h hVar, int i10, int i11) {
        super(2);
        this.f19081a = s10;
        this.f19082b = aVar;
        this.f19083c = t9;
        this.f19084d = hVar;
        this.f19085e = i10;
        this.f19086f = i11;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = com.apple.android.music.library3.librarypin.o.m(this.f19085e | 1);
        H0.h hVar = this.f19084d;
        p308oi.a<Unit> aVar = this.f19082b;
        C2116k.a(this.f19081a, aVar, this.f19083c, hVar, interfaceC6988n, iM, this.f19086f);
        return Unit.f62964a;
    }
}
