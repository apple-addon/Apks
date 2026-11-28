package androidx.compose.p555ui.platform;

import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21468n0;
import p984z0.C25505A;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25631w;

/* JADX INFO: renamed from: androidx.compose.ui.platform.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8831h implements InterfaceC25631w, InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f30606a;

    /* JADX INFO: renamed from: b */
    public final C25505A f30607b;

    /* JADX INFO: renamed from: c */
    public boolean f30608c;

    /* JADX INFO: renamed from: d */
    public AbstractC9187u f30609d;

    /* JADX INFO: renamed from: e */
    public InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> f30610e = C21468n0.f69639a;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<ViewTreeObserverOnGlobalLayoutListenerC8824a.b, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f30612b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
            super(1);
            this.f30612b = interfaceC21237p;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(ViewTreeObserverOnGlobalLayoutListenerC8824a.b bVar) {
            ViewTreeObserverOnGlobalLayoutListenerC8824a.b bVar2 = bVar;
            C8831h c8831h = C8831h.this;
            if (!c8831h.f30608c) {
                AbstractC9187u lifecycle = bVar2.f30528a.getLifecycle();
                InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p = this.f30612b;
                c8831h.f30610e = interfaceC21237p;
                if (c8831h.f30609d == null) {
                    c8831h.f30609d = lifecycle;
                    lifecycle.mo12769a(c8831h);
                } else if (lifecycle.mo12770b().m12827a(AbstractC9187u.b.CREATED)) {
                    c8831h.f30607b.mo11528c(new C1852h(1330788943, new C8830g(c8831h, interfaceC21237p), true));
                }
            }
            return Unit.f64582a;
        }
    }

    public C8831h(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, C25505A c25505a) {
        this.f30606a = viewTreeObserverOnGlobalLayoutListenerC8824a;
        this.f30607b = c25505a;
    }

    @Override // p984z0.InterfaceC25631w
    /* JADX INFO: renamed from: c */
    public final void mo11528c(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        this.f30606a.setOnViewTreeOwnersAvailable(new a(interfaceC21237p));
    }

    @Override // p984z0.InterfaceC25631w
    public final void dispose() {
        if (!this.f30608c) {
            this.f30608c = true;
            this.f30606a.getView().setTag(R.id.wrapped_composition_tag, null);
            AbstractC9187u abstractC9187u = this.f30609d;
            if (abstractC9187u != null) {
                abstractC9187u.mo12772d(this);
            }
        }
        this.f30607b.dispose();
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        if (aVar == AbstractC9187u.a.ON_DESTROY) {
            dispose();
        } else {
            if (aVar != AbstractC9187u.a.ON_CREATE || this.f30608c) {
                return;
            }
            mo11528c(this.f30610e);
        }
    }
}
