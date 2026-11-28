package p291o1;

import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: renamed from: o1.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5576m0 implements r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f66783b = a.f66785a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC5572k0 f66784a;

    /* JADX INFO: renamed from: o1.m0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<C5576m0, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f66785a = new a(1);

        @Override // p308oi.l
        public final Unit invoke(C5576m0 c5576m0) {
            C5576m0 c5576m1 = c5576m0;
            if (c5576m1.Z0()) {
                c5576m1.f66784a.u0();
            }
            return Unit.f62964a;
        }
    }

    public C5576m0(InterfaceC5572k0 interfaceC5572k0) {
        this.f66784a = interfaceC5572k0;
    }

    @Override // p291o1.r0
    public final boolean Z0() {
        return this.f66784a.g().f14366H;
    }
}
