package p291o1;

/* JADX INFO: renamed from: o1.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5560e0 extends kotlin.jvm.internal.n implements p308oi.p<V0.InterfaceC2557x, Y0.e, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p291o1.AbstractC5558d0 f66753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3483o0 f66754b;

    public C5560e0(p291o1.AbstractC5558d0 r1, com.apple.android.music.common.C3483o0 r2) {
            r0 = this;
            r0.f66753a = r1
            r0.f66754b = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(V0.InterfaceC2557x r3, Y0.e r4) {
            r2 = this;
            V0.x r3 = (V0.InterfaceC2557x) r3
            Y0.e r4 = (Y0.e) r4
            o1.d0 r0 = r2.f66753a
            o1.E r1 = r0.f66708M
            boolean r1 = r1.h()
            if (r1 == 0) goto L29
            r0.f66729m0 = r3
            r0.f66728l0 = r4
            o1.E r3 = r0.f66708M
            o1.q0 r3 = p291o1.I.a(r3)
            o1.A0 r3 = r3.getSnapshotObserver()
            o1.d0$c r4 = p291o1.AbstractC5558d0.f66702t0
            M0.t r3 = r3.f66444a
            com.apple.android.music.common.o0 r2 = r2.f66754b
            r3.c(r0, r4, r2)
            r2 = 0
            r0.f66732p0 = r2
            goto L2c
        L29:
            r2 = 1
            r0.f66732p0 = r2
        L2c:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
