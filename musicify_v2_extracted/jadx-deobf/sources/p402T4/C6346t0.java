package p402T4;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p292Nj.InterfaceC4124r0;
import p537Zj.InterfaceC8346a;

/* JADX INFO: renamed from: T4.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.SingleRunner$Holder", m24904f = "SingleRunner.kt", m24905l = {131, 102}, m24906m = "tryEnqueue")
public final class C6346t0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C6342r0.b f21349a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4124r0 f21350b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8346a f21351c;

    /* JADX INFO: renamed from: d */
    public int f21352d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21353e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6342r0.b f21354f;

    /* JADX INFO: renamed from: g */
    public int f21355g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6346t0(C6342r0.b bVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21354f = bVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21353e = obj;
        this.f21355g |= Integer.MIN_VALUE;
        return this.f21354f.m8644b(0, null, this);
    }
}
