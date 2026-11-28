package p757m1;

import p419U0.C6544d;
import p741l1.C20115a;

/* JADX INFO: renamed from: m1.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20458A {
    /* JADX INFO: renamed from: E */
    InterfaceC20458A mo26992E();

    /* JADX INFO: renamed from: G */
    default void mo26993G(InterfaceC20458A interfaceC20458A, float[] fArr) {
        C20115a.m26660e("transformFrom is not implemented on this LayoutCoordinates");
    }

    /* JADX INFO: renamed from: H */
    default long mo26994H(InterfaceC20458A interfaceC20458A, long j10) {
        throw new UnsupportedOperationException("localPositionOf is not implemented on this LayoutCoordinates");
    }

    /* JADX INFO: renamed from: I */
    long mo26995I(long j10);

    /* JADX INFO: renamed from: N */
    C6544d mo26996N(InterfaceC20458A interfaceC20458A, boolean z10);

    /* JADX INFO: renamed from: a */
    long mo26997a();

    /* JADX INFO: renamed from: b */
    boolean mo26998b();

    /* JADX INFO: renamed from: i */
    long mo26999i(long j10);

    /* JADX INFO: renamed from: m */
    default long mo27000m(long j10) {
        return 9205357640488583168L;
    }

    /* JADX INFO: renamed from: p */
    long mo27001p(long j10);

    /* JADX INFO: renamed from: q */
    long mo27002q(InterfaceC20458A interfaceC20458A, long j10);

    /* JADX INFO: renamed from: u */
    default void mo27003u(float[] fArr) {
        throw new UnsupportedOperationException("transformToScreen is not implemented on this LayoutCoordinates");
    }

    /* JADX INFO: renamed from: y */
    default long mo27004y(long j10) {
        return 9205357640488583168L;
    }
}
