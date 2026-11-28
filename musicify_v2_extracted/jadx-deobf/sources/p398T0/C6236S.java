package p398T0;

import kotlin.jvm.internal.AbstractC19983n;
import p419U0.C6544d;
import p757m1.InterfaceC20519g;
import p786o1.C21008k;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: T0.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6236S extends AbstractC19983n implements InterfaceC21233l<InterfaceC20519g.a, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6228J f20969a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6228J f20970b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6544d f20971c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f20972d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6255s.b f20973e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6236S(C6228J c6228j, C6228J c6228j2, C6544d c6544d, int i10, C6255s.b bVar) {
        super(1);
        this.f20969a = c6228j;
        this.f20970b = c6228j2;
        this.f20971c = c6544d;
        this.f20972d = i10;
        this.f20973e = bVar;
    }

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(InterfaceC20519g.a aVar) {
        InterfaceC20519g.a aVar2 = aVar;
        C6228J c6228j = this.f20970b;
        if (this.f20969a != C21008k.m27771h(c6228j).getFocusOwner().mo8562f()) {
            return Boolean.TRUE;
        }
        boolean zM8541j = C6235Q.m8541j(this.f20972d, this.f20973e, c6228j, this.f20971c);
        Boolean boolValueOf = Boolean.valueOf(zM8541j);
        if (zM8541j || !aVar2.mo9793a()) {
            return boolValueOf;
        }
        return null;
    }
}
