package p334Pj;

import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: renamed from: Pj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.channels.BufferedChannel", m24904f = "BufferedChannel.kt", m24905l = {3117}, m24906m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
public final class C4679e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f15711a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4677c<Object> f15712b;

    /* JADX INFO: renamed from: c */
    public int f15713c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4679e(C4677c c4677c, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f15712b = c4677c;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f15711a = obj;
        this.f15713c |= Integer.MIN_VALUE;
        AtomicLongFieldUpdater atomicLongFieldUpdater = C4677c.f15691b;
        Object objM6938E = this.f15712b.m6938E(null, 0, 0L, this);
        return objM6938E == EnumC18475a.COROUTINE_SUSPENDED ? objM6938E : new C4686l(objM6938E);
    }
}
