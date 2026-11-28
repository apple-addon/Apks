package p292Nj;

import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Nj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC4105i extends InterfaceC4049E0 {

    /* JADX INFO: renamed from: Nj.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4105i {

        /* JADX INFO: renamed from: a */
        public final InterfaceC21233l<Throwable, Unit> f13807a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21233l<? super Throwable, Unit> interfaceC21233l) {
            this.f13807a = interfaceC21233l;
        }

        @Override // p292Nj.InterfaceC4105i
        /* JADX INFO: renamed from: a */
        public final void mo6206a(Throwable th2) {
            this.f13807a.invoke(th2);
        }

        public final String toString() {
            return "CancelHandler.UserSupplied[" + this.f13807a.getClass().getSimpleName() + '@' + C4060K.m6153e(this) + ']';
        }
    }

    /* JADX INFO: renamed from: a */
    void mo6206a(Throwable th2);
}
