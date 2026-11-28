package p291o1;

import V0.InterfaceC2557x;
import Y0.e;
import com.apple.android.music.common.C3483o0;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.p;

/* JADX INFO: renamed from: o1.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5560e0 extends n implements p<InterfaceC2557x, e, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC5558d0 f66753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3483o0 f66754b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5560e0(AbstractC5558d0 abstractC5558d0, C3483o0 c3483o0) {
        super(2);
        this.f66753a = abstractC5558d0;
        this.f66754b = c3483o0;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC2557x interfaceC2557x, e eVar) {
        InterfaceC2557x interfaceC2557x2 = interfaceC2557x;
        e eVar2 = eVar;
        AbstractC5558d0 abstractC5558d0 = this.f66753a;
        if (abstractC5558d0.f66708M.h()) {
            abstractC5558d0.f66729m0 = interfaceC2557x2;
            abstractC5558d0.f66728l0 = eVar2;
            A0 snapshotObserver = I.a(abstractC5558d0.f66708M).getSnapshotObserver();
            snapshotObserver.f66444a.c(abstractC5558d0, AbstractC5558d0.f66702t0, this.f66754b);
            abstractC5558d0.f66732p0 = false;
        } else {
            abstractC5558d0.f66732p0 = true;
        }
        return Unit.f62964a;
    }
}
