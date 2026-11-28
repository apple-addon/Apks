package p597d6;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: d6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.intercept.EngineInterceptor", m24904f = "EngineInterceptor.kt", m24905l = {75}, m24906m = "intercept")
public final class C18057f extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C18052a f58130a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18060i.a f58131b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f58132c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C18052a f58133d;

    /* JADX INFO: renamed from: e */
    public int f58134e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18057f(C18052a c18052a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f58133d = c18052a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f58132c = obj;
        this.f58134e |= Integer.MIN_VALUE;
        return this.f58133d.mo16013a(null, this);
    }
}
