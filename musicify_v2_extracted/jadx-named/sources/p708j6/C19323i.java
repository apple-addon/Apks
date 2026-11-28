package p708j6;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: j6.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19323i extends AbstractC19983n implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC19325k<View> f61798a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewTreeObserver f61799b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ViewTreeObserverOnPreDrawListenerC19324j f61800c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19323i(InterfaceC19325k interfaceC19325k, ViewTreeObserver viewTreeObserver, ViewTreeObserverOnPreDrawListenerC19324j viewTreeObserverOnPreDrawListenerC19324j) {
        super(1);
        this.f61798a = interfaceC19325k;
        this.f61799b = viewTreeObserver;
        this.f61800c = viewTreeObserverOnPreDrawListenerC19324j;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        this.f61798a.m25648p(this.f61799b, this.f61800c);
        return Unit.f64582a;
    }
}
