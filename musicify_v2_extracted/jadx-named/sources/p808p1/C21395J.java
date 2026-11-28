package p808p1;

import android.content.Context;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: p1.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21395J extends AbstractC19983n implements InterfaceC21233l<C25549S, InterfaceC25546Q> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f69492a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacks2C21397K f69493b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21395J(Context context, ComponentCallbacks2C21397K componentCallbacks2C21397K) {
        super(1);
        this.f69492a = context;
        this.f69493b = componentCallbacks2C21397K;
    }

    @Override // p803oi.InterfaceC21233l
    public final InterfaceC25546Q invoke(C25549S c25549s) {
        Context context = this.f69492a;
        Context applicationContext = context.getApplicationContext();
        ComponentCallbacks2C21397K componentCallbacks2C21397K = this.f69493b;
        applicationContext.registerComponentCallbacks(componentCallbacks2C21397K);
        return new C21393I(context, componentCallbacks2C21397K);
    }
}
