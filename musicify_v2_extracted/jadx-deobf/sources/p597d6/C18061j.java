package p597d6;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: d6.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.intercept.RealInterceptorChain", m24904f = "RealInterceptorChain.kt", m24905l = {32}, m24906m = "proceed")
public final class C18061j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C18062k f58155a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18060i f58156b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f58157c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C18062k f58158d;

    /* JADX INFO: renamed from: e */
    public int f58159e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18061j(C18062k c18062k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f58158d = c18062k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f58157c = obj;
        this.f58159e |= Integer.MIN_VALUE;
        return this.f58158d.m24070b(null, this);
    }
}
