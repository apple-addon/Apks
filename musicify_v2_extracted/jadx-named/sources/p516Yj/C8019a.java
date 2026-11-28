package p516Yj;

import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p196J4.RunnableC2616P1;
import p292Nj.C4075S;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Yj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C8019a extends C19980k implements InterfaceC21238q<C8020b, InterfaceC8024f<?>, Object, Unit> {

    /* JADX INFO: renamed from: a */
    public static final C8019a f27817a = new C8019a(3, C8020b.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(C8020b c8020b, InterfaceC8024f<?> interfaceC8024f, Object obj) {
        C8020b c8020b2 = c8020b;
        InterfaceC8024f<?> interfaceC8024f2 = interfaceC8024f;
        long j10 = c8020b2.f27818a;
        if (j10 <= 0) {
            interfaceC8024f2.mo10549b(Unit.f64582a);
        } else {
            RunnableC2616P1 runnableC2616P1 = new RunnableC2616P1(interfaceC8024f2, 3, c8020b2);
            C19981l.m26523e(interfaceC8024f2, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            C8022d c8022d = (C8022d) interfaceC8024f2;
            InterfaceC18310e interfaceC18310e = c8022d.f27823a;
            c8022d.f27825c = C4075S.m6180d(interfaceC18310e).mo6167h(j10, runnableC2616P1, interfaceC18310e);
        }
        return Unit.f64582a;
    }
}
