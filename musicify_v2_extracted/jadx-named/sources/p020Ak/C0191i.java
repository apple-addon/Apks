package p020Ak;

import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Ak.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0191i implements InterfaceC0187e<Object, InterfaceC0186d<?>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Type f630a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Executor f631b;

    public C0191i(Type type, Executor executor) {
        this.f630a = type;
        this.f631b = executor;
    }

    @Override // p020Ak.InterfaceC0187e
    /* JADX INFO: renamed from: a */
    public final Type mo380a() {
        return this.f630a;
    }

    @Override // p020Ak.InterfaceC0187e
    /* JADX INFO: renamed from: b */
    public final Object mo381b(C0204v c0204v) {
        Executor executor = this.f631b;
        return executor == null ? c0204v : new C0194l.a(executor, c0204v);
    }
}
