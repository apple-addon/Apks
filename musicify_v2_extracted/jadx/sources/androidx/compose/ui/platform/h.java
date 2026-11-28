package androidx.compose.ui.platform;

import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;
import p308oi.p;
import p312p1.C5673n0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7005w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements InterfaceC7005w, A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f30166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.A f30167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC2922u f30169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p<? super InterfaceC6988n, ? super Integer, Unit> f30170e = C5673n0.f67954a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<androidx.compose.ui.platform.a.b, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f30172b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
            super(1);
            this.f30172b = pVar;
        }

        @Override // p308oi.l
        public final Unit invoke(androidx.compose.ui.platform.a.b bVar) {
            androidx.compose.ui.platform.a.b bVar2 = bVar;
            h hVar = h.this;
            if (!hVar.f30168c) {
                AbstractC2922u lifecycle = bVar2.f30089a.getLifecycle();
                p<InterfaceC6988n, Integer, Unit> pVar = this.f30172b;
                hVar.f30170e = pVar;
                if (hVar.f30169d == null) {
                    hVar.f30169d = lifecycle;
                    lifecycle.a(hVar);
                } else if (lifecycle.b().a(AbstractC2922u.b.CREATED)) {
                    hVar.f30167b.c(new H0.h(1330788943, new g(hVar, pVar), true));
                }
            }
            return Unit.f62964a;
        }
    }

    public h(androidx.compose.ui.platform.a aVar, p506z0.A a10) {
        this.f30166a = aVar;
        this.f30167b = a10;
    }

    @Override // p506z0.InterfaceC7005w
    public final void c(p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        this.f30166a.setOnViewTreeOwnersAvailable(new a(pVar));
    }

    @Override // p506z0.InterfaceC7005w
    public final void dispose() {
        if (!this.f30168c) {
            this.f30168c = true;
            this.f30166a.getView().setTag(R.id.wrapped_composition_tag, null);
            AbstractC2922u abstractC2922u = this.f30169d;
            if (abstractC2922u != null) {
                abstractC2922u.d(this);
            }
        }
        this.f30167b.dispose();
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        if (aVar == AbstractC2922u.a.ON_DESTROY) {
            dispose();
        } else {
            if (aVar != AbstractC2922u.a.ON_CREATE || this.f30168c) {
                return;
            }
            c(this.f30170e);
        }
    }
}
