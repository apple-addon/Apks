package Ck;

import O.D0;
import U.InterfaceC2412l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 implements InterfaceC1027l<InterfaceC2412l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2412l f2386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D0 f2387b;

    public o0(InterfaceC2412l interfaceC2412l, D0 d10) {
        this.f2386a = interfaceC2412l;
        this.f2387b = d10;
    }

    @Override // Ck.InterfaceC1027l
    public final long a() {
        int size = this.f2386a.getSize();
        D0 orientation = this.f2387b;
        kotlin.jvm.internal.l.g(orientation, "orientation");
        int i10 = A0.a.f2199a[orientation.ordinal()];
        if (i10 == 1) {
            return (((long) size) & 4294967295L) | (((long) 0) << 32);
        }
        if (i10 == 2) {
            return (((long) size) << 32) | (4294967295L & ((long) 0));
        }
        throw new p020ai.n();
    }

    @Override // Ck.InterfaceC1027l
    public final long d() {
        return A0.a(this.f2387b, this.f2386a.a());
    }

    @Override // Ck.InterfaceC1027l
    public final InterfaceC2412l getData() {
        return this.f2386a;
    }

    @Override // Ck.InterfaceC1027l
    public final int getIndex() {
        return this.f2386a.getIndex();
    }

    @Override // Ck.InterfaceC1027l
    public final Object getKey() {
        return this.f2386a.getKey();
    }
}
