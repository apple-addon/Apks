package p662h0;

import gi.AbstractC18781i;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p170I.C2073Q;
import p292Nj.C4059J0;
import p419U0.C6544d;
import p610e0.C18218c;
import p682i0.InterfaceC19036h;
import p757m1.InterfaceC20458A;
import p786o1.AbstractC21012m;
import p786o1.InterfaceC21002h;
import p803oi.InterfaceC21233l;
import p984z0.C25538M;

/* JADX INFO: renamed from: h0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18858o extends AbstractC21012m implements InterfaceC21002h, InterfaceC19036h {

    /* JADX INFO: renamed from: Q */
    public C18860q f60558Q;

    /* JADX INFO: renamed from: T */
    public AbstractC18781i f60559T;

    /* JADX INFO: renamed from: U */
    public AbstractC18781i f60560U;

    /* JADX INFO: renamed from: V */
    public InterfaceC21233l<? super InterfaceC20458A, C6544d> f60561V;

    /* JADX INFO: renamed from: W */
    public C4059J0 f60562W;

    /* JADX INFO: renamed from: X */
    public final C25538M f60563X = C0558f.m1091f(new C2073Q(this, 9));

    /* JADX INFO: renamed from: Y */
    public C6544d f60564Y = C6544d.f22020e;

    /* JADX WARN: Multi-variable type inference failed */
    public C18858o(C18860q c18860q, InterfaceC21233l<? super Continuation<? super Unit>, ? extends Object> interfaceC21233l, InterfaceC21233l<? super Continuation<? super Unit>, ? extends Object> interfaceC21233l2, InterfaceC21233l<? super InterfaceC20458A, C6544d> interfaceC21233l3) {
        this.f60558Q = c18860q;
        this.f60559T = (AbstractC18781i) interfaceC21233l;
        this.f60560U = (AbstractC18781i) interfaceC21233l2;
        this.f60561V = interfaceC21233l3;
    }

    @Override // p682i0.InterfaceC19036h
    /* JADX INFO: renamed from: I */
    public final C6544d mo25088I(InterfaceC20458A interfaceC20458A) {
        if (!this.f14548H) {
            return this.f60564Y;
        }
        C6544d c6544dInvoke = this.f60561V.invoke(interfaceC20458A);
        if (c6544dInvoke == null) {
            return this.f60564Y;
        }
        this.f60564Y = c6544dInvoke;
        return c6544dInvoke;
    }

    @Override // p682i0.InterfaceC19036h
    /* JADX INFO: renamed from: N */
    public final long mo25089N(InterfaceC20458A interfaceC20458A) {
        return mo25088I(interfaceC20458A).m8824f();
    }

    @Override // p682i0.InterfaceC19036h
    /* JADX INFO: renamed from: Y */
    public final C18218c mo25090Y() {
        return (C18218c) this.f60563X.getValue();
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        C18860q c18860q = this.f60558Q;
        c18860q.f60566b = EnumC18859p.Attached;
        c18860q.f60565a = this;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        C18860q c18860q = this.f60558Q;
        c18860q.f60566b = EnumC18859p.Detached;
        c18860q.f60565a = null;
    }
}
