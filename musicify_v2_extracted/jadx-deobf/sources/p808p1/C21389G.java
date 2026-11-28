package p808p1;

import android.content.Context;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: p1.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21389G extends AbstractC19983n implements InterfaceC21233l<C25549S, InterfaceC25546Q> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f69481a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacks2C21391H f69482b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21389G(Context context, ComponentCallbacks2C21391H componentCallbacks2C21391H) {
        super(1);
        this.f69481a = context;
        this.f69482b = componentCallbacks2C21391H;
    }

    @Override // p803oi.InterfaceC21233l
    public final InterfaceC25546Q invoke(C25549S c25549s) {
        Context context = this.f69481a;
        Context applicationContext = context.getApplicationContext();
        ComponentCallbacks2C21391H componentCallbacks2C21391H = this.f69482b;
        applicationContext.registerComponentCallbacks(componentCallbacks2C21391H);
        return new C21387F(context, componentCallbacks2C21391H);
    }
}
