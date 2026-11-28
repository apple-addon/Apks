package p402T4;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: T4.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.SingleRunner", m24904f = "SingleRunner.kt", m24905l = {49}, m24906m = "runInIsolation")
public final class C6348u0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C6342r0 f21368a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21369b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6342r0 f21370c;

    /* JADX INFO: renamed from: d */
    public int f21371d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6348u0(C6342r0 c6342r0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21370c = c6342r0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21369b = obj;
        this.f21371d |= Integer.MIN_VALUE;
        return this.f21370c.m8642a(0, null, this);
    }
}
