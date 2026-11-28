package T0;

import p252m1.InterfaceC5445g;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O extends kotlin.jvm.internal.n implements p308oi.l<InterfaceC5445g.a, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f20701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f20702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J f20703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2350s.b f20705e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(J j10, J j11, J j12, int i10, C2350s.b bVar) {
        super(1);
        this.f20701a = j10;
        this.f20702b = j11;
        this.f20703c = j12;
        this.f20704d = i10;
        this.f20705e = bVar;
    }

    @Override // p308oi.l
    public final Boolean invoke(InterfaceC5445g.a aVar) {
        InterfaceC5445g.a aVar2 = aVar;
        J j10 = this.f20702b;
        if (this.f20701a != C5571k.h(j10).getFocusOwner().f()) {
            return Boolean.TRUE;
        }
        boolean zF = N.f(j10, this.f20703c, this.f20704d, this.f20705e);
        Boolean boolValueOf = Boolean.valueOf(zF);
        if (zF || !aVar2.a()) {
            return boolValueOf;
        }
        return null;
    }
}
