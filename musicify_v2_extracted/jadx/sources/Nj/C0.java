package Nj;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0 extends p108ei.a implements InterfaceC1721r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0 f13560a = new C0(InterfaceC1721r0.a.f13653a);

    @Override // Nj.InterfaceC1721r0
    @InterfaceC2824d
    public final InterfaceC1688a0 G(p308oi.l<? super Throwable, Unit> lVar) {
        return D0.f13562a;
    }

    @Override // Nj.InterfaceC1721r0
    @InterfaceC2824d
    public final Object L(Continuation<? super Unit> continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // Nj.InterfaceC1721r0
    @InterfaceC2824d
    public final InterfaceC1688a0 S(boolean z10, boolean z11, C1729v0 c1729v0) {
        return D0.f13562a;
    }

    @Override // Nj.InterfaceC1721r0
    public final boolean e0() {
        return false;
    }

    @Override // Nj.InterfaceC1721r0
    @InterfaceC2824d
    public final CancellationException i() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // Nj.InterfaceC1721r0
    public final boolean isActive() {
        return true;
    }

    @Override // Nj.InterfaceC1721r0
    @InterfaceC2824d
    public final InterfaceC1717p p(C1733x0 c1733x0) {
        return D0.f13562a;
    }

    @Override // Nj.InterfaceC1721r0
    @InterfaceC2824d
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // Nj.InterfaceC1721r0
    public final boolean z() {
        return false;
    }

    @Override // Nj.InterfaceC1721r0
    @InterfaceC2824d
    public final void a(CancellationException cancellationException) {
    }
}
