package p402T4;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p292Nj.InterfaceC4124r0;
import p537Zj.C8348c;

/* JADX INFO: renamed from: T4.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.SingleRunner$Holder", m24904f = "SingleRunner.kt", m24905l = {131}, m24906m = "onFinish")
public final class C6344s0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C6342r0.b f21337a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4124r0 f21338b;

    /* JADX INFO: renamed from: c */
    public C8348c f21339c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f21340d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6342r0.b f21341e;

    /* JADX INFO: renamed from: f */
    public int f21342f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6344s0(C6342r0.b bVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21341e = bVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21340d = obj;
        this.f21342f |= Integer.MIN_VALUE;
        return this.f21341e.m8643a(null, this);
    }
}
