package p334Pj;

import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Pj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.channels.BufferedChannel", m24904f = "BufferedChannel.kt", m24905l = {759}, m24906m = "receiveCatching-JP2dKIU$suspendImpl")
public final class C4678d<E> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f15708a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4677c<E> f15709b;

    /* JADX INFO: renamed from: c */
    public int f15710c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4678d(C4677c c4677c, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f15709b = c4677c;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f15708a = obj;
        this.f15710c |= Integer.MIN_VALUE;
        Object objM6929C = C4677c.m6929C(this.f15709b, this);
        return objM6929C == EnumC18475a.COROUTINE_SUSPENDED ? objM6929C : new C4686l(objM6929C);
    }
}
