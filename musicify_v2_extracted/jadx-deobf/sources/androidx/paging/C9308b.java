package androidx.paging;

import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p402T4.EnumC6285D;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9308b extends C19980k implements InterfaceC21237p<EnumC6285D, AbstractC9345x, Unit> {
    public C9308b(C9310c c9310c) {
        super(2, c9310c, AbstractC9299T.e.class, "setState", "setState(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)V", 0);
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(EnumC6285D enumC6285D, AbstractC9345x abstractC9345x) {
        EnumC6285D p8 = enumC6285D;
        AbstractC9345x p10 = abstractC9345x;
        C19981l.m26525g(p8, "p0");
        C19981l.m26525g(p10, "p1");
        ((AbstractC9299T.e) this.receiver).m13181b(p8, p10);
        return Unit.f64582a;
    }
}
