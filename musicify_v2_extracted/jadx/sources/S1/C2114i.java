package S1;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: S1.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2114i extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f19051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<InterfaceC6988n, Integer, Unit> f19052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19053c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2114i(O0.i iVar, p308oi.p pVar, int i10) {
        super(2);
        this.f19051a = iVar;
        this.f19052b = pVar;
        this.f19053c = i10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        num.intValue();
        int iM = com.apple.android.music.library3.librarypin.o.m(this.f19053c | 1);
        C2115j.b(this.f19051a, this.f19052b, interfaceC6988n, iM);
        return Unit.f62964a;
    }
}
