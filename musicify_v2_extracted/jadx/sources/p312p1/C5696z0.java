package p312p1;

import V0.InterfaceC2557x;
import X0.e;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;
import p308oi.p;

/* JADX INFO: renamed from: p1.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5696z0 extends n implements l<e, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A0 f68063a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5696z0(A0 a10) {
        super(1);
        this.f68063a = a10;
    }

    @Override // p308oi.l
    public final Unit invoke(e eVar) {
        e eVar2 = eVar;
        InterfaceC2557x interfaceC2557xA = eVar2.E1().a();
        p<? super InterfaceC2557x, ? super Y0.e, Unit> pVar = this.f68063a.f67758d;
        if (pVar != null) {
            pVar.invoke(interfaceC2557xA, eVar2.E1().f25375b);
        }
        return Unit.f62964a;
    }
}
