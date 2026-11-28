package p236L2;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p215K2.C3111b;
import p215K2.InterfaceC3113c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: L2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3441b<T> implements InterfaceC3113c<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC19983n f11505a;

    /* JADX WARN: Multi-variable type inference failed */
    public C3441b(InterfaceC21233l<? super C3111b, ? extends T> produceNewData) {
        C19981l.m26525g(produceNewData, "produceNewData");
        this.f11505a = (AbstractC19983n) produceNewData;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, oi.l] */
    @Override // p215K2.InterfaceC3113c
    /* JADX INFO: renamed from: a */
    public final Object mo4913a(C3111b c3111b) throws IOException {
        return this.f11505a.invoke(c3111b);
    }
}
