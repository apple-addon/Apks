package T0;

import p252m1.InterfaceC5445g;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S extends kotlin.jvm.internal.n implements p308oi.l<InterfaceC5445g.a, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f20707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f20708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U0.d f20709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2350s.b f20711e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(J j10, J j11, U0.d dVar, int i10, C2350s.b bVar) {
        super(1);
        this.f20707a = j10;
        this.f20708b = j11;
        this.f20709c = dVar;
        this.f20710d = i10;
        this.f20711e = bVar;
    }

    @Override // p308oi.l
    public final Boolean invoke(InterfaceC5445g.a aVar) {
        InterfaceC5445g.a aVar2 = aVar;
        J j10 = this.f20708b;
        if (this.f20707a != C5571k.h(j10).getFocusOwner().f()) {
            return Boolean.TRUE;
        }
        boolean zJ = Q.j(this.f20710d, this.f20711e, j10, this.f20709c);
        Boolean boolValueOf = Boolean.valueOf(zJ);
        if (zJ || !aVar2.a()) {
            return boolValueOf;
        }
        return null;
    }
}
