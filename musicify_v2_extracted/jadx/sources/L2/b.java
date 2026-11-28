package L2;

import K2.C1574b;
import K2.InterfaceC1575c;
import java.io.IOException;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<T> implements InterfaceC1575c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f11379a;

    /* JADX WARN: Multi-variable type inference failed */
    public b(l<? super C1574b, ? extends T> produceNewData) {
        kotlin.jvm.internal.l.g(produceNewData, "produceNewData");
        this.f11379a = (n) produceNewData;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, oi.l] */
    @Override // K2.InterfaceC1575c
    public final Object a(C1574b c1574b) throws IOException {
        return this.f11379a.invoke(c1574b);
    }
}
