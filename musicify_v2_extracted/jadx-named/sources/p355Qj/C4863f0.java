package p355Qj;

import fi.EnumC18475a;
import gi.AbstractC18781i;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p376Rj.C5499n;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Qj.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4863f0 implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f16308a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4864g f16309b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC18781i f16310c;

    /* JADX WARN: Multi-variable type inference failed */
    public C4863f0(InterfaceC4864g interfaceC4864g, InterfaceC4864g interfaceC4864g2, InterfaceC21238q interfaceC21238q) {
        this.f16308a = interfaceC4864g;
        this.f16309b = interfaceC4864g2;
        this.f16310c = (AbstractC18781i) interfaceC21238q;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.q] */
    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        Object objM8118a = C5499n.m8118a(interfaceC4866h, continuation, C4867h0.f16315a, new C4865g0(this.f16310c, null), new InterfaceC4864g[]{this.f16308a, this.f16309b});
        return objM8118a == EnumC18475a.COROUTINE_SUSPENDED ? objM8118a : Unit.f64582a;
    }
}
