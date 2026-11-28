package p558b0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p212K.C2962K0;
import p212K.C2964L0;
import p212K.EnumC2970O0;
import p293O.InterfaceC4172O0;
import p293O.InterfaceC4208e1;
import p803oi.InterfaceC21237p;
import p984z0.C25538M;

/* JADX INFO: renamed from: b0.I1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9607I1 implements InterfaceC4208e1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4208e1 f34778a;

    /* JADX INFO: renamed from: b */
    public final C25538M f34779b;

    /* JADX INFO: renamed from: c */
    public final C25538M f34780c;

    public C9607I1(InterfaceC4208e1 interfaceC4208e1, C9610J1 c9610j1) {
        this.f34778a = interfaceC4208e1;
        this.f34779b = C0558f.m1091f(new C2962K0(c9610j1, 1));
        this.f34780c = C0558f.m1091f(new C2964L0(c9610j1, 3));
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: a */
    public final Object mo4863a(EnumC2970O0 enumC2970O0, InterfaceC21237p<? super InterfaceC4172O0, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super Unit> continuation) {
        return this.f34778a.mo4863a(enumC2970O0, interfaceC21237p, continuation);
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: b */
    public final boolean mo4864b() {
        return this.f34778a.mo4864b();
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: c */
    public final boolean mo4865c() {
        return ((Boolean) this.f34780c.getValue()).booleanValue();
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: d */
    public final boolean mo4866d() {
        return ((Boolean) this.f34779b.getValue()).booleanValue();
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: e */
    public final float mo4867e(float f10) {
        return this.f34778a.mo4867e(f10);
    }
}
