package p958xh;

import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: xh.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25142H extends AbstractC19983n implements InterfaceC21233l<C25549S, InterfaceC25546Q> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25151Q<Object> f85800a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Integer, InterfaceC25158Y<Object>> f85801b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4052G f85802c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25142H(InterfaceC4052G interfaceC4052G, InterfaceC21233l interfaceC21233l, C25151Q c25151q) {
        super(1);
        this.f85800a = c25151q;
        this.f85801b = interfaceC21233l;
        this.f85802c = interfaceC4052G;
    }

    @Override // p803oi.InterfaceC21233l
    public final InterfaceC25546Q invoke(C25549S c25549s) {
        C25549S DisposableEffect = c25549s;
        C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
        InterfaceC4052G interfaceC4052G = this.f85802c;
        InterfaceC21233l<Integer, InterfaceC25158Y<Object>> interfaceC21233l = this.f85801b;
        C25151Q<Object> c25151q = this.f85800a;
        C25141G c25141g = new C25141G(interfaceC4052G, interfaceC21233l, c25151q);
        c25151q.f85828d.add(c25141g);
        return new C25140F(c25151q, c25141g);
    }
}
