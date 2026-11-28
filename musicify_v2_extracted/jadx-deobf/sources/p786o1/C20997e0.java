package p786o1;

import com.apple.android.music.common.C11926o0;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p438V0.InterfaceC7016x;
import p498Y0.C7880e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: o1.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20997e0 extends AbstractC19983n implements InterfaceC21237p<InterfaceC7016x, C7880e, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC20995d0 f68427a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11926o0 f68428b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20997e0(AbstractC20995d0 abstractC20995d0, C11926o0 c11926o0) {
        super(2);
        this.f68427a = abstractC20995d0;
        this.f68428b = c11926o0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC7016x interfaceC7016x, C7880e c7880e) {
        InterfaceC7016x interfaceC7016x2 = interfaceC7016x;
        C7880e c7880e2 = c7880e;
        AbstractC20995d0 abstractC20995d0 = this.f68427a;
        if (abstractC20995d0.f68382M.mo27015h()) {
            abstractC20995d0.f68403m0 = interfaceC7016x2;
            abstractC20995d0.f68402l0 = c7880e2;
            C20949A0 snapshotObserver = C20964I.m27619a(abstractC20995d0.f68382M).getSnapshotObserver();
            snapshotObserver.f68113a.m5563c(abstractC20995d0, AbstractC20995d0.f68376t0, this.f68428b);
            abstractC20995d0.f68406p0 = false;
        } else {
            abstractC20995d0.f68406p0 = true;
        }
        return Unit.f64582a;
    }
}
