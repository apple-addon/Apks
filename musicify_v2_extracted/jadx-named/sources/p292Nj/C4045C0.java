package p292Nj;

import ai.InterfaceC8527d;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p625ei.AbstractC18306a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Nj.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4045C0 extends AbstractC18306a implements InterfaceC4124r0 {

    /* JADX INFO: renamed from: a */
    public static final C4045C0 f13734a = new C4045C0(InterfaceC4124r0.a.f13827a);

    @Override // p292Nj.InterfaceC4124r0
    @InterfaceC8527d
    /* JADX INFO: renamed from: G */
    public final InterfaceC4090a0 mo6129G(InterfaceC21233l<? super Throwable, Unit> interfaceC21233l) {
        return C4047D0.f13736a;
    }

    @Override // p292Nj.InterfaceC4124r0
    @InterfaceC8527d
    /* JADX INFO: renamed from: L */
    public final Object mo6130L(Continuation<? super Unit> continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // p292Nj.InterfaceC4124r0
    @InterfaceC8527d
    /* JADX INFO: renamed from: S */
    public final InterfaceC4090a0 mo6131S(boolean z10, boolean z11, C4132v0 c4132v0) {
        return C4047D0.f13736a;
    }

    @Override // p292Nj.InterfaceC4124r0
    /* JADX INFO: renamed from: e0 */
    public final boolean mo6133e0() {
        return false;
    }

    @Override // p292Nj.InterfaceC4124r0
    @InterfaceC8527d
    /* JADX INFO: renamed from: i */
    public final CancellationException mo6134i() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // p292Nj.InterfaceC4124r0
    public final boolean isActive() {
        return true;
    }

    @Override // p292Nj.InterfaceC4124r0
    @InterfaceC8527d
    /* JADX INFO: renamed from: p */
    public final InterfaceC4119p mo6135p(C4136x0 c4136x0) {
        return C4047D0.f13736a;
    }

    @Override // p292Nj.InterfaceC4124r0
    @InterfaceC8527d
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // p292Nj.InterfaceC4124r0
    /* JADX INFO: renamed from: z */
    public final boolean mo6136z() {
        return false;
    }

    @Override // p292Nj.InterfaceC4124r0
    @InterfaceC8527d
    /* JADX INFO: renamed from: a */
    public final void mo6132a(CancellationException cancellationException) {
    }
}
