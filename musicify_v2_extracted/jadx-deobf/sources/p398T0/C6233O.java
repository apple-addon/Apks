package p398T0;

import kotlin.jvm.internal.AbstractC19983n;
import p757m1.InterfaceC20519g;
import p786o1.C21008k;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: T0.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6233O extends AbstractC19983n implements InterfaceC21233l<InterfaceC20519g.a, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6228J f20963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6228J f20964b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6228J f20965c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f20966d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6255s.b f20967e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6233O(C6228J c6228j, C6228J c6228j2, C6228J c6228j3, int i10, C6255s.b bVar) {
        super(1);
        this.f20963a = c6228j;
        this.f20964b = c6228j2;
        this.f20965c = c6228j3;
        this.f20966d = i10;
        this.f20967e = bVar;
    }

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(InterfaceC20519g.a aVar) {
        InterfaceC20519g.a aVar2 = aVar;
        C6228J c6228j = this.f20964b;
        if (this.f20963a != C21008k.m27771h(c6228j).getFocusOwner().mo8562f()) {
            return Boolean.TRUE;
        }
        boolean zM8531f = C6232N.m8531f(c6228j, this.f20965c, this.f20966d, this.f20967e);
        Boolean boolValueOf = Boolean.valueOf(zM8531f);
        if (zM8531f || !aVar2.mo9793a()) {
            return boolValueOf;
        }
        return null;
    }
}
