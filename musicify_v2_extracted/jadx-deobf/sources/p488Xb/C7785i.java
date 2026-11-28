package p488Xb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20269n1;
import p558b0.InterfaceC9632R0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;

/* JADX INFO: renamed from: Xb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7785i implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26600a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f26601b;

    public /* synthetic */ C7785i(int i10, InterfaceC21222a interfaceC21222a) {
        this.f26600a = i10;
        this.f26601b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f26600a) {
            case 0:
                InterfaceC9632R0 KeyboardActions = (InterfaceC9632R0) obj;
                C19981l.m26525g(KeyboardActions, "$this$KeyboardActions");
                this.f26601b.invoke();
                return Unit.f64582a;
            default:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                this.f26601b.invoke();
                return new C20269n1.b();
        }
    }
}
